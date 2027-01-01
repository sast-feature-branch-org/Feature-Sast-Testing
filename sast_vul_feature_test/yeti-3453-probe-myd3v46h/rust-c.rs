use md5::{Digest, Md5};
use sha1::Sha1;

fn weak_hash(input: &[u8]) -> Vec<u8> {
    let mut hasher = Md5::new();
    hasher.update(input);
    let mut second = Sha1::new();
    second.update(input);
    hasher.finalize().to_vec()
}
