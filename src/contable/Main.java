/*    */ package contable;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Locale;

/*    */ import javax.swing.JButton;
/*    */ import javax.swing.JPanel;
/*    */ import javax.swing.JTextField;
/*    */ 
/*    */ public class Main extends JFrame implements ActionListener {
/*  7 */   private final JTextField[] first = new JTextField[5];
/*  8 */   private final JTextField[] second = new JTextField[5];
/*  9 */   private final JLabel[] results = new JLabel[5];
/*    */   public Main() {
/* 11 */     super("Sistema de Gestion Contable v1.0");
/* 12 */     setDefaultCloseOperation(3);
/* 13 */     JTabbedPane tabs = new JTabbedPane();
/* 14 */     tabs.addTab("Facturación", panel(0, "Subtotal ($)", "Descuento ($)", "500", "50", "Total = base imponible + IVA (15% de la base). Base = subtotal - descuento."));
/* 15 */     tabs.addTab("Descuentos", panel(1, "Precio ($)", "Descuento (%)", "100", "10", "Precio final = precio original menos el descuento porcentual."));
/* 16 */     tabs.addTab("Nómina", panel(2, "Sueldo ($)", "Aporte personal ($)", "600", "60", "Sueldo neto = sueldo menos aporte personal."));
/* 17 */     tabs.addTab("Inventario", panel(3, "Stock inicial", "Unidades vendidas", "100", "20", "Stock final = stock inicial menos unidades vendidas."));
/* 18 */     tabs.addTab("Utilidades", panel(4, "Ingresos ($)", "Gastos ($)", "1000", "400", "Utilidad = ingresos menos gastos."));
/* 19 */     add(tabs); setSize(690, 350); setLocationRelativeTo((Component)null);
/*    */   }
/*    */   private JPanel panel(int tipo, String etiqueta1, String etiqueta2, String valor1, String valor2, String regla) {
/* 22 */     JPanel panel = new JPanel(new BorderLayout(12, 12));
/* 23 */     panel.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
/* 24 */     JPanel campos = new JPanel(new GridLayout(2, 2, 8, 8));
/* 25 */     JTextField a = new JTextField(valor1), b = new JTextField(valor2);
/* 26 */     campos.add(new JLabel(etiqueta1)); campos.add(a); campos.add(new JLabel(etiqueta2)); campos.add(b);
/* 27 */     panel.add(campos, "North");
/* 28 */     JPanel centro = new JPanel(new GridLayout(2, 1, 8, 8));
/* 29 */     centro.add(new JLabel("<html>Regla: " + regla + "</html>"));
/* 30 */     JLabel resultado = new JLabel("Resultado: —"); resultado.setFont(new Font("SansSerif", 1, 22)); centro.add(resultado); panel.add(centro, "Center");
/* 31 */     JPanel botones = new JPanel(); JButton calcular = new JButton("Calcular"), limpiar = new JButton("Limpiar"); botones.add(calcular); botones.add(limpiar); panel.add(botones, "South");
/* 32 */     this.first[tipo] = a;
/* 33 */     this.second[tipo] = b;
/* 34 */     this.results[tipo] = resultado;
/* 35 */     calcular.setActionCommand("C" + tipo);
/* 36 */     limpiar.setActionCommand("L" + tipo);
/* 37 */     calcular.addActionListener(this);
/* 38 */     limpiar.addActionListener(this);
/* 39 */     return panel;
/*    */   }
/*    */   public void actionPerformed(ActionEvent event) {
/* 42 */     String command = event.getActionCommand();
/* 43 */     int tipo = Integer.parseInt(command.substring(1));
/* 44 */     if (command.startsWith("L")) {
/* 45 */       this.first[tipo].setText("");
/* 46 */       this.second[tipo].setText("");
/* 47 */       this.results[tipo].setText("Resultado: —");
/*    */       return;
/*    */     } 
/*    */     try {
/* 51 */       double x = Double.parseDouble(this.first[tipo].getText().trim());
/* 52 */       double y = Double.parseDouble(this.second[tipo].getText().trim());
/* 53 */       validar(tipo, x, y);
/* 54 */       double r = calcular(tipo, x, y);
/* 55 */       String formato = "$%.2f";
/* 56 */       if (tipo == 3) formato = "%.0f unidades"; 
/* 57 */       this.results[tipo].setText("Resultado: " + String.format(Locale.US, formato, new Object[] { Double.valueOf(r) }));
/* 58 */     } catch (IllegalArgumentException ex) {
/* 59 */       this.results[tipo].setText("Resultado: —");
/* 60 */       JOptionPane.showMessageDialog(this, "Ingrese valores numéricos válidos.");
/*    */     } 
/*    */   }
/*    */   private void validar(int tipo, double x, double y) {
/* 64 */     if (!Double.isFinite(x)) throw new IllegalArgumentException(); 
/* 65 */     if (!Double.isFinite(y)) throw new IllegalArgumentException(); 
/* 66 */     if (x < 0.0D) throw new IllegalArgumentException(); 
/* 67 */     if (y < 0.0D) throw new IllegalArgumentException(); 
/* 68 */     if (tipo == 1 && y > 100.0D) throw new IllegalArgumentException(); 
/* 69 */     if (tipo == 0 && y > x) throw new IllegalArgumentException(); 
/* 70 */     if (tipo == 2 && y > x) throw new IllegalArgumentException(); 
/* 71 */     if (tipo == 3 && y > x) throw new IllegalArgumentException(); 
/* 72 */     if (tipo == 3 && x != Math.rint(x)) throw new IllegalArgumentException(); 
/* 73 */     if (tipo == 3 && y != Math.rint(y)) throw new IllegalArgumentException(); 
/*    */   }
/*    */   private double calcular(int tipo, double x, double y) {
/* 76 */     if (tipo == 0) return Facturacion.calcular(x, y); 
/* 77 */     if (tipo == 1) return Descuentos.calcular(x, y); 
/* 78 */     if (tipo == 2) return Nomina.calcular(x, y); 
/* 79 */     if (tipo == 3) return Inventario.calcular(x, y); 
/* 80 */     return Utilidades.calcular(x, y);
/*    */   }
/*    */   public static void main(String[] args) {
/* 83 */     Main ventana = new Main();
/* 84 */     ventana.setVisible(true);
/*    */   }
/*    */ }


/* Location:              C:\Users\Usuario\Desktop\MANTENIMIENTO-DE-SOFTWARE\SistemaGestionContable.jar!\contable\Main.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */