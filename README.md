# Java Calculator Project #
##### By: Troy, Elliott, and Emma #####
--------
## Purpose ## 
To create a simple calculator that can also switch between views of a tip calculator, converter, and has a pop-up window for history.


## What It Contains ##
- Three Different Calculators:
    - Simple calculator
    - Tip calulator
    - Converter
- History

## All Calculators ##
- Have buttons for numbers 0-9 and decimal point
- Have buttons for delete and clear
- Have one large JTextPane or JTextArea to display inputs and/or answers
- Have buttons to jump to the other calculators and open history
  
## The Simple Calculator ##
- Has five functioning operators: +, -, *, /, %
- Has a negative/positive toggle button for numbers
- A `:)` button (generates a random number 0-500 for you!)
### What the Simple Calculator can/can't do: ###
- CANNOT do order of operations. Please only use one operator in each equation
- CANNOT solve equations with the double negative symbol (Ex. `3 - -7`)
- A user can type in their equation (Ex. `9 x 6`), press `=`, and the equation will be replaced with the solution (Ex. `54.0`)
- User can use negative numbers
- User can delete and clear inputs*
- User can go to the converter and tip calculator
- Handles calculation division by zero (by default, it will generate `NaN`, which means 'Not a Number'
- When the eqaul sign is pressed, the equation and answer are put into the history window

## Tip Calculator ##
- Has two buttons (`Bill` and `Tip`) to specify what the user is typing and where the input will be displayed
- Has two different JTextFields that display the `Bill` input and the `Tip` input
- Has a `:)` button
### What the Tip Calculator can/can't do: ###
- A user can press the `Bill` button and enter their bill amount (Ex. `8.50`), press the `Tip` button and type in what percent of their bill they want to tip, press `=`, and the `resultArea` will display what the tip is and the total.
- The calculator rounds the decimals to the nearest hundreth
- The `:)` button only applies to the bill text field

## Converter ##
- Has °F to °C and vise versa conversion buttons along with a lot of length conversion buttons
- Is smaller than other calculator views for some reason...
- THere is no equal sign because each conversion button is its own equal sign, so to speak
### What the Converter can/can't do ###
- Only has the button to jump back to the simple calculator due to lack of space
- A user will enter a number (Ex. `98`), will press what conversion they want (Ex. `°F -> °C`), and the conversion will be displayed (Ex. `98.00 °F = 36.67 °C`)

## Classes ## 
- CalculatorView is the view for the simple calculator
- ConverterDisplay is the view for the converter panel
- Histroy is the view for the history window
- TipCalc has the view and the listener for the tip calculator
    - Major function(s): `handleButton` has a switch case for the button listener
 - CalculatorController has all the logic and listeners for the simple calculator and converter
    - Major functions: `evaluateExpression` contains all the logic for the operators and part of the logic for the equal sign (the rest is
      in the listener)
                       `ConverterListener` is the listener for the converter and has a switch case for the conversion buttons and the other
      special buttons
                       `CustomListener` is the listener for the simple calculator and contains two different switch cases: one for the
      special buttons and a separtate one for the equal sign to add things to the history

## Bugs and Challenges ##
### Bugs ###
- The delete button is a little glitchy (it won't let you type a number after an operator after you delete a previous number)
### Challenges ###
- Since the tip calculator was coded on a completely separate project on IntelliJ, moving it to the correct project and editing it to work with the rest of the code was challenging to figure out

## Future Improvements ##
- Make it do order of Operations
- Fix the size of the converter

-------

## ℹ️Overview ##
This project is a simple, non-grpahing, non-scientific calculator that can handle basic equations, decimals, and a tip and unit converter. This calculator has many different functions created for a Java Basics Coding Class, which include Java Swing, ActionListeners, Object-Oriented Programming, and LayoutManagers. 
