/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package grafprog;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.Serializable;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.BevelBorder;



/**
 *
 * @author apa
 */
public class Felulet extends JPanel implements ActionListener,MouseListener,Serializable{
     // JButton start =new JButton("START"),veg =new JButton("STOP"),utasitas = new JButton("UTASÍTÁS"), iff = new JButton("FELTÉTEL"),be =new JButton("BE"),ki =new JButton("KI");
     Rajzlap r= new Rajzlap();
     Start s=null; Stop ujStop=null;Utasitas ujutasitas=null; Feltetel ujfeltetel=null;Be ujbe=null;Ki ujki=null;Metodus ujmetodus=null;
     JPanel gombok = new JPanel();
     JPanel kezelofelulet= new JPanel();
     JPanel allfelulet= new JPanel();
     Start o; Stop stop;Utasitas utasit;Feltetel feltetel;Be be;Ki ki;Metodus metodus;
     JButton btstart,btstop,btgyors;
     boolean[] volt= new boolean[100];
     JScrollPane scr = new JScrollPane(r);
     public int meret=0;
     Font font= new Font("Times New Roman", Font.BOLD, 12);
     static final long serialVersionUID = 42L;
     int nyelv=0;
    Felulet(){
     setLayout(null);
     
     scr.setHorizontalScrollBarPolicy(
     JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
     scr.setVerticalScrollBarPolicy(
     JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
     scr.setPreferredSize(new Dimension(200,200));
     kezelofelulet.setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED, Color.lightGray,Color.lightGray));
     kezelofelulet.add(btstart=new JButton("Start"));
     kezelofelulet.add(btstop =new JButton("Stop"));
     kezelofelulet.add(btgyors =new JButton("Gyorsfuttatás"));
     kezelofelulet.setBackground(Color.ORANGE);
     btstart.addActionListener(this);
     btstop.addActionListener(this);
     btgyors.addActionListener(this);
     //add(gombok,"East");
     repaint();
     //addMouseListener(this);
     setVisible(true);
     for (int i=0;i<100;i++){
         volt[i]=false;
     }
     btstart.setToolTipText("Futtatja a programot a golyó mutatásával");
     btstop.setToolTipText("Megállítja a programot");
     btgyors.setToolTipText("Futtatja a programot a golyó mutatása nélkül");
     //setFont(new Font("Serif", Font.PLAIN, 12));
    // gombok.;
    }
    public void magyar(){
      btgyors.setText("Gyorsfuttatás");
      btstart.setToolTipText("Futtatja a programot a golyó mutatásával");
      btstop.setToolTipText("Megállítja a programot");
      btgyors.setToolTipText("Futtatja a programot a golyó mutatása nélkül");
      o.settext("START",0);
      stop.settext("STOP",0);
      metodus.settext("METÓDUS",0);
      utasit.settext("UTASÍTÁS",0);
      feltetel.settext("FELTÉTEL",0);
      be.settext("BE",0);
      ki.settext("KI",0);
      nyelv=0;
      r.magyar();
      repaint();
    }
    public void szlovak(){
      btgyors.setText("Rýchly beh");
      btstart.setToolTipText("Spustí program a ukazuje guľu");
      btstop.setToolTipText("Zastaví program");
      btgyors.setToolTipText("Spustí program bez guľe");
      o.settext("START",0);
      stop.settext("STOP",0);
      metodus.settext("METÓDA",0);
      utasit.settext("INŠTRUKCIE",0);
      feltetel.settext("PODMIENKA",0);
      be.settext("VSTUP",0);
      ki.settext("VÝSTUP",0);
      nyelv=1;
      r.szlovak();
      repaint();
    }
    public void angol(){
      btgyors.setText("Fast run");
      btstart.setToolTipText("Run the program and show the ball");
      btstop.setToolTipText("Stops the program");
      btgyors.setToolTipText("Run the program without ball");
      o.settext("START",0);
      stop.settext("STOP",0);
      metodus.settext("METHOD",0);
      utasit.settext("INSTRUKCION",0);
      feltetel.settext("CONDITION",0);
      be.settext("INPUT",0);
      ki.settext("OUTPUT",0);
      nyelv=2;
      r.angol();
      repaint();
    }
        
