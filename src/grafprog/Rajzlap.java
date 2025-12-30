/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package grafprog;

import java.awt.AWTEvent;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.PointerInfo;
import java.awt.Polygon;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.print.Book;
import java.awt.print.PageFormat;
import java.awt.print.Paper;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.Serializable;
import java.util.Vector;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JPanel;
import javax.swing.border.BevelBorder;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.Timer;

/**
 *
 * @author apa
 */
class Alakzatok extends JPanel implements MouseMotionListener,MouseListener,Serializable {
    static final long serialVersionUID = 42L;
    public String kod;
    public String szoveg=" ";
    public int szeles,hova=-1;
    public int minusz=0;
    boolean mehet=true;
    boolean volt=false;
    JFrame jb=new JFrame();
    JList tv ;
    DefaultListModel mdkod;
    JButton jbu ,tor;
    Color szinegy,szinketo;
    int meret=0;
    Font font= new Font("Times New Roman", Font.BOLD, 12);
    int nyelv=0;
    Alakzatok(){
           setFont(font);           
           mdkod = new DefaultListModel();
           tv=new JList(mdkod);
           Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
           int width = (int) screenSize.getWidth();
           int height =(int) screenSize.getHeight();
           jb.setLocation(width/2-300,height/2-200);
           jb.setSize(600,400);
           jb.setDefaultCloseOperation(1);
           jb.setLayout( new BorderLayout());
           jb.setAlwaysOnTop(true);
           JPanel jp= new JPanel();
           jp.add(jbu =new JButton("OK"));
           //jp.add(tor =new JButton("TÖRLÉS"));
           jb.add(jp,"South");
           jb.add(new JScrollPane(tv),"Center");
           jb.setTitle("Parancs");
           jb.setVisible(false);
           addMouseMotionListener(this);
           addMouseListener(this);
    }
    public void magyar(){
       jb.setTitle("Parancs"); 
    }
    public void szlovak(){
       jb.setTitle("Príkaz"); 
    }
    public void angol(){
       jb.setTitle("Command"); 
    }
    public void enged(){
        addMouseMotionListener(this);
        addMouseListener(this);
    }
    public void engedel(){
        removeMouseMotionListener(this);
        removeMouseListener(this);
    }
    public void meretalit(Font f,int meret){
        setSize(getWidth()-this.meret*10,getHeight()-this.meret*10);
        this.meret=meret;
        font=f;
        setFont(font);
        setSize(getWidth()+meret*10,getHeight()+meret*10);
        repaint();
        
    }
    public void agtorles(){
        hova=-1;
        mehet=true;
    }
    public void setHova(int hova){
        this.hova=hova;
        mehet=false;
    }
   public int getHova(){
       return hova;
   }
    public String getKod(){
        return kod;
    }
    public void setKod(String kod){
        this.kod=kod;
    }
    public boolean getMehete(){
        return mehet;
    }
    public int kordX(){
        return getWidth()/2;
    }
    public int kordY(){
        return getHeight()/2;
    }
    public String getList(int index){
       return String.valueOf(mdkod.getElementAt(index));
    }
    public int getListlength(){
        return  mdkod.getSize();
    }
    public void settext(String s,int minusz){
      szoveg=s;
      //System.out.println(szoveg);
      this.minusz=minusz;
      repaint();
    }
     @Override
     public void paintComponent(Graphics g){
        
        setOpaque(false);
        setBackground(new Color(0,0,0,0));
        super.paintComponent(g);
        Graphics2D g2 =(Graphics2D )g;
        FontMetrics ft =g2.getFontMetrics();
        ft =g2.getFontMetrics();
        szeles = ft.stringWidth(String.valueOf(szoveg));
        if(szeles>getWidth()) szeles=getWidth();
     }
      @Override
    public void mouseDragged(MouseEvent e) {
        //setCursor (Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

        int x = getX() + e.getX() - getWidth()/ 2;
        int y = getY() + e.getY() - getHeight() / 2;
        if (x >= 0 && x + getWidth() < getParent().getWidth() &&
        y >= 0 && y + getHeight() < getParent().getHeight())

        setLocation(x,y);


    }

    @Override
    public void mouseMoved(MouseEvent e) {
    }
     @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if ( e.getButton()==2 && !(e.getSource() instanceof Start)&& !(e.getSource() instanceof Stop)){
            jb.setVisible(true);
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }
}
  
class Metodus extends Alakzatok implements ActionListener{
    JButton but;
    JComboBox jc;
    JPanel bef = new JPanel();
    Vector metodusok= new Vector();
      Metodus(int x,int y){
          
       setLocation(x,y);
       setSize(100+meret*10,30+meret*10); 
       repaint();
       
       jc = new JComboBox(metodusok);
       but =new JButton("Hozzáad");
       bef.add(jc);
       //JLabel jnev = new JLabel("Név");
       //bef.add(jnev);
       bef.add(but);
       bef.add(tor =new JButton("TÖRLÉS"));
       bef.setLayout(new FlowLayout());
       jb.add(bef,"North");
       but.addActionListener(this);
       tor.addActionListener(this);
       jbu.addActionListener(this);
       mdkod.addElement("");
       repaint();
       jc.addMouseListener(this);
       tv.addMouseListener(this);
      }
    @Override
      public void magyar(){
          super.magyar();
          but.setText("Hozzáad");
          tor.setText("TÖRLÉS");

      }
    @Override
      public void szlovak(){
          super.szlovak();
          but.setText("Pridať");
          tor.setText("ZRUŠENIE");
      }
    @Override
      public void angol(){
          super.angol();
          but.setText("Add");
          tor.setText("DELETE");
      }
     
      @Override
    public void mousePressed(MouseEvent e) {
        super.mousePressed(e);
        if(e.getSource()==tv && e.getClickCount()==2){
           String szov = getList(tv.getSelectedIndex());
           for(int n=0;n<metodusok.size();n++){
               if((String.valueOf(jc.getItemAt(n))).equals(szov)) {
                   jc.setSelectedIndex(n);
                   break;
               }
           }
         }
    }
      @Override
     public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 =(Graphics2D )g;
        GradientPaint gr= new GradientPaint(0,0,new Color(145,99,0),50,10,new Color(255,131,61));
       
        int[] x1= new int[]{0,getWidth()/5,getWidth()-getWidth()/5,getWidth(),getWidth()-getWidth()/5,getWidth()/5};
        int[] y1= new int[]{getHeight()/2,0,0,getHeight()/2,getHeight(),getHeight()};
        g2.setPaint(Color.DARK_GRAY);
        g2.drawLine(x1[2],y1[2],x1[3],y1[3]);
        g2.drawLine(x1[3],y1[3],x1[4],y1[4]);
        g2.setPaint(gr);
        g2.fill(new Polygon(x1,y1,6));
        g2.setPaint(Color.DARK_GRAY);
        g2.drawLine(x1[4],y1[4],x1[5],y1[5]);
       
        g2.setPaint(Color.BLACK);
        g2.drawString(szoveg,getSize().width/2-szeles/2-minusz,getHeight()/2+5);


    }
     
      

    @Override
    public void actionPerformed(ActionEvent e) {
        
        if(e.getSource()==but){
            
            mdkod.removeElementAt(mdkod.size()-1);
              if(tv.getSelectedIndex()==-1){
              mdkod.addElement(metodusok.elementAt(jc.getSelectedIndex()));
              }else{
              mdkod.add(tv.getSelectedIndex(),metodusok.elementAt(jc.getSelectedIndex()));
              }
            mdkod.addElement("");
            if(mdkod.getSize()!=0)settext(getList(0),0);
        }

        if (e.getSource()== tor){
            if (mdkod.getSize()-1 != tv.getSelectedIndex())
            mdkod.remove(tv.getSelectedIndex());
            settext(getList(0),0);

        }
        if(e.getSource()==jbu){
            jb.setVisible(false);
        }
         
    }
      
   
  }
  
class Start extends Alakzatok{
    boolean enebled=false;
    Start(int x,int y){
       setLocation(x,y);
       setSize(100+meret*10,30+meret*10);
       //repaint();

    }
    public void setenebled(boolean be){
        enebled=be;
        repaint();
    }

    @Override
     public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 =(Graphics2D )g;
        GradientPaint gr= new GradientPaint(0,0,new Color(0,64,0),50,10,new Color(0,235,0));
        if (enebled) gr= new GradientPaint(0,0,Color.DARK_GRAY,50,10,Color.LIGHT_GRAY);
        //setFont(null);
        
        g2.setPaint(Color.DARK_GRAY);
        g2.drawArc(getWidth()-11, 0,10, getHeight(),270, 180);
        g2.setPaint(gr);
        g2.fillArc(getWidth()-11,0,10,getHeight(),270,180);
        
        //g2.drawOval(getWidth()-10,0,10,getHeight());
        g2.setPaint(gr);
        g2.fillRect(5,0,getWidth()-10,getHeight());
        g2.fillOval(0,0,10,getHeight());
        g2.setPaint(Color.DARK_GRAY);
        g2.drawLine(5,getHeight(),getWidth()-5,getHeight());
        g2.setPaint(Color.BLACK);
        //Font f = getFont();
        //setFont(font);
        g2.drawString(szoveg,getSize().width/2-szeles/2-minusz,getHeight()/2+5);
        

    }




}

class Stop extends Alakzatok {
     boolean enebled=false;
    Stop(int x,int y){
       setLocation(x,y);
       setSize(100+meret*10,30+meret*10);
       
       repaint();
    }
     public void setenebled(boolean be){
        enebled=be;
        repaint();
    }
    @Override
     public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 =(Graphics2D )g;
        GradientPaint gr= new GradientPaint(0,0,new Color(255,0,0),50,10,new Color(255,123,128));
        if (enebled) gr= new GradientPaint(0,0,Color.DARK_GRAY,50,10,Color.LIGHT_GRAY);
        
        g2.setPaint(Color.DARK_GRAY);
        g2.drawArc(getWidth()-11, 0,10, getHeight(),270, 180);
        g2.setPaint(gr);
        g2.fillArc(getWidth()-11,0,10,getHeight(),270,180);
        g2.setPaint(gr);
        g2.fillRect(5,0,getWidth()-10,getHeight());
        g2.fillOval(0,0,10,getHeight());
        g2.setPaint(Color.DARK_GRAY);
        g2.drawLine(5,getHeight(),getWidth()-5,getHeight());
        g2.setPaint(Color.BLACK);
      
        g2.drawString(szoveg,getSize().width/2-szeles/2-minusz,getHeight()/2+5);
    }



}


class Utasitas extends Alakzatok implements ActionListener{
    JLabel jnev = new JLabel("Név");
    JLabel jertek = new JLabel("Érték");
    JButton but;
    JTextField tf1,tf;
    JComboBox jc,egyjc;
    String[] jelek = new String[]{"=",":=","+=","-=","*=","/=","%="};
    String[] valtozok = new String[]{"","long","String","boolean","double","long[]","String[]","boolean[]","double[]"};
    Utasitas(int x,int y){
         
           jbu.addActionListener(this);
           jc = new JComboBox(new String[]{"","long","String","boolean","double","long[]","String[]","boolean[]","double[]"});
           egyjc = new JComboBox(new String[]{"=",":=","+=","-=","*=","/=","%="});
           tf = new JTextField(5);
           jnev = new JLabel("Név");
           jertek = new JLabel("Érték");
           tf1 = new JTextField(10);
           JPanel bef = new JPanel();
            but =new JButton("Hozzáad");
           bef.add(jc);
           bef.add(jnev);
           bef.add(tf);
           bef.add(egyjc);
           bef.add(jertek);
           bef.add(tf1);
           bef.add(but);
           bef.add(tor =new JButton("TÖRLÉS"));
           bef.setLayout(new FlowLayout());
           jb.add(bef,"North");
           tor.addActionListener(this);
           but.addActionListener(this);
           setLocation(x,y);
           setSize(100+meret*10,30+meret*10);
           szinegy = new Color(2,114,213);
           szinketo = new Color(83,189,255);
           mdkod.addElement("");
           tv.addMouseListener(this);
           repaint();
    }
     @Override
      public void magyar(){
          super.magyar();
          but.setText("Hozzáad");
          tor.setText("TÖRLÉS");
          jnev.setText("Érték");
          jertek.setText("Név");

      }
    @Override
      public void szlovak(){
          super.szlovak();
          but.setText("Pridať");
          tor.setText("ZRUŠENIE");
          jnev.setText("Hodnota");
          jertek.setText("Meno");
      }
    @Override
      public void angol(){
          super.angol();
          but.setText("Add");
          tor.setText("DELETE");
          jnev.setText("Value");
          jertek.setText("Name");
      }
    @Override
    public void mousePressed(MouseEvent e) {
        super.mousePressed(e);
        if(e.getSource()==tv && e.getClickCount()==2){
           String szov = getList(tv.getSelectedIndex());
           String[] parts;
           parts = szov.split(" ");
           int plusz=-1;
           jc.setSelectedIndex(0);
           for(int n=0;n<valtozok.length;n++){
               if(valtozok[n].equals(parts[0])) {
                   jc.setSelectedIndex(n);
                   plusz=0;
                   break;
               }
           }
           for(int n=0;n<jelek.length;n++){
               if(jelek[n].equals(parts[2+plusz])) {
                   egyjc.setSelectedIndex(n);
                   break;
               }
           }
           tf.setText(parts[1+plusz]);
           tf1.setText(parts[3+plusz]);
        }
    }
    @Override
     public void paintComponent(Graphics g){
        //System.out.println(szoveg);
        super.paintComponent(g);
        Graphics2D g2 =(Graphics2D )g;
        GradientPaint gr= new GradientPaint(0,0,szinegy,50,10,szinketo);
        g2.setPaint(gr);
        g2.fillRect(0,0,100+meret*10,30+meret*10);
        if(szinegy.getAlpha()!=0) g2.setPaint(Color.DARK_GRAY);
        g2.drawLine(0,30+meret*10,100+meret*10,30+meret*10);
        g2.drawLine(100+meret*10,0,100+meret*10,30+meret*10);
        g2.setPaint(Color.BLACK);
        if(szinegy.getAlpha()!=0)
        g2.drawString(szoveg,getSize().width/2-szeles/2-minusz,getHeight()/2+5);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==but){
            
            mdkod.removeElementAt(mdkod.size()-1);
              if(tv.getSelectedIndex()==-1){
              mdkod.addElement(valtozok[jc.getSelectedIndex()]+" "+tf.getText()+" "+jelek[egyjc.getSelectedIndex()]+" "+tf1.getText()+" ;");
              }else{
              mdkod.add(tv.getSelectedIndex(),valtozok[jc.getSelectedIndex()]+" "+tf.getText()+" "+jelek[egyjc.getSelectedIndex()]+" "+tf1.getText()+" ;");
              }
            mdkod.addElement("");
            if(mdkod.getSize()!=0)settext(getList(0),0);
        }

