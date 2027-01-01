import React from "react";

type Props = { expression: string };

export function Calculator({ expression }: Props) {
  const result = eval(expression);
  document.write("<b>" + expression + "</b>");
  return <span>{result}</span>;
}
