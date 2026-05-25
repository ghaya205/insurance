package com.insurance.util;

import java.awt.*;

public class AppColors {
    public static final Color PRIMARY    = new Color(0, 102, 204);
    public static final Color SECONDARY  = new Color(0, 153, 102);
    public static final Color DANGER     = new Color(204, 0, 0);
    public static final Color WARNING    = new Color(255, 153, 0);
    public static final Color BG         = new Color(245, 247, 250);
    public static final Color PANEL_BG   = Color.WHITE;
    public static final Color TEXT       = new Color(30, 30, 30);
    public static final Color MUTED      = new Color(120, 120, 130);
    public static final Color BORDER     = new Color(210, 215, 220);

    public static Font titleFont()  { return new Font("SansSerif", Font.BOLD, 20); }
    public static Font labelFont()  { return new Font("SansSerif", Font.PLAIN, 13); }
    public static Font boldFont()   { return new Font("SansSerif", Font.BOLD, 13); }
}