    public void kezdmeret(int kezdmx,int kezdmy){
        //String[] nyelves={"METÓDUS","UTASÍTÁS","","","","","",""};
        allfelulet.setLocation(0,0);
       // kezelofelulet.setSize(getWidth(),1000);
        kezelofelulet.setPreferredSize(new Dimension(getWidth(),40));
        kezelofelulet.setMinimumSize(new Dimension(getWidth(),40));
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        allfelulet.setSize((int)screenSize.getWidth(), (int) screenSize.getHeight());
        add(allfelulet);
        allfelulet.setLayout(new BorderLayout());
        allfelulet.setSize(kezdmx,kezdmy);
        allfelulet.add(kezelofelulet,"North");
        allfelulet.add(scr,"Center");
        allfelulet.add(gombok,"East");
        allfelulet.setVisible(true);
         gombok.setLayout(null); 
        int mer = (int) (kezdmy-kezelofelulet.getPreferredSize().getHeight());
        gombok.setPreferredSize(new Dimension(105,mer));
        gombok.setMinimumSize(new Dimension(105,mer));
        gombok.add(o=new Start(0,0));
        gombok.add(stop=new Stop(0,mer/7));
        gombok.add(metodus=new Metodus(0,mer/7*2));
        gombok.add(utasit=new Utasitas(0,mer/7*3));
        gombok.add(be=new Be(0,mer/7*4));
        gombok.add(ki=new Ki(0,mer/7*5));
        gombok.add(feltetel=new Feltetel(0,mer/7*6));
        gombok.setBackground(new Color(172,255,77));
        o.settext("START",0);
        stop.settext("STOP",0);
        metodus.settext("METÓDUS",0);
        utasit.settext("UTASÍTÁS",0);
        feltetel.settext("FELTÉTEL",0);
        be.settext("BE",0);
        ki.settext("KI",0);
        be.addMouseListener(this);
        ki.addMouseListener(this);
        feltetel.addMouseListener(this);
        utasit.addMouseListener(this);
        stop.addMouseListener(this);
        metodus.addMouseListener(this);
        o.addMouseListener(this);
        allfelulet.repaint();
        repaint();
        setVisible(true);
        if(nyelv==0)magyar();
        if(nyelv==1)szlovak();
        if(nyelv==2)angol();
    }
    public void gombokalt(int kezdmy){
        int mer = (int) (kezdmy-kezelofelulet.getPreferredSize().getHeight());
         gombok.setPreferredSize(new Dimension(o.getWidth()+5,mer));
         o.setLocation(0,0);
         stop.setLocation(0,mer/7);
         metodus.setLocation(0,mer/7*2);
         utasit.setLocation(0,mer/7*3);
         be.setLocation(0,mer/7*4);
         ki.setLocation(0,mer/7*5);
         feltetel.setLocation(0,mer/7*6);
       
        
         
    }
    public void meretez(){
        o.meretalit(font, meret);
        stop.meretalit(font, meret);
        metodus.meretalit(font,meret);
        utasit.meretalit(font, meret);
        feltetel.meretalit(font, meret);
        be.meretalit(font, meret);
        ki.meretalit(font, meret);
        r.meretezes(font, meret);
        //gombok.setSize(o.getWidth()+5,gombok.getHeight());
        gombok.setPreferredSize(new Dimension(o.getWidth()+5,gombok.getHeight()));
        //r.begorog();
        torli();
    }
    public void torli(){
        if(s!= null){
            remove(s);
            o.addMouseListener(this);
            s=null;
        }
        if(ujStop!= null){
            remove(ujStop);
            stop.addMouseListener(this);
            ujStop=null;
        }
        if(ujutasitas!= null){
            remove(ujutasitas);
            ujutasitas=null;
        }
        if(ujfeltetel!= null){
            remove(ujfeltetel);
            ujfeltetel=null;
        }
        if(ujbe!= null){
            remove(ujbe);
            ujbe=null;
            
        }
        if(ujki!= null){
             remove(ujki);
            ujki=null;
           
        }
        if(ujmetodus!= null){
             remove(ujmetodus);
            ujmetodus=null;
           
        }
       gombok.repaint();
    }
    public void megnez(){
        if(s!=null && s.getX()+s.getWidth()<gombok.getX() && s.getY()+s.getHeight()>kezelofelulet.getHeight() && volt[0]==false){
           //System.out.println(kezelofelulet.getHeight());
            r.adding(s.getX(),s.getY(),1,scr.getViewport().getViewPosition(),kezelofelulet.getHeight()+30,font,meret);
            remove(s);
            o.removeMouseListener(this);
            o.setenebled(true);
            volt[0]=true;
            //return;
            
        }  
        if(ujStop!=null && ujStop.getX()+ujStop.getWidth()<gombok.getX() && ujStop.getY()+ujStop.getHeight()>kezelofelulet.getHeight()&&  volt[1]==false){

            r.adding(ujStop.getX(),ujStop.getY(),2,scr.getViewport().getViewPosition(),kezelofelulet.getHeight()+30,font,meret);
            remove(ujStop);
            stop.removeMouseListener(this);
            stop.setenebled(true);
            volt[1]=true;
           // return;
        }
        if(ujutasitas!=null && ujutasitas.getX()+ujutasitas.getWidth()<gombok.getX() && ujutasitas.getY()+ujutasitas.getHeight()>kezelofelulet.getHeight() ){
            r.adding(ujutasitas.getX(),ujutasitas.getY(),3,scr.getViewport().getViewPosition(),kezelofelulet.getHeight()+30,font,meret);
            remove(ujutasitas);
            ujutasitas=null;
           // return;
        }
        if(ujutasitas!=null && ujutasitas.getX()+ujutasitas.getWidth()>=gombok.getX() && ujutasitas.getY()+ujutasitas.getHeight()<=kezelofelulet.getHeight() ){
            remove(ujutasitas);
            ujutasitas=null;
            //repaint();
          //  return;
        }
         if(ujfeltetel!=null && ujfeltetel.getX()+ujfeltetel.getWidth()<gombok.getX() && ujfeltetel.getY()+ujfeltetel.getHeight()>kezelofelulet.getHeight() ){
            r.adding(ujfeltetel.getX(),ujfeltetel.getY(),4,scr.getViewport().getViewPosition(),kezelofelulet.getHeight()+30,font,meret);
            remove(ujfeltetel);
            ujfeltetel=null;
            repaint();
           // return;
        }
        if(ujfeltetel!=null && ujfeltetel.getX()+ujfeltetel.getWidth()>=gombok.getX() && ujfeltetel.getY()+ujfeltetel.getHeight()<=kezelofelulet.getHeight() ){
            remove(ujfeltetel);
            ujfeltetel=null;
            repaint();
        }
        if(ujbe!=null && ujbe.getX()+ujbe.getWidth()<gombok.getX() && ujbe.getY()+ujbe.getHeight()>kezelofelulet.getHeight()){
            r.adding(ujbe.getX(),ujbe.getY(),5,scr.getViewport().getViewPosition(),kezelofelulet.getHeight()+30,font,meret);
            remove(ujbe);
            ujbe=null;
          //  return;
        }
        if(ujbe!=null && ujbe.getX()+ujbe.getWidth()>=gombok.getX() && ujbe.getY()+ujbe.getHeight()<=kezelofelulet.getHeight() ){
            remove(ujbe);
            ujbe=null;
          //  repaint();
        }
          if(ujki!=null && ujki.getX()+ujki.getWidth()<gombok.getX() && ujki.getY()+ujki.getHeight()>kezelofelulet.getHeight() ){
           
            r.adding(ujki.getX(),ujki.getY(),6,scr.getViewport().getViewPosition(),kezelofelulet.getHeight()+30,font,meret);
            remove(ujki);
            ujki=null;
           // return;
        }
        if(ujki!=null && ujki.getX()+ujki.getWidth()>=gombok.getX() && ujki.getY()+ujki.getHeight()<=kezelofelulet.getHeight()+30){
            remove(ujki);
            ujki=null;
           // repaint();
        }
         
         if(ujmetodus!=null && ujmetodus.getX()+ujmetodus.getWidth()<gombok.getX() && ujmetodus.getY()+ujmetodus.getHeight()>kezelofelulet.getHeight() ){
           
            r.adding(ujmetodus.getX(),ujmetodus.getY(),7,scr.getViewport().getViewPosition(),kezelofelulet.getHeight()+30,font,meret);
            remove(ujmetodus);
            ujmetodus=null;
           // return;
        }
        if(ujmetodus!=null && ujmetodus.getX()+ujmetodus.getWidth()>=gombok.getX() && ujmetodus.getY()+ujmetodus.getHeight()<=kezelofelulet.getHeight()+30){
            remove(ujmetodus);
            ujmetodus=null;
           // repaint();
        }
        torli();
        
    }
   
