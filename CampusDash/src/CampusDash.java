import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * CAMPUS DASH - a showcase game.
 * Run:  java CampusDash.java      (Java 11+)
 * Controls: Arrow keys / WASD move, P pause, ENTER start/restart, ESC quit.
 */
public class CampusDash extends JPanel implements ActionListener, KeyListener {

    // ====== CUSTOMIZE THESE ======
    static final String SCHOOL_NAME = "YOUR SCHOOL NAME";
    static final String TAGLINE = "Collect ideas. Dodge late slips.";
    static final Color PRIMARY = new Color(30, 60, 140);
    static final Color ACCENT = new Color(255, 200, 40);
    // =============================

    static final int H = 600;      // fixed world height; width adapts to the screen
    double W = 800;               // world width, recalculated every frame
    enum State { TITLE, PLAY, OVER }

    static class Item { double x, y, speed; boolean good; int size; }
    static class Particle { double x, y, vx, vy; int life; Color c; }

    final Random rnd = new Random();
    final List<Item> items = new ArrayList<>();
    final List<Particle> particles = new ArrayList<>();
    final javax.swing.Timer timer = new javax.swing.Timer(16, this);

    State state = State.TITLE;
    boolean left, right, up, down, paused;
    double px = W / 2.0, py = H - 70;
    int score, lives, highScore, invulnerable, frame;

    public CampusDash() {
        setPreferredSize(new Dimension(800, H));
        setFocusable(true);
        addKeyListener(this);
        timer.start();
    }

    int level() { return score / 10 + 1; }

    void startGame() {
        items.clear(); particles.clear();
        score = 0; lives = 3; invulnerable = 0; paused = false;
        px = W / 2.0; py = H - 70;
        state = State.PLAY;
    }

    void burst(double x, double y, Color c, int n) {
        for (int i = 0; i < n; i++) {
            Particle p = new Particle();
            p.x = x; p.y = y; p.c = c; p.life = 25 + rnd.nextInt(15);
            double a = rnd.nextDouble() * Math.PI * 2, s = 1 + rnd.nextDouble() * 3;
            p.vx = Math.cos(a) * s; p.vy = Math.sin(a) * s;
            particles.add(p);
        }
    }

    void update() {
        frame++;
        for (int i = particles.size() - 1; i >= 0; i--) {
            Particle p = particles.get(i);
            p.x += p.vx; p.y += p.vy; p.life--;
            if (p.life <= 0) particles.remove(i);
        }
        if (state != State.PLAY || paused) return;

        double sp = 6;
        if (left) px -= sp;
        if (right) px += sp;
        if (up) py -= sp;
        if (down) py += sp;
        px = Math.max(20, Math.min(W - 20, px));
        py = Math.max(20, Math.min(H - 20, py));
        if (invulnerable > 0) invulnerable--;

        // spawn rate and speed scale with level
        if (rnd.nextDouble() < 0.02 + level() * 0.004) {
            Item it = new Item();
            it.good = rnd.nextDouble() < 0.6;
            it.size = it.good ? 30 : 38;
            it.x = it.size + rnd.nextDouble() * (W - it.size * 2);
            it.y = -it.size;
            it.speed = 2 + rnd.nextDouble() * 1.5 + level() * 0.35;
            items.add(it);
        }

        for (int i = items.size() - 1; i >= 0; i--) {
            Item it = items.get(i);
            it.y += it.speed;
            double dx = it.x - px, dy = it.y - py;
            double reach = 20 + it.size / 2.0 - 4;
            if (dx * dx + dy * dy < reach * reach) {
                if (it.good) {
                    score++;
                    burst(it.x, it.y, ACCENT, 12);
                } else if (invulnerable == 0) {
                    lives--;
                    invulnerable = 90;
                    burst(it.x, it.y, Color.RED, 18);
                    if (lives <= 0) {
                        state = State.OVER;
                        highScore = Math.max(highScore, score);
                    }
                }
                items.remove(i);
            } else if (it.y > H + 50) {
                items.remove(i);
            }
        }
    }

    @Override public void actionPerformed(ActionEvent e) { update(); repaint(); }

    @Override protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        Graphics2D g = (Graphics2D) g0;
        double scale = getHeight() / (double) H;
        W = getWidth() / scale;
        g.scale(scale, scale);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        g.setPaint(new GradientPaint(0, 0, PRIMARY.darker(), 0, H, PRIMARY.brighter()));
        g.fillRect(0, 0, (int) W + 1, H);

        // scrolling background lines for a sense of motion
        g.setColor(new Color(255, 255, 255, 18));
        for (int i = 0; i * 70 < W; i++) g.fillRect(i * 70, 0, 2, H);
        for (int i = 0; i < 10; i++) g.fillRect(0, (int) ((i * 70 + frame * 1.5) % H), (int) W + 1, 2);

        if (state == State.TITLE) { drawTitle(g); drawParticles(g); return; }

        for (Item it : items) drawItem(g, it);
        drawPlayer(g);
        drawParticles(g);
        drawHud(g);

