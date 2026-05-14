// This program is copyright VUW.
// You are granted permission to use it to construct your answer to a COMP102 assignment.
// You may not distribute it in any other way without permission.

/* Code for COMP102 - 2026T1, Assignment 7
 * Name: Duc Tran Tri
 * Username: Tranduc6
 * ID: 300685024
 */

import ecs100.*;
import java.awt.Color;
import javax.swing.JColorChooser;

/**
 * A simple drawing program.
 * The user can select from a variety of tools and options using the buttons and
 *   elements down the left side, and can use the mouse to add elements to the drawing
 *   according to the current tool and options
 * Note, most of the "action" in the program happens in response to mouse events;
 *   the buttons, textFields, and sliders mostly record information that is used
 *   later when responding to mouse events
 */


public class MiniPaint{

    // fields to remember:
    //  - the "tool" - what will be drawn when the mouse is next released.
    //                 may be a shape, or a caption,
    //    [Completion] or eraser
    //  - whether the shape should be filled or not
    //  - the position the mouse was pressed,
    //  - the string for the text caption
    //  - [Completion] the width of the lines and the font size of the text captions.
    //  - [Completion] the colours for the border and fill for shapes and captions

    private String tool = "Line";   // the current tool, governing what the mouse will do.
                                    // Initial value is "Line";  changed by the buttons.

    // More fields
    
    //Mouse Press Button
    private double MousePressX;
    private double MousePressY;
    
    //Fill boolean to track where the mouse will draw
    private boolean filled = false;
    
    //Line/border colour
    private Color lineColour = Color.BLACK;
 
    // Fill colour
    private Color fillColour = Color.RED;
 
    // Line width
    private double lineWidth = 1.0;
 
    // Caption text
    private String caption = "Hello";
 
    // Font size for captions
    private double fontSize = 14.0;
    
    /*# YOUR CODE HERE */

    /**
     * Set up the interface:
     *   buttons, textfields, sliders,
     *   listening to the mouse
    */
    public void setupGUI(){
        UI.addButton("Clear", UI::clearGraphics);
        UI.addButton("Line", this::doSetLine); 
        /*# YOUR CODE HERE */
        UI.addButton("Rect", this::doSetRect);
        UI.addButton("Oval", this::doSetOval);
        UI.addButton("Eraser", this::doSetEraser);
        UI.addButton("Quit", UI::quit);
        
          // Caption textfield
        UI.addTextField("Caption", this::doSetCaption);
 
        // Fill toggle
        UI.addButton("Fill/NoFill", this::doToggleFill);
 
        // Colour choosers
        UI.addButton("Line Colour", this::doSetLineColour);
        UI.addButton("Fill Colour", this::doSetFillColour);
 
        // Sliders
        UI.addSlider("Line Width", 1, 30, this.lineWidth, this::doSetLineWidth);
        UI.addSlider("Text Size",  8, 72, this.fontSize,  this::doSetFontSize);
        
    
        // Mouse listeners
        UI.setMouseListener(this::doMouse);
        UI.setMouseMotionListener(this::doMouse);
 
        UI.setDivider(0.0);  // Hide the text area.
    }

    // ---------------------------------------------------------
    // Methods to respond to the buttons, textfield, and sliders
    // Mostly, These methods just save information to the fields.
    // ---------------------------------------------------------

    /** Respond to the Line button */
    public void doSetLine(){
        /*# YOUR CODE HERE */
        this.tool = "Line";
    }

    /** Respond to the Rect button */
    public void doSetRect() {
        this.tool = "Rect";
        
    }
    
    /** Respond to the Oval button */
    public void doSetOval() {
        this.tool = "Oval";
    }
    
    /** Respond to the Eraser button */
    public void doSetEraser() {
        this.tool = "Eraser";
    }
    
    /** Respond to the Caption textfield */
    public void doSetCaption(String text) {
        this.caption = text;
        this.tool = "Caption";
    }
    
    /** Toggle fill on/off */
    public void doToggleFill() {
        this.filled = !this.filled;
    }
 
    Color initialColour = Color.BLACK; // set initial colour to Black
    Color selectedColour = JColorChooser.showDialog(null,"Choose a colour", initialColour);
    /** Ask user for line/border colour */
    public void doSetLineColour() {
        Color chosen = JColorChooser.showDialog(null, "Choose Line Colour", lineColour);
        if (chosen != null) {
            this.lineColour = chosen;
        }
    }
 
