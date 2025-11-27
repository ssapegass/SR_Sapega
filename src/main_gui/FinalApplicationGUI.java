package main_gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Image; // Додано для масштабування фото
import java.awt.Dimension; // Додано для розмірів
import java.awt.Font;

// Імпорти з розроблених пакетів
import calc.ExpressionCalculator; // ЛР 1-5
import lab7.TeamSport;            // ЛР 6-7 (для демонстрації ООП)

public class FinalApplicationGUI extends JFrame {

    private JTextArea outputArea;
    private JTextField inputX, inputY, inputA, inputB, inputC, inputN;
    
    // --- КОНСТРУКТОР GUI ---
    public FinalApplicationGUI() {
        setTitle("Фінальний Програмний Пакет (ЛР 1-7), Автор: [Сапега]");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null); 
        
        // Встановлення шрифту для кращого відображення кирилиці в консолі
        UIManager.put("TextArea.font", new Font("Monospaced", Font.PLAIN, 12));

        // --- 1. Панель Автора, Інфо та Фото ---
        JLabel authorLabel = new JLabel("Автор: [Сапега], Група: [ІПЗ-22008б]");
        authorLabel.setBounds(10, 10, 300, 20);
        add(authorLabel);
        
        JLabel instaLabel = new JLabel("Insta: [https://www.instagram.com/ssapegass/]");
        instaLabel.setBounds(10, 30, 400, 20);
        add(instaLabel);
        
        // --- Фото Автора (Змініть "res/my_photo.jpg" на ваш шлях) ---
        JLabel photoLabel = new JLabel();
        try {
            // Створення ImageIcon, використовуючи відносний шлях (якщо файл у папці 'res')
            ImageIcon originalIcon = new ImageIcon("C:\\Users\\sapeh\\Desktop\\SR_Sapega\\res\\my_photo.jpg"); 
            
            // Масштабування зображення до 100x100
            int newSize = 100;
            if (originalIcon.getIconWidth() > 0) {
                 Image image = originalIcon.getImage();
                 Image scaledImage = image.getScaledInstance(newSize, newSize, Image.SCALE_SMOOTH);
                 photoLabel.setIcon(new ImageIcon(scaledImage));
            } else {
                 // Якщо файл не знайдено
                 photoLabel.setText("Фото не знайдено"); 
            }
        } catch (Exception e) {
            photoLabel.setText("Помилка завантаження фото");
        }
        
        photoLabel.setBounds(720, 10, 100, 100); 
        add(photoLabel);

        // --- 2. Поля введення параметрів ---
        int y_pos = 120; // Змінено позицію, щоб вмістити фото
        int x_start = 10;
        
        // X, Y, A, B, C, N поля...
        JLabel xLabel = new JLabel("X:"); xLabel.setBounds(x_start, y_pos, 20, 20);
        inputX = new JTextField("0.5"); inputX.setBounds(x_start + 20, y_pos, 60, 20);
        
        JLabel yLabel = new JLabel("Y:"); yLabel.setBounds(x_start + 90, y_pos, 20, 20);
        inputY = new JTextField("1.0"); inputY.setBounds(x_start + 110, y_pos, 60, 20);
        
        JLabel aLabel = new JLabel("A:"); aLabel.setBounds(x_start + 180, y_pos, 20, 20);
        inputA = new JTextField("10.0"); inputA.setBounds(x_start + 200, y_pos, 60, 20);
        
        JLabel bLabel = new JLabel("B:"); bLabel.setBounds(x_start + 270, y_pos, 20, 20);
        inputB = new JTextField("5.0"); inputB.setBounds(x_start + 290, y_pos, 60, 20);
        
        JLabel cLabel = new JLabel("C:"); cLabel.setBounds(x_start + 360, y_pos, 20, 20);
        inputC = new JTextField("2.0"); inputC.setBounds(x_start + 380, y_pos, 60, 20);
        
        JLabel nLabel = new JLabel("N:"); nLabel.setBounds(x_start + 450, y_pos, 20, 20);
        inputN = new JTextField("16"); 
        inputN.setBounds(x_start + 470, y_pos, 60, 20);

        add(xLabel); add(inputX); add(yLabel); add(inputY);
        add(aLabel); add(inputA); add(bLabel); add(inputB);
        add(cLabel); add(inputC); add(nLabel); add(inputN);


        // --- 3. Кнопки ЛР ---
        int btn_y = 160;
        
        JButton lr5Button = new JButton("ЛР 1-5: Обчислення U");
        lr5Button.setBounds(10, btn_y, 200, 30);
        lr5Button.addActionListener(e -> calculateLR5());
        add(lr5Button);

