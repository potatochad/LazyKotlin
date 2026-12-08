pac

object LazyKotlin {
    lateinit var App: Context
        private set

    fun Init(context: Context) {
        App = context.applicationContext
    }
}
