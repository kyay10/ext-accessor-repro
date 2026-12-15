plugins {
  `kotlin-dsl`
}

group = "com.example"
version = "1.0"

gradlePlugin {
  plugins {
    create("broken") {
      id = "broken-accessor-plugin"
      implementationClass = "repro.BrokenPlugin"
    }
  }
}
