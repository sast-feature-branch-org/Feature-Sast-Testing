package fixture

class Runner {
    fun run(command: String) {
        val runtime: Runtime = Runtime.getRuntime()
        runtime.exec("sh -c " + command)
        Runtime.getRuntime().exec(String.format("sh -c %s", command))
    }
}
