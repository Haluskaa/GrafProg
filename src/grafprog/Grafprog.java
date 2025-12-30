/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package grafprog;

import java.awt.AWTEvent;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.HeadlessException;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileFilter;
import javax.help.*;
import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author apa
 */

class SzamJTextField extends JTextField{
   public SzamJTextField(int columns){
      super(columns);
      enableEvents(AWTEvent.KEY_EVENT_MASK);
   }
   @Override
   public void processKeyEvent(KeyEvent e){
     if (e.getID() == KeyEvent.KEY_TYPED){
       char c =e.getKeyChar();
       if ((c < '0' || c >'9') & (c != KeyEvent.VK_BACK_SPACE)) e.consume();
     }
     super.processKeyEvent(e);
   }
}
class Filter extends FileFilter{

    @Override
    public boolean accept(File f) {
        return f.getName().toUpperCase().endsWith(".GPR");
    }

    @Override
    public String getDescription() {
        return "GrafProg fájlok.";
    }
    
}
class Ablak extends JFrame{
     
       
     Ablak(){
          setUndecorated(true);
          Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
          double width = screenSize.getWidth();
          double height = screenSize.getHeight();
          setContentPane(new DrawPane());
          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          setSize(200,200);
          setLocation((int)width/2-100,(int)height/2-100);
          //setDefaultLookAndFeelDecorated(false);
          setVisible(true);
          
          
         
     }
     class DrawPane extends JPanel{
        @Override
        public void paintComponent(Graphics g){
            Image img = null;
       try {
         img = ImageIO.read(new File("GRAFPROGlogo.jpg"));
     } catch (IOException ex) {
         Logger.getLogger(Grafprog.class.getName()).log(Level.SEVERE, null, ex);
     }
          //draw on g here e.g.
           g.drawImage(img,0,0,getWidth(),getHeight(),null);
         }
     }
     
}
public class Grafprog extends JFrame implements ActionListener,Serializable,WindowListener,ItemListener{
 int i=1,meretobj=0,betmer=12;
 Container cp = getContentPane();
 JMenuBar jb;
 Vector metodusos= new Vector();
 static final long serialVersionUID = 42L;
 JComboBox metodusok=new JComboBox();
 JCheckBoxMenuItem csrendez= new JCheckBoxMenuItem("Rendezés"),kovet=new JCheckBoxMenuItem("Követés");
 JMenuItem nyit= new JMenuItem("Megnyitás"),ment=new JMenuItem("Mentés"),
         kilep = new JMenuItem("Kilépés"), export=new JMenuItem("Export"),utvonalbeal=new JMenuItem("Útvonal")
         ,menuhelp = new JMenuItem("Segítség"),uj =new JMenuItem("Új program"),ujmetodus =new JMenuItem("Új metódus"),nevjegy = new JMenuItem("Névjegy")
         ,nyom = new JMenuItem("Nyomtatás"),oldalbe=new JMenuItem("Oldal"), meret=new JMenuItem("Méret"),magyar=new JMenuItem("Magyar"),szlovak=new JMenuItem("Slovenský"),angol=new JMenuItem("English");
 File be,ki,exment=new File("C:\\"),java,hovamentett;
 Felulet fo =new Felulet();
 JButton ok= new JButton("OK"),alapertel = new JButton("Alapértelmezett");
 JLabel nagysag= new JLabel("Elemek nagysága");
 JLabel betu= new JLabel("Betű mérete");
 SzamJTextField szj1 = new SzamJTextField(10);
 SzamJTextField szj2 = new SzamJTextField(10);
 JFrame Meretes = new JFrame();
 Vector metodusokv=new Vector();
 Vector valtok=new Vector();
 Vector szoveg=new Vector();
 int nyelv=0;
    Grafprog(String utvonal){
        
        Image img = null;
       try {
         img = ImageIO.read(new File("GRAFPROGlogo.jpg"));
     } catch (IOException ex) {
         Logger.getLogger(Grafprog.class.getName()).log(Level.SEVERE, null, ex);
     }
       Ablak a =new Ablak();
       a.setVisible(true);
       metodusos.add("Program();");
       metodusok=new JComboBox(metodusos);
       Meretes.setLayout(new GridLayout(3,2,0,0));
       Meretes.add(nagysag);
       Meretes.add(szj1);
       Meretes.add(betu);
       Meretes.add(szj2);
       Meretes.add(ok);
       Meretes.add(alapertel);
       Meretes.setDefaultCloseOperation(HIDE_ON_CLOSE);
       Meretes.pack();
       setTitle("Nevtelen.gpr - GRAFIKUS PROGRAMOZÁS");
       setExtendedState(JFrame.MAXIMIZED_BOTH);
       setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
       
      // java.net.URL url = ClassLoader.getSystemResource("GRAFPROGlogo.jpg");
     
       setIconImage(img);
       pack();
       //show();
       
      
       //setResizable(false);
       addWindowListener(this);
      
       
      
        
       
       
       cp.add(fo);
       //fo.kezdmeret(cp.getComponent(0).getWidth(),cp.getComponent(0).getHeight());
       //setExtendedState(JFrame.MAXIMIZED_BOTH);
       //show();
       fo.kezdmeret(cp.getComponent(0).getWidth(),cp.getComponent(0).getHeight());
       //show();
       metodusokv.add(fo);
       fo.r.metodusnevek=metodusos;
       fo.r.metodusok=metodusokv;
       a.setVisible(false);
       
       magyar();
       ujpromet();
       if(!utvonal.equals("")){
          // utvonal=utvonal.replace("\\","\\\\");
          // System.out.println(utvonal);
           betoltesketo(new File(utvonal));
       }
      // betoltesketo(new File("C:\\proba.gpr"));
       
      
    }
    public void help(){
         HelpSet hs = null;
       HelpBroker hb = null;
       try {
        hs = new HelpSet(null, new URL("file:help\\MergeHelp.hs"));
        hb = hs.createHelpBroker();
       } catch (MalformedURLException | HelpSetException | HeadlessException ee) {
           
       }
         try{
       menuhelp.addActionListener(
       new CSH.DisplayHelpFromSource(hb) );
       } catch(NullPointerException ex ){
           
       }
    }
    public void listenerek(){
        magyar.addActionListener(this);
       szlovak.addActionListener(this);
       angol.addActionListener(this);
       uj.addActionListener(this);
       utvonalbeal.addActionListener(this);
       kovet.addActionListener(this);
       ujmetodus.addActionListener(this);
       nyit.addActionListener(this);
       ment.addActionListener(this);
       kilep.addActionListener(this);
       nyom.addActionListener(this);
       export.addActionListener(this);
       oldalbe.addActionListener(this);
       nevjegy.addActionListener(this);
       csrendez.addActionListener(this);
       meret.addActionListener(this);
       ok.addActionListener(this);
       alapertel.addActionListener(this);
       metodusok.addItemListener(this);
    }
    public void magyar(){
       nyelv=0;
       setTitle(getTitle().substring(0,getTitle().indexOf(" "))+" - GRAFIKUS PROGRAMOZÁS");
       alapertel.setText("Alapértelmezett");
       nagysag.setText("Elemek nagysága");
       betu.setText("Betű mérete");
       csrendez= new JCheckBoxMenuItem("Rendezés");
       kovet=new JCheckBoxMenuItem("Követés");
       nyit= new JMenuItem("Megnyitás");
       ment=new JMenuItem("Mentés");
       kilep = new JMenuItem("Kilépés");
       export=new JMenuItem("Export");
       utvonalbeal=new JMenuItem("Útvonal");
       menuhelp = new JMenuItem("Segítség");
       uj =new JMenuItem("Új program");
       ujmetodus =new JMenuItem("Új metódus");
       nevjegy = new JMenuItem("Névjegy");
       nyom = new JMenuItem("Nyomtatás");
       oldalbe=new JMenuItem("Oldal");
       meret=new JMenuItem("Méret");
       magyar=new JMenuItem("Magyar");
       szlovak=new JMenuItem("Slovenčina");
       angol=new JMenuItem("English");
       JMenu file;
       setJMenuBar(jb = new JMenuBar());
       jb.setLayout(new FlowLayout(0));
       jb.add(file =new JMenu("Fájl"));
       file.add(uj);
       file.add(ujmetodus);
       file.add(nyit);
       file.add(ment);
       file.add(export);
       
       JMenu nyomtatas  =new JMenu("Nyomtatás");
       nyomtatas.add(oldalbe);
       nyomtatas.add(nyom);
       file.add(nyomtatas);
       file.add(kilep);
       JMenu bealit;
       jb.add(bealit= new JMenu("Beállítások"));
       JMenu rendez = new JMenu("Rendezés");
       JMenu nyelv=new JMenu("Nyelv");
       nyelv.add(magyar);
       nyelv.add(szlovak);
       nyelv.add(angol);
       rendez.add(csrendez);
       bealit.add(rendez);
       bealit.add(nyelv);
       bealit.add(kovet);
       bealit.add(meret);
       bealit.add(utvonalbeal);
       
       //eszkoz.add(metodusok);
       JMenu help = new JMenu("Súgó");
       jb.add(help);
       help.add(menuhelp);
       help.add(nevjegy);
       jb.add(metodusok);
       listenerek();
       show();
       fo.magyar();
       help();
        
    }
    
