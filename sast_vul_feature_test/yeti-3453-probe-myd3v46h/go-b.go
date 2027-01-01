package fixture

import (
	"net/http"
	"os/exec"
)

func run(w http.ResponseWriter, r *http.Request) {
	command := r.URL.Query().Get("command")
	out, _ := exec.Command("sh", "-c", command).Output()
	w.Write(out)
}
