import React from "react";

export function Comment(props) {
  return <div dangerouslySetInnerHTML={{ __html: props.comment }} />;
}
