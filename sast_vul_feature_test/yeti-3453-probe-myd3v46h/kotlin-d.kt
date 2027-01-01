package fixture

import java.net.Socket
import java.security.MessageDigest

class Digest {
    fun hash(input: String): ByteArray {
        val md: MessageDigest = MessageDigest.getInstance("MD5")
        val sha: MessageDigest = MessageDigest.getInstance("SHA-1")
        md.update(input.toByteArray())
        return md.digest()
    }

    fun connect(host: String): Socket {
        val socket: Socket = Socket(host, 80)
        return socket
    }
}
