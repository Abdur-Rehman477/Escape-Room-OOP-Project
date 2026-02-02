package src;
import java.awt.*;
import javax.swing.*;

public class EscapeRoomGUI {
    private JFrame frame;
    private JPanel mainPanel;
    private JTextArea questionArea;
    private JTextField answerField;
    private JLabel feedbackLabel, scoreLabel, triesLabel, timerLabel;
    private JButton submitButton, playAgainButton, musicToggleButton;
    private EscapeGame game;
    private int remainingTries;
    private int timeLeft;
    private Timer gameTimer;
    private SoundPlayer soundPlayer;
    private boolean musicOn = true;

    public EscapeRoomGUI() {
        soundPlayer = new SoundPlayer();
        frame = new JFrame(" Escape the Puzzle Room Game ");
        frame.setSize(800, 600); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        showStartMenu();
    }

    private void showStartMenu() {
        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(30, 30, 60));

        JLabel title = new JLabel("Escape Room Challenge", SwingConstants.CENTER);
        title.setFont(new Font("Verdana", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(30, 10, 10, 10));
        mainPanel.add(title, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 10, 10)); 
        buttonPanel.setBackground(new Color(30, 30, 60));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(50, 200, 50, 200));

        JButton startButton = new JButton("Start Game");
        JButton musicButton = new JButton("Music: ON");
        JButton aboutButton = new JButton("About Game");
        JButton exitButton = new JButton("Exit");

        startButton.setFont(new Font("SansSerif", Font.BOLD, 18));
        musicButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        aboutButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        exitButton.setFont(new Font("SansSerif", Font.BOLD, 18));

        startButton.setBackground(new Color(0, 123, 255));
        startButton.setForeground(Color.WHITE);
        musicButton.setBackground(new Color(255, 193, 7));
        musicButton.setForeground(Color.BLACK);
        aboutButton.setBackground(new Color(40, 167, 69));
        aboutButton.setForeground(Color.WHITE);
        exitButton.setBackground(new Color(220, 53, 69));
        exitButton.setForeground(Color.WHITE);

        buttonPanel.add(startButton);
        buttonPanel.add(musicButton);
        buttonPanel.add(aboutButton);
        buttonPanel.add(exitButton);

        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        frame.setContentPane(mainPanel);
        frame.setVisible(true);

        // Music toggle button action
        musicButton.addActionListener(e -> {
            musicOn = !musicOn;
            soundPlayer.setMusicEnabled(musicOn);
            musicButton.setText(musicOn ? "Music: ON" : "Music: OFF");
            musicButton.setBackground(musicOn ? new Color(255, 193, 7) : new Color(108, 117, 125));
            
            if (musicOn) {
                soundPlayer.playBackgroundMusic();
            }
        });

        startButton.addActionListener(e -> {
            if (musicOn) {
                soundPlayer.playBackgroundMusic();
            }
            game = new EscapeGame();
            createGameUI();
            loadRoom();
        });

        aboutButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame,
                    "ESCAPE ROOM GAME\n\n" +
                    "• Answer riddles to escape rooms\n" +
                    "• 30 seconds per room\n" +
                    "• 3 tries per room\n" +
                    "• Background music & sound effects\n" +
                    "• Toggle music ON/OFF anytime\n\n" +
                    "Good luck and have fun!",
                    "About the Game", JOptionPane.INFORMATION_MESSAGE);
        });

        exitButton.addActionListener(e -> {
            soundPlayer.stopBackgroundMusic();
            frame.dispose();
        });
    }

    private void createGameUI() {
        JPanel backgroundPanel = new JPanel(new BorderLayout(10, 10));
        backgroundPanel.setBackground(new Color(20, 20, 40));

        // Top panel with score, timer and music button
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftPanel.setOpaque(false);
        
        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        scoreLabel.setForeground(Color.GREEN);
        leftPanel.add(scoreLabel);

        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        timerLabel = new JLabel("Time: 30s");
        timerLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        timerLabel.setForeground(Color.WHITE);
        centerPanel.add(timerLabel);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightPanel.setOpaque(false);
        musicToggleButton = new JButton(musicOn ? "🔊 Music ON" : "🔇 Music OFF");
        musicToggleButton.setFont(new Font("SansSerif", Font.PLAIN, 12));
        musicToggleButton.setBackground(musicOn ? new Color(255, 193, 7) : new Color(108, 117, 125));
        musicToggleButton.setForeground(Color.BLACK);
        rightPanel.add(musicToggleButton);

        topPanel.add(leftPanel, BorderLayout.WEST);
        topPanel.add(centerPanel, BorderLayout.CENTER);
        topPanel.add(rightPanel, BorderLayout.EAST);

        backgroundPanel.add(topPanel, BorderLayout.NORTH);

        // Center panel
        JPanel centerMainPanel = new JPanel(new BorderLayout());
        centerMainPanel.setOpaque(false);
        centerMainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        questionArea = new JTextArea();
        questionArea.setEditable(false);
        questionArea.setLineWrap(true);
        questionArea.setWrapStyleWord(true);
        questionArea.setFont(new Font("Serif", Font.PLAIN, 22));
        questionArea.setForeground(Color.WHITE);
        questionArea.setOpaque(false);
        questionArea.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));

        JScrollPane scrollPane = new JScrollPane(questionArea);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        centerMainPanel.add(scrollPane, BorderLayout.CENTER);

        // Play Again button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));

        playAgainButton = new JButton("Play Again");
        playAgainButton.setFont(new Font("Verdana", Font.BOLD, 18));
        playAgainButton.setBackground(new Color(0, 200, 100));
        playAgainButton.setForeground(Color.WHITE);
        playAgainButton.setVisible(false);
        playAgainButton.setPreferredSize(new Dimension(200, 50));

        buttonPanel.add(playAgainButton);
        centerMainPanel.add(buttonPanel, BorderLayout.SOUTH);

        backgroundPanel.add(centerMainPanel, BorderLayout.CENTER);

        // Bottom panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBackground(new Color(20, 20, 40));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 20, 40));

        // Input panel
        JPanel inputPanel = new JPanel(new BorderLayout(10, 10));
        inputPanel.setOpaque(false);

        answerField = new JTextField();
        answerField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        answerField.setBackground(new Color(255, 255, 240));

        submitButton = new JButton("Submit Answer");
        submitButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        submitButton.setBackground(new Color(0, 123, 255));
        submitButton.setForeground(Color.WHITE);

        inputPanel.add(answerField, BorderLayout.CENTER);
        JPanel buttonGroup = new JPanel(new FlowLayout());
        buttonGroup.setOpaque(false);
        buttonGroup.add(submitButton);
        inputPanel.add(buttonGroup, BorderLayout.EAST);

        // Labels
        feedbackLabel = new JLabel("Enter your answer and press Submit.", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("SansSerif", Font.ITALIC, 14));
        feedbackLabel.setForeground(Color.YELLOW);
        feedbackLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        triesLabel = new JLabel("Tries left: 3", SwingConstants.CENTER);
        triesLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        triesLabel.setForeground(Color.ORANGE);
        triesLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        bottomPanel.add(inputPanel);
        bottomPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        bottomPanel.add(feedbackLabel);
        bottomPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        bottomPanel.add(triesLabel);

        backgroundPanel.add(bottomPanel, BorderLayout.SOUTH);

        // Action Listeners
        submitButton.addActionListener(e -> handleAnswer());
        
        playAgainButton.addActionListener(e -> {
            stopTimer();
            soundPlayer.stopBackgroundMusic();
            game = new EscapeGame();
            playAgainButton.setVisible(false);
            answerField.setEnabled(true);
            submitButton.setEnabled(true);
            if (musicOn) {
                soundPlayer.playBackgroundMusic();
            }
            loadRoom();
            feedbackLabel.setText("New game started!");
        });
        
        musicToggleButton.addActionListener(e -> {
            musicOn = !musicOn;
            soundPlayer.setMusicEnabled(musicOn);
            musicToggleButton.setText(musicOn ? "🔊 Music ON" : "🔇 Music OFF");
            musicToggleButton.setBackground(musicOn ? new Color(255, 193, 7) : new Color(108, 117, 125));
            
            if (musicOn) {
                soundPlayer.playBackgroundMusic();
            }
        });

        
        answerField.addActionListener(e -> handleAnswer());

        frame.setContentPane(backgroundPanel);
        frame.revalidate();
        frame.repaint();
    }

    private void startTimer() {
        if (gameTimer != null && gameTimer.isRunning()) {
            gameTimer.stop();
        }

        gameTimer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("Time: " + timeLeft + "s");

            
            if (timeLeft <= 20) {
                timerLabel.setForeground(Color.ORANGE);
            }
            if (timeLeft <= 10) {
                timerLabel.setForeground(Color.RED);
                timerLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
                soundPlayer.playSoundEffect("timeup"); // Warning sound
            }

            if (timeLeft <= 0) {
                stopTimer();
                soundPlayer.playSoundEffect("timeup");
                timeUp();
            }
        });

        gameTimer.start();
    }

    private void stopTimer() {
        if (gameTimer != null && gameTimer.isRunning()) {
            gameTimer.stop();
        }
    }

    private void timeUp() {
        soundPlayer.playSoundEffect("timeup");
        questionArea.setText("Time's Up!\n\nYou ran out of time in " +
                ((PuzzleRoom) game.getCurrentRoom()).getRoomNum() + "\n\nFinal Score: " + game.getScore());
        answerField.setEnabled(false);
        submitButton.setEnabled(false);
        feedbackLabel.setText("Time finished! Better luck next time.");
        timerLabel.setText("Time: 0s");
        timerLabel.setForeground(Color.RED);
        playAgainButton.setVisible(true);
    }

    private void loadRoom() {
        if (!game.isFinished()) {
            Room current = game.getCurrentRoom();
            remainingTries = 3;
            timeLeft = 30;

            questionArea.setText(((PuzzleRoom) current).getRoomNum() + ":\n\n" + current.getQuestion());
            answerField.setText("");
            answerField.setEnabled(true);
            submitButton.setEnabled(true);
            feedbackLabel.setText("You have 30 seconds! Answer quickly.");
            scoreLabel.setText("Score: " + game.getScore());
            triesLabel.setText("Tries left: " + remainingTries);
            timerLabel.setText("Time: " + timeLeft + "s");
            timerLabel.setForeground(Color.WHITE);
            timerLabel.setFont(new Font("SansSerif", Font.BOLD, 18));

            playAgainButton.setVisible(false);
            startTimer();
            
        } else {
            stopTimer();
            soundPlayer.playSoundEffect("win");
            questionArea.setText("🎉 Congratulations! 🎉\n\nYou've escaped all the rooms!\n\nFinal Score: " + game.getScore());
            answerField.setEnabled(false);
            submitButton.setEnabled(false);
            feedbackLabel.setText("Game Completed! You're a genius!");
            scoreLabel.setText("Final Score: " + game.getScore());
            triesLabel.setText("");
            timerLabel.setText("Time: --");
            playAgainButton.setVisible(true);
        }

        frame.revalidate();
        frame.repaint();
    }

    private void handleAnswer() {
        stopTimer();
        String userInput = answerField.getText();
        boolean correct = game.submitAnswer(userInput);

        if (correct) {
            soundPlayer.playSoundEffect("correct");
            feedbackLabel.setText("Correct! Moving to next room...");
            loadRoom();
        } else {
            soundPlayer.playSoundEffect("wrong");
            remainingTries--;
            if (remainingTries <= 0) {
                stopTimer();
                soundPlayer.playSoundEffect("timeup");
                questionArea.setText("Game Over! You've used all attempts.\n\nFinal Score: " + game.getScore());
                answerField.setEnabled(false);
                submitButton.setEnabled(false);
                feedbackLabel.setText("Better luck next time!");
                scoreLabel.setText("Final Score: " + game.getScore());
                triesLabel.setText("Tries left: 0");
                timerLabel.setText("Time: --");
                playAgainButton.setVisible(true);
            } else {
                feedbackLabel.setText("Incorrect! Try again.");
                triesLabel.setText("Tries left: " + remainingTries);
                startTimer(); // Timer restart for next try
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EscapeRoomGUI());
    }
}
