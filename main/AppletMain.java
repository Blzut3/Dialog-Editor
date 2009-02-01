// Since people can't seem to run jar files

package main;

import java.applet.*;
import java.awt.*;
import javax.swing.*;

import main.*;

public class AppletMain extends JApplet
{
	public void init()
	{
		Main.main(new String[]{});
	}
}
