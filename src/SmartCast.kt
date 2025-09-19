fun describe(obj: Any) {
    if (obj is String) {
        println(obj.uppercase())    // Smart cast to String
    }
}

fun main() {
    describe("hello")
}