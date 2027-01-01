import React from "react";

export function Calculator({ expression }) {
  const result = eval(expression);
  document.write("<b>" + expression + "</b>");
  return <span>{result}</span>;
}