    /** Ask user for fill colour */
    public void doSetFillColour() {
        Color chosen = JColorChooser.showDialog(null, "Choose Fill Colour", fillColour);
        if (chosen != null) {
            this.fillColour = chosen;
        }
    }
 
    /** Update line width from slider */
    public void doSetLineWidth(double width) {
        this.lineWidth = width;
    }
 
    /** Update font size from slider */
    public void doSetFontSize(double size) {
        this.fontSize = size;
    }
    
    // The method header for doSetLine was given as an example;
    // you will need other methods for each button/textfield/slider

    // -------------------------------
    // Methods to respond to the mouse
    // -------------------------------
    
    /**
     * Respond to mouse events
     * When pressed, remember the position.
     * When released, draw what is specified by current tool
     * Uses the value stored in the field to determine which kind of tool to draw.
     *  It should call the drawALine, drawARectangle, drawAnOval, etc, methods
     *  passing the pressed and released positions
     * [Completion] should respond to "dragged" events also to do erasing and freehand
     */
    public void doMouse(String action, double x, double y) {
        /*# YOUR CODE HERE */
        if (action.equals("Pressed")){
            this.MousePressX = x;
            this.MousePressY = y;
        } else if (action.equals("Released")){
            if (this.tool.equals("Line")){
                drawALine(this.MousePressX, this.MousePressY, x, y);
            } else if (this.tool.equals("Rect")) {
                drawARectangle(this.MousePressX, this.MousePressY, x, y);
            } else if (this.tool.equals("Oval")) {
                drawAnOval(this.MousePressX, this.MousePressY, x, y);
            } else if (this.tool.equals("Caption")) {
                drawACaption(x, y);
            } else if (this.tool.equals("Eraser")) {
                doErase(x, y);
            }
        } else if (action.equals("dragged")) {
            if (this.tool.equals("Eraser")) {
                doErase(x, y);
            }
        }
        
        
        
    }
    
    // -----------------------------------------------------
    // Methods called by doMouse to actually draw the shapes
    // -----------------------------------------------------
    /**
     * Draw a line between the two positions (x1, y1) and (x2, y2)
     */
    public void drawALine(double x1, double y1, double x2, double y2){
        /*# YOUR CODE HERE */
        UI.setColor(this.lineColour);
        UI.setLineWidth(this.lineWidth);
        UI.drawLine(x1, y1, x2, y2);
    }

    /**
     * Draw a rectangle between the two diagonal corners
     * [Completion] Works out the left, top, width, and height 
     * Then draws the rectangle, based on the options
     */
    public void drawARectangle(double x1, double y1, double x2, double y2){
    /*# YOUR CODE HERE */
    double left   = Math.min(x1, x2);
    double top    = Math.min(y1, y2);
    double width  = Math.abs(x2 - x1);
    double height = Math.abs(y2 - y1);
 
        UI.setLineWidth(this.lineWidth);
 
        if (this.filled) {
            UI.setColor(this.fillColour);
            UI.fillRect(left, top, width, height);
        }
            UI.setColor(this.lineColour);
            UI.drawRect(left, top, width, height);
    }

    
    // drawALine and drawARect were given as an example;
    // you will need other methods for the other shapes
    
    
    public void drawAnOval(double x1, double y1, double x2, double y2) {
        double left   = Math.min(x1, x2);
        double top    = Math.min(y1, y2);
        double width  = Math.abs(x2 - x1);
        double height = Math.abs(y2 - y1);
 
        UI.setLineWidth(lineWidth);
 
        if (this.filled) {
            UI.setColor(this.fillColour);
            UI.fillOval(left, top, width, height);
        }
        UI.setColor(this.lineColour);
        UI.drawOval(left, top, width, height);
    }
 
    /**
     * Draw the caption at the given position.
     */
    public void drawACaption(double x, double y) {
        UI.setColor(this.lineColour);
        UI.setFontSize((int) this.fontSize);
        UI.drawString(this.caption, x, y);
    }
    
    /**
     * Erase a circular region around the given position.
     */
    public void doErase(double x, double y) {
        double eraserSize = 20;
        UI.setColor(Color.WHITE);
        UI.fillOval(x - eraserSize / 2, y - eraserSize / 2, eraserSize, eraserSize);
    }   
    
    double Mousex = MousePressX;
    
    /*# YOUR CODE HERE */

    // Main:  constructs a new MiniPaint object and set up GUI
    public static void main(String[] arguments){
        MiniPaint mp = new MiniPaint();
        mp.setupGUI();
        
        
        
        
    }
}
