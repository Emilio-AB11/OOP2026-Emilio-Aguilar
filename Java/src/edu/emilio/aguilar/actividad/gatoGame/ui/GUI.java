package edu.emilio.aguilar.actividad.gatoGame.ui;

import edu.emilio.aguilar.actividad.gatoGame.process.Game;
import edu.emilio.aguilar.actividad.gatoGame.process.PlayWithCPU;

import javax.swing.*;
import java.awt.*;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class GUI extends JFrame {


    private Locale currentLocale = new Locale("es");
    private ResourceBundle i18n =
            ResourceBundle.getBundle("messages", currentLocale, GUI.class.getClassLoader());


    private final JButton[][] cells = new JButton[3][3];
    private final JLabel status = new JLabel();
    private final JButton resetBtn = new JButton();


    private final Game game = new Game();
    private Game.Mode mode = Game.Mode.PVP;      // por defecto Jugador vs Jugador
    private final PlayWithCPU cpu = new PlayWithCPU();

    public GUI() {
        setTitle(i18n.getString("app.title"));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());


        JPanel boardPanel = buildBoardPanel();
        add(boardPanel, BorderLayout.CENTER);


        JPanel bottom = new JPanel(new BorderLayout());
        status.setBorder(BorderFactory.createEmptyBorder(6,10,6,10));
        bottom.add(status, BorderLayout.CENTER);

        resetBtn.setText(i18n.getString("btn.reset"));
        resetBtn.addActionListener(e -> resetGame());
        bottom.add(resetBtn, BorderLayout.EAST);

        add(bottom, BorderLayout.SOUTH);


        setJMenuBar(buildMenuBar());

        refreshStatusTurn();
        setSize(420, 420);
        setLocationRelativeTo(null);
    }

    private JMenuBar buildMenuBar() {
        JMenuBar bar = new JMenuBar();

        JMenu gameMenu = new JMenu(i18n.getString("menu.game"));
        JMenuItem newItem = new JMenuItem(i18n.getString("menu.new"));
        newItem.addActionListener(e -> resetGame());
        gameMenu.add(newItem);

        JMenu modeMenu = new JMenu(i18n.getString("menu.mode"));
        JRadioButtonMenuItem pvpItem = new JRadioButtonMenuItem(i18n.getString("mode.pvp"), true);
        JRadioButtonMenuItem cpuItem = new JRadioButtonMenuItem(i18n.getString("mode.cpu"));
        ButtonGroup group = new ButtonGroup();
        group.add(pvpItem); group.add(cpuItem);
        pvpItem.addActionListener(e -> { mode = Game.Mode.PVP; resetGame(); });
        cpuItem.addActionListener(e -> { mode = Game.Mode.CPU; resetGame(); });
        modeMenu.add(pvpItem);
        modeMenu.add(cpuItem);

        JMenu langMenu = new JMenu(i18n.getString("menu.lang"));
        JMenuItem esItem = new JMenuItem(i18n.getString("menu.lang.es"));
        JMenuItem enItem = new JMenuItem(i18n.getString("menu.lang.en"));
        esItem.addActionListener(e -> switchLang(new Locale("es")));
        enItem.addActionListener(e -> switchLang(Locale.ENGLISH));
        langMenu.add(esItem);
        langMenu.add(enItem);

        bar.add(gameMenu);
        bar.add(modeMenu);
        bar.add(langMenu);
        return bar;
    }

    private JPanel buildBoardPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 3, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        Font cellFont = new Font(Font.SANS_SERIF, Font.BOLD, 36);

        for (int r=0;r<3;r++) {
            for (int c=0;c<3;c++) {
                JButton btn = new JButton(" ");
                btn.setFont(cellFont);
                btn.setFocusPainted(false);
                final int rr=r, cc=c;
                btn.addActionListener(e -> onCellClicked(rr, cc));
                cells[r][c] = btn;
                panel.add(btn);
            }
        }
        return panel;
    }

    private void onCellClicked(int r, int c) {
        if (game.isGameOver()) return;
        if (!game.isEmpty(r, c)) return;


        char human = game.getCurrent(); // 'X' o 'O'
        if (game.place(r, c, human)) {
            cells[r][c].setText(String.valueOf(human));
        }

        if (checkEndAndUpdateUI()) return;


        game.switchTurn();
        refreshStatusTurn();


        if (mode == Game.Mode.CPU) {
            int[] mv = cpu.nextMove(game);
            char cpuMark = game.getCurrent();
            if (game.place(mv[0], mv[1], cpuMark)) {
                cells[mv[0]][mv[1]].setText(String.valueOf(cpuMark));
            }
            if (checkEndAndUpdateUI()) return;


            game.switchTurn();
            refreshStatusTurn();
        }
    }

    private boolean checkEndAndUpdateUI() {
        char w = game.winner();
        if (w != ' ') {
            setBoardEnabled(false);
            status.setText(MessageFormat.format(i18n.getString("status.win"), String.valueOf(w)));
            return true;
        }
        if (game.isFull()) {
            setBoardEnabled(false);
            status.setText(i18n.getString("status.draw"));
            return true;
        }
        return false;
    }

    private void setBoardEnabled(boolean enabled) {
        for (int r=0;r<3;r++) for (int c=0;c<3;c++) cells[r][c].setEnabled(enabled);
    }

    private void resetGame() {
        game.reset();
        for (int r=0;r<3;r++) for (int c=0;c<3;c++) {
            cells[r][c].setText(" ");
            cells[r][c].setEnabled(true);
        }
        refreshStatusTurn();
    }

    private void refreshStatusTurn() {
        status.setText(MessageFormat.format(i18n.getString("status.turn"), String.valueOf(game.getCurrent())));
    }

    public void switchLang(Locale locale) {
        this.currentLocale = locale;
        this.i18n = ResourceBundle.getBundle("messages", currentLocale, GUI.class.getClassLoader());
        setTitle(i18n.getString("app.title"));
        resetBtn.setText(i18n.getString("btn.reset"));
        setJMenuBar(buildMenuBar());
        refreshStatusTurn();
        revalidate();
        repaint();
    }
}