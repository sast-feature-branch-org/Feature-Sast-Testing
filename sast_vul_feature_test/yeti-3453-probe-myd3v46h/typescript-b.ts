import express, { Request, Response } from "express";
const app = express();

app.get("/calculate", (req: Request, res: Response) => {
  const result = eval(req.query.expression as string);
  res.send(String(result));
});
