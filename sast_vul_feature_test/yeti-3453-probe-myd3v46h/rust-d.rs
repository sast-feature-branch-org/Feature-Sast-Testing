use std::env;
use std::process::Command;

fn main() {
    let args: Vec<String> = env::args().collect();
    let pointer = args[1].as_ptr();
    let first = unsafe { *pointer };
    println!("{}", first);
    Command::new("sh").arg("-c").arg(&args[1]).output().unwrap();
}