        if (e.getSource()== tor){
            if (mdkod.getSize()-1 != tv.getSelectedIndex())
            mdkod.remove(tv.getSelectedIndex());
            settext(getList(0),0);

        }
        if(e.getSource()==jbu){
            jb.setVisible(false);
        }
    }


}



class Feltetel extends Alakzatok implements ActionListener{
    JLabel jnev = new JLabel("Név/Érték");
       JLabel jertek = new JLabel("Név/Érték");
     boolean mehete=true;
     int hovakell=-1;
     JButton but;
     JTextField tf,tf1;
     JComboBox jc;
     String[] valtozok = new String[]{"==","!=",">","<",">=","<="};
    Feltetel(int x,int y){

       setLocation(x,y);
       setSize(100+meret*10,100+meret*10);
       
       repaint();
       jnev = new JLabel("Név/Érték");
       jertek = new JLabel("Név/Érték");
       JPanel bef = new JPanel();
       tf = new JTextField(10);
       tf1 = new JTextField(10);
       jc = new JComboBox(new String[]{"==","!=",">","<",">=","<="});
       but =new JButton("Hozzáad");
       bef.add(jnev);
       bef.add(tf);
       bef.add(jc);
       bef.add(jertek);
       bef.add(tf1);
       bef.add(but);
       bef.add(tor =new JButton("TÖRLÉS"));
       bef.setLayout(new FlowLayout());
       jb.add(bef,"North");
       but.addActionListener(this);
       tor.addActionListener(this);
       jbu.addActionListener(this);
       tv.addMouseListener(this);
    }
    @Override
      public void magyar(){
          super.magyar();
          but.setText("Hozzáad");
          tor.setText("TÖRLÉS");
          jnev.setText("Név/Érték");
          jertek.setText("Név/Érték");

      }
    @Override
      public void szlovak(){
          super.szlovak();
          but.setText("Pridať");
          tor.setText("ZRUŠENIE");
          jnev.setText("Meno/Hodnota");
          jertek.setText("Meno/Hodnota");
      }
    @Override
      public void angol(){
          super.angol();
          but.setText("Add");
          tor.setText("DELETE");
          jnev.setText("Name/Value");
          jertek.setText("Name/Value");
      }
    public void hamisagtorles(){
        hovakell=-1;
        mehete=true;
        
    }
   public void setHovameg(int hova){
        this.hovakell=hova;
        mehete=false;
    }
     public boolean getMehetnee(){
        return mehete;
    }
     public int getHovakell(){
         return hovakell;
     }
     @Override
    public void mousePressed(MouseEvent e) {
        super.mousePressed(e);
        if(e.getSource()==tv && e.getClickCount()==2){
           String szov = getList(tv.getSelectedIndex());
           String[] parts;
           parts = szov.split(" ");
           for(int n=0;n<valtozok.length;n++){
               if(valtozok[n].equals(parts[3])) {
                   jc.setSelectedIndex(n);
                   break;
               }
           }
           
           tf.setText(parts[2]);
           tf1.setText(parts[4]);
        }
    }
    @Override
     public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 =(Graphics2D )g;
        GradientPaint gr= new GradientPaint(0,0,Color.ORANGE,50,10,Color.YELLOW);
        int[] x1= new int[]{getWidth()/2,0,getWidth()/2,getWidth()};
        int[] y1= new int[]{0,getHeight()/2,getHeight(),getHeight()/2};
        g2.setPaint(Color.DARK_GRAY);
        g2.drawLine(x1[2],y1[2],x1[3],y1[3]);
        g2.drawLine(x1[0],y1[0]+1,x1[3]-1,y1[3]);
        g2.setPaint(gr);
        g2.fill(new Polygon(x1,y1,4));
        g2.setPaint(Color.BLACK);
        g2.drawString(szoveg,getSize().width/2-szeles/2-minusz,getHeight()/2+5);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==tor){
            
            mdkod.remove(tv.getSelectedIndex());
            if(mdkod.getSize()==0) but.setEnabled(true);
        }
       if(e.getSource()==jbu){
            jb.setVisible(false);
       }
       if(e.getSource()==but){

            mdkod.addElement("if ( "+tf.getText()+" "+valtozok[jc.getSelectedIndex()]+" "+tf1.getText()+" )");
            if(mdkod.getSize()==1) but.setEnabled(false);
       }
       if(mdkod.getSize()!=0)settext(getList(0),0);
    }


}


class Be extends Alakzatok implements ActionListener {
    JLabel jnev = new JLabel("Név");
    JButton but;
    JTextField tf;
    JComboBox jc;
    String[] valtozok = new String[]{"","long","String","boolean","double"};
    Be(int x,int y){
       setLocation(x,y);
       setSize(100+meret*10,30+meret*10);
       
       repaint();
       JPanel bef = new JPanel();
       jc = new JComboBox(new String[]{"","long","String","boolean","double"});
       but =new JButton("Hozzáad");
       bef.add(jc);
       jnev = new JLabel("Név");
       tf = new JTextField(10);
       bef.add(jnev);
       bef.add(tf);
       bef.add(but);
       bef.add(tor =new JButton("TÖRLÉS"));
       bef.setLayout(new FlowLayout());
       jb.add(bef,"North");
       but.addActionListener(this);
       tor.addActionListener(this);
       jbu.addActionListener(this);
        mdkod.addElement("");
        tv.addMouseListener(this);
    }
    @Override
      public void magyar(){
          //String[] nyelves={"Be: ","Vstup: ","Input: "};
          super.magyar();
          but.setText("Hozzáad");
          tor.setText("TÖRLÉS");
          jnev.setText("Név");
          nyelv=0;
          settext("Be: "+szoveg.substring(szoveg.indexOf(" ")),0);
          //settext(nyelves[nyelv]+text(),0);

      }
    @Override
      public void szlovak(){
          //String[] nyelves={"Be: ","Vstup: ","Input: "};
          super.szlovak();
          but.setText("Pridať");
          tor.setText("ZRUŠENIE");
          jnev.setText("Meno");
          nyelv=1;
          settext("Vstup: "+szoveg.substring(szoveg.indexOf(" ")),0);
          //settext(nyelves[nyelv]+text(),0);
          

      }
    @Override
      public void angol(){
         // String[] nyelves={"Be: ","Vstup: ","Input: "};
          super.angol();
          but.setText("Add");
          tor.setText("DELETE");
          jnev.setText("Name");
          nyelv=2;
          settext("Input: "+szoveg.substring(szoveg.indexOf(" ")),0);
      }
    public String text(){
        String text ="";
        for(int i=0;i<mdkod.getSize()-1;i++){
          String[] parts = getList(i).split(" ");
          if ("String".equals(parts[0]) || "long".equals(parts[0]) || "double".equals(parts[0]) || "boolean".equals(parts[0])){
            text += parts[1]+",";   
          } else{
          text += parts[0]+",";
          }
        }
        return (text.length()<12) ? text.substring(0,text.length()-1) : text.substring(0,12) ;
    }
    @Override
    public void mousePressed(MouseEvent e) {
        super.mousePressed(e);
        if(e.getSource()==tv && e.getClickCount()==2){
           String szov = getList(tv.getSelectedIndex());
           String[] parts=szov.split(" ");
           int plusz=-1;
           jc.setSelectedIndex(0);
           for(int n=0;n<valtozok.length;n++){
               if(valtozok[n].equals(parts[0])) {
                   jc.setSelectedIndex(n);
                   plusz=0;
                   break;
               }
           }
           tf.setText(parts[1+plusz]);
         }
    }
    @Override
     public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 =(Graphics2D )g;
        GradientPaint gr= new GradientPaint(0,0,new Color(111,35,15),50,10,new Color(191,121,80));
       
        int[] x1= new int[]{10,0,getWidth()-10,getWidth()};
        int[] y1= new int[]{0,getHeight(),getHeight(),0};
        g2.setPaint(Color.DARK_GRAY);
        g2.drawLine(x1[2],y1[2],x1[3],y1[3]);
         g2.setPaint(gr);
        g2.fill(new Polygon(x1,y1,4));
        g2.setPaint(Color.DARK_GRAY);
        g2.drawLine(x1[1],y1[1],x1[2],y1[2]);
        
        g2.setPaint(Color.BLACK);
        g2.drawString(szoveg,getSize().width/2-szeles/2-minusz,getHeight()/2+5);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String[] nyelves={"Be: ","Vstup: ","Input: "};
        if(e.getSource()==tor){
            if (mdkod.getSize()-1 != tv.getSelectedIndex())
            mdkod.remove(tv.getSelectedIndex());
            settext(nyelves[nyelv]+text(),0);
        }
       if(e.getSource()==jbu){
           jb.setVisible(false);
       }
         if(e.getSource()==but){
             mdkod.removeElementAt(mdkod.size()-1);
              if(jc.getSelectedIndex()==0){
                 
                 if(tv.getSelectedIndex()==-1){
                   mdkod.addElement(tf.getText()+" = new Scanner(System.in).nextLine();");
              }else{
             mdkod.add(tv.getSelectedIndex(),tf.getText()+" = new Scanner(System.in).nextLine();");
              }
             
         }
               if(jc.getSelectedIndex()!=0){
                
                 if(tv.getSelectedIndex()==-1){
                   mdkod.addElement(valtozok[jc.getSelectedIndex()]+" "+tf.getText()+" = new Scanner(System.in).nextLine();");
              }else{
             mdkod.add(tv.getSelectedIndex(),valtozok[jc.getSelectedIndex()]+" "+tf.getText()+" = new Scanner(System.in).nextLine();");
              }
                 
         }
         mdkod.addElement("");
         String ki=(String) mdkod.elementAt(0);
         String[] parts=ki.split(" ");
         if(  "long".equals(parts[0]) || "String".equals(parts[0]) || "boolean".equals(parts[0]) || "double".equals(parts[0])){
             if(parts[1].length()>10)
             parts[1]=parts[1].substring(0,10);
             settext(nyelves[nyelv]+ text(),0);
         } else {
            if(parts[0].length()>10)
           parts[0]=parts[0].substring(0,10);
          settext(nyelves[nyelv]+ text(),0);
         }

     }
    }
}

class Ki extends Alakzatok implements ActionListener{
    JButton but;
    JTextField tf;
    JLabel jnev = new JLabel("Név/Szöveg");