    public void szlovak(){
        nyelv=1;
        setTitle(getTitle().substring(0,getTitle().indexOf(" "))+" - GRAFICKÉ PROGRAMOVANIE");
        alapertel.setText("Východiskové");
       nagysag.setText("Velkosť objekty");
       betu.setText("Velkosť písma");
       csrendez= new JCheckBoxMenuItem("Usporiadať");
       kovet=new JCheckBoxMenuItem("Sledovanie");
       nyit= new JMenuItem("Otvoriť");
       ment=new JMenuItem("Uložiť");
       kilep = new JMenuItem("Zavriť");
       export=new JMenuItem("Export");
       utvonalbeal=new JMenuItem("Trasa");
       menuhelp = new JMenuItem("Pomoc");
       uj =new JMenuItem("Nový program");
       ujmetodus =new JMenuItem("Nova metóda");
       nevjegy = new JMenuItem("Vizitka");
       nyom = new JMenuItem("Tlač");
       oldalbe=new JMenuItem("Strana");
       meret=new JMenuItem("Velkosť");
       magyar=new JMenuItem("Magyar");
       szlovak=new JMenuItem("Slovenčina");
       angol=new JMenuItem("English");
       JMenu file;
       setJMenuBar(jb = new JMenuBar());
       jb.setLayout(new FlowLayout(0));
       jb.add(file =new JMenu("Súbor"));
       file.add(uj);
       file.add(ujmetodus);
       file.add(nyit);
       file.add(ment);
       file.add(export);
       
       JMenu nyomtatas  =new JMenu("Tisk");
       nyomtatas.add(oldalbe);
       nyomtatas.add(nyom);
       file.add(nyomtatas);
       file.add(kilep);
       JMenu bealit;
       jb.add(bealit= new JMenu("Nastavenie"));
       JMenu rendez = new JMenu("Usporiadať");
       JMenu nyelv=new JMenu("Jazyk");
       nyelv.add(magyar);
       nyelv.add(szlovak);
       nyelv.add(angol);
       rendez.add(csrendez);
       bealit.add(rendez);
       bealit.add(nyelv);
       bealit.add(kovet);
       bealit.add(meret);
       bealit.add(utvonalbeal);
       
       //eszkoz.add(metodusok);
       JMenu help = new JMenu("Pomoc");
       jb.add(help);
       help.add(menuhelp);
       help.add(nevjegy);
       jb.add(metodusok);
       listenerek();
       show();
       fo.szlovak();
       help();
    }
    public void angol(){
       nyelv=2;
       setTitle(getTitle().substring(0,getTitle().indexOf(" "))+" - GRAPHICS PROGRAMING");
       alapertel.setText("Default");
       nagysag.setText("Size of Objects");
       betu.setText("Font size");
       csrendez= new JCheckBoxMenuItem("Sort");
       kovet=new JCheckBoxMenuItem("Folowing");
       nyit= new JMenuItem("Open");
       ment=new JMenuItem("Save");
       kilep = new JMenuItem("Exit");
       export=new JMenuItem("Export");
       utvonalbeal=new JMenuItem("Path");
       menuhelp = new JMenuItem("Help");
       uj =new JMenuItem("New program");
       ujmetodus =new JMenuItem("New method");
       nevjegy = new JMenuItem("Visiting card");
       nyom = new JMenuItem("Path");
       oldalbe=new JMenuItem("Page");
       meret=new JMenuItem("Size");
       magyar=new JMenuItem("Magyar");
       szlovak=new JMenuItem("Slovenčina");
       angol=new JMenuItem("English");
       JMenu file;
       setJMenuBar(jb = new JMenuBar());
       jb.setLayout(new FlowLayout(0));
       jb.add(file =new JMenu("File"));
       file.add(uj);
       file.add(ujmetodus);
       file.add(nyit);
       file.add(ment);
       file.add(export);
       
       JMenu nyomtatas  =new JMenu("Print");
       nyomtatas.add(oldalbe);
       nyomtatas.add(nyom);
       file.add(nyomtatas);
       file.add(kilep);
       JMenu bealit;
       jb.add(bealit= new JMenu("Settings"));
       JMenu rendez = new JMenu("Sorting");
       JMenu nyelv=new JMenu("Language");
       nyelv.add(magyar);
       nyelv.add(szlovak);
       nyelv.add(angol);
       rendez.add(csrendez);
       bealit.add(rendez);
       bealit.add(nyelv);
       bealit.add(kovet);
       bealit.add(meret);
       bealit.add(utvonalbeal);
       
       //eszkoz.add(metodusok);
       JMenu help = new JMenu("Help");
       jb.add(help);
       help.add(menuhelp);
       help.add(nevjegy);
       jb.add(metodusok);
       listenerek();
       show();
       fo.angol();
       help();
    }
    public void tolt(File file){
        int ablakx=getWidth();
        int ablaky=getHeight();
        int feluletx=fo.getWidth();
        int felulety=fo.getHeight();
        int rajzx=fo.r.getWidth();
        int rajzy=fo.r.getHeight();
        int allx=fo.allfelulet.getWidth();
        int ally=fo.allfelulet.getHeight();
        int child=cp.getComponent(0).getHeight();
      
        //System.out.println(ally);
     try { 
         try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
             cp.remove(fo);
             repaint();
             try {
                 metodusos  = (Vector) in.readObject();
                 metodusokv = (Vector) in.readObject();
                 /*fo =(Felulet) metodusokv.elementAt(0);
                 cp.add(fo);*/
                 metodusok=new JComboBox(metodusos);
                 metodusok.setSelectedIndex(0);
                 i=metodusos.size();
                 jb.remove(3);
                 jb.add(metodusok);
                 // metodusok.addInputMethodListener(this);
                 metodusok.addItemListener(this);
                 repaint();
                
             } catch (ClassNotFoundException exc) {
                 Logger.getLogger(Grafprog.class.getName()).log(Level.SEVERE, null, exc);
             }
         }
     } catch (IOException ex) {
        Logger.getLogger(Grafprog.class.getName()).log(Level.SEVERE, null, ex);
     }
     setSize(ablakx,ablaky);
     /*fo.setSize(feluletx,felulety);
     fo.allfelulet.setSize(allx,ally);
     //fo.gombok.setSize(gombx,gomby);
     fo.gombokalt(cp.getComponent(0).getHeight());
     fo.r.setSize(rajzx,rajzy);
     fo.r.begorog();
     Felulet fel;*/
     for (int o=0;o<metodusokv.size();o++){
       cp.remove(fo);
       fo=(Felulet)metodusokv.elementAt(o);
       fo.setSize(feluletx,felulety);
       fo.allfelulet.setSize(allx,ally);
     //fo.gombok.setSize(gombx,gomby);
       fo.gombokalt(child);
       fo.r.setSize(rajzx,rajzy);
       fo.r.begorog();
       cp.add(fo);
       if(csrendez.getState()){
              fo.r.rendezes=true;
            }else{
               fo.r.rendezes=false; 
            }
       show();
       repaint();
     }
     cp.remove(fo);
     fo=(Felulet) metodusokv.elementAt(0);
     cp.add(fo);
     repaint();
     
      
     show();
     setTitle(file.getName()+" - GRAFIKUS PROGRAMOZÁS");
    }
    public void betoltes(){
        JFileChooser jf;
      if (be!=null){
       jf = new JFileChooser(be);
      }else{
        jf = new JFileChooser();
      }  
      
        /* jf.setApproveButtonText("Mentés");
         jf.setApproveButtonToolTipText("Mentés");
         jf.setDialogTitle("Mentés");
         UIManager.put("FileChooser.cancelButtonText", "Cancel");
         SwingUtilities.updateComponentTreeUI(jf);*/
         jf.setFileFilter(new Filter());
       if( jf.showOpenDialog(this)==JFileChooser.APPROVE_OPTION){
//          tolt(jf.getSelectedFile());
          betoltesketo(jf.getSelectedFile());
       }
       be=jf.getCurrentDirectory();
       
    }
    public void elment(File file){
     ObjectOutputStream out = null;
     try {
         out = new ObjectOutputStream(new FileOutputStream(file));
         out.writeObject(metodusos);
         out.writeObject(metodusokv);
     } catch (IOException ex) {
         Logger.getLogger(Grafprog.class.getName()).log(Level.SEVERE, null, ex);
     } finally {
         try {
             out.close();
         } catch (IOException exc) {
             Logger.getLogger(Grafprog.class.getName()).log(Level.SEVERE, null, exc);
         }
     }
        
    }
    public static String replaceLast(String text, String regex, String replacement) {
        return text.replaceFirst("(?s)"+regex+"(?!.*?"+regex+")", replacement);
    }
    public static String insert(String bag, String marble, int index) {
        String bagBegin = bag.substring(0,index);
        String bagEnd = bag.substring(index);
    return bagBegin + marble + bagEnd;
}
    public String tombintelo(String be){
        String seged=be.trim();
        int m=0;
        if (seged.startsWith("long[]")){
            m=6;
        }
        while(seged.indexOf("[",m)>-1){
            m=seged.indexOf("[",m);
            seged=insert(seged,"(int)(",m+1);
            seged=insert(seged,")",seged.indexOf("]",m));           
            m++;
        }
        return seged;
    }
    public boolean exportal(int hanyadik){
          if(hanyadik == -1)return false;
          Alakzatok a =(Alakzatok) fo.r.v.elementAt(hanyadik);
          if(a instanceof Stop)return false;
          if(a instanceof Start){exportal(a.hova); return false;}
          
          if (a instanceof Feltetel){
              Feltetel f=(Feltetel) a;
              if(f.volt){
                 szoveg.add("continue "+f.getKod()+";");
                 return true;
              } else {
                f.volt=true;
                f.setKod("F"+String.valueOf(hanyadik));
                szoveg.add("F"+String.valueOf(hanyadik)+": do { ");
                szoveg.add(tombintelo(f.getList(0))+"{");
                boolean egy = exportal(f.hova);
                szoveg.add("} else {");
                boolean ketto =exportal(f.hovakell);
                szoveg.add("}");
                
                if(egy==false || ketto==false){
                    szoveg.add("if(true) { break F"+String.valueOf(hanyadik)+"; }");
                }
                szoveg.add(" }while(true);");
                if(egy==true && ketto==true) return true;
                return false;

              }
              /*boolean h=false;
              if(hanyadik==feltet){
                  szoveg=replaceLast(szoveg,"if","while");
                  szoveg+="}";
                  exportal(f.hovakell,hanyadik);
                  return true;
              }else{
              szoveg+=f.getList(0)+"{";
              h=exportal(f.hova,hanyadik);
              if (!h){
              szoveg+="} else {";
              exportal(f.hovakell,hanyadik);
              szoveg+="}";
              }
              }*/
          }else{
              if(a instanceof Ki){
                for(int j=0;j<a.getListlength()-1;j++){
                 String lista=a.getList(j);
                 String szov =lista.substring(lista.indexOf('(')+1,lista.indexOf(')'));
                 szoveg.add("JOptionPane.showMessageDialog(null,"+tombintelo(szov)+");");
                } 
              } else{
               if (a instanceof Be){
                 for(int j=0;j<a.getListlength()-1;j++){  
                 String lista=a.getList(j);
                 String[] parts =lista.split(" ");
                 String iromany='"'+parts[0]+'"';
                 if ("long".equals(parts[0])){
                    szoveg.add(parts[0]+" "+parts[1]+" = "+"Long.parseLong(JOptionPane.showInputDialog(null,"+iromany+"));");
                    continue;
                 }
                 if ("String".equals(parts[0])){
                    szoveg.add(parts[0]+" "+parts[1]+" = "+"JOptionPane.showInputDialog(null,"+iromany+");"); 
                    continue;
                 }
                 if ("double".equals(parts[0])){
                    szoveg.add(parts[0]+" "+parts[1]+" = "+"Double.parseDouble(JOptionPane.showInputDialog(null,"+iromany+"));"); 
                    continue;
                 }
                 if ("boolean".equals(parts[0])){
                    szoveg.add(parts[0]+" "+parts[1]+" = "+"Boolean.parseBoolean(JOptionPane.showInputDialog(null,"+iromany+"));"); 
                    continue;
                 }
                 
                 for(int k=0;k<valtok.size();k++){
                               Valtozok val=(Valtozok) valtok.elementAt(k);
                                  // System.out.println(val.getNev());
                                  // System.out.println(parts[0]);
                               if(parts[0].equals(val.getNev())){
                                   
                                   if(val instanceof Szam){
                                     szoveg.add(parts[0]+" = "+"Long.parseLong(JOptionPane.showInputDialog(null,"+iromany+"));"); 
                                     
                                   }
                                   if(val instanceof Szoveg){
                                     szoveg.add(parts[0]+" = "+"JOptionPane.showInputDialog(null,"+iromany+");"); 

                                   }
                                     if(val instanceof Hi){
                                     szoveg.add(parts[0]+" = "+"Boolean.parseBoolean(JOptionPane.showInputDialog(null,"+iromany+"));"); 

                                       
                                   }
                                      if(val instanceof Pontos){
                                    szoveg.add(parts[0]+" = "+"Double.parseDouble(JOptionPane.showInputDialog(null,"+iromany+"));"); 
  
                                   }
                               }
                      
                 }  
                 }
               } else{ 
                   if(a instanceof Utasitas){
                       for(int j=0;j<a.getListlength();j++){
                           String be=tombintelo(a.getList(j));
                           if("".equals(be))continue;
                           String[] parts=be.split(" ");
                           //System.out.println(be);
                           
                           //System.out.println(parts[0]);
                           int hol=be.indexOf("=")+1;
                           int hol2=be.indexOf(";")-1;
                           
                           if ("long[]".equals(parts[0])){
                               if(be.indexOf("[", hol)>-1) be=insert(be,"new long",hol);
                               TombSzam s=new TombSzam(parts[1],1);
                               valtok.add(s);
                               szoveg.add(be);
                               continue;
                           }
                           if ("String[]".equals(parts[0])){
                              if(be.indexOf("[", hol)>-1)be=insert(be,"new String",hol);
                              TombSzoveg s=new TombSzoveg(1,parts[1]);
                               valtok.add(s);
                               szoveg.add(be);
                              continue;
                           }
                           
                           if ("boolean[]".equals(parts[0])){
                               if(be.indexOf("[", hol)>-1)be=insert(be,"new boolean",hol);
                               TombHi s=new TombHi(1,parts[1]);
                               valtok.add(s);
                               szoveg.add(be);
                               continue;
                           }
                           if ("double[]".equals(parts[0])){
                                if(be.indexOf("[", hol)>-1)be=insert(be,"new double",hol);
                                TombPontos s=new TombPontos(1,parts[1]);
                                valtok.add(s);
                                szoveg.add(be);
                                continue; 
                           }
                           
                           if ("long".equals(parts[0])){
                               be=insert(be,"(long)(",hol);
                               hol2=be.indexOf(";")-1;
                               be=insert(be,")",hol2);
                               //System.out.println(be);
                               Szam s=new Szam(parts[1],0);
                               valtok.add(s);
                               szoveg.add(be);
                               continue;
                           }
                           if ("String".equals(parts[0])){
                              be=insert(be,"String.valueOf(",hol);
                              hol2=be.indexOf(";")-1;
                              be=insert(be,")",hol2);
                              Szoveg s=new Szoveg(parts[1],"");
                               valtok.add(s);
                              szoveg.add(be);
                              continue;
                           }
                           if ("boolean".equals(parts[0])){
                               be=insert(be,"(boolean)(",hol);
                               hol2=be.indexOf(";")-1;
                               be=insert(be,")",hol2);
                               Hi s=new Hi(parts[1],false);
                               valtok.add(s);
                               szoveg.add(be);
                               continue;
                           }
                           if ("double".equals(parts[0])){
                                be=insert(be,"(double)(",hol);
                                hol2=be.indexOf(";")-1;
                                be=insert(be,")",hol2);
                                Pontos s=new Pontos(parts[1],0);
                                valtok.add(s);
                                szoveg.add(be);
                                continue;
                           }
                             //System.out.println(valtok.size());
                           for(int k=0;k<valtok.size();k++){
                               Valtozok val=(Valtozok) valtok.elementAt(k);
                                  // System.out.println(val.getNev());
                                  // System.out.println(parts[0]);
                               if(parts[0].equals(val.getNev())){
                                   
                                   if(val instanceof Szam){
                                      be=insert(be,"(long)(",hol);
                                      hol2=be.indexOf(";")-1;
                                      be=insert(be,")",hol2);
                                   }
                                   if(val instanceof Szoveg){
                                       be=insert(be,"String.valueOf(",hol);
                                       hol2=be.indexOf(";")-1;
                                       be=insert(be,")",hol2);
                                   }
                                     if(val instanceof Hi){
                                       be=insert(be,"(boolean)(",hol);
                                       hol2=be.indexOf(";")-1;
                                        be=insert(be,")",hol2);
                                       
                                   }
                                      if(val instanceof Pontos){
                                       be=insert(be,"(double)(",hol);
                                       hol2=be.indexOf(";")-1;
                                       be=insert(be,")",hol2);
                                   }
                                      szoveg.add(be);
                                      break;
                               }
                               if (parts[0].indexOf("[")<0) continue;
                               if(parts[0].substring(0,parts[0].indexOf("[")).equals(val.getNev())){
                                   
                                   if(val instanceof TombSzam){
                                      be=insert(be,"(long)(",hol);
                                      hol2=be.indexOf(";")-1;
                                      be=insert(be,")",hol2);
                                   }
                                    if(val instanceof TombSzoveg){
                                       be=insert(be,"String.valueOf(",hol);
                                       hol2=be.indexOf(";")-1;
                                       be=insert(be,")",hol2);
                                   }
                                     if(val instanceof TombHi){
                                       be=insert(be,"(boolean)(",hol);
                                       hol2=be.indexOf(";")-1;
                                        be=insert(be,")",hol2);
                                   }
                                      if(val instanceof TombPontos){
                                       be=insert(be,"(double)(",hol);
                                       hol2=be.indexOf(";")-1;
                                       be=insert(be,")",hol2);
                                   }  
                                      szoveg.add(be);

                                      break;
                               }
                           }
                       }
                   } else{
                for(int j=0;j<a.getListlength();j++){
                   szoveg.add(tombintelo(a.getList(j)));
                }
              }
             }
          }
           return exportal(a.hova); 
          }
          
     //return false;
          
         
    }
    public void ujmeti(){
        String[] nyelves={"A metódus neve:","Név","Názov metódy","Názov","The Method Name","Name"};
        String b=JOptionPane.showInputDialog(this,nyelves[2*nyelv],nyelves[2*nyelv+1],3);
        if(b!=null){
        metodusos.add(b+"();");
        metodusok=new JComboBox(metodusos);
        metodusok.setSelectedIndex(i);
        jb.remove(3);
        jb.add(metodusok);
        // metodusok.addInputMethodListener(this);
        metodusok.addItemListener(this);
        i++;
        ujpromet();
        }
    }
    public void utvonalset(){
        JFileChooser jf=new JFileChooser(exment);
         jf.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
         if(jf.showSaveDialog(this)==JFileChooser.APPROVE_OPTION){
         exment= jf.getSelectedFile();
         }
    
    }
    public void metodusvalaszto(int j){
       cp.remove(fo);
       fo = (Felulet) metodusokv.elementAt(j);
       if(kovet.getState()==true)fo.r.kovetni=true;
       if(kovet.getState()==false)fo.r.kovetni=false;
       cp.add(fo);
       repaint();
     
    }
        
    public void mentes(){
        String[] nyelves={"Nincs kivalásztva fájl","Hiba","Már létezik ilyen fájl.Felülírja?","Van ilyen fájl"," - GRAFIKUS PROGRAMOZÁS"
        ,"Nie je vybraný súbor","Chyba","Ten súbor už existuje.Prepisuje?","Je taký súbor"," - GRAFICKÉ PROGRAMOVANIE"
        ,"Not selected file","Error","File is already exsist.Overwrite?","File is exsist"," - GRAPHICS PROGRAMING"};
       File mentes = null;
       JFileChooser jf;
       if(ki!=null){
         jf = new JFileChooser(ki);
       }else{
         jf = new JFileChooser(); 
       }
       jf.setSelectedFile(new File(".gpr"));
       if(jf.showSaveDialog(this)==JFileChooser.APPROVE_OPTION){
       mentes = jf.getSelectedFile();
       if(".GPR".equals(mentes.getName().toUpperCase())){
          JOptionPane.showMessageDialog(this,nyelves[5*nyelv],nyelves[5*nyelv+1],0);
          mentes();
       }
       for (File file : jf.getCurrentDirectory().listFiles()) {
         if (file.getName().toUpperCase() == null ? mentes.getName().toUpperCase() == null : file.getName().toUpperCase().equals(mentes.getName().toUpperCase())) {
           int yn = JOptionPane.showConfirmDialog(this,nyelves[5*nyelv+2],nyelves[5*nyelv+3],0);
           if (yn!=0){
             mentes();
           }else{
             mentes.delete();
           }
         }
      }
       //elment(mentes);  
       mentesketo(mentes);
       setTitle(mentes.getName()+nyelves[5*nyelv+4]);
      }
       ki=jf.getCurrentDirectory();
   }
    public void ikonizalas(int h){
        fo.r.jb.setState(h);
        fo.r.ico(h);
        fo.r.kezelo.setVisible(false);
    }
    public void ujpromet(){
       cp.remove(fo);
       repaint();
       fo = new Felulet();
       cp.add(fo);
       repaint();
       show();
       fo.kezdmeret(cp.getComponent(0).getWidth(),cp.getComponent(0).getHeight());
       
       show();
       metodusokv.add(fo);
       fo.r.metodusnevek=metodusos;
       //System.out.println(fo.r.metodusnevek);
       fo.r.metodusok=metodusokv;
       fo.meret=meretobj;
       fo.font=new Font("Times New Roman", Font.BOLD, betmer);
       fo.meretez();
       if(kovet.getState()==true)fo.r.kovetni=true;
       if(kovet.getState()==false)fo.r.kovetni=false;
       if(csrendez.getState()){
              fo.r.rendezes=true;
              fo.r.berendez();
            }else{
              fo.r.rendezes=false;  
            }
       frissit();
       if(nyelv==0)magyar();
       if(nyelv==1)szlovak();
       if(nyelv==2)angol();
    }
    public void frissit(){
       Felulet alfel;
       for (int j=0;j<metodusokv.size()-1;j++){
           alfel=(Felulet) metodusokv.elementAt(j);
           if(kovet.getState()==true)alfel.r.kovetni=true;
           if(kovet.getState()==false)alfel.r.kovetni=false;
           for (int k=0;k<alfel.r.v.size();k++){
             Alakzatok a=(Alakzatok)alfel.r.v.elementAt(k);
             if (a instanceof Metodus){
                 Metodus m=(Metodus) a ;
                 m.bef.remove(0);
                 m.jc= new JComboBox(metodusos);
                 m.bef.add(m.jc,0);
             }
           }
       }  
    }
   private void betoltesketo(File f){
        hovamentett=f;
        int ablakx=getWidth();
        int ablaky=getHeight();
        int feluletx=fo.getWidth();
        int felulety=fo.getHeight();
        int rajzx=fo.r.getWidth();
        int rajzy=fo.r.getHeight();
        int allx=fo.allfelulet.getWidth();
        int ally=fo.allfelulet.getHeight();
        int child=cp.getComponent(0).getHeight();
        int childkto=cp.getComponent(0).getWidth();
       // cp.remove(fo);
        BufferedReader br = null;
        int meretes=fo.meret;
        Font fontos=fo.font;
        String sCurrentLine;
       
        try {
            metodusokv.removeAllElements();
            metodusos.removeAllElements();
            br = new BufferedReader(new FileReader(f));
            while((sCurrentLine=br.readLine())!=null){
                
                metodusos.add(sCurrentLine);
                cp.remove(fo);
                repaint();
                fo=new Felulet();
                cp.add(fo);
                show();
                fo.kezdmeret(cp.getComponent(0).getWidth(),cp.getComponent(0).getHeight());
       // show();
                metodusokv.add(fo);
                fo.r.metodusnevek=metodusos;
                fo.r.metodusok=metodusokv;
                sCurrentLine=br.readLine();
                fo.r.dik=Integer.parseInt(sCurrentLine);
                sCurrentLine=br.readLine();
                String[] parts =sCurrentLine.split(" ");
                fo.r.honan.addAll(Arrays.asList(parts));
                sCurrentLine=br.readLine();
                parts =sCurrentLine.split(" ");
                fo.r.hova.addAll(Arrays.asList(parts));
                sCurrentLine=br.readLine();
                parts =sCurrentLine.split(" ");
                fo.r.c.addAll(Arrays.asList(parts));
                
		while (!"-".equals(sCurrentLine = br.readLine())) {
			   parts =sCurrentLine.split(" ");
                     if("0".equals(parts[0])){
                         fo.r.v.add(new Stop(0,0));
                     }      
                     if("1".equals(parts[0])){
                         Start start=new Start(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]));
                         start.setHova(Integer.parseInt(parts[3]));
                         start.meret=meretes;
                         start.font=fontos;
                         start.settext("Start",0);
                         fo.r.v.add(start);
                         fo.r.add(start);
                         start.addMouseListener(fo.r);
                         start.addMouseMotionListener(fo.r);
                         fo.o.removeMouseListener(fo);
                         fo.o.setenebled(true);
                         fo.volt[0]=true;
                     }
                     if("2".equals(parts[0])){
                         Stop stop=new Stop(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]));
                         stop.meret=meretes;
                         stop.font=fontos;
                         stop.settext("Stop",0);
                         fo.r.v.add(stop);
                         fo.r.add(stop);
                         stop.addMouseListener(fo.r);
                         stop.addMouseMotionListener(fo.r);
                         fo.stop.removeMouseListener(fo);
                         fo.stop.setenebled(true);
                         fo.volt[1]=true;
                     }
                      if("3".equals(parts[0])){
                         Metodus metod=new Metodus(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]));
                         metod.setHova(Integer.parseInt(parts[3]));
                         metod.meret=meretes;
                         metod.font=fontos;
                         String n="";
                         metod.mdkod.removeAllElements();
                         for(int l=4;l<parts.length;l++){
                             n+=parts[l]+" ";
                         }
                         parts=n.split(";");
                         for(int l=0;l<parts.length-1;l++){
                             metod.mdkod.addElement((parts[l]+";").trim());
                             metod.settext(parts[0],0);
                         }
                         metod.mdkod.addElement("");
                         fo.r.v.add(metod);
                         fo.r.add(metod);
                         metod.addMouseListener(fo.r);
                         metod.addMouseMotionListener(fo.r);
                     } 
                     if("4".equals(parts[0])){
                         Utasitas ut=new Utasitas(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]));
                         ut.setHova(Integer.parseInt(parts[3]));
                         ut.meret=meretes;
                         ut.font=fontos;
                         if("0".equals(parts[4])){
                             ut.szinegy=new Color(0,0,0,0);
                             ut.szinketo=new Color(0,0,0,0);
                             ut.repaint();
                         }else{
                             ut.szinegy = new Color(2,114,213);
                             ut.szinketo = new Color(83,189,255);
                             ut.repaint();
                         }
                         String n="";
                         ut.mdkod.removeAllElements();
                         
                         for(int l=5;l<parts.length;l++){
                             n+=parts[l]+" ";
                         }
                         parts=n.split(";");
                         String[] part;
                         for(int l=0;l<parts.length-1;l++){
                             part=((parts[l]).trim()).split(" ");
                             if(!"long".equals(part[0]) && !"double".equals(part[0]) && !"String".equals(part[0]) && !"boolean".equals(part[0]) && !"long[]".equals(part[0]) && !"double[]".equals(part[0]) && !"String[]".equals(part[0]) && !"boolean[]".equals(part[0]) ){
                                 ut.mdkod.addElement(" "+(parts[l]+";").trim());
                             }else{
                                 ut.mdkod.addElement((parts[l]+";").trim());

                             }
                          
                             
                         }
                         
                         if(parts[0].contains("long") || parts[0].contains("double") || parts[0].contains("String") || parts[0].contains("boolean")){
                             ut.settext(parts[0].substring(parts[0].indexOf(" "),parts[0].length()),0);
                         }else{
                           ut.settext(parts[0],0);
                         }
                         ut.mdkod.addElement("");
                         fo.r.v.add(ut);
                         fo.r.add(ut);
                         ut.addMouseListener(fo.r);
                         ut.addMouseMotionListener(fo.r);
                     }
                     if("5".equals(parts[0])){
                         Feltetel fel=new Feltetel(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]));
                         fel.setHova(Integer.parseInt(parts[3]));
                         fel.setHovameg(Integer.parseInt(parts[4]));
                         fel.meret=meretes;
                         fel.font=fontos;
                         String d="";
                         if(parts.length>5){
                           d=parts[5];    
                         }
                         
                         for(int l=6;l<parts.length;l++){
                             d+=" "+parts[l];
                         }
                         fel.mdkod.addElement(d);
                         fel.settext(d,0);
                         fo.r.add(fel);
                         fo.r.v.add(fel);
                         fel.addMouseListener(fo.r);
                         fel.addMouseMotionListener(fo.r);
                     }
                     if("6".equals(parts[0])){
                         Be bee=new Be(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]));
                         bee.setHova(Integer.parseInt(parts[3]));
                         bee.meret=meretes;
                         bee.font=fontos;
                         String n="";
                         bee.mdkod.removeAllElements();
                         for(int l=4;l<parts.length;l++){
                             n+=parts[l]+" ";
                         }
                         parts=n.split(";");
                         for(int l=0;l<parts.length-1;l++){
                             bee.mdkod.addElement((parts[l]+";").trim());
                         }
                         parts=parts[0].split(" ");
                         if(!"long".equals(parts[0]) && !"String".equals(parts[0]) && !"double".equals(parts[0]) && !"boolean".equals(parts[0])){
                            bee.settext("Be: "+parts[0],0); 
                         } else{
                         bee.settext("Be: "+parts[1],0);
                         }
                         bee.mdkod.addElement("");
                         fo.r.v.add(bee);
                         fo.r.add(bee);
                         bee.addMouseListener(fo.r);
                         bee.addMouseMotionListener(fo.r);
                     }
                     if("7".equals(parts[0])){
                         Ki kit=new Ki(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]));
                         kit.setHova(Integer.parseInt(parts[3]));
                         kit.meret=meretes;
                         kit.font=fontos;
                         String n="";
                         kit.mdkod.removeAllElements();
                         for(int l=4;l<parts.length;l++){
                             n+=parts[l]+" ";
                         }
                         parts=n.split(";");
                         for(int l=0;l<parts.length-1;l++){
                             kit.mdkod.addElement((parts[l]+";").trim());
                            
                         }
                         kit.settext("Ki: "+String.valueOf(kit.mdkod.elementAt(0)).substring(String.valueOf(kit.mdkod.elementAt(0)).indexOf("(")+1, String.valueOf(kit.mdkod.elementAt(0)).indexOf(")")),0);
                         kit.mdkod.addElement("");
                         fo.r.v.add(kit);
                         fo.r.add(kit);
                         kit.addMouseListener(fo.r);
                         kit.addMouseMotionListener(fo.r);
                     }	
			}
                //fo.r.dik=fo.r.c.size();
                fo.gombokalt(child);
                fo.r.setSize(rajzx,rajzy);
                fo.r.begorog();
                fo.repaint();
                fo.r.repaint();
                show();
                
            }
            
		} catch (IOException e) {
		}
        metodusok=new JComboBox(metodusos);
        //metodusok.setSelectedIndex(0);
        i=metodusos.size();
        jb.remove(3);
        jb.add(metodusok);
                 // metodusok.addInputMethodListener(this);
        metodusok.addItemListener(this);
        repaint();
     //setSize(ablakx,ablaky);
      /*  fo.kezdmeret(childkto,child);
        fo.setSize(feluletx,felulety);
        fo.allfelulet.setSize(allx,ally);
        //fo.gombok.setSize(gombx,gomby);
        fo.gombokalt(child);
        fo.r.setSize(rajzx,rajzy);
        fo.r.begorog();
     System.out.println(fo.r.v);
     //cp.remove(fo);
     fo.r.repaint();
     fo.repaint();
     cp.add(fo);   
     repaint();
     fo.r.repaint();
     fo.repaint();
     show();
     fo.r.repaint();*/
        
     cp.remove(fo);
     fo=(Felulet) metodusokv.elementAt(0);
     fo.repaint();
     fo.r.repaint();
     show();
     cp.add(fo);
     repaint();
     fo.repaint();
     fo.r.repaint();
     show();
     setTitle(f.getName()+" - GRAFIKUS PROGRAMOZÁS");
    
     for(int k=0;k<fo.r.v.size();k++){
         Alakzatok a=(Alakzatok)fo.r.v.elementAt(k);
         if(a.szoveg.length()>15)a.settext(a.szoveg.substring(0,15),0);
         a.repaint();
     }
     repaint();
     fo.repaint();
     fo.r.repaint();
     show();
      if(kovet.getState())fo.r.kovetni=true;
     if(csrendez.getState()){
         fo.r.rendezes=true;
        
     }
    }
  public void mentesketo(File f){
      File fi=new File(replaceLast(f.getPath(),"gpr","bat"));
      //System.out.println(fi.toString());
      hovamentett=f;
      PrintWriter writer = null;
      try {
         writer =new PrintWriter(fi);
     } catch (FileNotFoundException ex) {
         Logger.getLogger(Grafprog.class.getName()).log(Level.SEVERE, null, ex);
     }
      char mi='"';
      String kimen="java -jar "+mi+"..\\Grafprog.jar"+mi+" "+f.getName();
      System.out.println(kimen);
      writer.println(kimen);
      writer.close();
     try {
         writer =new PrintWriter(f);
     } catch (FileNotFoundException ex) {
         Logger.getLogger(Grafprog.class.getName()).log(Level.SEVERE, null, ex);
     }
     for(int j=0;j<metodusokv.size();j++){
         fo=(Felulet) metodusokv.elementAt(j);
         writer.println(String.valueOf(metodusos.elementAt(j)));
         writer.println(fo.r.dik);
     for(int k=0;k<fo.r.honan.size();k++){
         if(k!=0)writer.print(" ");
         writer.print(String.valueOf(fo.r.honan.elementAt(k)));   
     }
     writer.println();
     for(int k=0;k<fo.r.hova.size();k++){
         if(k!=0)writer.print(" ");
         writer.print(String.valueOf(fo.r.hova.elementAt(k))); 
     }
     writer.println();
     for(int k=0;k<fo.r.c.size();k++){
         if(k!=0)writer.print(" ");
         writer.print(String.valueOf(fo.r.c.elementAt(k))); 
     }
     writer.println();
     
     for(int k=0;k<fo.r.v.size();k++){
          Alakzatok a=(Alakzatok)fo.r.v.elementAt(k);
          if(a.isVisible()==false){
            writer.print("0");
          }else{
          if(a instanceof Start){
            writer.print("1");
            writer.print(" "+a.getX());
            writer.print(" "+a.getY());
            writer.print(" "+a.getHova());
          }
          if(a instanceof Stop){
            writer.print("2");
            writer.print(" "+a.getX());
            writer.print(" "+a.getY());
          }
          if(a instanceof Metodus){
            writer.print("3");
            writer.print(" "+a.getX());
            writer.print(" "+a.getY());
            writer.print(" "+a.getHova());
            for(int l=0;l<a.mdkod.size();l++){
              writer.print(" "+a.mdkod.elementAt(l));
            }
          }
          if(a instanceof Utasitas){
            writer.print("4");
            writer.print(" "+a.getX());
            writer.print(" "+a.getY());
            writer.print(" "+a.getHova());
            if(a.szinegy.getAlpha()==0){
              writer.print(" 0"); 
            }else{
              writer.print(" 1");
            }
            for(int l=0;l<a.mdkod.size();l++){
              writer.print(" "+a.mdkod.elementAt(l));
            }
          }
          if(a instanceof Feltetel){
            Feltetel fel=(Feltetel) a;  
            writer.print("5");
            writer.print(" "+a.getX());
            writer.print(" "+a.getY());
            writer.print(" "+a.getHova());
            writer.print(" "+fel.hovakell);
            for(int l=0;l<a.mdkod.size();l++){
              writer.print(" "+a.mdkod.elementAt(l));
            }
          }
          if(a instanceof Be){
            writer.print("6");
            writer.print(" "+a.getX());
            writer.print(" "+a.getY());
            writer.print(" "+a.getHova());
            for(int l=0;l<a.mdkod.size();l++){
              writer.print(" "+a.mdkod.elementAt(l));
            }
          }
          if(a instanceof Ki){
            writer.print("7");
            writer.print(" "+a.getX());
            writer.print(" "+a.getY());
            writer.print(" "+a.getHova());
            for(int l=0;l<a.mdkod.size();l++){
              writer.print(" "+a.mdkod.elementAt(l));
            }
          }
        }
          writer.println();
          
     }
     writer.println("-");
    }
      writer.close();
  }
 
 @Override
    public void actionPerformed(ActionEvent e) {
        String[] nyelves={"Nevtelen.gpr - GRAFIKUS PROGRAMOZÁS","A programot készítette :Csernok László","Névjegy"
               ,"Nevtelen.gpr - GRAFICKÉ PROGRAMOVANIE","Program vytvoril: Ladislav Csernok","Visitka"
               ,"Nevtelen.gpr - GRAPHICS PROGRAMING","The program was created by Csernok László","Visiting card"};
        if(e.getSource()==magyar)magyar();
        if(e.getSource()==szlovak)szlovak();
        if(e.getSource()==angol)angol();
     if(e.getSource()==kovet){
         if(kovet.getState()==true)fo.r.kovetni=true;
         if(kovet.getState()==false)fo.r.kovetni=false;
     }
     if (e.getSource()==utvonalbeal){
         utvonalset();
     }
     if (e.getSource()== export){
         valtok.removeAllElements();
         szoveg=new Vector();
         szoveg.add("import javax.swing.JOptionPane;");
         szoveg.add("import java.lang.Math;");
         szoveg.add("public class "+(getTitle().substring(0,getTitle().indexOf(".")))+" {");
         szoveg.add("public static void main(String[] args) {");
         Felulet f =(Felulet)metodusokv.elementAt(0);
         for(int h=0;h<f.r.v.size();h++){
            Alakzatok a=(Alakzatok) f.r.v.elementAt(h);
            a.volt=false;
         }
         for(int t=0;t<f.r.v.size();t++){
           Alakzatok a =(Alakzatok) f.r.v.elementAt(t);
           if(a instanceof Start){
              exportal(t);
              break;
           }
         }
         szoveg.add("} }");
         
         String nev =getTitle().substring(0,getTitle().indexOf("."));
         java=new File((getTitle().substring(0,getTitle().indexOf(".")))+".java");
         
         PrintWriter writer = null;
         /*try {
             writer = new PrintWriter(java);
         } catch (FileNotFoundException ex) {
             Logger.getLogger(Grafprog.class.getName()).log(Level.SEVERE, null, ex);
         }
         writer.println(szoveg);
         writer.close();*/
         Process exec;
         
         java=new File(exment+"\\"+nev+".mf");
         
         writer = null;
         try {
             writer = new PrintWriter(java);
         } catch (FileNotFoundException ex) {
             Logger.getLogger(Grafprog.class.getName()).log(Level.SEVERE, null, ex);
         }
         writer.println("Manifest-Version: 1.0");
         writer.println("Main-Class: "+nev);
         writer.println();
         writer.close();
         java=new File(exment+"\\"+nev+".java");
         try {
             writer = new PrintWriter(java);
         } catch (FileNotFoundException ex) {
             Logger.getLogger(Grafprog.class.getName()).log(Level.SEVERE, null, ex);
         }
         for(int h=0;h<szoveg.size();h++){
         writer.println(szoveg.elementAt(h));
         }
         writer.close(); 
         
         java=new File(exment+"\\"+nev+".bat");
         try {
             writer = new PrintWriter(java);
         } catch (FileNotFoundException ex) {
             Logger.getLogger(Grafprog.class.getName()).log(Level.SEVERE, null, ex);
         }
         writer.println("cd "+exment);
         writer.println("javac "+getTitle().substring(0,getTitle().indexOf("."))+".java");
         writer.println("jar cfm "+nev+".jar " +nev+".mf "+nev+".class");
         writer.close(); 
        try {
             exec=Runtime.getRuntime().exec(new String[]{"cmd.exe", "/c",exment+"\\"+nev+".bat"});
             
            } catch (IOException ex) {
                
            }
         
                   
     }
     if (e.getSource() == meret){
         Meretes.setVisible(true);
         Font font = fo.o.getFont();
         szj1.setText(String.valueOf(fo.meret));
         szj2.setText(String.valueOf(font.getSize()));
         
     }
     if (e.getSource() == ok){
         Meretes.setVisible(false);
         int elemmeret = Integer.valueOf(szj1.getText());
         int szovegg = Integer.valueOf(szj2.getText());
         if (elemmeret>10)elemmeret=10;
         if (szovegg>50) szovegg=50;
         fo.meret=elemmeret;
         fo.font = new Font("Times New Roman", Font.BOLD, szovegg);
         fo.meretez();
         meretobj=elemmeret;
         betmer=szovegg;
         
     }
     if (e.getSource() == alapertel){
         szj1.setText("0");
         szj2.setText("12");
         Meretes.setVisible(false);
         fo.meret=Integer.valueOf(szj1.getText());
         fo.font = new Font("Times New Roman", Font.BOLD, Integer.valueOf(szj2.getText()));
         fo.meretez();
         meretobj=0;
         betmer=12;
     }
         
      if(e.getSource() == uj){
       
       i=1;   
       metodusokv=new Vector();
       metodusos=new Vector();
       metodusos.add("Program();");
       metodusok=new JComboBox(metodusos);
       jb.remove(3);
       jb.add(metodusok);
       metodusok.addItemListener(this);
       setTitle(nyelves[3*nyelv]);
       ujpromet();
       
      }
      if(e.getSource()== nevjegy)JOptionPane.showMessageDialog(this,nyelves[3*nyelv+1],nyelves[3*nyelv+2],1);
        if(e.getSource() == kilep){
            megkerdez();
           
        }
        if(e.getSource() == nyom) fo.r.nyomtatas();
        if(e.getSource() == oldalbe) fo.r.nyomdialog();
        if(e.getSource() == ment) mentes();
        if(e.getSource() == nyit) betoltes();
        if(e.getSource()== csrendez){
            if(csrendez.getState()){
              fo.r.rendezes=true;
              fo.r.berendez();
            }else{
              fo.r.rendezes=false;  
            }
            
        }
        if(e.getSource()== ujmetodus)ujmeti();
    }
    public void megkerdez(){
        String[] nyelves={"Igen","Nem","Mégse","El akarod menteni?","Mentés"
                ,"Ano","Nie","Zrušiť","Chceš uložiť?","Uloženie","Yes","No","Cancel","Do you want to save?","Save"};
        Object[] choices = {nyelves[5*nyelv], nyelves[5*nyelv+1],nyelves[5*nyelv+2]};
        Object defaultChoice = choices[0];
    int option = JOptionPane.showOptionDialog(this,nyelves[5*nyelv+3],nyelves[5*nyelv+4],JOptionPane.YES_NO_CANCEL_OPTION,JOptionPane.QUESTION_MESSAGE,null,choices,defaultChoice);
    //int option = JOptionPane.showConfirmDialog(this,"Mentés?","Mentés",1);
        if(option==0){
            if(hovamentett==null) mentes();
            else{
               mentesketo(hovamentett);
               System.exit(0);
            }
        }
        if(option==1){
          System.exit(0);
        }
         
    }

    @Override
    public void windowOpened(WindowEvent e) {
      //f.allfelulet.setSize(getWidth(),getHeight()-50);
      
    }

    @Override
    public void windowClosing(WindowEvent e) {
        megkerdez();
    }

    @Override
    public void windowClosed(WindowEvent e) {
    }

    @Override
    public void windowIconified(WindowEvent e) {
        ikonizalas(1);
        // f.allfelulet.setSize(getWidth(),getHeight()-f.kezelofelulet.getHeight());
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
        ikonizalas(0);
       // f.torli();
    }

    @Override
    public void windowActivated(WindowEvent e) {
         // f.torli();
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
        
    }
    

    @Override
    public void itemStateChanged(ItemEvent e) {
        metodusvalaszto(metodusok.getSelectedIndex());
    }
  public static void main(String[] args) {
     // TODO code application logic here
      String utvonalas="";
     for (String arg : args) {
         utvonalas +=" "+arg;
     }
      utvonalas=utvonalas.trim();
     //Grafprog grafprog = new Grafprog(""); 
     try{    
       Grafprog grafprog = new Grafprog(utvonalas);
      }catch(ArrayIndexOutOfBoundsException ex){
       Grafprog grafprog = new Grafprog("");   
      }
  
  }

   
    
}
