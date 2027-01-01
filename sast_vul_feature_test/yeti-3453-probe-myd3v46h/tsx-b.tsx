import React from "react";

type Props = { comment: string };

export function Comment(props: Props) {
  return <div dangerouslySetInnerHTML={{ __html: props.comment }} />;
}