    Ki(int x,int y){
       setLocation(x,y);
       setSize(100+meret*10,30+meret*10);
       repaint();
       JPanel bef = new JPanel();
       but =new JButton("Hozzáad");
       jnev = new JLabel("Név/Szöveg");
       tf = new JTextField(10);
       bef.add(jnev);
       bef.add(tf);
       bef.add(but);
       bef.add(tor =new JButton("TÖRLÉS"));
       bef.setLayout(new FlowLayout());
       jb.add(bef,"North");
       but.addActionListener(this);
       tor.addActionListener(this);
       jbu.addActionListener(this);
       mdkod.addElement("");
       tv.addMouseListener(this);
    }
    @Override
      public void magyar(){
          super.magyar();
          but.setText("Hozzáad");
          tor.setText("TÖRLÉS");
          jnev.setText("Név/Szöveg");
          nyelv=0;
          settext("Ki: "+szoveg.substring(szoveg.indexOf(" ")),0);

      }
    @Override
      public void szlovak(){
          super.szlovak();
          but.setText("Pridať");
          tor.setText("ZRUŠENIE");
          jnev.setText("Meno/Text");
          nyelv=1;
          settext("Výstup: "+szoveg.substring(szoveg.indexOf(" ")),0);
      }
    @Override
      public void angol(){
          super.angol();
          but.setText("Add");
          tor.setText("DELETE");
          jnev.setText("Name/Text");
          settext("Output: "+szoveg.substring(szoveg.indexOf(" ")),0);
          nyelv=2;
      }
     @Override
    public void mousePressed(MouseEvent e) {
        super.mousePressed(e);
        if(e.getSource()==tv && e.getClickCount()==2){
           String szov = getList(tv.getSelectedIndex());
           szov=szov.substring(szov.indexOf('(')+1,szov.indexOf(')'));
           tf.setText(szov);
        }  
    }
    @Override
     public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 =(Graphics2D )g;
        GradientPaint gr= new GradientPaint(0,0,new Color(63,0,83),50,10,new Color(237,186,255));
        int[] x1= new int[]{10,0,getWidth()-10,getWidth()};
        int[] y1= new int[]{0,getHeight(),getHeight(),0};
        g2.setPaint(Color.DARK_GRAY);
        g2.drawLine(x1[2],y1[2],x1[3],y1[3]);
        g2.setPaint(gr);
        g2.fill(new Polygon(x1,y1,4));
        g2.setPaint(Color.DARK_GRAY);
        g2.drawLine(x1[1],y1[1],x1[2],y1[2]);
        g2.setPaint(Color.BLACK);
        g2.drawString(szoveg,getSize().width/2-szeles/2-minusz,getHeight()/2+5);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String[] nyelves={"Ki: ","Výstup: ","Output: "};
        if(e.getSource()==tor){
            if (mdkod.getSize()-1 != tv.getSelectedIndex())
            mdkod.remove(tv.getSelectedIndex());
            if(mdkod.getSize()==1)settext(nyelves[nyelv],0);


        }
       if(e.getSource()==jbu){
           jb.setVisible(false);
       }
         if(e.getSource()==but){
            int k= tv.getSelectedIndex();
            mdkod.removeElementAt(mdkod.size()-1);
           if(k==-1){
                   mdkod.addElement("System.out.println( "+tf.getText()+" );");
              }else{
             mdkod.add(k,"System.out.println( "+tf.getText()+" );");
              }
           mdkod.addElement("");
         }
          String ki=(String) mdkod.elementAt(0);
         String[] parts=ki.split(" ");
         if(parts[1].charAt(0)=='"'){
            ki=ki.substring(ki.indexOf('"'),ki.lastIndexOf('"')+1);
            if(ki.length()>10)
            ki=ki.substring(0,10);
            settext(nyelves[nyelv]+ ki,0);
            return;
            }
            if(parts[1].length()>10)
            parts[1]=parts[1].substring(0,10);
            settext(nyelves[nyelv]+ parts[1],0);
         }
        }




class Valtozok implements Serializable{
    static final long serialVersionUID = 42L;
     protected String nev;
     public String getNev(){
        return nev;
    }
     @Override
      public String toString(){
         return getNev()+" = ";
     }
}
class Szoveg extends Valtozok{
    private String ertek;
    Szoveg(String nev,String ertek){
    this.ertek=ertek;
    this.nev=nev;
    }
    public String getErtek(){
        return ertek;
    }

    public void setErtek(String ertek){
        this.ertek=ertek;
    }
    @Override
    public String toString(){
      return "String "+super.toString()+getErtek();
    }
}

class Pontos extends Valtozok{
    private double ertek;
    Pontos(String nev,double ertek){
    this.ertek=ertek;
    this.nev=nev;
    }
    public double getErtek(){
        return ertek;
    }

    public void setErtek(double ertek){
        this.ertek=ertek;
    }
    @Override
    public String toString(){
      return "double "+super.toString()+getErtek();
    }
}
class Szam extends Valtozok{
     private long ertek;
     Szam(String nev,long ertek){
        this.nev=nev;
        this.ertek=ertek;
     }
    public long getErtek(){
        return ertek;
    }

    public void setErtek(long ertek){
        this.ertek=ertek;
    }
     @Override
    public String toString(){
      return "long "+super.toString()+getErtek();
    }

}
class Hi extends Valtozok{
    private boolean ertek;
    Hi(String nev,boolean ertek){
        this.nev=nev;
        this.ertek=ertek;
     }
     public boolean getErtek(){
        return ertek;
    }

