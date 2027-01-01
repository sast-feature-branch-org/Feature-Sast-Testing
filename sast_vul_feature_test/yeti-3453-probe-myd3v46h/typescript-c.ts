import express, { Request, Response } from "express";
import { exec } from "child_process";
const app = express();

app.get("/ping", (req: Request, res: Response) => {
  exec("ping -c 1 " + req.query.host, (error, stdout) => {
    res.send(stdout);
  });
});
