
// ALL HAIL PLATINUM SUDOKU
import javax.microedition.midlet.*;
import javax.microedition.lcdui.*;

// 
// Decompiled by Procyon v0.6.0
// 

public class GloftRKRT extends MIDlet
{
    static GloftRKRT s_midlet;
    static cGame displayable = null;
    static Display _s_display = null;
    
    public GloftRKRT() {
        s_midlet = this;
    }
    
    public void startApp() {
        if (_s_display == null) {
            _s_display = Display.getDisplay(this);
        }
        if (displayable == null) {
            displayable = new cGame();
            _s_display.setCurrent(displayable);
            new Thread(displayable).start();
        }
        _s_display.setCurrent(displayable);
        displayable.method_0199();
    }
    
    public void pauseApp() {
        cGame.method_0198();
    }
    
    public void destroyApp(boolean unconditional) {
        if (displayable != null) {
            cGame.method_0200();
        }
        this.notifyDestroyed();
    }
    
    //static {
    //    displayable = null;
    //    _s_display = null;
    //}
}