    @Override
    public void actionPerformed(ActionEvent e) {
      if(e.getSource()==btstart){
          if(r.engede) r.valt.removeAllElements();
          r.run();
      }
      if(e.getSource()==btstop)  r.allj();
      if(e.getSource()==btgyors){
          r.valt.removeAllElements();
          r.gyorsrun();
      }
        
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
         
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        megnez();
        
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        String[] nyelves={"UTASÍTÁS","FELTÉTEL","BE","KI","METODUS","INŠTRUKCIE","PODMIENKA","VSTUP","VÝSTUP","METÓDA"
                ,"INSTRUKCION","CONDITION","INPUT","OUTPUT","METHOD"};
        if(e.getSource()==o && volt[0]==false){
           s = new Start(gombok.getX()+o.getX(),gombok.getY()+o.getY());
            s.meretalit(font, meret);
           // s = new Start(100,100);
         
           s.addMouseListener(this);
          // s.addMouseListener(r);
           s.settext("START",0);
          
           add(s,0);
           //s.setLocation(1000,1000);
         
           o.removeMouseListener(this);
          
           
        }
        if(e.getSource()==stop && volt[1]==false){
           ujStop = new Stop(gombok.getX()+stop.getX(),gombok.getY()+stop.getY());
           ujStop.meretalit(font, meret);
           ujStop.addMouseListener(this);
           // ujStop.addMouseListener(r);
           ujStop.settext("STOP",0);
           add(ujStop,0);
           stop.removeMouseListener(this);
           
        }
        if(e.getSource()==utasit && ujutasitas==null){
           ujutasitas = new Utasitas(gombok.getX()+utasit.getX(),gombok.getY()+utasit.getY());
           ujutasitas.addMouseListener(this);
            ujutasitas.meretalit(font, meret);
          // ujutasitas.addMouseListener(r);
           ujutasitas.settext(nyelves[5*nyelv],0);
           add(ujutasitas,0);
           
        }
        if(e.getSource()==feltetel && ujfeltetel==null){
            //System.out.println(e.getSource());
           ujfeltetel = new Feltetel(gombok.getX()+feltetel.getX(),gombok.getY()+feltetel.getY());
           ujfeltetel.addMouseListener(this);
            ujfeltetel.meretalit(font, meret);
           //ujfeltetel.addMouseListener(r);
           ujfeltetel.settext(nyelves[5*nyelv+1],0);
           add(ujfeltetel,0);
           
        }
        if(e.getSource()==be && ujbe==null){
           ujbe = new Be(gombok.getX()+be.getX(),gombok.getY()+be.getY());
           ujbe.addMouseListener(this);
            ujbe.meretalit(font, meret);
           //ujbe.addMouseListener(r);
           ujbe.settext(nyelves[5*nyelv+2],0);
           add(ujbe,0);
           
        }
        if(e.getSource()==ki && ujki==null){
           ujki = new Ki(gombok.getX()+ki.getX(),gombok.getY()+ki.getY());
           ujki.addMouseListener(this);
           ujki.meretalit(font, meret);
          // ujki.addMouseListener(r);
           ujki.settext(nyelves[5*nyelv+3],0);
           add(ujki,0);
           
        }
        if(e.getSource()==metodus && ujmetodus==null){
           ujmetodus = new Metodus(gombok.getX()+metodus.getX(),gombok.getY()+metodus.getY());
           ujmetodus.addMouseListener(this);
           ujmetodus.meretalit(font, meret);
          // ujki.addMouseListener(r);
           ujmetodus.settext(nyelves[5*nyelv+4],0);
           add(ujmetodus,0);
           
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }   
}
