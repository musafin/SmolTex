package Equation;

import SVG.SVG;

import java.util.Locale;

import static java.lang.Double.max;

public class BoundedOperation implements Equation {
	private String operationSymbol;  // Symbole de l'opération (sum, product, integral)
	private Equation lowerLimit;      // Limite inférieure (indice ou borne inférieure)
	private Equation upperLimit;      // Limite supérieure (indice ou borne supérieure)
	private Equation expression;      // Expression mathématique à appliquer

	// Constructeur pour une opération générique
	public BoundedOperation(String operationSymbol, Equation lowerLimit, Equation upperLimit, Equation expression) {
		this.operationSymbol = operationSymbol;
		this.lowerLimit = lowerLimit;
		this.upperLimit = upperLimit;
		this.expression = expression;
	}


	@Override
	public SVG render() {
		SVG lowerLimitSvg = lowerLimit.render();
		SVG upperLimitSvg = upperLimit.render();
		SVG expressionSvg = expression.render();

		Equation symbole = new Symboles(operationSymbol);
		SVG symboleSvg = symbole.render();

		lowerLimitSvg.scaleOf(0.5, 0.5);
		upperLimitSvg.scaleOf(0.5, 0.5);

		symboleSvg.scaleOf(5, 5);

		double leftWidth = max(max(lowerLimitSvg.getWidth(), upperLimitSvg.getWidth()), symboleSvg.getWidth());
		double newWidth = leftWidth + expressionSvg.getWidth();
		double newHeight = max(lowerLimitSvg.getHeight() + upperLimitSvg.getHeight() + symboleSvg.getHeight(), expressionSvg.getHeight());

		expressionSvg.center(expressionSvg.getWidth(), newHeight);
		expressionSvg.moveTo(leftWidth, 0);

		lowerLimitSvg.center(leftWidth, lowerLimitSvg.getHeight());
		lowerLimitSvg.moveTo(0, upperLimitSvg.getHeight() + symboleSvg.getHeight());
		symboleSvg.center(leftWidth, symboleSvg.getHeight());
		symboleSvg.moveTo(0, upperLimitSvg.getHeight());
		upperLimitSvg.center(leftWidth, upperLimitSvg.getHeight());

		SVG svg = new SVG(newWidth, newHeight);


		svg.addElements(lowerLimitSvg.getElements());
		svg.addElements(upperLimitSvg.getElements());
		svg.addElements(symboleSvg.getElements());
		svg.addElements(expressionSvg.getElements());

		return svg;
	}

	@Override
	public String toString() {
		return String.format(Locale.US, "<BoundedOp>%s;%s;%s;%s</BoundedOp>", operationSymbol,operationSymbol, lowerLimit, upperLimit);
	}
}