    public void setErtek(boolean ertek){
        this.ertek=ertek;
    }
    @Override
    public String toString(){
      return "boolean "+super.toString()+getErtek();
    }
}
class TombSzoveg extends Valtozok{
    Szoveg[] s;
    int szamolo=0;
    TombSzoveg(String szoveg,String nev){
        this.nev=nev;
        String parts[] =szoveg.split("[}{,\"]");
        s=new Szoveg[parts.length];
        for(int i=0;i<parts.length;i++){
            if(!"".equals(parts[i])) {
                s[szamolo]=new Szoveg(nev,parts[i]);
                szamolo++;
            }
        }
    }
    TombSzoveg(int menyi,String nev){
        this.nev=nev;
        s=new Szoveg[menyi];
        for (int i=0;i<menyi;i++){
         s[i]=new Szoveg(nev,"");   
        }
        szamolo = menyi;
    }
    public String getErtek(int dik){
        return (s[dik].getErtek());
    }
    public void setErtek(int dik,String ertek){
        s[dik].setErtek(ertek);
    }
    @Override
    public String toString(){
      String  Szoveg="{";
     
      for(int i=0;i<szamolo;i++)
      Szoveg += getErtek(i)+",";   
      Szoveg = Szoveg.substring(0,Szoveg.length()-1);
      Szoveg +="}";
      return "String[] "+super.toString()+Szoveg;
    }
}
class TombSzam extends Valtozok{
    Szam[] s;
    int szamolo=0;
    TombSzam(String ertek,String nev){
        this.nev=nev;
        String parts[] =ertek.split("[}{,]");        
        s=new Szam[parts.length];
        for(int i=0;i<parts.length;i++){
            if(!"".equals(parts[i])) {
                s[szamolo]= new Szam(nev,Long.parseLong(parts[i]));
                szamolo++;
            }
        }
        
    }
    TombSzam(String nev,long hossz){
        this.nev=nev;
        s= new Szam[(int)hossz];
        for (int i=0;i<hossz;i++){
         s[i]=new Szam(nev,0);   
        } 
        szamolo=(int)hossz;
    }
    public long getErtek(int dik){
        return (s[dik].getErtek());
    }
    public void setErtek(int dik,long ertek){
        s[dik].setErtek(ertek);
    }
     @Override
    public String toString(){
      String  Szoveg="{";
      for(int i=0;i<szamolo;i++)
      Szoveg += getErtek(i)+",";   
      Szoveg = Szoveg.substring(0,Szoveg.length()-1);
      Szoveg +="}";
      return "long[] "+super.toString()+Szoveg;
    }
}
class TombHi extends Valtozok{
    Hi[] s;
    int szamolo=0;
    TombHi(String nev,String ertek){
        this.nev=nev;
        String parts[] =ertek.split("[}{,]");
       
        s=new Hi[parts.length];
        for(int i=0;i<parts.length;i++){
            if(!"".equals(parts[i])) {
                s[szamolo]=new Hi(nev,Boolean.parseBoolean(parts[i]));
                szamolo++;
            }
        }
    }
    TombHi(int menyi,String nev){
        this.nev = nev;
        s=new Hi[menyi];
        for (int i=0;i<menyi;i++){
         s[i]=new Hi(nev,false);   
        }
        
        szamolo = menyi;
        
    }
    public boolean getErtek(int dik){
        return (s[dik].getErtek());
    }
    public void setErtek(int dik,boolean ertek){
        s[dik].setErtek(ertek);
    }
     @Override
    public String toString(){
      String  Szoveg="{";
      for(int i=0;i<szamolo;i++)
      Szoveg += getErtek(i)+",";   
      Szoveg = Szoveg.substring(0,Szoveg.length()-1);
      Szoveg +="}";
      return "boolean[] "+super.toString()+Szoveg;
    }
}
class TombPontos extends Valtozok{
    Pontos[] s;
    int szamolo=0;
    TombPontos(String ertek,String nev){
        this.nev=nev;
        String parts[] =ertek.split("[}{,]");
        s=new Pontos[parts.length];
        for(int i=0;i<parts.length;i++){
            if(!"".equals(parts[i])) {
                s[szamolo] = new Pontos(nev,Double.parseDouble(parts[i]));
                szamolo++;
            }
        }
    }
    TombPontos(int menyi,String nev){
        this.nev=nev;
        s=new Pontos[menyi];
        for (int i=0;i<menyi;i++){
         s[i]=new Pontos(nev,0);   
        }
        szamolo = menyi;
    }
    public double getErtek(int dik){
        return (s[dik].getErtek());
    }
    public void setErtek(int dik,double ertek){
        s[dik].setErtek(ertek);
    }
     @Override
    public String toString(){
      String  Szoveg="{";
      for(int i=0;i<szamolo;i++)
      Szoveg += getErtek(i)+",";   
      Szoveg = Szoveg.substring(0,Szoveg.length()-1);
      Szoveg +="}";
      return "double[] "+ super.toString()+Szoveg;
    }
}
 class Megjegyzes extends JTextArea implements MouseMotionListener{
     int x,y;
     int w=10,h=17;
     private int maxhossz=0;
     private int hossz=0;
     Megjegyzes(int x,int y){
         super();
         this.x=x;
         this.y=y;
         setLocation(x,y);
         setSize(w,h);
         setBackground(Color.LIGHT_GRAY);
         setVisible(true);
         addMouseMotionListener(this);
         enableEvents(AWTEvent.KEY_EVENT_MASK);
         setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED, Color.lightGray,Color.lightGray));
        
     }
     @Override
   public void processKeyEvent(KeyEvent e){
     if (e.getID() == KeyEvent.KEY_TYPED){
       char c =e.getKeyChar();
       if(c==KeyEvent.VK_BACK_SPACE){
           hossz--;
           return;
       }
       if(c==KeyEvent.VK_ENTER){
           h+=17;
           setSize(w,h);
           hossz=0;
           return;
       }
       hossz++;
       if(hossz>=maxhossz){
          maxhossz=hossz;
          w+=6;
          setSize(w,h);
       }
       //if ((c < '0' || c >'9') & (c != KeyEvent.VK_BACK_SPACE)) e.consume();
     }
     super.processKeyEvent(e);
   }

    @Override
    public void mouseDragged(MouseEvent e) {
         int x = getX() + e.getX() - getWidth()/ 2;
         int y = getY() + e.getY() - getHeight() / 2;
         if (x >= 0 && x + getWidth() < getParent().getWidth() &&
         y >= 0 && y + getHeight() < getParent().getHeight())

         setLocation(x,y);
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        
    }
 }
  public class Rajzlap extends JPanel implements MouseListener,MouseMotionListener,ActionListener,Printable,Serializable {
    int seb=3;
    JMenuItem negativ = new JMenuItem("Hamisag");
    Vector metodusnevek=new Vector();
    Vector metodusok=new Vector();
    Vector v=new Vector();
    Vector valt = new Vector();
    JFrame jb=new JFrame();
    JButton jbu,cb,tor;
    int x,y,x1,y1,dik,holdik,oldalszam=10,index=0,aldik;
    Point[] tores= new Point[100000];
    Vector honan= new Vector(),hova=new Vector();
    Vector c = new Vector();
    Boolean megy=false,kt=true,engede = true;
    Start start;Stop stop;Feltetel feltetel;Utasitas utasitas;Be be;Ki ki;Metodus metodus;
    Alakzatok bu,meg;
    Dimension area = new Dimension(0,0);
    Object obj;
    boolean feltesz,gyors=false,hiba=false,rendezes=false;
    Golyo g= new Golyo();
    double Alpha=0,xkord=0,ykord=0;
    Timer t =new Timer(10,this);
    JPopupMenu kezelo= new JPopupMenu(),megjegyzes=new JPopupMenu();
    JMenuItem torles=new JMenuItem("Törlés"),beagtorles=new JMenuItem("BeÁgTörlés"),
    kiagtorles=new JMenuItem("KiÁgTörlés"),kod = new JMenuItem("Programkód"),ag =new JMenuItem("ÁG"),
    lathato = new JMenuItem("Láthatóság"),megjegy=new JMenuItem("Megjegyzes");
    transient PrinterJob nyomtato;
    transient PageFormat pf;
    DefaultListModel mdkod;
    JList tvl;
    int meret=0;
    int kezdW=0,kezdH=0;
    double scale=1;
    boolean kovetni=false;
    static final long serialVersionUID = 42L;
    int nyelv=0,ex,ey;
    
    Rajzlap(){
        setBackground(Color.white);
        mdkod = new DefaultListModel();
        tvl=new JList(mdkod);
        jb.setLocation(0,40);
        jb.setSize(200,200);
        jb.setDefaultCloseOperation(1);
        jb.setLayout( new BorderLayout());
        jb.setAlwaysOnTop(true);
        jb.setTitle("VÁLTOZÓK");
        jb.add(new JScrollPane(tvl));
        jb.setVisible(false);
        tores[0] = new Point(0,0);
        setLayout(null);
        setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED, Color.lightGray,Color.lightGray));
        addMouseMotionListener(this);
        addMouseListener(this);
        add(g);
        g.setVisible(false);
        add(kezelo);
        add(megjegyzes);
        megjegyzes.add(megjegy);        
        megjegyzes.setVisible(false);
        kezelo.add(ag);
        kezelo.add(torles);
        kezelo.add(beagtorles);
        kezelo.add(kiagtorles);
        kezelo.add(kod);
        kezelo.add(lathato);
        kezelo.setVisible(false);
        torles.addActionListener(this);
        beagtorles.addActionListener(this);
        kiagtorles.addActionListener(this);
        kod.addActionListener(this);
        ag.addActionListener(this);
        megjegy.addActionListener(this);
        lathato.addActionListener(this);
        nyomtato = PrinterJob.getPrinterJob();
        pf=nyomtato.defaultPage();
        dik=0;
         
    }
    public void magyar(){
        nyelv=0;
        jb.setTitle("VÁLTOZÓK");
        negativ.setText("HamisÁg");
        torles.setText("Törlés");
        beagtorles.setText("BeÁgTörlés");
        kiagtorles.setText("KiÁgTörlés");
        kod.setText("Programkód");
        ag.setText("ÁG");
        lathato.setText("Láthatóság");
        for(int i=0;i<v.size();i++){
            if(v.get(i) instanceof Alakzatok){
            Alakzatok a= (Alakzatok) v.get(i);
            a.magyar();
            }
        }
        repaint();

        
    }
    public void szlovak(){
        nyelv=1;
        jb.setTitle("PREMENNÝ");
        negativ.setText("NepravdivéVetva");
        torles.setText("Zrušenie");
        beagtorles.setText("VstupVetvaZrušenie");
        kiagtorles.setText("VýstupVetvaZrušenie");
        kod.setText("Zdrojovýkód");
        ag.setText("Vetva");
        lathato.setText("Viditelnosť");
        for(int i=0;i<v.size();i++){
            if(v.get(i) instanceof Alakzatok){
            Alakzatok a= (Alakzatok) v.get(i);
            a.szlovak();
            }
        }
        repaint();

        
    }
    public void angol(){
        nyelv=2;
        jb.setTitle("VARIABLES");
        negativ.setText("FalseBranch");
        torles.setText("Delete");
        beagtorles.setText("InputBranchDelete");
        kiagtorles.setText("OutputBranchDelete");
        kod.setText("Sourcecode");
        ag.setText("Branch");
        lathato.setText("Visibility");
        for(int i=0;i<v.size();i++){
            if(v.get(i) instanceof Alakzatok){
            Alakzatok a= (Alakzatok) v.get(i);
            a.angol();
            }
        }
        repaint();

    }    
     public void ico(int h){
         for(int i=0;i<v.size();i++){
             Alakzatok a = (Alakzatok) v.elementAt(i);
             a.jb.setState(h);
         }
     }
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 =(Graphics2D )g;
        int w=getWidth();
        int h=getHeight();
        g2.translate(w/2, h/2);
        g2.scale(scale, scale);
        g2.translate(-w/2, -h/2);
         g2.setStroke(new BasicStroke((float) 2));
        for(int j=0;j<dik;j++){
          Alakzatok a1=(Alakzatok) v.elementAt(Integer.parseInt(String.valueOf(honan.elementAt(j))));
          Alakzatok a2=(Alakzatok) v.elementAt(Integer.parseInt(String.valueOf(hova.elementAt(j))));
          String str=String.valueOf(c.elementAt(j));
           if("0".equals(str)) g2.setPaint(Color.black);
           if("1".equals(str)) g2.setPaint(Color.green);
           if("2".equals(str)) g2.setPaint(Color.red);

          int lineX=a1.getX()+a1.kordX()-tores[index].x;
          int lineY=a1.getY()+a1.kordY()-tores[index].y;
          int lineX1=a2.getX()+a2.kordX()-tores[index].x;
          int lineY1= a2.getY()+a2.kordY()-tores[index].y;
          if(lineX !=lineX1 || lineY !=lineY1 ){
          g2.drawLine(lineX,lineY ,lineX1,lineY1 );
          double tav =(Math.sqrt(Math.pow(Math.abs(lineX-lineX1),2)+Math.pow(Math.abs(lineY-lineY1),2)))/2;
          double szog1 =szog(lineX1,lineY1,lineX,lineY);
          int kozx =lineX + (int) (tav * Math.cos(szog1));
          int kozy =lineY + (int) (tav * Math.sin(szog1));
          g2.drawLine(kozx,kozy,(int)Math.round(kozx+10*Math.cos(Math.toRadians(210)+szog1)),(int)Math.round(kozy+10*Math.sin(Math.toRadians(210)+szog1)));
          g2.drawLine(kozx,kozy,(int)Math.round(kozx+10*Math.cos(Math.toRadians(150)+szog1)),(int)Math.round(kozy+10*Math.sin(Math.toRadians(150)+szog1)));
          }
        }
        if (megy){
          String str=String.valueOf(c.elementAt(dik));
           if("0".equals(str)) g2.setPaint(Color.black);
           if("1".equals(str)) g2.setPaint(Color.green);
           if("2".equals(str)) g2.setPaint(Color.red);
          g2.drawLine(x, y, x1, y1);
        }


     
    }
    public void oldaltoresek(){
        
       oldalszam =(int) ((int) Math.ceil(getWidth()/pf.getImageableWidth()))*((int)Math.ceil(getHeight()/pf.getImageableHeight()));     
       tores[0]=new Point(0,0); 
       for(int i=1;i<oldalszam;i++){
      if(tores[i-1].x<getWidth()){
         tores[i]=new Point(tores[i-1].x+(int)pf.getImageableWidth(),tores[i-1].y); 
        }else if(tores[i-1].y<getHeight()){
          tores[i]=new Point(0,tores[i-1].y+ (int) pf.getImageableHeight());
        }  
       }
    }
    public void nyomdialog(){
      Paper p = pf.getPaper();
        p.setImageableArea(0,0,p.getWidth(),p.getHeight());
        pf.setPaper(p);
        pf=nyomtato.pageDialog(pf);
  }
    public void nyomtatas(){
        oldaltoresek();
        nyomtato.setPrintable(this,pf);
        Book book = new Book();
        book.append(this, pf,oldalszam);
        nyomtato.setPageable(book);
        if(nyomtato.printDialog()){
            try{
                nyomtato.print();
            }catch(PrinterException e){
            }
        }
        index=0;
    }
    public void adding(int x,int y,int o,Point p,int eltolas,Font font,int betu){
        
           PointerInfo a = MouseInfo.getPointerInfo();
           Point b = a.getLocation();
           int x8 = (int) b.getX();
           int y8 = (int) b.getY()-eltolas;
           // System.out.println(x8);
           // System.out.println(y8);
           
           
        if(o==1){             
            Start kezd=new Start(x8+ (int) p.getX()-50, y8+(int) p.getY()-15);
            kezd.settext("START",0);
            kezd.meretalit(font, betu);
            v.add(kezd);
            add(kezd);
            kezd.addMouseListener(this);
            kezd.addMouseMotionListener(this);
            if(rendezes) racsrendez(kezd);
            repaint();
        }
        if(o==2){

            Stop kezd=new Stop(x8+ (int) p.getX()-50, y8+(int) p.getY()-15);
            kezd.settext("STOP",0);
            kezd.meretalit(font, betu);
            v.add(kezd);
            add(kezd);
            kezd.addMouseListener(this);
            kezd.addMouseMotionListener(this);
            if(rendezes) racsrendez(kezd);
            repaint();
        }
         if(o==3){

            Utasitas kezd=new Utasitas(x8+ (int) p.getX()-50, y8+(int) p.getY()-15);
            if(nyelv==0)kezd.magyar();
            if(nyelv==1)kezd.szlovak();
            if(nyelv==2)kezd.angol();
            v.add(kezd);
            kezd.meretalit(font, betu);
            add(kezd);
            kezd.addMouseListener(this);
            kezd.addMouseMotionListener(this);
           
            if(rendezes) racsrendez(kezd);
            repaint();
        }
          if(o==4){

            Feltetel kezd=new Feltetel(x8+ (int) p.getX()-50, y8+(int) p.getY()-50);
            kezd.meretalit(font, betu);
            if(nyelv==0)kezd.magyar();
            if(nyelv==1)kezd.szlovak();
            if(nyelv==2)kezd.angol();
            v.add(kezd);
            add(kezd);
            kezd.addMouseListener(this);
            kezd.addMouseMotionListener(this);
            
              if(rendezes) racsrendez(kezd);
            repaint();
        }
          if(o==5){

            Be kezd=new Be(x8+ (int) p.getX()-50, y8+(int) p.getY()-15);
            kezd.meretalit(font, betu);
            if(nyelv==0)kezd.magyar();
            if(nyelv==1)kezd.szlovak();
            if(nyelv==2)kezd.angol();
            v.add(kezd);
            add(kezd);
            kezd.addMouseListener(this);
            kezd.addMouseMotionListener(this);
            
              if(rendezes) racsrendez(kezd);
            repaint();
        }
          
          if(o==6){

            Ki kezd=new Ki(x8+ (int) p.getX()-50, y8+(int) p.getY()-15);
            kezd.meretalit(font, betu);
            if(nyelv==0)kezd.magyar();
            if(nyelv==1)kezd.szlovak();
            if(nyelv==2)kezd.angol();
            v.add(kezd);
            add(kezd);
            kezd.addMouseListener(this);
            kezd.addMouseMotionListener(this);
            
              if(rendezes) racsrendez(kezd);
            repaint();
        }
          if(o==7){

            Metodus kezd=new Metodus(x8+ (int) p.getX()-50, y8+(int) p.getY()-15);
            kezd.meretalit(font, betu);
            kezd.metodusok=metodusnevek;
            if(nyelv==0)kezd.magyar();
            if(nyelv==1)kezd.szlovak();
            if(nyelv==2)kezd.angol();
            v.add(kezd);
            add(kezd);
            kezd.addMouseListener(this);
            kezd.addMouseMotionListener(this);
            
              if(rendezes) racsrendez(kezd);
            kezd.jc=new JComboBox(metodusnevek);
            kezd.bef.remove(0);
            kezd.bef.add(kezd.jc,0);
            
            repaint();
        }
        //System.out.println("positionX"+getMousePosition().x);
        //System.out.println("positionY"+getMousePosition().y);


    }
    public void valtozolista(){
        mdkod.removeAllElements();
        jb.setVisible(true);
        for(int i=0;i<valt.size();i++){
         mdkod.addElement(valt.elementAt(i).toString());   
        }
        jb.repaint();
    }
    public void  hova(Object o){
         for(int i=0;i<v.size();i++){
           if (v.elementAt(i)==o && v.elementAt((int)honan.elementAt(dik))!=o){
               try{ start=(Start) v.elementAt(i);
               }catch(ClassCastException k){
                   try{ start=(Start) v.elementAt((int)honan.elementAt(dik));
                   start.setHova(i);
               }catch(ClassCastException j){
                   try{  stop=(Stop) v.elementAt((int)honan.elementAt(dik));
                  stop.setHova(i);
              } catch(ClassCastException a){
                 try{  utasitas=(Utasitas) v.elementAt((int)honan.elementAt(dik));
                       utasitas.setHova(i);
                 } catch(ClassCastException z){
                    try{  feltetel=(Feltetel) v.elementAt((int)honan.elementAt(dik));
                        if (feltesz)feltetel.setHova(i);
                        if (!feltesz) feltetel.setHovameg(i);
                    } catch(ClassCastException cp){
                      try{  be=(Be) v.elementAt((int)honan.elementAt(dik));
                              be.setHova(i);
                         } catch(ClassCastException n){
                            try{  ki=(Ki) v.elementAt((int)honan.elementAt(dik));
                                  ki.setHova(i);
                               } catch(ClassCastException m){
                               try{  metodus=(Metodus) v.elementAt((int)honan.elementAt(dik));
                                  metodus.setHova(i);
                               } catch(ClassCastException met){}}
                         }
                    }
                 }
              }
            }
            megy=false;
            hova.insertElementAt(i,dik);
            dik++;
               }
           }
         }
    }

     public Alakzatok hol(Object o){
        for(int i=0;i<v.size();i++){
         if (v.elementAt(i)==o){
             Alakzatok a= (Alakzatok) v.elementAt(i);
             holdik = i;
             return a;
         }

      }
     return null;
    }
     private void negativag(Alakzatok a){
         Feltetel f= (Feltetel)a;
                if (f.getMehetnee()){
                x=a.getX()+a.kordX();
                y=a.getY()+a.kordY();
                megy=true;
                for(int i=0;i<v.size();i++){
                if (v.elementAt(i)==obj){
                    honan.insertElementAt(i,dik);
                    if (a instanceof Feltetel){
                        c.insertElementAt("2",dik);
                    } else{
                        c.insertElementAt("0",dik);
                    }
                }
                feltesz=false;
                }
              }
     }
     public void meretezes(Font f,int m){
         for(int i=0;i<v.size();i++){
             Alakzatok a=(Alakzatok) v.elementAt(i);
             a.meretalit(f, m);
           
         }
         meret=m;
         if(rendezes){
             berendez();
         }
         repaint();
     }
     public void ujag(){
         if ( bu!=null && !(bu instanceof Stop) && bu.getMehete()){
              x=bu.getX()+bu.kordX();
              y=bu.getY()+bu.kordY();
              x1=x;
              y1=y;
              megy=true;
              feltesz=true;
              for(int i=0;i<v.size();i++){
                if (v.elementAt(i)==bu) {
                    honan.insertElementAt(i,dik);
                    if (bu instanceof Feltetel){
                       c.insertElementAt("1",dik);
                    } else{
                        c.insertElementAt("0",dik);
                    }
                }
              }
            }
     }
    @Override
    public void mouseClicked(MouseEvent e) {
     
        if (e.getClickCount()==1 && e.getButton()==3 && !g.isVisible()){
               Alakzatok a=hol(e.getSource());
            bu=a;
            if (a instanceof Start){
                kezelo.add(ag);
                kezelo.add(kiagtorles);
                kezelo.remove(lathato);
                kezelo.remove(beagtorles);
                kezelo.remove(torles);
                kezelo.remove(negativ);
                kezelo.remove(kod);
                kezelo.setLocation(e.getXOnScreen(),e.getYOnScreen());
                kezelo.setVisible(true);
            }else
            if (a instanceof Stop){
                kezelo.add(beagtorles);
                kezelo.remove(ag);
                kezelo.remove(kiagtorles);
                kezelo.remove(lathato);
                kezelo.remove(torles);
                kezelo.remove(negativ);
                kezelo.remove(kod);
                kezelo.setLocation(e.getXOnScreen(),e.getYOnScreen());
                kezelo.setVisible(true);
            }else
            if (a instanceof Feltetel){

                obj=e.getSource();
                negativ.addActionListener(this);
                kezelo.remove(lathato);
                kezelo.add(ag);
                kezelo.add(negativ);
                kezelo.add(kiagtorles);
                kezelo.add(beagtorles);
                kezelo.add(kod);
                kezelo.add(torles);
                kezelo.setLocation(e.getXOnScreen(),e.getYOnScreen());
                kezelo.setVisible(true);
            }else
            if (a instanceof Utasitas){
                kezelo.add(ag);
                kezelo.add(kiagtorles);
                kezelo.add(beagtorles);
                kezelo.add(kod);
                kezelo.add(lathato);
                kezelo.add(torles);
                kezelo.remove(negativ);
                kezelo.setLocation(e.getXOnScreen(),e.getYOnScreen());
                kezelo.setVisible(true);
            }else
             if(a!=null){
                bu=a;
                kezelo.remove(lathato);
                kezelo.add(ag);
                kezelo.add(kiagtorles);
                kezelo.add(beagtorles);
                kezelo.add(kod);
                kezelo.add(torles);
                kezelo.remove(negativ);
                kezelo.setLocation(e.getXOnScreen(),e.getYOnScreen());
                kezelo.setVisible(true);
             }



        }


        if (e.getClickCount()==2 && e.getButton()==1){
            Alakzatok a=hol(e.getSource());
            bu=a;
            ujag();
            
        }


    }
    public void tombremove(int i){
        
        for( int j=i;j<dik-1;j++){
                   honan.set(j,honan.elementAt(j+1));
                   hova.set(j,hova.elementAt(j+1));
                   c.set(j,c.elementAt(j+1));
        }
       
        dik--;
    }
    public void bemenoagaktorlese(){
       for(int i=0;i<dik;i++){
           if(holdik==(Integer.parseInt(String.valueOf(hova.elementAt(i))))){
              Alakzatok a = (Alakzatok) v.elementAt(Integer.parseInt(String.valueOf(honan.elementAt(i))));
              if(a instanceof Feltetel){
                 if(a.getHova() == holdik){ 
                     a.agtorles();
                 }else{
                     Feltetel f =(Feltetel) a;
                     f.hamisagtorles();
                 }
              }else{
                 a.agtorles();
              }
              tombremove(i);
              i--;
           }
       }
    }
    public void kimenoagtorlese(){
        
       for(int i=0;i<dik;i++){
          Alakzatok a=null;
           if(holdik==(Integer.parseInt(String.valueOf(honan.elementAt(i))))){
                a = (Alakzatok) v.elementAt(Integer.parseInt(String.valueOf(honan.elementAt(i))));
                 
              if(a instanceof Feltetel){
                     a.agtorles();
                     Feltetel f =(Feltetel) a;
                     f.hamisagtorles();
                 
              }else{
                 a.agtorles();
              }
              tombremove(i);
              i--;
           }

       }
    }
    
    public String parancsString(String par){
        String[] splited = par.split("[)(+*-/%.,;]");
         //StringBuilder buf=new StringBuilder(par);
         par=par.trim();
         int honantol=0,meddig=par.length();
         boolean p=false;
         for(int i=0;i<splited.length;i++){
             p=false;
             splited[i]=splited[i].trim();
           for(int j=0;j<valt.size();j++){
              Valtozok k =(Valtozok)valt.elementAt(j);
                if (k instanceof Szam && k.getNev().equals(splited[i])){
                    Szam szaam = (Szam) k;
                    //par = par.replaceFirst(szaam.getNev(),String.valueOf(szaam.getErtek()));
                                   //System.out.println("csere");
                    par=replaceindexes(honantol,meddig,par,szaam.getNev(),String.valueOf(szaam.getErtek()));
                    honantol+=String.valueOf(szaam.getErtek()).length()+1;
                    p=true;
                    break;
                }
                if (k instanceof Pontos && k.getNev().equals(splited[i])){
                    Pontos szaam = (Pontos) k;
                    //par = par.replaceFirst(szaam.getNev(),String.valueOf(szaam.getErtek()));
                    par=replaceindexes(honantol,meddig,par,szaam.getNev(),String.valueOf(szaam.getErtek()));
                    honantol+=String.valueOf(szaam.getErtek()).length()+1;
                    p=true;
                    break;
                }
                if (k instanceof Szoveg && k.getNev().equals(splited[i])){
                    Szoveg szaam = (Szoveg) k;
                    //par = par.replaceFirst(szaam.getNev(),"'"+szaam.getErtek()+"'");
                    par=replaceindexes(honantol,meddig,par,szaam.getNev(),"'"+szaam.getErtek()+"'");
                    honantol+=String.valueOf(szaam.getErtek()).length()+3;
                    p=true;
                    break;
                }
                if (k instanceof Hi && k.getNev().equals(splited[i])){
                   Hi szaam = (Hi) k;
                   par=replaceindexes(honantol,meddig,par,szaam.getNev(),"'"+szaam.getErtek()+"'");
                   honantol+=String.valueOf(szaam.getErtek()).length()+3;
                   p=true;
                   break;
               }
                int l=splited[i].indexOf('[');
                if (l>-1){
                   if(k instanceof TombSzam && k.getNev().equals(splited[i].substring(0,l))){
                     TombSzam tomb =(TombSzam) k;
                     long  f = tomb.getErtek( (int) parancs(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']'))));
                     par=replaceindexes(honantol,meddig,par,splited[i],String.valueOf(f));
                     honantol+=String.valueOf(f).length()+1;
                     p=true;
                     break;
                   }
                   if(k instanceof TombPontos && k.getNev().equals(splited[i].substring(0,l))){
                     TombPontos tomb =(TombPontos) k;
                     long  f =(long) tomb.getErtek( (int) parancs(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']'))));
                     //par = par.replace(splited[i],String.valueOf(f));
                     par=replaceindexes(honantol,meddig,par,splited[i],String.valueOf(f));
                     honantol+=String.valueOf(f).length()+1;
                     p=true;
                     break;
                     
                   }
                   if(k instanceof TombSzoveg && k.getNev().equals(splited[i].substring(0,l))){
                     TombSzoveg tomb =(TombSzoveg) k;
                     String  f =(String) tomb.getErtek( (int) parancs(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']'))));
                     //par = par.replace(splited[i],"'"+(f)+"'");
                     par=replaceindexes(honantol,meddig,par,splited[i],"'"+f+"'");
                     honantol+=String.valueOf(f).length()+3;
                     p=true;
                     break;
                     
                   }
                   if(k instanceof TombHi && k.getNev().equals(splited[i].substring(0,l))){
                     TombHi tomb =(TombHi) k;
                     boolean  f =(boolean) tomb.getErtek( (int) parancs(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']'))));
                     //par = par.replace(splited[i],"'"+(f)+"'");
                     par=replaceindexes(honantol,meddig,par,splited[i],"'"+f+"'");
                     honantol+=String.valueOf(f).length()+3;
                     p=true;
                     break;
                     
                   }
                }    
                
           }
           if(p==false){
               honantol+=splited[i].length()+1;
           }
           meddig=par.length();
         }
          //System.out.println(par);

         ScriptEngine e = new ScriptEngineManager().getEngineByName("js");
        try {
            return ((String)String.valueOf(e.eval(par)));
        } catch (ScriptException | ClassCastException ex) {
           // hiba=true;
             return "";
        }
       
     
       /* String[] splited = par.split("[)(+*-/%,.;]");
        for(int i=0;i<splited.length;i++){
            if(splited[i].indexOf('"')!=-1){
                splited[i]=splited[i].substring(splited[i].indexOf('"')+1,splited[i].lastIndexOf('"'));
            } else{
           for(int j=0;j<valt.size();j++){
               Valtozok k =(Valtozok)valt.elementAt(j); 
               splited[i]=splited[i].trim();
               if (k instanceof Szoveg &&  k.getNev().equals(splited[i])){
                   Szoveg szov= (Szoveg) k;
                   splited[i] =szov.getErtek();
               }
               if (k instanceof Szam &&  k.getNev().equals(splited[i])){
                   Szam szam= (Szam) k;
                   splited[i] = String.valueOf(szam.getErtek());
               }
               if (k instanceof Hi && k.getNev().equals(splited[i])){
                   Hi hi= (Hi) k;
                   splited[i]=String.valueOf(hi.getErtek());
               }
                if (k instanceof Pontos && k.getNev().equals(splited[i])){
                   Pontos p= (Pontos) k;
                   splited[i]=String.valueOf(p.getErtek());
               }
               int l=splited[i].indexOf('[');
                if (l>-1){
                    
                   if(k instanceof TombSzam && k.getNev().equals(splited[i].substring(0,l))){
                     TombSzam tomb =(TombSzam) k;
                     splited[i]= String.valueOf(tomb.getErtek( (int) parancs(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']')))));
                   }
                   if(k instanceof TombPontos && k.getNev().equals(splited[i].substring(0,l))){
                     TombPontos tomb =(TombPontos) k;
                     splited[i]= String.valueOf(tomb.getErtek( (int) parancsDouble(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']')))));
                   }
                   if(k instanceof TombSzoveg && k.getNev().equals(splited[i].substring(0,l))){
                     TombSzoveg tomb =(TombSzoveg) k;
                     splited[i]= tomb.getErtek( (int) parancs(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']'))));
                   }
                   if(k instanceof TombHi && k.getNev().equals(splited[i].substring(0,l))){
                     TombHi tomb =(TombHi) k;
                     splited[i]= String.valueOf(tomb.getErtek( (int) parancs(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']')))));
                   }
                }    
          }
          }
        //}
        
         par="";
         for(int k=0;k<splited.length;k++) par += splited[k];

         return par;*/
         
       }
     public double parancsDouble(String par){
         /*String[] splited = par.split("[)(+*-/%.,;]");
         for(int i=0;i<splited.length;i++){
           for(int j=0;j<valt.size();j++){
              Valtozok k =(Valtozok)valt.elementAt(j); 
                if (k instanceof Pontos && (k.getNev() == null ? splited[i] == null : k.getNev().equals(splited[i]))){
                    Pontos szaam = (Pontos) k;
                    par = par.replaceFirst(szaam.getNev(),String.valueOf(szaam.getErtek()));
                }
                if (k instanceof Szam && (k.getNev() == null ? splited[i] == null : k.getNev().equals(splited[i]))){
                    Szam szaam = (Szam) k;
                    par = par.replaceFirst(szaam.getNev(),String.valueOf(szaam.getErtek()));
                }
                if (k instanceof Szoveg && (k.getNev() == null ? splited[i] == null : k.getNev().equals(splited[i]))){
                    Szoveg szaam = (Szoveg) k;
                    par = par.replaceFirst(szaam.getNev(),"'"+szaam.getErtek()+"'");
                }
                int l=splited[i].indexOf('[');
                if (l>-1){
                   if(k instanceof TombSzam && k.getNev().equals(splited[i].substring(0,l))){
                     TombSzam tomb =(TombSzam) k;
                     long  f = tomb.getErtek( (int) parancs(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']'))));
                     par = par.replace(splited[i],String.valueOf(f));
                     
                   }
                   if(k instanceof TombPontos && k.getNev().equals(splited[i].substring(0,l))){
                     TombPontos tomb =(TombPontos) k;
                     double  f = tomb.getErtek( (int) parancsDouble(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']'))));
                     par = par.replace(splited[i],String.valueOf(f));
                     
                   }
                   if(k instanceof TombSzoveg && k.getNev().equals(splited[i].substring(0,l))){
                     TombSzoveg tomb =(TombSzoveg) k;
                     String  f =(String) tomb.getErtek( (int) parancs(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']'))));
                     par = par.replace(splited[i],"'"+(f)+"'");
                     
                   }
                }
           }
         }*/
         String[] splited = par.split("[)(+*-/%.,;]");
         //StringBuilder buf=new StringBuilder(par);
         par=par.trim();
         int honantol=0,meddig=par.length();
         boolean p=false;
         for(int i=0;i<splited.length;i++){
             p=false;
             splited[i]=splited[i].trim();

           for(int j=0;j<valt.size();j++){
              Valtozok k =(Valtozok)valt.elementAt(j); 
                if (k instanceof Szam && (k.getNev() == null ? splited[i] == null : k.getNev().equals(splited[i]))){
                    Szam szaam = (Szam) k;
                    //par = par.replaceFirst(szaam.getNev(),String.valueOf(szaam.getErtek()));
                    par=replaceindexes(honantol,meddig,par,szaam.getNev(),String.valueOf(szaam.getErtek()));
                    honantol+=String.valueOf(szaam.getErtek()).length()+1;
                    p=true;
                    break;
                }
                if (k instanceof Pontos && (k.getNev() == null ? splited[i] == null : k.getNev().equals(splited[i]))){
                    Pontos szaam = (Pontos) k;
                    //par = par.replaceFirst(szaam.getNev(),String.valueOf(szaam.getErtek()));
                    par=replaceindexes(honantol,meddig,par,szaam.getNev(),String.valueOf(szaam.getErtek()));
                    honantol+=String.valueOf(szaam.getErtek()).length()+1;
                    p=true;
                    break;
                }
                if (k instanceof Szoveg && (k.getNev() == null ? splited[i] == null : k.getNev().equals(splited[i]))){
                    Szoveg szaam = (Szoveg) k;
                    //par = par.replaceFirst(szaam.getNev(),"'"+szaam.getErtek()+"'");
                    par=replaceindexes(honantol,meddig,par,szaam.getNev(),"'"+szaam.getErtek()+"'");
                    honantol+=String.valueOf(szaam.getErtek()).length()+3;
                    p=true;
                    break;
                }
                int l=splited[i].indexOf('[');
                if (l>-1){
                   if(k instanceof TombSzam && k.getNev().equals(splited[i].substring(0,l))){
                     TombSzam tomb =(TombSzam) k;
                     long  f = tomb.getErtek( (int) parancs(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']'))));
                     par=replaceindexes(honantol,meddig,par,splited[i],String.valueOf(f));
                     honantol+=String.valueOf(f).length()+1;
                     p=true;
                     break;
                   }
                   if(k instanceof TombPontos && k.getNev().equals(splited[i].substring(0,l))){
                     TombPontos tomb =(TombPontos) k;
                     long  f =(long) tomb.getErtek( (int) parancs(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']'))));
                     //par = par.replace(splited[i],String.valueOf(f));
                     par=replaceindexes(honantol,meddig,par,splited[i],String.valueOf(f));
                     honantol+=String.valueOf(f).length()+1;
                     p=true;
                     break;
                     
                   }
                   if(k instanceof TombSzoveg && k.getNev().equals(splited[i].substring(0,l))){
                     TombSzoveg tomb =(TombSzoveg) k;
                     String  f =(String) tomb.getErtek( (int) parancs(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']'))));
                     //par = par.replace(splited[i],"'"+(f)+"'");
                     par=replaceindexes(honantol,meddig,par,splited[i],"'"+f+"'");
                     honantol+=String.valueOf(f).length()+3;
                     p=true;
                     break;
                     
                   }
                }    
                
           }
           if(p==false){
               honantol+=splited[i].length()+1;
           }
           meddig=par.length();
         }
         ScriptEngine e = new ScriptEngineManager().getEngineByName("js");
        try {
            return ((Number)e.eval(par)).doubleValue();
        } catch (ScriptException | ClassCastException ex) {
            hiba=true;
             return 0;
        }
       
     }
   
     public long parancs(String par){
         String[] splited = par.split("[)(+*-/%.,;]");
         //StringBuilder buf=new StringBuilder(par);
         par=par.trim();
         int honantol=0,meddig=par.length();
         boolean p=false;
         for(int i=0;i<splited.length;i++){
             p=false;
             splited[i]=splited[i].trim();
           for(int j=0;j<valt.size();j++){
              Valtozok k =(Valtozok)valt.elementAt(j); 
                if (k instanceof Szam && (k.getNev() == null ? splited[i] == null : k.getNev().equals(splited[i]))){
                    Szam szaam = (Szam) k;
                    //par = par.replaceFirst(szaam.getNev(),String.valueOf(szaam.getErtek()));
                    par=replaceindexes(honantol,meddig,par,szaam.getNev(),String.valueOf(szaam.getErtek()));
                    honantol+=String.valueOf(szaam.getErtek()).length()+1;
                    p=true;
                    break;
                }
                if (k instanceof Pontos && (k.getNev() == null ? splited[i] == null : k.getNev().equals(splited[i]))){
                    Pontos szaam = (Pontos) k;
                    //par = par.replaceFirst(szaam.getNev(),String.valueOf(szaam.getErtek()));
                    par=replaceindexes(honantol,meddig,par,szaam.getNev(),String.valueOf(szaam.getErtek()));
                    honantol+=String.valueOf(szaam.getErtek()).length()+1;
                    p=true;
                    break;
                }
                if (k instanceof Szoveg && (k.getNev() == null ? splited[i] == null : k.getNev().equals(splited[i]))){
                    Szoveg szaam = (Szoveg) k;
                    //par = par.replaceFirst(szaam.getNev(),"'"+szaam.getErtek()+"'");
                    par=replaceindexes(honantol,meddig,par,szaam.getNev(),"'"+szaam.getErtek()+"'");
                    honantol+=String.valueOf(szaam.getErtek()).length()+3;
                    p=true;
                    break;
                }
                int l=splited[i].indexOf('[');
                if (l>-1){
                   if(k instanceof TombSzam && k.getNev().equals(splited[i].substring(0,l))){
                     TombSzam tomb =(TombSzam) k;
                     long  f = tomb.getErtek( (int) parancs(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']'))));
                     par=replaceindexes(honantol,meddig,par,splited[i],String.valueOf(f));
                     honantol+=String.valueOf(f).length()+1;
                     p=true;
                     break;
                   }
                   if(k instanceof TombPontos && k.getNev().equals(splited[i].substring(0,l))){
                     TombPontos tomb =(TombPontos) k;
                     long  f =(long) tomb.getErtek( (int) parancs(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']'))));
                     //par = par.replace(splited[i],String.valueOf(f));
                     par=replaceindexes(honantol,meddig,par,splited[i],String.valueOf(f));
                     honantol+=String.valueOf(f).length()+1;
                     p=true;
                     break;
                     
                   }
                   if(k instanceof TombSzoveg && k.getNev().equals(splited[i].substring(0,l))){
                     TombSzoveg tomb =(TombSzoveg) k;
                     String  f =(String) tomb.getErtek( (int) parancs(splited[i].substring(splited[i].indexOf('[')+1,splited[i].indexOf(']'))));
                     //par = par.replace(splited[i],"'"+(f)+"'");
                     par=replaceindexes(honantol,meddig,par,splited[i],"'"+f+"'");
                     honantol+=String.valueOf(f).length()+3;
                     p=true;
                     break;
                     
                   }
                }    
                
           }
           if(p==false){
               honantol+=splited[i].length()+1;
           }
           meddig=par.length();
         }
         ScriptEngine e = new ScriptEngineManager().getEngineByName("js");
        try {
            return ((Number)e.eval(par)).longValue();
        } catch (ScriptException ex) {
            return 0;
        }
        
     }
      public String replaceElso(String szoveg,String mit,String mive){
        int szoveghossz =szoveg.length();
        int mithossz =mit.length();
        for (int i=0;i<szoveghossz-mithossz+1;i++){
            if(szoveg.substring(i,i+mithossz).equals(mit)){
                return(szoveg.substring(0,i)+mive+szoveg.substring(i+mithossz,szoveghossz));
            }
        }
        return "haluska";
    }
      public String replaceindexes(int begin,int end,String szoveg,String mit,String mive){
         /* System.out.println("begin "+begin);
          System.out.println("end "+end);
          System.out.println("Szoveg "+szoveg);
          System.out.println("mit "+mit);
          System.out.println("mive "+mive);*/
          String egy="",keto="",harom="";
          egy=szoveg.substring(0,begin);
          keto=szoveg.substring(begin,end);
          harom=szoveg.substring(end,szoveg.length());
          //System.out.println("keto "+keto);
          keto=replaceElso(keto,mit,mive);
          //System.out.println("keto "+keto);
          return(egy+keto+harom);
      }
       void tombintjeloszto(TombSzam s,String szamitas,String jel,int hany){
        if ("+=".equals(jel)) s.setErtek(hany,s.getErtek(hany)+parancs(szamitas));
        if ("-=".equals(jel)) s.setErtek(hany,s.getErtek(hany)-parancs(szamitas));
        if ("*=".equals(jel)) s.setErtek(hany,s.getErtek(hany)*parancs(szamitas));
        if ("/=".equals(jel)) s.setErtek(hany,s.getErtek(hany)/parancs(szamitas));
        if ("=".equals(jel) || ":=".equals(jel) )  s.setErtek(hany,parancs(szamitas));
        if ("%=".equals(jel)) s.setErtek(hany,s.getErtek(hany)%parancs(szamitas));
     }
      void tombdoublejeloszto(TombPontos s,String szamitas,String jel,int hany){
        if ("+=".equals(jel)) s.setErtek(hany,s.getErtek(hany)+parancs(szamitas));
        if ("-=".equals(jel)) s.setErtek(hany,s.getErtek(hany)-parancs(szamitas));
        if ("*=".equals(jel)) s.setErtek(hany,s.getErtek(hany)*parancs(szamitas));
        if ("/=".equals(jel)) s.setErtek(hany,s.getErtek(hany)/parancs(szamitas));
        if ("=".equals(jel) || ":=".equals(jel))  s.setErtek(hany,parancs(szamitas));
        if ("%=".equals(jel)) s.setErtek(hany,s.getErtek(hany)%parancs(szamitas));
     }
     void intjeloszto(Szam s,String szamitas,String jel){
        if ("+=".equals(jel)) s.setErtek(s.getErtek()+parancs(szamitas));
        if ("-=".equals(jel)) s.setErtek(s.getErtek()-parancs(szamitas));
        if ("*=".equals(jel)) s.setErtek(s.getErtek()*parancs(szamitas));
        if ("/=".equals(jel)) s.setErtek(s.getErtek()/parancs(szamitas));
        if ("=".equals(jel)|| ":=".equals(jel))  s.setErtek(parancs(szamitas));
        if ("%=".equals(jel)) s.setErtek(s.getErtek()%parancs(szamitas));
     }
      void doublejeloszto(Pontos s,String szamitas,String jel){
        if ("+=".equals(jel)) s.setErtek(s.getErtek()+parancs(szamitas));
        if ("-=".equals(jel)) s.setErtek(s.getErtek()-parancs(szamitas));
        if ("*=".equals(jel)) s.setErtek(s.getErtek()*parancs(szamitas));
        if ("/=".equals(jel)) s.setErtek(s.getErtek()/parancs(szamitas));
        if ("=".equals(jel) || ":=".equals(jel))  s.setErtek(parancs(szamitas));
        if ("%=".equals(jel)) s.setErtek(s.getErtek()%parancs(szamitas));
     }
      public void berendez(){
          if(!g.isVisible())for(int i=0;i<v.size();i++) racsrendez((Alakzatok) v.elementAt(i));   
      }
     public void racsrendez(Alakzatok alak){
         int k = (alak.getX()+alak.kordX())/(150+meret*10);
         int n = (alak.getY()+alak.kordY())/(150+meret*10);
         k=k*(150+meret*10);
         n=n*(150+meret*10);
         alak.setLocation(k+(150+meret*10)/2-alak.getWidth()/2,n+(150+meret*10)/2-alak.getHeight()/2);
     } 
     void engedej(boolean enged){
         for(int i=0;i<v.size();i++){
             Alakzatok a = (Alakzatok)v.elementAt(i);
             if (enged){
               a.enged();} else{ a.engedel();
             }
         }
         engede=enged;
     } 
     
     void parancssor(){
         //System.out.println(meg);
         if (meg instanceof Stop){
             g.setVisible(false);
             if(!engede)
             engedej(true);
             allj();
             return;
         }
         if(meg instanceof Metodus){
             for(int i=0;i<meg.getListlength()-1;i++){
                String lista = meg.getList(i);
                for(int j=0;j<metodusnevek.size();j++){
                    if(lista.equals((String)metodusnevek.elementAt(j))){
                       Felulet fo =(Felulet) metodusok.elementAt(j);
                       int nagysag=valt.size();
                       fo.r.valt=valt;
                       fo.r.gyorsrun();
                       Vector alvektor = new Vector();
                       for (int w=0;w<nagysag;w++){
                          alvektor.add(fo.r.valt.elementAt(w));
                       }
                       valt=alvektor;
                    }
                       
                }
             }
             kiszamol(meg.getHova());
             return;
         }
         if (meg instanceof Be){
             String[] nyelves={"Adatbekérés","Data vstup","Information input"};
             for (int i=0;i<meg.getListlength()-1;i++){
                 String lista = meg.getList(i);
                 String[] parts;
                 parts = lista.split(" ");
                 String befele="";
                 
                 if ("long".equals(parts[0]) || "String".equals(parts[0]) || "boolean".equals(parts[0]) || "double".equals(parts[0])){
                   befele = JOptionPane.showInputDialog(getParent(),parts[0]+" "+parts[1],nyelves[nyelv],3);
                 } else{
                    
                     for(int j=0;j<valt.size();j++){
                       Valtozok k =(Valtozok)valt.elementAt(j);
                       if((k.getNev() == null ? parts[0] == null : k.getNev().equals(parts[0])) && k instanceof Szam){
                          Szam s=(Szam) k;
                          befele = JOptionPane.showInputDialog(getParent(),"long "+parts[0],nyelves[nyelv],3);
                          s.setErtek(parancs(befele));
                       }else if(k.getNev() == null ? parts[0] == null : k.getNev().equals(parts[0]) && k instanceof Szoveg){
                           Szoveg sz =(Szoveg) k;
                           befele = JOptionPane.showInputDialog(getParent(),"String "+parts[0],nyelves[nyelv],3);
                           sz.setErtek(befele);
                       }else if (k.getNev().equals(parts[0]) && k instanceof Hi){
                           Hi hi = (Hi) k;
                           befele = JOptionPane.showInputDialog(getParent(),"boolean "+parts[0],nyelves[nyelv],3);
                           hi.setErtek(Boolean.valueOf(befele));
                       }else if (k.getNev().equals(parts[0]) && k instanceof Pontos){
                           Pontos p =(Pontos) k;
                           befele = JOptionPane.showInputDialog(getParent(),"double "+parts[0],nyelves[nyelv],3);
                           p.setErtek(parancsDouble(befele));
                       }
                     }
                 
                 }

                 if ("long".equals(parts[0])){
                     Szam sam = new Szam(parts[1],parancs(befele));
                     valt.add(sam);
                 }
                 
                 if ("String".equals(parts[0])){
                     Szoveg  so = new Szoveg(parts[1],befele);
                     valt.add(so);
                 }
                 if("boolean".equals(parts[0])){
                     Hi hii = new Hi(parts[1],Boolean.valueOf(befele));
                     valt.add(hii);
                 }
                 if("double".equals(parts[0])){
                     Pontos po= new Pontos(parts[1],parancsDouble(befele));
                     valt.add(po);
                 }
            }
           kiszamol(meg.getHova());
                  return;   
        }

        if (meg instanceof Utasitas){
           
            for(int i=0;i<meg.getListlength()-1;i++){
               // System.out.println(meg.szinegy.getAlpha());
                if(meg.szinegy.getAlpha()==0) continue;
                String lista = meg.getList(i);
                String[] parts;
                parts = lista.split(" ");
                if("long".equals(parts[0])){
                    String szamok="";
                    for (int j=3;j<parts.length;j++) szamok += parts[j];
                    Szam sz = new Szam(parts[1],parancs(szamok));
                    valt.add(sz);
                }else if("String".equals(parts[0])){
                    String szamok="";
                    szamok=lista.substring(lista.indexOf("=")+1,lista.length()-1).trim();
                   // for (int j=3;j<parts.length;j++) szamok += parts[j]+" ";
                    Szoveg sz = new Szoveg(parts[1],parancsString(szamok));
                    valt.add(sz);
                } else if("boolean".equals(parts[0])){
                     Hi hi = new Hi(parts[1],Boolean.valueOf(parts[3]));
                     valt.add(hi);
                 }else if("double".equals(parts[0])) {
                      String szamok="";
                      for (int j=3;j<parts.length;j++) szamok += parts[j];
                      Pontos p = new Pontos(parts[1],parancsDouble(szamok));
                      valt.add(p);
                 }else if("long[]".equals(parts[0])){
                    String szamok="";
                    for (int j=3;j<parts.length-1;j++) szamok += parts[j];
                    TombSzam sz;
                    szamok=szamok.trim();
                    if(szamok.charAt(0)=='['){
                      szamok =szamok.substring(1,szamok.length()-1);
                      sz = new TombSzam(parts[1],parancs(szamok));    
                    } else{
                      sz= new TombSzam(szamok,parts[1]);
                    }
                    valt.add(sz);
                }else if("String[]".equals(parts[0])){
                    String szamok="";
                    for (int j=3;j<parts.length-1;j++) szamok += parts[j];
                    TombSzoveg sz;
                    //szamok=szamok.trim();
                    if(szamok.charAt(0)=='['){
                      szamok =szamok.substring(1,szamok.length()-1);
                      sz = new TombSzoveg((int) parancs(szamok),parts[1]);    
                    } else{
                      sz= new TombSzoveg(szamok,parts[1]);
                    }
                    valt.add(sz);
                } else if("boolean[]".equals(parts[0])){
                    String szamok="";
                    for (int j=3;j<parts.length-1;j++) szamok += parts[j];
                    TombHi sz;
                    if(szamok.charAt(0)=='['){
                      szamok =szamok.substring(1,szamok.length()-1);
                      sz = new TombHi((int) parancs(szamok),parts[1]);    
                    } else{
                      sz= new TombHi(szamok,parts[1]);
                    }
                    valt.add(sz);
                 }else if("double[]".equals(parts[0])) {
                    String szamok="";
                    for (int j=3;j<parts.length-1;j++) szamok += parts[j];
                    TombPontos sz;
                    if(szamok.charAt(0)=='['){
                      szamok =szamok.substring(1,szamok.length()-1);
                      sz = new TombPontos((int) parancs(szamok),parts[1]);    
                    } else{
                      sz= new TombPontos(szamok,parts[1]);
                    }
                    valt.add(sz);
                 }else{
                    for(int l=0;l<valt.size();l++){
                        Valtozok val=(Valtozok) valt.elementAt(l);
                    if ((val.getNev() == null ? parts[1] == null : val.getNev().equals(parts[1])) && val instanceof Szam){
                        Szam s=(Szam) val;
                        String szamok="";
                        for (int j=3;j<parts.length;j++) szamok += parts[j];
                        intjeloszto(s, szamok, parts[2]);
                        break;
                    }
                    if ((val.getNev() == null ? parts[1] == null : val.getNev().equals(parts[1])) && val instanceof Szoveg){
                        Szoveg sz=(Szoveg) val;
                        String szamok="";
                        szamok=lista.substring(lista.indexOf("=")+1,lista.length()-1).trim();
                        //for (int j=3;j<parts.length;j++) szamok += parts[j];
                        if("+=".equals(parts[2]))
                        sz.setErtek(sz.getErtek()+parancsString(szamok));
                        if("=".equals(parts[2]) || ":=".equals(parts[2])) sz.setErtek(parancsString(szamok));
                        break;
                    } 
                    if ((val.getNev() == null ? parts[1] == null : val.getNev().equals(parts[1])) && val instanceof Hi){
                        Hi h=(Hi) val;
                        if("=".equals(parts[2]) || ":=".equals(parts[2]))h.setErtek(Boolean.parseBoolean(parts[3]));
                        break;
                    } 
                    if ((val.getNev() == null ? parts[1] == null : val.getNev().equals(parts[1])) && val instanceof Pontos){
                       Pontos p =(Pontos) val ;
                       String szamok="";
                       for (int j=3;j<parts.length;j++) szamok += parts[j];
                       doublejeloszto(p,szamok,parts[2]);
                       break;
                       
                    }
                    if(parts[1].indexOf('[')!=-1){
                     if ((val.getNev() == null ? parts[1].substring(0,parts[1].indexOf('[')) == null : val.getNev().equals(parts[1].substring(0,parts[1].indexOf('[')))) && val instanceof TombSzam){
                        TombSzam s=(TombSzam) val;
                        String szamok="";
                        int hany =(int)parancs(parts[1].substring(parts[1].indexOf('[')+1,parts[1].indexOf(']')));
                        for (int j=3;j<parts.length;j++) szamok += parts[j];
                        tombintjeloszto(s, szamok, parts[2], hany);
                        break;
                    }
                    if ((val.getNev() == null ? parts[1].substring(0,parts[1].indexOf('[')) == null : val.getNev().equals(parts[1].substring(0,parts[1].indexOf('[')))) && val instanceof TombSzoveg){
                        TombSzoveg sz=(TombSzoveg) val;
                        String szamok="";
                        int hany =(int)parancs(parts[1].substring(parts[1].indexOf('[')+1,parts[1].indexOf(']')));
                        for (int j=3;j<parts.length;j++) szamok += parts[j];
                        if("+=".equals(parts[2]))
                        sz.setErtek(hany,sz.getErtek(hany)+parancsString(szamok));
                        if("=".equals(parts[2]) || ":=".equals(parts[2])) sz.setErtek(hany,parancsString(szamok));
                        break;
                    } 
                    if ((val.getNev() == null ? parts[1].substring(0,parts[1].indexOf('[')) == null : val.getNev().equals(parts[1].substring(0,parts[1].indexOf('[')))) && val instanceof TombHi){
                        TombHi h=(TombHi) val;
                        int hany =(int)parancs(parts[1].substring(parts[1].indexOf('[')+1,parts[1].indexOf(']')));
                        if("=".equals(parts[2]) || ":=".equals(parts[2]))h.setErtek(hany,Boolean.parseBoolean(parts[3]));
                        break;
                    } 
                    if ((val.getNev() == null ? parts[1].substring(0,parts[1].indexOf('[')) == null : val.getNev().equals(parts[1].substring(0,parts[1].indexOf('[')))) && val instanceof TombPontos){
                       TombPontos p =(TombPontos) val ;
                       String szamok="";
                       int hany =(int)parancs(parts[1].substring(parts[1].indexOf('[')+1,parts[1].indexOf(']')));
                       for (int j=3;j<parts.length;j++) szamok += parts[j];
                       tombdoublejeloszto(p,szamok,parts[2],hany);
                       break;
                    }
                    
                    }
                   }
                 }
            }
            kiszamol(meg.getHova());
            return;
        }
       
                
        if (meg instanceof Feltetel){
                 String lista = meg.getList(0);
                 String[] parts;
                 parts = lista.split(" ");
                 ha(parts[3],parts[2],parts[4]);
                  return;
           
        }
        if(meg instanceof Ki){
         
            for(int i=0;i<meg.getListlength()-1;i++){
                String lista = meg.getList(i);
                JOptionPane.showMessageDialog(getParent(),parancsString(lista.substring(lista.indexOf('(')+1,lista.lastIndexOf(')'))),"Üzenet",1);
           }
        }
        
       
        kiszamol(meg.getHova());
        
     }
    @Override
    public void mousePressed(MouseEvent e) {
       if(e.getSource()==this && e.getClickCount()==2 && e.getButton()==MouseEvent.BUTTON1){
           scale+=0.25;
           repaint();
           return;
       }
       if(e.getSource()==this && e.getClickCount()==2 && e.getButton()==MouseEvent.BUTTON3){
           if(scale>0.25)scale-=0.25;
           repaint();
           return;
       }
       if(e.getSource()==this && kezelo.isVisible()==true && !g.isVisible()){
           kezelo.setVisible(false);
       }
       if(e.getSource()==this && megjegyzes.isVisible()==true){
           megjegyzes.setVisible(false);
       }
       if(e.getSource()==this && e.getButton()==MouseEvent.BUTTON3){
           megjegyzes.setLocation(e.getXOnScreen(),e.getYOnScreen());
           megjegyzes.setVisible(true);
           ex=e.getX();
           ey=e.getY();
       }
       if(e.getSource()==this){
          if (megy==true)megy=false;
           
           repaint();
       }
       
       if (megy){
           
           hova(e.getSource());
           repaint();
       }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
          
          
          
          if (e.getSource()!=this && rendezes){
          Alakzatok a = hol(e.getSource());
          racsrendez(a);
          }
          repaint();
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }
      
    @Override
    public void mouseDragged(MouseEvent e) {
      if (e.getSource()!=this){
          Alakzatok a = hol(e.getSource());
         gorgo(a.getX(),a.getY(),a.getWidth(),a.getHeight(),e.getX(),e.getY());
      
      }


       //repaint();
    }
    public void begorog(){
        Alakzatok egy= (Alakzatok) v.get(0);
        Alakzatok keto= (Alakzatok) v.get(1);
        if(egy.getX()>keto.getX())keto=egy;
        for(int i=2;i<v.size();i++){
           egy= (Alakzatok) v.get(i);
           if(keto.getX() < egy.getX()){
               keto=egy;
           }
        }
        gorgo(keto.getX(),keto.getY(),keto.getWidth(),keto.getHeight(),keto.getWidth()/2,keto.getHeight());
         egy= (Alakzatok) v.get(0);
         keto= (Alakzatok) v.get(1);
        if(egy.getY()>keto.getY())keto=egy;
        for(int i=2;i<v.size();i++){
           egy= (Alakzatok) v.get(i);
           if(keto.getY() < egy.getY()){
               keto=egy;
           }
        }
        gorgo(keto.getX(),keto.getY(),keto.getWidth(),keto.getHeight(),keto.getWidth()/2,keto.getHeight());
    }
    
    public void kovet(){
     //            System.out.println(kezdW);
    //    System.out.println(kezdH);
        if(!kovetni)return;
        JScrollPane jcrl = (JScrollPane) getParent().getParent();
    JScrollBar verticalScrollBar = jcrl.getVerticalScrollBar();
    JScrollBar horizontalScrollBar = jcrl.getHorizontalScrollBar();
    verticalScrollBar.setValue(g.getY()-kezdH/2);
    horizontalScrollBar.setValue(g.getX()-kezdW/2);
    }
    public void gorgo(int alx, int aly, int alW,int alH,int x, int y){
        //System.out.println(x);
        final int W = alW;
        final int H = alH;
        boolean changed = false;
            int x5 = alx+x - W/2;
            int y5 = aly+y - H/2;
            if (x5 < 0) x5 = 0;
            if (y5 < 0) y5 = 0;
            Rectangle rect = new Rectangle(x5, y5, W, H);
            scrollRectToVisible(rect);
            
            int this_width = (x5 + W);
            if (this_width > area.width) {
                area.width = this_width; changed=true;
            }

            int this_height = (y5 + H);
            if (this_height > area.height) {
                area.height = this_height; changed=true;
            }

        if (changed) {
            //Update client's preferred size because
            //the area taken up by the graphics has
            //gotten larger or smaller (if cleared).
            setPreferredSize(area);

            //Let the scroll pane know to update itself
            //and its scrollbars.
            revalidate();
        }


       repaint();
      }


    @Override
    public void mouseMoved(MouseEvent e) {
        if(e.getSource()==this){
            if(kezdW==0){
            kezdW=getWidth();
            kezdH=getHeight();
            }
          x1=e.getX();
          y1=e.getY();
         
          repaint();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource()==lathato){
             kezelo.setVisible(false);
            if (bu.szinegy.getAlpha() == 0){
              bu.szinegy = new Color(2,114,213);
              bu.szinketo = new Color(83,189,255);
             bu.repaint();
            }else{
           
            bu.szinegy=new Color(0,0,0,0);
            bu.szinketo=new Color(0,0,0,0);
            }
            repaint();
        }
        if (e.getSource()==ag){
            kezelo.setVisible(false);
            ujag();
            repaint();
        }
        if(e.getSource() == kod){
            
            bu.jb.setVisible(true);
            kezelo.setVisible(false);
            repaint();
            
        }
        if (e.getSource()==beagtorles){
            kezelo.remove(negativ);
            kezelo.setVisible(false);
            bemenoagaktorlese();
            repaint();
        }
        if (e.getSource()==kiagtorles){
            kezelo.remove(negativ);
            kezelo.setVisible(false);
            kimenoagtorlese();
            repaint();
        }
        if(e.getSource()==negativ){
            kezelo.remove(negativ);
            kezelo.setVisible(false);
            negativag(bu);
        }
        if(e.getSource()==megjegy){
            System.out.println("JO");
            Megjegyzes megjeg=new Megjegyzes(ex,ey);
            add(megjeg);
            v.add(megjeg);
            repaint();
            show();
            megjegyzes.setVisible(false);
        }
        if(e.getSource() == torles){
            kimenoagtorlese();
            bemenoagaktorlese();
            remove(bu);
            bu.setVisible(false);
            kezelo.remove(negativ);
            kezelo.setVisible(false);
            
            repaint();

        }
     if(e.getSource() ==t){
         scale=1;
          xkord=xkord+Math.cos(Alpha)*seb;
          ykord=ykord+Math.sin(Alpha)*seb;
      g.setLocation((int)Math.round(xkord),(int)Math.round(ykord));
      kovet();
      if(g.getXX()>=(meg.getX()+meg.kordX()-1) && g.getYY()>=(meg.getY()+meg.kordY()-1) && g.getXX()<=(meg.getX()+meg.kordX()+1) && g.getYY()<=(meg.getY()+meg.kordY()+1) ){
        parancssor();
        valtozolista();
      }
      
     }
        
    }
    public void ha(String jel,String elso,String masodik){
           hiba=false;
           double elsoertek = 0,masodikertek = 0;
           elsoertek = parancsDouble(elso);
           masodikertek =parancsDouble(masodik);
           if(hiba){
               elso=parancsString(elso);
               masodik=parancsString(masodik);
               if("==".equals(jel)){
                   if(elso.equals(masodik)) kiszamol(meg.getHova());
                  else{
                    Feltetel f = (Feltetel) meg;
                    kiszamol(f.getHovakell());
                 }
               }
                if("!=".equals(jel)){
                   if(!elso.equals(masodik)) kiszamol(meg.getHova());
                  else{
                    Feltetel f = (Feltetel) meg;
                    kiszamol(f.getHovakell());
                 }
               }
               return;
           }
            if("==".equals(jel)){
                  if(elsoertek==masodikertek) kiszamol(meg.getHova());
                  else{
                    Feltetel f = (Feltetel) meg;
                    kiszamol(f.getHovakell());
                  }
                  return;
               }
                if("!=".equals(jel)){
                   if(elsoertek != masodikertek) kiszamol(meg.getHova());
                  else{
                    Feltetel f = (Feltetel) meg;
                    kiszamol(f.getHovakell());
                  }
                  return; 
               } 
                if("<".equals(jel)){
                   if(elsoertek<masodikertek) kiszamol(meg.getHova());
                  else{
                    Feltetel f = (Feltetel) meg;
                    kiszamol(f.getHovakell());
                 }
                 return;
               }
                if(">".equals(jel)){
                   if(elsoertek > masodikertek) kiszamol(meg.getHova());
                  else{
                    Feltetel f = (Feltetel) meg;
                    kiszamol(f.getHovakell());
                 }
                 return;  
               } 
                if(">=".equals(jel)){
                   if(elsoertek >= masodikertek) kiszamol(meg.getHova());
                  else{
                    Feltetel f = (Feltetel) meg;
                    kiszamol(f.getHovakell());
                 }
                   return;
               }
                if("<=".equals(jel)){
                   if(elsoertek <= masodikertek) kiszamol(meg.getHova());
                  else{
                    Feltetel f = (Feltetel) meg;
                    kiszamol(f.getHovakell());
                 }
               } 


        
   }

   public void kiszamol(int itt){
        if(itt==-1){
            g.setVisible(false);
         allj();
         return;
        }
       meg=(Alakzatok) v.elementAt(itt);
       if (gyors) parancssor();
       if (!gyors){
       if(g.getXX()==(meg.getX()+meg.kordX()) && g.getYY()==(meg.getY()+meg.kordY()) && g.getXX()==(meg.getX()+meg.kordX()) && g.getYY()==(meg.getY()+meg.kordY()) ){
          parancssor(); 
       }
       Alpha=szog(meg.getX()+meg.kordX(),meg.getY()+meg.kordY(),g.getXX(),g.getYY());
       xkord=g.getXX()-10;
       ykord=g.getYY()-10;
       t.start();
       }
    }
    public double szog(int x,int y,int x1,int y1){
        if(y==y1 && x<x1){
           return Math.toRadians(180);
        }
        double xek=Math.abs(x1-x);
        double yok=Math.abs(y1-y);
        double osztva=yok/xek;
        double alpha=Math.atan(osztva);
        if (x1>=x && y1>y) return Math.PI+alpha;
        if (x1>=x && y1<y) return Math.PI-alpha;
        if (x1<=x && y1>y) return 2*Math.PI-alpha;

        return alpha;

    }
    public void gyorsrun(){
        if(!engede)
        engedej(true);
        
        gyors=true;
        
        for(int i=0;i<v.size();i++){
           Alakzatok a=(Alakzatok) v.elementAt(i);
             if (a instanceof Start){
              kiszamol(a.getHova());
               break;
             }
        }
      
    }
    public void run(){
        scale=1;
           if(engede)
        engedej(false);
        if(g.isVisible()){
            t.start();
            return;
        }
        gyors=false;
      
      for(int i=0;i<v.size();i++){
          Alakzatok a=(Alakzatok) v.elementAt(i);
            if (a instanceof Start){
             g.setLocation(a.getX()+a.kordX()-10,a.getY()+a.kordY()-10);
             g.setVisible(true);
             kovet();
             kiszamol(a.getHova());
             repaint();
             break;
            }
      }
    }
    public void allj(){
        if(!t.isRunning()){
        g.setVisible(false);
           if(!engede)
        engedej(true);
        return;
        }
        
        t.stop();
       
    }

    @Override
    public int print(Graphics graphics, PageFormat pageFormat, int pageIndex) throws PrinterException {
        
        if( pageIndex > oldalszam) return NO_SUCH_PAGE;
        index=pageIndex;
        graphics.translate((int) pageFormat.getImageableX(),(int) pageFormat.getImageableY());
        //graphics.setColor(Color.WHITE);
        //graphics.fillRect(0,0,(int)pageFormat.getWidth(),(int)pageFormat.getHeight());
        //Paper p = new Paper();
        
      
        //p.setImageableArea(tores[pageIndex].x,tores[pageIndex].y,p.getWidth(),p.getHeight());
        //pageFormat.setPaper(p);
        //graphics.translate(0,0);
        paintComponent(graphics);
       
        for(int i=0;i<v.size();i++){  
          Alakzatok a =(Alakzatok)v.elementAt(i);
          //int xszer=1;
          //int yszor=1;
         if(a.getX()<tores[pageIndex].x)continue;
         if(a.getY()<tores[pageIndex].y)continue;
          
          graphics.translate(a.getX()-tores[pageIndex].x,a.getY()-tores[pageIndex].y);
          if (a instanceof Start){
              Start s =(Start) a;
              
              
              s.paintComponent(graphics);
          }
          if (a instanceof Stop){
              Stop j =(Stop) a;
              j.paintComponent(graphics);
          }
          if (a instanceof Utasitas){
              Utasitas u =(Utasitas) a;
              u.paintComponent(graphics);
          }
          if (a instanceof Feltetel){
              Feltetel f =(Feltetel) a;
              f.paintComponent(graphics);
          }
          if (a instanceof Be){
              Be b =(Be) a;
              b.paintComponent(graphics);
          }
          if (a instanceof Ki){
              Ki k =(Ki) a;
              k.paintComponent(graphics);
          }
          graphics.translate(-(a.getX()-tores[pageIndex].x),-(a.getY()-tores[pageIndex].y));
          
        }
        //graphics.translate(-tores[pageIndex].x,-tores[pageIndex].y);
        return PAGE_EXISTS;
    }





}
class Golyo extends JPanel implements Serializable{
    static final long serialVersionUID = 42L;
    Golyo(){
        setSize(20,20);
        setBackground(new Color(0,0,0,0));
    }
    public int getXX(){
        return getX()+10;
    }
     public int getYY(){
        return getY()+10;
    }
     @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 =(Graphics2D )g;
        g2.fillOval(0,0,20,20);


     }
}