        if (paused) overlay(g, "PAUSED", "Press P to continue");
        if (state == State.OVER)
            overlay(g, "GAME OVER", "Score " + score + "   Best " + highScore + "   -   ENTER to retry");
    }

    void drawPlayer(Graphics2D g) {
        if (invulnerable > 0 && (frame / 5) % 2 == 0) return; // blink
        int x = (int) px, y = (int) py;
        g.setColor(new Color(255, 220, 180));
        g.fillOval(x - 18, y - 18, 36, 36);
        g.setColor(Color.BLACK);
        g.fillOval(x - 8, y - 4, 5, 5);
        g.fillOval(x + 3, y - 4, 5, 5);
        g.drawArc(x - 8, y + 2, 16, 10, 200, 140);
        g.setColor(Color.DARK_GRAY); // graduation cap
        g.fillRect(x - 24, y - 26, 48, 7);
        g.fillRect(x - 12, y - 20, 24, 8);
        g.setColor(ACCENT);
        g.drawLine(x + 20, y - 22, x + 20, y - 8);
    }

    void drawItem(Graphics2D g, Item it) {
        int x = (int) it.x, y = (int) it.y, r = it.size / 2;
        if (it.good) {
            g.setColor(ACCENT);
            g.fillOval(x - r, y - r, it.size, it.size);
            g.setColor(PRIMARY.darker());
            g.setFont(new Font("SansSerif", Font.BOLD, 18));
            center(g, "A+", x, y + 6);
        } else {
            g.setColor(new Color(210, 40, 40));
            g.fillRoundRect(x - r, y - r, it.size, it.size, 8, 8);
            g.setColor(Color.WHITE);
            g.setFont(new Font("SansSerif", Font.BOLD, 11));
            center(g, "LATE", x, y + 4);
        }
    }

    void drawParticles(Graphics2D g) {
        for (Particle p : particles) {
            g.setColor(new Color(p.c.getRed(), p.c.getGreen(), p.c.getBlue(), Math.max(0, Math.min(255, p.life * 8))));
            g.fillOval((int) p.x, (int) p.y, 6, 6);
        }
    }

    void drawHud(Graphics2D g) {
        g.setColor(new Color(0, 0, 0, 90));
        g.fillRect(0, 0, (int) W + 1, 40);
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 18));
        g.drawString("Score: " + score, 15, 26);
        g.drawString("Level " + level(), (int) (W / 2 - 30), 26);
        g.setColor(new Color(255, 90, 90));
        StringBuilder hearts = new StringBuilder();
        for (int i = 0; i < lives; i++) hearts.append("\u2665 ");
        g.drawString(hearts.toString(), (int) (W - 110), 26);
    }

    void drawTitle(Graphics2D g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 54));
        center(g, SCHOOL_NAME, W / 2, 200);
        g.setColor(ACCENT);
        g.setFont(new Font("SansSerif", Font.BOLD, 34));
        center(g, "CAMPUS DASH", W / 2, 260);
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.PLAIN, 20));
        center(g, TAGLINE, W / 2, 320);
        center(g, "Arrow keys / WASD to move  -  P to pause", W / 2, 360);
        if ((frame / 30) % 2 == 0) {
            g.setColor(ACCENT);
            g.setFont(new Font("SansSerif", Font.BOLD, 26));
            center(g, "Press ENTER to start", W / 2, 460);
        }
        if (highScore > 0) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("SansSerif", Font.PLAIN, 18));
            center(g, "Best: " + highScore, W / 2, 500);
        }
    }

    void overlay(Graphics2D g, String big, String small) {
        g.setColor(new Color(0, 0, 0, 160));
        g.fillRect(0, 0, (int) W + 1, H);
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 50));
        center(g, big, W / 2, H / 2 - 10);
        g.setFont(new Font("SansSerif", Font.PLAIN, 20));
        center(g, small, W / 2, H / 2 + 30);
    }

    void center(Graphics2D g, String s, double cx, int y) {
        g.drawString(s, (int) (cx - g.getFontMetrics().stringWidth(s) / 2.0), y);
    }

    @Override public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT, KeyEvent.VK_A -> left = true;
            case KeyEvent.VK_RIGHT, KeyEvent.VK_D -> right = true;
            case KeyEvent.VK_UP, KeyEvent.VK_W -> up = true;
            case KeyEvent.VK_DOWN, KeyEvent.VK_S -> down = true;
            case KeyEvent.VK_ESCAPE -> System.exit(0);
            case KeyEvent.VK_P -> { if (state == State.PLAY) paused = !paused; }
            case KeyEvent.VK_ENTER -> { if (state != State.PLAY) startGame(); }
            default -> { }
        }
    }

    @Override public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT, KeyEvent.VK_A -> left = false;
            case KeyEvent.VK_RIGHT, KeyEvent.VK_D -> right = false;
            case KeyEvent.VK_UP, KeyEvent.VK_W -> up = false;
            case KeyEvent.VK_DOWN, KeyEvent.VK_S -> down = false;
            default -> { }
        }
    }

    @Override public void keyTyped(KeyEvent e) { }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame(SCHOOL_NAME + " - Campus Dash");
            CampusDash game = new CampusDash();
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setContentPane(game);
            f.setUndecorated(true);
            GraphicsDevice dev = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
            if (dev.isFullScreenSupported()) {
                dev.setFullScreenWindow(f);
            } else {
                f.setExtendedState(JFrame.MAXIMIZED_BOTH);
                f.setVisible(true);
            }
            game.requestFocusInWindow();
        });
    }
}
