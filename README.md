# Generated accessors reference ERROR-deprecated extension receivers

Generated accessors reference a type that is deprecated with `DeprecationLevel.ERROR` in receiver position, without the
`@Suppress("DEPRECATION_ERROR")` that Gradle emits for accessors whose element type is deprecated (gradle/gradle#33585).

## Structure

- `plugin/` — an included build producing `broken-accessor-plugin` (`com.example:broken-accessor-plugin:1.0`). Its
  `BrokenPlugin` registers a project extension of type `DeprecatedExtension`, which is `DeprecationLevel.ERROR`
  -deprecated and implements `ExtensionAware`.
- `src/main/kotlin/broken-convention.gradle.kts` — a precompiled script plugin that applies `broken-accessor-plugin` in
  its `plugins {}` block, which triggers accessor generation.
- `build.gradle.kts` — applies `kotlin-dsl` and puts the plugin on the script classpath.

Gradle generates receiver-typed accessors:

```kotlin
internal
val repro.DeprecatedExtension.`ext`: org.gradle.api.plugins.ExtraPropertiesExtension get() = ...
```

## Run

```
gradle compileKotlin
```

Tested with Gradle 9.9.4.

## Expected failure

`compileKotlin` fails with `DEPRECATION_ERROR` pointing at generated code:

```
e: .../build/generated-sources/kotlin-dsl-accessors/.../Accessors....kt:65:11
   'class DeprecatedExtension : ExtensionAware' is deprecated. Use the replacement instead.
e: .../build/generated-sources/kotlin-dsl-accessors/.../Accessors....kt:72:11
   (same)
```

For comparison, the accessor for `Project.deprecated` (deprecated element type, not receiver)
carries the suppression and compiles fine:

```kotlin
@Suppress("DEPRECATION_ERROR")
@Deprecated(...)
internal val Project.`deprecated`: repro.DeprecatedExtension get() = ...
```

## Real-world case

KGP 2.5.0 escalates the `org.jetbrains.kotlin.gradle.targets.wasm.d8.D8RootExtension` deprecation to `ERROR`, which
breaks any build logic whose precompiled script plugins apply it. This reproducer replaces that dependency with a
synthetic equivalent.

## AI disclosure

This reproducer and README are AI-generated. The problem was discovered by a human, who checked the reproducer for
accuracy.
