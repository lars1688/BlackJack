
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class BlackJack {
    ArrayList<Card> deck = new ArrayList<Card>();
    Random random = new Random();
    Dealer dealer = new Dealer();
    Player player = new Player();

    int boardWidth = 1000;
    int boardheight = 600;
    int cardWidth = 110;
    int cardHeight = 154;

    JFrame frame = new JFrame("Black Jack");
    JPanel panel = new JPanel() {
        @Override
        public void paintComponent (Graphics g) {
            super.paintComponent(g);

            try {
                Image hiddenCard = new ImageIcon(getClass().getResource("./cards/BACK.png")).getImage();
                if (!stay.isEnabled()) {
                    hiddenCard = new ImageIcon(getClass().getResource(dealer.hiddenCard.getImagePath())).getImage();
                }
                g.drawImage(hiddenCard, 20, 20, cardWidth, cardHeight, null);
                
                for (int i = 1; i < dealer.hand.size() + 1; i++) {
                    Image dealerCard = new ImageIcon(getClass().getResource(dealer.hand.get(i - 1).getImagePath())).getImage();
                    g.drawImage(dealerCard, 20 + i * 130, 20, cardWidth, cardHeight, null);
                }
                
                for (int i = 0; i < player.hand.size(); i++) {
                    Image playerCard = new ImageIcon(getClass().getResource(player.hand.get(i).getImagePath())).getImage();
                    g.drawImage(playerCard, 20 + i * 130, 300, cardWidth, cardHeight, null);
                }

                if (!stay.isEnabled()) {
                    dealer.sum = dealer.reduceAce();
                    player.sum = player.reduceAce();
                    System.out.println(dealer.sum);
                    System.out.println(player.sum);

                    String message = "";
                    if (player.sum > 21) {
                        message = "You Lose!";
                    } else if (dealer.sum > 21) {
                        message = "You Win!";
                    } else if (player.sum == dealer.sum) {
                        message = "Push";
                    } else if (player.sum > dealer.sum) {
                        message = "You Win!";
                    } else {
                        message = "You Lose";
                    }
                    g.setFont(new Font("Arial", Font.PLAIN, 30));
                    g.setColor(Color.white);
                    g.drawString(message, 220, 250);
                }

            } catch (Exception e){
                e.printStackTrace();
            }
        }
    };
    JPanel buttons = new JPanel();
    JButton hit = new JButton("Hit");
    JButton stay = new JButton("Stay");
    JButton reset = new JButton("Reset");

    BlackJack() {
        startGame();

        frame.setVisible(true);
        frame.setSize(boardWidth, boardheight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(53, 101, 77));
        frame.add(panel);

        hit.setFocusable(false);
        stay.setFocusable(false);
        buttons.add(hit);
        buttons.add(stay);
        buttons.add(reset);
        frame.add(buttons, BorderLayout.SOUTH);

        hit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Card card = deck.remove(0);
                player.sum += card.getValue();
                player.aceCount += card.value.equals("A") ? 1 : 0;
                player.hand.add(card);
                if (player.reduceAce() > 21) {
                    hit.setEnabled(false);
                    stay.doClick();
                }
                panel.repaint();
            }
        });

        stay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                hit.setEnabled(false);
                stay.setEnabled(false);

                while (dealer.reduceAce() < 17) {
                    Card card = deck.remove(0);
                    dealer.sum +=card.getValue();
                    dealer.aceCount += card.value.equals("A") ? 1 : 0;
                    dealer.hand.add(card);
                }
                panel.repaint();
            }
        });
        
        reset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                hit.setEnabled(true);
                stay.setEnabled(true);

                startGame();
                panel.repaint();
            }
        });

        panel.repaint();
    }

    public void startGame() {
        buildDeck();
        shuffleDeck();

        player.hand = new ArrayList<Card>();
        dealer.hand = new ArrayList<Card>();
        player.sum = 0;
        dealer.sum = 0;
        player.aceCount = 0;
        dealer.aceCount = 0;

        player.hand.add(deck.remove(0));
        dealer.hiddenCard = deck.remove(0);
        player.hand.add(deck.remove(0));
        dealer.hand.add(deck.remove(0));
        for (int i = 0; i < player.hand.size(); i++) {
            player.sum += player.hand.get(i).getValue();
            player.aceCount += player.hand.get(i).value.equals("A") ? 1 : 0;
        }
        dealer.sum += dealer.hiddenCard.getValue();
        dealer.aceCount += dealer.hiddenCard.value.equals("A") ? 1 : 0;
        for (int i = 0; i < dealer.hand.size(); i++) {
            dealer.sum += dealer.hand.get(i).getValue();
            dealer.aceCount += dealer.hand.get(i).value.equals("A") ? 1 : 0;
        }

        System.out.println("DEALER: ");
        System.out.println(dealer.hiddenCard);
        System.out.println(dealer.hand);
        System.out.println(dealer.sum);
        System.out.println(dealer.aceCount);
        
        System.out.println("PLAYER: ");
        System.out.println(player.hand);
        System.out.println(player.sum);
    }
    
    public void buildDeck() {
        String[] values = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
        String[] types = {"C", "D", "H", "S"};

        for (int i = 0; i < types.length; i++) {
            for (int j = 0; j < values.length; j++) {
                Card card = new Card(values[j], types[i]);
                deck.add(card);
            }
        }
        
        System.out.println("Build Deck:");
        System.out.println(deck.toString());
    }

    public void shuffleDeck() {
        for (int i = 0; i < deck.size(); i++) {
            int j = random.nextInt(deck.size());
            Card currCard = deck.get(i);
            Card randomCard = deck.get(j);
            deck.set(i, randomCard);
            deck.set(j, currCard);
        }

        System.out.println("Shuffling:");
        System.out.println(deck.toString());
    }
}
