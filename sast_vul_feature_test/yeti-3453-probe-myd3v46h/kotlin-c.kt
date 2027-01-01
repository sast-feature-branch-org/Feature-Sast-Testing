package fixture

import javax.crypto.Cipher
import javax.servlet.http.Cookie
import javax.servlet.http.HttpServletResponse

class Session {
    fun save(response: HttpServletResponse, value: String) {
        val cipher: Cipher = Cipher.getInstance("AES/ECB/NoPadding")
        val cookie: Cookie = Cookie("theme", value)
        response.addCookie(cookie)
    }
}