        JButton lr4Button = new JButton("ЛР 4: Циклічне обчислення");
        lr4Button.setBounds(220, btn_y, 200, 30);
        lr4Button.addActionListener(e -> calculateLR4());
        add(lr4Button);

        JButton lr7Button = new JButton("ЛР 6-7: Демо ООП (Абстракція)");
        lr7Button.setBounds(430, btn_y, 250, 30);
        lr7Button.addActionListener(e -> demonstrateLR7());
        add(lr7Button);


        // --- 4. Область виводу ---
        outputArea = new JTextArea();
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBounds(10, 210, 810, 380);
        add(scrollPane);

        setVisible(true);
    }

    // --- МЕТОДИ ОБРОБКИ ЛР ---

    private void calculateLR5() {
        outputArea.setText("--- ЛР 1-5: Обчислення U ---\n");
        try {
            double x = Double.parseDouble(inputX.getText());
            double y = Double.parseDouble(inputY.getText());
            double a = Double.parseDouble(inputA.getText());
            double b = Double.parseDouble(inputB.getText());
            double c = Double.parseDouble(inputC.getText());

            double U = ExpressionCalculator.calculateU_GUI(x, y, a, b, c);

            outputArea.append(String.format("Вхідні дані: X=%.2f, Y=%.2f, A=%.2f, B=%.2f, C=%.2f\n", x, y, a, b, c));
            outputArea.append("✅ Перевірка ОДЗ пройдена.\n");
            outputArea.append("Результат U = " + U + "\n");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Помилка введення: Всі поля повинні бути числами (ЛР 3).", "Помилка", JOptionPane.ERROR_MESSAGE);
            outputArea.append("❌ Помилка введення: Нечислове значення.");
        } catch (IllegalArgumentException ex) {
            outputArea.append("❌ Помилка: " + ex.getMessage() + " (ЛР 2: Порушення ОДЗ).");
        }
    }

    private void calculateLR4() {
        outputArea.setText("--- ЛР 4: Циклічне обчислення ---\n");
        try {
            int N = Integer.parseInt(inputN.getText()); 
            
            double x_start = -10.0 - 2.5 * N;
            double x_end = 5.0 + 1.2 * N;
            double step = 0.5 + (double)N / 20.0;
            
            outputArea.append(String.format("Варіант N = %d\n", N));
            outputArea.append(String.format("Діапазон X: [%.2f; %.2f], Крок dx = %.2f\n", x_start, x_end, step));

            double y = Double.parseDouble(inputY.getText());
            double a = Double.parseDouble(inputA.getText());
            double b = Double.parseDouble(inputB.getText());
            double c = Double.parseDouble(inputC.getText());

            for (double x = x_start; x <= x_end; x += step) {
                try {
                    double U = ExpressionCalculator.calculateU_GUI(x, y, a, b, c);
                    outputArea.append(String.format("[X=%.2f] U = %.6f\n", x, U));
                } catch (IllegalArgumentException e) {
                    outputArea.append(String.format("[X=%.2f] ❌ ОДЗ порушено. Пропущено.\n", x));
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "N, Y, A, B, C мають бути числами.", "Помилка введення", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
             outputArea.append("Помилка: " + e.getMessage());
        }
    }

    private void demonstrateLR7() {
        outputArea.setText("--- ЛР 6-7: Демонстрація ООП (Абстракція, Інтерфейси, Спадкування) ---\n");
        outputArea.append("Створюємо об'єкти TeamSport (Конкретні класи).\n");

        TeamSport player1 = new TeamSport("Іван Петров", 25, "Баскетбол", 5);
        TeamSport player2 = new TeamSport(); // Конструктор за замовчанням

        outputArea.append("\n--- Демонстрація Спадкування та Інтерфейсу ---\n");
        
        TeamSport[] team = {player1, player2};
        
        for (TeamSport p : team) {
            outputArea.append("\n[Новий об'єкт]");
            p.showAthleteInfo();      
            p.showTeamInfo();         
            p.warmUp();               
            p.mainPractice();         
            p.compete();              
        }
    }

    // --- МЕТОД MAIN (Точка входу) ---
    public static void main(String[] args) {
        
        // Консольний вивід (Інформація про автора)
        System.out.println("=====================================================");
        System.out.println("   ПРИВІТАННЯ: Фінальний Програмний Пакет (ЛР 1-7)   ");
        System.out.println("   Автор: [Сапега], Група: [ІПЗ-22008б]           ");
        System.out.println("   Посилання на Instagram: [https://www.instagram.com/ssapegass/] "); 
        System.out.println("=====================================================");

        SwingUtilities.invokeLater(() -> new FinalApplicationGUI());
    }
}