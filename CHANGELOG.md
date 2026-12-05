# Changelog

> For step-by-step migration code covering each breaking change, see [UPGRADING.md](UPGRADING.md).

## [5.2.1](https://github.com/leboncoin/spark-android/compare/5.2.0...5.2.1) (2026-12-05)


### Miscellaneous

* **deps:** bump androidx.lifecycle:lifecycle-runtime-testing from 2.11.0 to 2.11.1 ([#2465](https://github.com/leboncoin/spark-android/issues/2465)) ([04c1d0e](https://github.com/leboncoin/spark-android/commit/04c1d0e046f81d964721304fd39985301545f0fe))

## [5.2.0](https://github.com/leboncoin/spark-android/compare/5.1.0...5.2.0) (2026-12-04)


### Features

* **build-logic:** add support for compileSdk optional minor API levels ([#2432](https://github.com/leboncoin/spark-android/issues/2432)) ([16730d4](https://github.com/leboncoin/spark-android/commit/16730d4adce1963d1b0295b2e17b6a875040f0e8))
* **dots-indicator:** add Auto variant with timer ([#2463](https://github.com/leboncoin/spark-android/issues/2463)) ([0483e5d](https://github.com/leboncoin/spark-android/commit/0483e5dffe2ad4343ad12db93f78333eceb5a516))
* **dots-indicator:** add DotsIndicator component ([#2452](https://github.com/leboncoin/spark-android/issues/2452)) ([4611a0d](https://github.com/leboncoin/spark-android/commit/4611a0d04a139e1a1266d1a219830d5773b9e44e))
* **dots-indicator:** follow pager scroll and map infinite page index ([#2464](https://github.com/leboncoin/spark-android/issues/2464)) ([fecf139](https://github.com/leboncoin/spark-android/commit/fecf139f8e39913c66e81f8a81e8926bad1b7f07))
* **dots-indicator:** window large page counts and shrink edge dots ([#2466](https://github.com/leboncoin/spark-android/issues/2466)) ([506742f](https://github.com/leboncoin/spark-android/commit/506742fd4acdb28a103c21cddd05b8277aa9716d))


### Bug Fixes

* **segmented-control:** clamp the animated indicator size to zero ([#2438](https://github.com/leboncoin/spark-android/issues/2438)) ([3c60d28](https://github.com/leboncoin/spark-android/commit/3c60d2882df3ba288d1e8ca7cfbdf9417c067e40))


### Miscellaneous

* **baseline:** regenerate baseline profiles ([#2430](https://github.com/leboncoin/spark-android/issues/2430)) ([3df3528](https://github.com/leboncoin/spark-android/commit/3df35286211a5131fe00162b5b247f6b29916a76))
* **deps:** bump agp from 9.5.2 to 9.5.3 ([#2428](https://github.com/leboncoin/spark-android/issues/2428)) ([8a086a6](https://github.com/leboncoin/spark-android/commit/8a086a6cbc8b4c36ea3eec82eee128afaa50d4a4))
* **deps:** bump androidx.lifecycle:lifecycle-runtime-compose from 2.11.0 to 2.11.1 ([#2456](https://github.com/leboncoin/spark-android/issues/2456)) ([73874e2](https://github.com/leboncoin/spark-android/commit/73874e22b0659011a9374841997df8f4b906af59))
* **deps:** bump androidx.lifecycle:lifecycle-viewmodel from 2.11.0 to 2.11.1 ([#2461](https://github.com/leboncoin/spark-android/issues/2461)) ([1781802](https://github.com/leboncoin/spark-android/commit/1781802f306175fc18c42b39bdc8d856ec4dea85))
* **deps:** bump compileSdk from 37 to 37.2 ([#2433](https://github.com/leboncoin/spark-android/issues/2433)) ([095d887](https://github.com/leboncoin/spark-android/commit/095d887a4e5a20045311860accb480a10f197da8))
* **deps:** bump github/codeql-action from 4.39.4 to 4.39.5 in /.github/workflows ([#2435](https://github.com/leboncoin/spark-android/issues/2435)) ([2d85aac](https://github.com/leboncoin/spark-android/commit/2d85aacef67bb2a13bea06cee96dd779b8c0954a))
* **deps:** bump gradle-wrapper from 9.9.2 to 9.9.3 ([#2436](https://github.com/leboncoin/spark-android/issues/2436)) ([882fc4d](https://github.com/leboncoin/spark-android/commit/882fc4dad8ecec108de9cee81a33cf62763876cc))
* **deps:** bump the android-build-tools group with 4 updates ([#2454](https://github.com/leboncoin/spark-android/issues/2454)) ([e584ef2](https://github.com/leboncoin/spark-android/commit/e584ef2c9408e8789571699cdf59f9361f973050))
* **deps:** bump the android-build-tools group with 5 updates ([#2429](https://github.com/leboncoin/spark-android/issues/2429)) ([89f0a07](https://github.com/leboncoin/spark-android/commit/89f0a07040775184ccbd38d0c4321d7a921cfd57))
* **deps:** bump zizmorcore/zizmor-action from 0.8.1 to 0.9.2 in /.github/workflows ([#2426](https://github.com/leboncoin/spark-android/issues/2426)) ([bae3bfd](https://github.com/leboncoin/spark-android/commit/bae3bfd6a0b00b3f92147a54711b64efbda218f6))

## [5.1.0](https://github.com/leboncoin/spark-android/compare/5.0.1...5.1.0) (2026-11-24)


### Features

* **chips:** add sizeAnimationSpec to opt out of the size animation ([#2419](https://github.com/leboncoin/spark-android/issues/2419)) ([e086276](https://github.com/leboncoin/spark-android/commit/e086276764a80c540910ea1d2f0079df2bd1d53f))
* **icons:** update icons ([#2400](https://github.com/leboncoin/spark-android/issues/2400)) ([db1f831](https://github.com/leboncoin/spark-android/commit/db1f8310939c4325e3a0e9e6f981288328788e25))
* **toggles:** add SelectionCard variant for checkbox, radio and switch ([#2418](https://github.com/leboncoin/spark-android/issues/2418)) ([ae12512](https://github.com/leboncoin/spark-android/commit/ae12512f4acfa4a60d702b5771034199b5dc8fbe))


### Bug Fixes

* **build:** resolve ciUnitTest task dependencies lazily ([#2407](https://github.com/leboncoin/spark-android/issues/2407)) ([3d9cd57](https://github.com/leboncoin/spark-android/commit/3d9cd57e29f3a7d495fd0b73fb9adabdb3f08dd5))
* invalid link in `release-please-config.js` ([#2414](https://github.com/leboncoin/spark-android/issues/2414)) ([d011391](https://github.com/leboncoin/spark-android/commit/d011391bcb4bdb38daf69fbb9a273874a90fa0f1))


### Miscellaneous

* **baseline:** regenerate baseline profiles ([#2408](https://github.com/leboncoin/spark-android/issues/2408)) ([9815b4c](https://github.com/leboncoin/spark-android/commit/9815b4c26d2330f57784c77013179de1cb1b45e6))
* **deps:** bump actions/setup-node from 6 to 7 in /.github/workflows ([#2073](https://github.com/leboncoin/spark-android/issues/2073)) ([fe1e469](https://github.com/leboncoin/spark-android/commit/fe1e469d8c77185ca9dffa4f9edad959f0d4f407))
* **deps:** bump agp from 9.4.1 to 9.5.2 ([#2410](https://github.com/leboncoin/spark-android/issues/2410)) ([b589bb7](https://github.com/leboncoin/spark-android/commit/b589bb743819b266096278c928a0fd3b3b09ae51))
* **deps:** bump com.diffplug.spotless from 8.11.0 to 8.12.0 ([#2417](https://github.com/leboncoin/spark-android/issues/2417)) ([4439e5c](https://github.com/leboncoin/spark-android/commit/4439e5c57c06897ca76897b862452b0d41a49a42))
* **deps:** bump filekit from 0.17.0 to 0.17.1 ([#2409](https://github.com/leboncoin/spark-android/issues/2409)) ([cee4dcd](https://github.com/leboncoin/spark-android/commit/cee4dcd61e94529ae409e67c8a8b245ebd631b55))
* **deps:** bump github/codeql-action from 4.39.3 to 4.39.4 in /.github/workflows ([#2416](https://github.com/leboncoin/spark-android/issues/2416)) ([0d427d3](https://github.com/leboncoin/spark-android/commit/0d427d3c1777d5297474c7ce85e09a46167c8770))
* **deps:** bump gradle-wrapper from 9.9.0 to 9.9.1 ([#2395](https://github.com/leboncoin/spark-android/issues/2395)) ([b8f7277](https://github.com/leboncoin/spark-android/commit/b8f7277b589739adca84d6f7446b95ff598bc683))
* **deps:** bump gradle-wrapper from 9.9.1 to 9.9.2 ([#2412](https://github.com/leboncoin/spark-android/issues/2412)) ([916c3d5](https://github.com/leboncoin/spark-android/commit/916c3d53c5154cb2929329b4476be74b29e0548d))
* **deps:** bump org.jetbrains.kotlinx:kotlinx-serialization-json from 1.12.0 to 1.13.0 ([#2396](https://github.com/leboncoin/spark-android/issues/2396)) ([226837f](https://github.com/leboncoin/spark-android/commit/226837fb7ba737851458db7fed148ce0b9896e36))
* **deps:** bump org.robolectric:robolectric from 4.17 to 4.18 ([#2402](https://github.com/leboncoin/spark-android/issues/2402)) ([e3acd07](https://github.com/leboncoin/spark-android/commit/e3acd077bf095410e8c4e8c23cc866363cbc823c))
* **deps:** bump org.robolectric:robolectric from 4.18 to 4.18.1 ([#2413](https://github.com/leboncoin/spark-android/issues/2413)) ([30ee45e](https://github.com/leboncoin/spark-android/commit/30ee45e638dcdba33da566ffb84b2faad354f73c))
* **divider:** remove ConstraintLayout dependency ([#2166](https://github.com/leboncoin/spark-android/issues/2166)) ([9f89392](https://github.com/leboncoin/spark-android/commit/9f893928148ec608c3d19ec047c411d44394bb62))


### Refactoring

* **catalog:** move R8 keep rules to spark-catalog consumer rules ([#2406](https://github.com/leboncoin/spark-android/issues/2406)) ([007d005](https://github.com/leboncoin/spark-android/commit/007d005829f19dfd1d885c7cb3090a5b52ce19c8))
* **lint:** replace `@SuppressLint` usages by `@Suppress` ([#2405](https://github.com/leboncoin/spark-android/issues/2405)) ([1a86896](https://github.com/leboncoin/spark-android/commit/1a86896cfdc6d843ec6c19944676fc89378e6316))

## [5.0.1](https://github.com/leboncoin/spark-android/compare/5.0.0...5.0.1) (2026-11-16)


### Bug Fixes

* **catalog:** catalog is not in bom forcing an explicit version ([#2399](https://github.com/leboncoin/spark-android/issues/2399)) ([1916b49](https://github.com/leboncoin/spark-android/commit/1916b49bb8be32dccaa3b403489eaf6de377045a))
* **ci:** upgrade python dependencies as v3.9 is not available anymore in GHA ([#2397](https://github.com/leboncoin/spark-android/issues/2397)) ([8c234ea](https://github.com/leboncoin/spark-android/commit/8c234eaa70e6537e9340a0e22c8d8533c41d0451))

## [5.0.0](https://github.com/leboncoin/spark-android/compare/4.3.2...5.0.0) (2026-11-13)


### ⚠ BREAKING CHANGES

* **typography:** use one variable Nunito Sans family on all targets ([#2392](https://github.com/leboncoin/spark-android/issues/2392))

### Features

* **catalog:** extract the catalog into the spark-catalog library ([#2305](https://github.com/leboncoin/spark-android/issues/2305)) ([66bcdfe](https://github.com/leboncoin/spark-android/commit/66bcdfe1bd34ceb91c12e7d0487087cffb201465))


### Bug Fixes

* **build:** guard the Android classpath of KMP library modules ([#2393](https://github.com/leboncoin/spark-android/issues/2393)) ([fd9567d](https://github.com/leboncoin/spark-android/commit/fd9567d3443f7d45577f03a0c80eeaa4e8aa8efa))
* **build:** swap crossed compose-runtime and compose-ui aliases ([#2390](https://github.com/leboncoin/spark-android/issues/2390)) ([03bf5d5](https://github.com/leboncoin/spark-android/commit/03bf5d54b8ded50ca1a7de64c773395c2f1635b2))
* **core:** refresh annotated string colours on theme change ([#2391](https://github.com/leboncoin/spark-android/issues/2391)) ([c3e5c0d](https://github.com/leboncoin/spark-android/commit/c3e5c0dad7bc1234ef67cac16f8802151dd16ba9))
* **typography:** use one variable Nunito Sans family on all targets ([#2392](https://github.com/leboncoin/spark-android/issues/2392)) ([56f4575](https://github.com/leboncoin/spark-android/commit/56f45759cf278bafe8726292e6c5b75dc0ebd1b0))


### Miscellaneous

* **baseline:** regenerate baseline profiles ([#2381](https://github.com/leboncoin/spark-android/issues/2381)) ([43dce01](https://github.com/leboncoin/spark-android/commit/43dce0100e6ff7aa0ae3081670b3c9fd99a7e968))
* **deps:** bump com.diffplug.spotless from 8.10.4 to 8.11.0 ([#2379](https://github.com/leboncoin/spark-android/issues/2379)) ([65cd82a](https://github.com/leboncoin/spark-android/commit/65cd82a18bdd51a89800325ddf70876c745e743a))
* **deps:** bump dokka from 2.2.0 to 2.3.0 ([#2384](https://github.com/leboncoin/spark-android/issues/2384)) ([310beec](https://github.com/leboncoin/spark-android/commit/310beecccfb97fa001f973bed2d0f90a469ffca2))
* **deps:** bump gradle-wrapper from 9.8.2 to 9.9.0 ([#2387](https://github.com/leboncoin/spark-android/issues/2387)) ([fa2babd](https://github.com/leboncoin/spark-android/commit/fa2babd4834fa78c7acf08b63e44b8c6d2a44228))


### Refactoring

* fix unresolved KDoc links and remove stale [@param](https://github.com/param) tags ([#2389](https://github.com/leboncoin/spark-android/issues/2389)) ([9f24740](https://github.com/leboncoin/spark-android/commit/9f2474091d073400a656b662a9f8b235512d3cc2))


### Documentation

* **upgrading:** add the 5.0 guide for the Nunito Sans font move ([#2394](https://github.com/leboncoin/spark-android/issues/2394)) ([f631add](https://github.com/leboncoin/spark-android/commit/f631addfc1f3e586825a912c8938e4d25e691b74))

## [4.3.2](https://github.com/leboncoin/spark-android/compare/4.3.1...4.3.2) (2026-11-09)


### Bug Fixes

* **catalog:** use one dark mode rule and reset night mode for System ([#2367](https://github.com/leboncoin/spark-android/issues/2367)) ([1a73621](https://github.com/leboncoin/spark-android/commit/1a7362138a4ffd49c5c80183bcb71ccfddb52b81))
* **image:** stop reporting zero-sized constraints as an undefined size ([#2377](https://github.com/leboncoin/spark-android/issues/2377)) ([3079c48](https://github.com/leboncoin/spark-android/commit/3079c4828bdf928277513afb006c84017482bda6))
* **rating:** read current callback and width in drag handler ([#2369](https://github.com/leboncoin/spark-android/issues/2369)) ([1025901](https://github.com/leboncoin/spark-android/commit/102590137d9b17dc02e9e64ea2d113fa2a5a5533))
* **segmented-control:** clamp segment width to zero on narrow constraints ([#2371](https://github.com/leboncoin/spark-android/issues/2371)) ([c33b495](https://github.com/leboncoin/spark-android/commit/c33b495493708febf1f92d0e1d98ec4815d0830d))
* **stepper:** re-sync input text after a clamped commit ([#2365](https://github.com/leboncoin/spark-android/issues/2365)) ([279760f](https://github.com/leboncoin/spark-android/commit/279760fb9ba746282f1ae031a756c451ea3d0228))
* **textfield:** clamp the remaining intrinsic width to zero next to the addons ([#2373](https://github.com/leboncoin/spark-android/issues/2373)) ([d84fd2f](https://github.com/leboncoin/spark-android/commit/d84fd2fa576c75c4a8a0bb90eaeece38b7dbbe89))


### Miscellaneous

* **deps:** bump androidx.test.uiautomator:uiautomator from 2.4.0 to 2.4.1 ([#2386](https://github.com/leboncoin/spark-android/issues/2386)) ([29e0e86](https://github.com/leboncoin/spark-android/commit/29e0e865c9988e382ec24078ca338bcaa00916d0))
* **deps:** bump com.composables:composeunstyled-disclosure from 2.10.1 to 2.10.2 ([#2361](https://github.com/leboncoin/spark-android/issues/2361)) ([a8ef9c2](https://github.com/leboncoin/spark-android/commit/a8ef9c23da42419253de6f0eb0179ea8add1198e))
* **deps:** bump filekit from 0.16.0 to 0.17.0 ([#2360](https://github.com/leboncoin/spark-android/issues/2360)) ([7570216](https://github.com/leboncoin/spark-android/commit/757021645cd7f34ac9df7887819aac5eee530e56))
* **deps:** bump github/codeql-action from 4.39.1 to 4.39.2 in /.github/workflows ([#2378](https://github.com/leboncoin/spark-android/issues/2378)) ([1ab4807](https://github.com/leboncoin/spark-android/commit/1ab48077099c2cb52b93489133bdd9eeaeec9c44))
* **deps:** bump github/codeql-action from 4.39.2 to 4.39.3 in /.github/workflows ([#2385](https://github.com/leboncoin/spark-android/issues/2385)) ([fbddf7f](https://github.com/leboncoin/spark-android/commit/fbddf7fb4ddaeeb5da04306880d76c6a2d8eaa0d))
* **deps:** bump gradle/actions/setup-gradle from 6.4.0 to 6.4.1 in /.github/actions/setup-gradle ([#2362](https://github.com/leboncoin/spark-android/issues/2362)) ([46ec032](https://github.com/leboncoin/spark-android/commit/46ec03201b2b1f751543f8eb0e5ada4e70abd608))
* **deps:** bump toshimaru/auto-author-assign from 3.1.0 to 3.1.1 in /.github/workflows ([#2368](https://github.com/leboncoin/spark-android/issues/2368)) ([5b11d29](https://github.com/leboncoin/spark-android/commit/5b11d29ce193e22a764d16c5a1fdf962eb582ef5))
* **deps:** bump zizmorcore/zizmor-action from 0.8.0 to 0.8.1 in /.github/workflows ([#2375](https://github.com/leboncoin/spark-android/issues/2375)) ([8c307c6](https://github.com/leboncoin/spark-android/commit/8c307c612786163705cf49e11ad808b3b7827cd2))


### Refactoring

* **catalog:** remove kotlin-reflect dependency ([#2382](https://github.com/leboncoin/spark-android/issues/2382)) ([a17a4f1](https://github.com/leboncoin/spark-android/commit/a17a4f133e7c5f9e524970201896519091f9779c))
* **catalog:** remove ui-test dependency from catalog app ([#2374](https://github.com/leboncoin/spark-android/issues/2374)) ([7c5d25a](https://github.com/leboncoin/spark-android/commit/7c5d25a4b5acf5e16f677dd209be76759cfd9d34))

## [4.3.1](https://github.com/leboncoin/spark-android/compare/4.3.0...4.3.1) (2026-11-03)


### Bug Fixes

* **button:** lint rule to migrate to rebranded button was not picking up button using text param ([#2363](https://github.com/leboncoin/spark-android/issues/2363)) ([bc7a2cc](https://github.com/leboncoin/spark-android/commit/bc7a2ccf785aefa868cf485e3893579b02ced4f7))
* **clear:** replace direct usages by a component token ([#2364](https://github.com/leboncoin/spark-android/issues/2364)) ([bb8eac1](https://github.com/leboncoin/spark-android/commit/bb8eac1d413544a7e87de542b5ba2e3f27f9253d))


### Miscellaneous

* **baseline:** regenerate baseline profiles ([#2358](https://github.com/leboncoin/spark-android/issues/2358)) ([d2632a9](https://github.com/leboncoin/spark-android/commit/d2632a95c09981b839caddaaf1d8c06ae1523637))

## [4.3.0](https://github.com/leboncoin/spark-android/compare/4.2.1...4.3.0) (2026-10-29)


### Features

* **button:** add rebranded icon button variants ([#2350](https://github.com/leboncoin/spark-android/issues/2350)) ([ea3e338](https://github.com/leboncoin/spark-android/commit/ea3e338c2d50f9bb4bd7ac93cf6abcc82c30e010))
* **Scaffold:** update SparkScaffoldDetector behavior ([#2329](https://github.com/leboncoin/spark-android/issues/2329)) ([aaf2691](https://github.com/leboncoin/spark-android/commit/aaf2691ec472b12e6e511f95be0fa37cfc92cd0c))


### Bug Fixes

* **button:** lint rule was not able to map correctly arguments to the correct parameter after a autofix ([#2356](https://github.com/leboncoin/spark-android/issues/2356)) ([2bd9175](https://github.com/leboncoin/spark-android/commit/2bd917564be08d696fb2948fb8b86886b61036ed))
* move file upload queries off main, guard catalog intents ([#2352](https://github.com/leboncoin/spark-android/issues/2352)) ([a87912f](https://github.com/leboncoin/spark-android/commit/a87912f2ce91b3865da1627f476df02b9c68eca6))


### Miscellaneous

* **baseline:** regenerate baseline profiles ([#2328](https://github.com/leboncoin/spark-android/issues/2328)) ([f78b42f](https://github.com/leboncoin/spark-android/commit/f78b42fec47ff64b2994abd2b8a6b5324bc948f3))
* **deps:** bump androidx.datastore:datastore from 1.2.1 to 1.3.0 ([#2348](https://github.com/leboncoin/spark-android/issues/2348)) ([dad6691](https://github.com/leboncoin/spark-android/commit/dad6691803b3977d5ac78ef64eb85053a6348ec0))
* **deps:** bump com.google.testparameterinjector:test-parameter-injector from 1.24 to 1.25 ([#2347](https://github.com/leboncoin/spark-android/issues/2347)) ([a6ba735](https://github.com/leboncoin/spark-android/commit/a6ba735af16ee10871b346c3a5de807e0c98de4a))
* **deps:** bump github/codeql-action from 4.39.0 to 4.39.1 in /.github/workflows ([#2346](https://github.com/leboncoin/spark-android/issues/2346)) ([a1dc4a5](https://github.com/leboncoin/spark-android/commit/a1dc4a51c079e12aab3a2123df1fdafeb99b884a))
* **deps:** bump gradle-wrapper from 9.8.1 to 9.8.2 ([#2343](https://github.com/leboncoin/spark-android/issues/2343)) ([4652a69](https://github.com/leboncoin/spark-android/commit/4652a6949db1ae66a6696f5d6f96fc199b755892))
* **deps:** bump org.jetbrains.kotlinx:kotlinx-serialization-json from 1.11.0 to 1.12.0 ([#2344](https://github.com/leboncoin/spark-android/issues/2344)) ([b5762cc](https://github.com/leboncoin/spark-android/commit/b5762cc37fc38760d091bcbbddda008140072e4c))
* **deps:** bump zizmorcore/zizmor-action from 0.7.1 to 0.8.0 in /.github/workflows ([#2345](https://github.com/leboncoin/spark-android/issues/2345)) ([3c05f6f](https://github.com/leboncoin/spark-android/commit/3c05f6f26c0ebd07cff1c660d78673c197d08f2c))


### Performance

* **catalog:** reduce weight of component illustrations and add missing ones ([#2353](https://github.com/leboncoin/spark-android/issues/2353)) ([24759c3](https://github.com/leboncoin/spark-android/commit/24759c3d75228080ead8acf6cc0bb71a05c7c2a3))

## [4.2.1](https://github.com/leboncoin/spark-android/compare/4.2.0...4.2.1) (2026-10-21)


### Bug Fixes

* **avatar:** fill placeholder icon, fix online ring and addon placement ([#2338](https://github.com/leboncoin/spark-android/issues/2338)) ([1fb2bbf](https://github.com/leboncoin/spark-android/commit/1fb2bbf2e424ee727a6f19c11e09950caebe1dc2))
* **screenshot:** work around layoutlib BackgroundThread race ([#2340](https://github.com/leboncoin/spark-android/issues/2340)) ([1b018da](https://github.com/leboncoin/spark-android/commit/1b018da5c87a18236b3f4cc27542adbca51d8ebe))
* **segmented-control:** draw the selected item border at 1dp ([#2314](https://github.com/leboncoin/spark-android/issues/2314)) ([09301b1](https://github.com/leboncoin/spark-android/commit/09301b10f625b732702a253ac64c6c303078845f))

## [4.2.0](https://github.com/leboncoin/spark-android/compare/4.1.0...4.2.0) (2026-10-20)


### Features

* **animation:** add Shake and AnimatedCounterText catalog samples ([#2310](https://github.com/leboncoin/spark-android/issues/2310)) ([c0698fc](https://github.com/leboncoin/spark-android/commit/c0698fc415c0cbf0bdd0c4dae983f8e5e5d73912))
* **avatar:** add Avatar.User and Avatar.Company variants ([#2326](https://github.com/leboncoin/spark-android/issues/2326)) ([a1bd31d](https://github.com/leboncoin/spark-android/commit/a1bd31dbadd253ae901bf96f624ec5a4462e8408))
* **doc:** add support for deepwiki auto refresh ([4c420c2](https://github.com/leboncoin/spark-android/commit/4c420c20669c1c5593a13e53131b6548b1b15b24))
* **Lint:** add SparkScaffoldBarWithoutInsets ([#2292](https://github.com/leboncoin/spark-android/issues/2292)) ([e241983](https://github.com/leboncoin/spark-android/commit/e241983846a0509bb676226466aeb25ca5be1c27))
* **lint:** detect old Spark button usages and suggest migration ([#2307](https://github.com/leboncoin/spark-android/issues/2307)) ([6f796eb](https://github.com/leboncoin/spark-android/commit/6f796ebc9d7c6f6ed44f218f7e0d03689cd75c16))
* **useravatar:** add scoped addon slot and letter placeholder ([#2289](https://github.com/leboncoin/spark-android/issues/2289)) ([721ad45](https://github.com/leboncoin/spark-android/commit/721ad459419260f406874ceaabbd79eb082686d6))
* **useravatar:** add scoped addon slot and remove isOnline ([#2288](https://github.com/leboncoin/spark-android/issues/2288)) ([97b2aaa](https://github.com/leboncoin/spark-android/commit/97b2aaa8f1d5e654c9c07f63dcfaa15625fe04db))
* **useravatar:** replace three sizes with seven design sizes ([#2290](https://github.com/leboncoin/spark-android/issues/2290)) ([1eaea15](https://github.com/leboncoin/spark-android/commit/1eaea15f7dec4955456b42f6d9dbc692bce0f245))


### Bug Fixes

* **avatar:** keep isOnline on deprecated UserAvatar ([#2336](https://github.com/leboncoin/spark-android/issues/2336)) ([cfb7487](https://github.com/leboncoin/spark-android/commit/cfb7487572a396047eb09b105211cbc7430e07d0))
* **ci:** remove the chat bot command workflow and mentions of calling the bot ([#2315](https://github.com/leboncoin/spark-android/issues/2315)) ([dedfac3](https://github.com/leboncoin/spark-android/commit/dedfac3f04b0257d824492ee381f71dd4012ac4c))
* **dropdown:** make the whole field area clickable ([#2303](https://github.com/leboncoin/spark-android/issues/2303)) ([8c86a92](https://github.com/leboncoin/spark-android/commit/8c86a92c075ba2195c56781fa3d50e728dca7a67))
* **gha:** conditionnal expression ([#2330](https://github.com/leboncoin/spark-android/issues/2330)) ([73ad5ed](https://github.com/leboncoin/spark-android/commit/73ad5ede76eec4e2f156f28b4dd8f8a565c7d20c))
* **snackbar:** match the outer margin and row padding to the spec ([#2312](https://github.com/leboncoin/spark-android/issues/2312)) ([80c47c5](https://github.com/leboncoin/spark-android/commit/80c47c542e6d166ed2c4a6f06395b244ceb0078c))
* **textfield:** stop the supporting message clipping at natural height ([#2325](https://github.com/leboncoin/spark-android/issues/2325)) ([fea5e32](https://github.com/leboncoin/spark-android/commit/fea5e32587a7d64745833b0a9b22e7f5714fffcc))
* **typography:** use static Nunito Sans on Xiaomi devices ([#2294](https://github.com/leboncoin/spark-android/issues/2294)) ([84215a8](https://github.com/leboncoin/spark-android/commit/84215a8b62bbe12c7bd292f6abdd8ac0ddb22ae6))
* use the filled cross icon on clear and remove actions ([#2318](https://github.com/leboncoin/spark-android/issues/2318)) ([c8cb658](https://github.com/leboncoin/spark-android/commit/c8cb658c7a3c3f071d9bbd4b867bd999055c6631))


### Miscellaneous

* **baseline:** regenerate baseline profiles ([#2293](https://github.com/leboncoin/spark-android/issues/2293)) ([beabfb7](https://github.com/leboncoin/spark-android/commit/beabfb7332af2e7be19cc1d5f175a83eb94e0a7e))
* **baseline:** regenerate baseline profiles ([#2317](https://github.com/leboncoin/spark-android/issues/2317)) ([15f4704](https://github.com/leboncoin/spark-android/commit/15f4704faf24083f6f37bcc9c55a78ef392312a4))
* **deps:** bump androidx.constraintlayout:constraintlayout from 2.2.1 to 2.2.2 ([#2148](https://github.com/leboncoin/spark-android/issues/2148)) ([b9737ba](https://github.com/leboncoin/spark-android/commit/b9737baa81ece0c63f63837a317d0df4b75e4731))
* **deps:** bump androidx.constraintlayout:constraintlayout-compose from 1.1.1 to 1.1.2 ([#2147](https://github.com/leboncoin/spark-android/issues/2147)) ([79f8bb5](https://github.com/leboncoin/spark-android/commit/79f8bb5fc58145481fe289e5323b2dfc1709e74f))
* **deps:** bump androidx.core:core-ktx from 1.19.0 to 1.19.1 ([#2299](https://github.com/leboncoin/spark-android/issues/2299)) ([d3f9112](https://github.com/leboncoin/spark-android/commit/d3f91123c18d3bdf54ea9d53ab11250f6dd1d3f7))
* **deps:** bump androidx.navigation:navigation-compose from 2.10.1 to 2.10.2 ([#2297](https://github.com/leboncoin/spark-android/issues/2297)) ([3a53e54](https://github.com/leboncoin/spark-android/commit/3a53e5476fd4505ef0a337b5afdbf0476247224a))
* **deps:** bump app.cash.paparazzi from 2.0.0-alpha04 to 2.0.0-alpha05.1 ([#1968](https://github.com/leboncoin/spark-android/issues/1968)) ([dfd8932](https://github.com/leboncoin/spark-android/commit/dfd893275ff5a61fe40aae982cd7e747b3342543))
* **deps:** bump com.composables:composeunstyled-disclosure from 2.10.0 to 2.10.1 ([#2335](https://github.com/leboncoin/spark-android/issues/2335)) ([bf4247e](https://github.com/leboncoin/spark-android/commit/bf4247eb9cfde6403a7f47527e68f8e681c4b81f))
* **deps:** bump com.diffplug.spotless from 8.10.2 to 8.10.3 ([#2304](https://github.com/leboncoin/spark-android/issues/2304)) ([7ecd160](https://github.com/leboncoin/spark-android/commit/7ecd16011a6c83f92e38f5545fc6ec1e781d9f75))
* **deps:** bump com.diffplug.spotless from 8.10.3 to 8.10.4 ([#2319](https://github.com/leboncoin/spark-android/issues/2319)) ([63fcd63](https://github.com/leboncoin/spark-android/commit/63fcd639814cb98f6b8e3e9c5b62edac89ac9dc3))
* **deps:** bump com.google.testparameterinjector:test-parameter-injector from 1.22 to 1.23 ([#2279](https://github.com/leboncoin/spark-android/issues/2279)) ([669dba7](https://github.com/leboncoin/spark-android/commit/669dba7ef9fd2d155881dffbc8ab5607b735ca38))
* **deps:** bump com.google.testparameterinjector:test-parameter-injector from 1.23 to 1.24 ([#2311](https://github.com/leboncoin/spark-android/issues/2311)) ([c33dcb8](https://github.com/leboncoin/spark-android/commit/c33dcb852b03348ad78c4bd01c985ecd7bcaa88a))
* **deps:** bump com.gradleup.tapmoc from 0.4.2 to 0.5.0 ([#2332](https://github.com/leboncoin/spark-android/issues/2332)) ([6a2dfc3](https://github.com/leboncoin/spark-android/commit/6a2dfc3f1735ff7ac68bf69a0e5dca0ca249e53d))
* **deps:** bump com.slack.lint.compose:compose-lint-checks from 1.6.0 to 1.6.1 ([#2321](https://github.com/leboncoin/spark-android/issues/2321)) ([1e8c95d](https://github.com/leboncoin/spark-android/commit/1e8c95ded35adcc4e1042e12f24e418ad5110c6d))
* **deps:** bump compose-multiplatform from 1.12.0 to 1.12.1 ([#2298](https://github.com/leboncoin/spark-android/issues/2298)) ([325e7a9](https://github.com/leboncoin/spark-android/commit/325e7a9e85d4614a48f7e43517a21e5320d0df99))
* **deps:** bump compose-multiplatform from 1.12.1 to 1.12.2 ([#2331](https://github.com/leboncoin/spark-android/issues/2331)) ([4b10cde](https://github.com/leboncoin/spark-android/commit/4b10cde5c2e700062d7aaf7694071f535f3aca5d))
* **deps:** bump github/codeql-action from 4.38.1 to 4.38.2 in /.github/workflows ([#2301](https://github.com/leboncoin/spark-android/issues/2301)) ([7dd9f25](https://github.com/leboncoin/spark-android/commit/7dd9f255c034cecd08f9962e4c1e359e27714cb2))
* **deps:** bump github/codeql-action from 4.38.2 to 4.38.3 in /.github/workflows ([#2324](https://github.com/leboncoin/spark-android/issues/2324)) ([53b9018](https://github.com/leboncoin/spark-android/commit/53b9018b6501c9bcc25eb17d5bcdcfff362de99c))
* **deps:** bump github/codeql-action from 4.38.3 to 4.39.0 in /.github/workflows ([#2334](https://github.com/leboncoin/spark-android/issues/2334)) ([7c8b77d](https://github.com/leboncoin/spark-android/commit/7c8b77d1322d04519f31e4bec066d43907221d8c))
* **deps:** bump gradle-wrapper from 9.7.1 to 9.8.0 ([#2300](https://github.com/leboncoin/spark-android/issues/2300)) ([0f9b2bb](https://github.com/leboncoin/spark-android/commit/0f9b2bb72ba1573607118a09cb24e326a74d71a4))
* **deps:** bump gradle-wrapper from 9.8.0 to 9.8.1 ([#2323](https://github.com/leboncoin/spark-android/issues/2323)) ([f3d4d5c](https://github.com/leboncoin/spark-android/commit/f3d4d5c9eb960f6d485b40f33daf7b916911c3d5))
* **deps:** bump gradle/actions/setup-gradle from 6.3.0 to 6.4.0 in /.github/actions/setup-gradle ([#2309](https://github.com/leboncoin/spark-android/issues/2309)) ([35dccc4](https://github.com/leboncoin/spark-android/commit/35dccc4f31c12b08dd8be5b67ff5deae75ae24f6))
* **deps:** bump kotlin from 2.4.20 to 2.4.21 ([#2320](https://github.com/leboncoin/spark-android/issues/2320)) ([c04f21f](https://github.com/leboncoin/spark-android/commit/c04f21f26c79bb9866b45b13a85ae49b6de802b9))
* **deps:** bump org.jetbrains.compose.material3.adaptive:adaptive from 1.2.0 to 1.3.0 ([#2322](https://github.com/leboncoin/spark-android/issues/2322)) ([97431d9](https://github.com/leboncoin/spark-android/commit/97431d9bbbd2b0848cf7e0daa8affceb76c5d930))
* **deps:** bump the android-build-tools group across 1 directory with 5 updates ([#2240](https://github.com/leboncoin/spark-android/issues/2240)) ([994d3e0](https://github.com/leboncoin/spark-android/commit/994d3e04547074d96bce74c6454abdc8e0b5d5bf))
* **deps:** bump the android-build-tools group with 5 updates ([#2327](https://github.com/leboncoin/spark-android/issues/2327)) ([a63b36e](https://github.com/leboncoin/spark-android/commit/a63b36eae937a5dd27fd1a43d6411fd76144c401))
* **deps:** bump zizmorcore/zizmor-action from 0.6.4 to 0.7.1 in /.github/workflows ([#2333](https://github.com/leboncoin/spark-android/issues/2333)) ([64574ad](https://github.com/leboncoin/spark-android/commit/64574ad1395c5026f13f845f7417b4958ccaf065))
* **gha:** migrate to self-repository syntax ([#2313](https://github.com/leboncoin/spark-android/issues/2313)) ([1d38e7c](https://github.com/leboncoin/spark-android/commit/1d38e7c20512603c1481a3a07891dfa001e3ac75))

## [4.1.0](https://github.com/leboncoin/spark-android/compare/4.0.0...4.1.0) (2026-09-22)


### Features

* add Focus, New, Business, and Service intents ([#2283](https://github.com/leboncoin/spark-android/issues/2283)) ([e35c543](https://github.com/leboncoin/spark-android/commit/e35c543eb5801795582b36104b2ad728fa2a6135))
* **shapes:** apply rebranded shapes ([#2281](https://github.com/leboncoin/spark-android/issues/2281)) ([0ae3c29](https://github.com/leboncoin/spark-android/commit/0ae3c290f321b7f1ee01df06e5b619dfe6ada602))


### Bug Fixes

* **build:** include spark-core and spark-annotation in nmcp aggregation ([#2267](https://github.com/leboncoin/spark-android/issues/2267)) ([5e5e0c0](https://github.com/leboncoin/spark-android/commit/5e5e0c0aa1e95e1470f6c015c6cbd91b549f2f59))
* **build:** pin animation-graphics version for spark-core publishing ([#2270](https://github.com/leboncoin/spark-android/issues/2270)) ([8d4ca8b](https://github.com/leboncoin/spark-android/commit/8d4ca8b16825ab6bd48473dc76477ab26c9b9ca4))
* **buttons:** use transparent background for outlined button variants ([#2277](https://github.com/leboncoin/spark-android/issues/2277)) ([7438603](https://github.com/leboncoin/spark-android/commit/743860327337e21158b92cee870d7c0beaaf14c5))
* **useravatar:** resolve Color.Unspecified before Surface background ([#2282](https://github.com/leboncoin/spark-android/issues/2282)) ([fcabcd5](https://github.com/leboncoin/spark-android/commit/fcabcd5382d316133d5c4abe2f0c2a4310cda9a9))


### Miscellaneous

* **baseline:** regenerate baseline profiles ([#2272](https://github.com/leboncoin/spark-android/issues/2272)) ([55df42a](https://github.com/leboncoin/spark-android/commit/55df42a7973163dbdf769a8c5a6aaeacc586af3e))
* **deps:** bump androidx.compose:compose-bom from 2026.08.00 to 2026.09.00 ([#2268](https://github.com/leboncoin/spark-android/issues/2268)) ([2b40dde](https://github.com/leboncoin/spark-android/commit/2b40dde868d7ca3a9f78cf503f5b65a34a11cc30))
* **deps:** bump com.composables:composeunstyled-disclosure from 2.9.2 to 2.10.0 ([#2278](https://github.com/leboncoin/spark-android/issues/2278)) ([9a0a46e](https://github.com/leboncoin/spark-android/commit/9a0a46ec273084fb16323ecc3db4da6a2df3f939))
* **deps:** bump com.github.skydoves:colorpicker-compose from 1.2.0 to 1.3.0 ([#2274](https://github.com/leboncoin/spark-android/issues/2274)) ([9ba3e7b](https://github.com/leboncoin/spark-android/commit/9ba3e7b50b8d05976057c1b937a072a113b30fcc))
* **deps:** bump github/codeql-action from 4.38.0 to 4.38.1 in /.github/workflows ([#2276](https://github.com/leboncoin/spark-android/issues/2276)) ([3f61821](https://github.com/leboncoin/spark-android/commit/3f61821daf8e7c0c477c3bb0f0bf5cc7a05129dc))
* **deps:** bump io.coil-kt.coil3:coil-bom from 3.6.2 to 3.6.3 ([#2280](https://github.com/leboncoin/spark-android/issues/2280)) ([7f17f15](https://github.com/leboncoin/spark-android/commit/7f17f1559a49fd1f1a6bd81a21e963904f929a85))


### Refactoring

* replace keyed LaunchedEffect with SideEffect ([#2265](https://github.com/leboncoin/spark-android/issues/2265)) ([fdfe068](https://github.com/leboncoin/spark-android/commit/fdfe06847d2378a7cfe29389217e58c2a6671dce))

## [4.0.0](https://github.com/leboncoin/spark-android/compare/3.7.0...4.0.0) (2026-09-16)


### ⚠ BREAKING CHANGES

* **tag:** add Tag.Ai variant and unify variants under Tag namespace ([#2238](https://github.com/leboncoin/spark-android/issues/2238))
* **intent:** remove deprecated Basic intent shims ([#1902](https://github.com/leboncoin/spark-android/issues/1902))

### Features

* **core:** extract spark-core KMP module with theme, tokens, and icons ([#1928](https://github.com/leboncoin/spark-android/issues/1928)) ([f5ce38c](https://github.com/leboncoin/spark-android/commit/f5ce38cb76dd3f8f5a48b27a7b7ee2d230b9e761))
* **intent:** remove deprecated Basic intent shims ([#1902](https://github.com/leboncoin/spark-android/issues/1902)) ([f906fd3](https://github.com/leboncoin/spark-android/commit/f906fd38d445cfdc0075c54d936ad128caa048b5))
* **tag:** add Tag.Ai variant and unify variants under Tag namespace ([#2238](https://github.com/leboncoin/spark-android/issues/2238)) ([8bfb9e4](https://github.com/leboncoin/spark-android/commit/8bfb9e48e318be451eb72fae4fbd093fbb52ac84))
* **typography:** add catalog example, configurator, and screenshots ([#2261](https://github.com/leboncoin/spark-android/issues/2261)) ([3d93266](https://github.com/leboncoin/spark-android/commit/3d932660d60c126daf7d5ac8c16575130d5ae55e))


### Miscellaneous

* **baseline:** regenerate baseline profiles ([#2254](https://github.com/leboncoin/spark-android/issues/2254)) ([d49b507](https://github.com/leboncoin/spark-android/commit/d49b507c3d992750cef2cc6db067952a424f7b71))
* **deps:** bump androidx-benchmark from 1.5.0-rc02 to 1.5.0 ([#2256](https://github.com/leboncoin/spark-android/issues/2256)) ([40d846b](https://github.com/leboncoin/spark-android/commit/40d846bfb647a54ac221e85300cd753937628d97))
* **deps:** bump androidx.compose:compose-bom from 2026.06.00 to 2026.08.00 ([#2173](https://github.com/leboncoin/spark-android/issues/2173)) ([d372c01](https://github.com/leboncoin/spark-android/commit/d372c016b683c9669cb43d0bce2daf7edc985b24))
* **deps:** bump androidx.navigation:navigation-compose from 2.10.0 to 2.10.1 ([#2257](https://github.com/leboncoin/spark-android/issues/2257)) ([dc13022](https://github.com/leboncoin/spark-android/commit/dc130225bdd8d6c26bae7b7be573b3fa072b018e))
* **deps:** bump com.diffplug.spotless from 8.10.1 to 8.10.2 ([#2247](https://github.com/leboncoin/spark-android/issues/2247)) ([e90775d](https://github.com/leboncoin/spark-android/commit/e90775d6e38defce845e2b5bfe545bef0f4b8b0c))
* **deps:** bump compose-multiplatform from 1.11.1 to 1.12.0 ([#2262](https://github.com/leboncoin/spark-android/issues/2262)) ([a118e2f](https://github.com/leboncoin/spark-android/commit/a118e2f016495e13cec09885036d7707978f460a))
* **deps:** bump filekit from 0.15.0 to 0.16.0 ([#2252](https://github.com/leboncoin/spark-android/issues/2252)) ([0139a47](https://github.com/leboncoin/spark-android/commit/0139a472628ddbdb4ae34f8db645bc3a82f25fe9))
* **deps:** bump github/codeql-action from 4.37.9 to 4.38.0 in /.github/workflows ([#2260](https://github.com/leboncoin/spark-android/issues/2260)) ([3f84d55](https://github.com/leboncoin/spark-android/commit/3f84d55c1a08db94eb0453c66f682888db7b055b))
* **deps:** bump io.coil-kt.coil3:coil-bom from 3.5.0 to 3.6.2 ([#2246](https://github.com/leboncoin/spark-android/issues/2246)) ([b52a71f](https://github.com/leboncoin/spark-android/commit/b52a71fdf6f06930b2d00e93168add8894762d2f))
* **deps:** bump kotlin from 2.4.10 to 2.4.20 ([#2251](https://github.com/leboncoin/spark-android/issues/2251)) ([23c7d27](https://github.com/leboncoin/spark-android/commit/23c7d27304150480c46d56ac32b70cfe1968893a))
* **deps:** bump robolectric to 4.17 ([#2263](https://github.com/leboncoin/spark-android/issues/2263)) ([6807658](https://github.com/leboncoin/spark-android/commit/6807658ecacee0a5f166fda24607d90a9abae889))
* **deps:** bump zizmorcore/zizmor-action from 0.6.3 to 0.6.4 in /.github/workflows ([#2259](https://github.com/leboncoin/spark-android/issues/2259)) ([b37ad74](https://github.com/leboncoin/spark-android/commit/b37ad7449cf47b3c82efa2d2a2e0b53b4aa7c81d))

## [3.7.0](https://github.com/leboncoin/spark-android/compare/3.6.2...3.7.0) (2026-09-10)


### Features

* **font:** use nunito variable font ([#2249](https://github.com/leboncoin/spark-android/issues/2249)) ([f2da744](https://github.com/leboncoin/spark-android/commit/f2da744ecec25f40735a267f202872a13ac7966b))


### Miscellaneous

* **baseline:** regenerate baseline profiles ([#2244](https://github.com/leboncoin/spark-android/issues/2244)) ([9003079](https://github.com/leboncoin/spark-android/commit/9003079df6a7cfcbe0ec1307cf01c2f74b6202ff))
* **deps:** bump actions/deploy-pages from 5.0.0 to 5.0.1 in /.github/workflows ([#2243](https://github.com/leboncoin/spark-android/issues/2243)) ([ead2692](https://github.com/leboncoin/spark-android/commit/ead2692c5e6eb74868a5c35e036511b54ce8e8bd))
* **deps:** bump com.gradleup.nmcp from 1.6.1 to 1.6.2 ([#2242](https://github.com/leboncoin/spark-android/issues/2242)) ([7c70109](https://github.com/leboncoin/spark-android/commit/7c701095c5b0891159fe3d73fe4ed12ef28173da))

## [3.6.2](https://github.com/leboncoin/spark-android/compare/3.6.1...3.6.2) (2026-09-02)


### Bug Fixes

* **tabgroup:** multiple component we produced outside of a layout ([#2237](https://github.com/leboncoin/spark-android/issues/2237)) ([f0e0c9c](https://github.com/leboncoin/spark-android/commit/f0e0c9cc4be6999de651d756fcc2cd8b3c5f0495))

## [3.6.1](https://github.com/leboncoin/spark-android/compare/3.6.0...3.6.1) (2026-09-02)


### Bug Fixes

* **switch:** correct unchecked and disabled track colors ([#2209](https://github.com/leboncoin/spark-android/issues/2209)) ([cfae260](https://github.com/leboncoin/spark-android/commit/cfae26030ff19af3661dceb9cfdd0bd1c53cc932))


### Miscellaneous

* **baseline:** regenerate baseline profiles ([#2224](https://github.com/leboncoin/spark-android/issues/2224)) ([07677a4](https://github.com/leboncoin/spark-android/commit/07677a45396a52b2783d1959a0c3ff01320a8caa))
* **deps:** bump actions/setup-java from 5 to 6 in /.github/actions/setup-java ([#2223](https://github.com/leboncoin/spark-android/issues/2223)) ([3c2e8c0](https://github.com/leboncoin/spark-android/commit/3c2e8c0e1d76c8101e68f6553e1d88055808ddae))
* **deps:** bump agp from 9.3.1 to 9.3.2 ([#2220](https://github.com/leboncoin/spark-android/issues/2220)) ([8243093](https://github.com/leboncoin/spark-android/commit/8243093954c8f4cf65a6745b1dde1cbf300f1f24))
* **deps:** bump androidx-benchmark from 1.5.0-beta01 to 1.5.0-rc01 ([#2219](https://github.com/leboncoin/spark-android/issues/2219)) ([2672216](https://github.com/leboncoin/spark-android/commit/2672216c6c07554f04d9fb7f5682397bf4b9944c))
* **deps:** bump androidx-benchmark from 1.5.0-rc01 to 1.5.0-rc02 ([#2228](https://github.com/leboncoin/spark-android/issues/2228)) ([2f6f861](https://github.com/leboncoin/spark-android/commit/2f6f8615f9166772a62880b0c2b6cb3b7ccf1af0))
* **deps:** bump androidx.navigation:navigation-compose from 2.9.8 to 2.10.0 ([#2226](https://github.com/leboncoin/spark-android/issues/2226)) ([1b389b7](https://github.com/leboncoin/spark-android/commit/1b389b73dfea743a369bc6e56436896e1a706f2f))
* **deps:** bump androidx.test.uiautomator:uiautomator from 2.3.0 to 2.4.0 ([#2222](https://github.com/leboncoin/spark-android/issues/2222)) ([a0e687f](https://github.com/leboncoin/spark-android/commit/a0e687f77911cfc4dc97d6b61c91833bc289f5ed))
* **deps:** bump com.composables:composeunstyled-disclosure from 2.9.0 to 2.9.2 ([#2235](https://github.com/leboncoin/spark-android/issues/2235)) ([ac3400d](https://github.com/leboncoin/spark-android/commit/ac3400de84b57a72039c7c642f49452b4b46ba37))
* **deps:** bump com.diffplug.spotless from 8.10.0 to 8.10.1 ([#2229](https://github.com/leboncoin/spark-android/issues/2229)) ([249306f](https://github.com/leboncoin/spark-android/commit/249306fe353dc670db00ee9a52906ab660d0b86c))
* **deps:** bump com.slack.lint.compose:compose-lint-checks from 1.5.4 to 1.6.0 ([#2227](https://github.com/leboncoin/spark-android/issues/2227)) ([146fd49](https://github.com/leboncoin/spark-android/commit/146fd494191806f4abb100760261ca88acc6908c))
* **deps:** bump github/codeql-action from 4.37.7 to 4.37.8 in /.github/workflows ([#2221](https://github.com/leboncoin/spark-android/issues/2221)) ([e9cb653](https://github.com/leboncoin/spark-android/commit/e9cb65396f74ddadf4ad25d04a5d4e189e2d034a))
* **deps:** bump github/codeql-action from 4.37.8 to 4.37.9 in /.github/workflows ([#2231](https://github.com/leboncoin/spark-android/issues/2231)) ([6426237](https://github.com/leboncoin/spark-android/commit/64262375fa3ece3bcac839b31847112d9a735307))
* **deps:** bump gradle-wrapper from 9.7.0 to 9.7.1 ([#2218](https://github.com/leboncoin/spark-android/issues/2218)) ([7ab45ff](https://github.com/leboncoin/spark-android/commit/7ab45ff42f31fd65f20640bd610e042e4c09d6be))
* **deps:** bump org.jetbrains.kotlinx:kotlinx-collections-immutable from 0.5.1 to 0.5.2 ([#2232](https://github.com/leboncoin/spark-android/issues/2232)) ([30bf916](https://github.com/leboncoin/spark-android/commit/30bf9169f8865cd8bab351e2e9f8cc5029c5fc1a))
* **deps:** bump zizmorcore/zizmor-action from 0.6.2 to 0.6.3 in /.github/workflows ([#2234](https://github.com/leboncoin/spark-android/issues/2234)) ([4bf346d](https://github.com/leboncoin/spark-android/commit/4bf346d42d97bbd8ce4bf84546264a4d1336a6d1))
* remove @SimonMarquis from CODEOWNERS ([#2216](https://github.com/leboncoin/spark-android/issues/2216)) ([bc5abd5](https://github.com/leboncoin/spark-android/commit/bc5abd5cf25ebddf3bf40049a1c22587321000d2))
* remove @SimonMarquis from CODEOWNERS for global path ([#2215](https://github.com/leboncoin/spark-android/issues/2215)) ([be77ce4](https://github.com/leboncoin/spark-android/commit/be77ce41723de9f7cf20109eb2699089287bf9c3))


### Documentation

* add documentation screenshots for remaining Spark components ([#2212](https://github.com/leboncoin/spark-android/issues/2212)) ([1bc7561](https://github.com/leboncoin/spark-android/commit/1bc7561ce40d37482b16ecf965f75cb94be9da32))
* adopt sparkDocSnapshot in doc tests and add KDoc image references ([#2210](https://github.com/leboncoin/spark-android/issues/2210)) ([bb9e70d](https://github.com/leboncoin/spark-android/commit/bb9e70da1ebf8f0ff294a3e027b15cc3a07e1fbc))
* **placeholder:** add screenshots to KDoc for placeholder modifiers ([#2211](https://github.com/leboncoin/spark-android/issues/2211)) ([e25f7ca](https://github.com/leboncoin/spark-android/commit/e25f7cac1759a06afc2742dc00dc6b152a3d693a))

## [3.6.0](https://github.com/leboncoin/spark-android/compare/3.5.2...3.6.0) (2026-08-21)


### Features

* **benchmark:** add macrobenchmark module with baseline profiles and CI ([#2158](https://github.com/leboncoin/spark-android/issues/2158)) ([25b38fa](https://github.com/leboncoin/spark-android/commit/25b38fac7ee0ec24baa14f27bdbffe6bb8201e46))
* **icons:** update icons ([#2206](https://github.com/leboncoin/spark-android/issues/2206)) ([d43e781](https://github.com/leboncoin/spark-android/commit/d43e781bf46e5a7557caf2b945f439538aa9d214))

## [3.5.2](https://github.com/leboncoin/spark-android/compare/3.5.1...3.5.2) (2026-08-20)


### Bug Fixes

* **tabgroup:** remove background ([#2194](https://github.com/leboncoin/spark-android/issues/2194)) ([4dd3967](https://github.com/leboncoin/spark-android/commit/4dd3967088f24be1385f991e55061f9ac801f7c2))


### Miscellaneous

* **deps:** bump com.diffplug.spotless from 8.9.0 to 8.10.0 ([#2193](https://github.com/leboncoin/spark-android/issues/2193)) ([156e412](https://github.com/leboncoin/spark-android/commit/156e4128301a214ccc49eb41e32a60d69dca0efc))


### Refactoring

* **image:** inline FoundationImage and remove SparkIllustration wrapper ([#2187](https://github.com/leboncoin/spark-android/issues/2187)) ([fcf8e71](https://github.com/leboncoin/spark-android/commit/fcf8e715f4ee55282e0f5630e635490439c008f6))

## [3.5.1](https://github.com/leboncoin/spark-android/compare/3.5.0...3.5.1) (2026-08-19)


### Bug Fixes

* **drawer:** use SparkTheme.shapes for the default drawer shape ([#2180](https://github.com/leboncoin/spark-android/issues/2180)) ([fc8b6ee](https://github.com/leboncoin/spark-android/commit/fc8b6ee4045307e8087c378eb5a7946db5d2fe34))
* **fileupload:** forward size, icon and iconSide to the underlying button ([#2179](https://github.com/leboncoin/spark-android/issues/2179)) ([f493671](https://github.com/leboncoin/spark-android/commit/f493671903bd9f30473246edb9dbd97da2e42bbd))
* **popover:** remove empty CompositionLocalProvider wrapper ([#2186](https://github.com/leboncoin/spark-android/issues/2186)) ([772c477](https://github.com/leboncoin/spark-android/commit/772c477e658ddf43bd1e56ac12d13116dd3fc45f))
* **progress:** forward style param and use fastForEachIndexed ([#2181](https://github.com/leboncoin/spark-android/issues/2181)) ([8bc3913](https://github.com/leboncoin/spark-android/commit/8bc39135c381bbc69dc61e2c0d288404a44cdec6))
* **rating:** read value directly without remember ([#2182](https://github.com/leboncoin/spark-android/issues/2182)) ([2fc1ccc](https://github.com/leboncoin/spark-android/commit/2fc1ccc22260dc52d0bb12a8fc5b610a4b215a46))
* **res:** key annotated plural string caches on count and format args ([#2178](https://github.com/leboncoin/spark-android/issues/2178)) ([aeac099](https://github.com/leboncoin/spark-android/commit/aeac099ef9538318c187f8b6b7f9e533f95be0b9))
* **snackbar:** remove dead ImageRequest.Builder allocation ([#2177](https://github.com/leboncoin/spark-android/issues/2177)) ([c7f5b59](https://github.com/leboncoin/spark-android/commit/c7f5b594cac91762cc8704f2ee1b60c1ed884b25))
* **stepper:** expose placeholder in public API ([#2191](https://github.com/leboncoin/spark-android/issues/2191)) ([6dd3fc3](https://github.com/leboncoin/spark-android/commit/6dd3fc38d6fddd5d0e92ce837b49ff309d8ee412))


### Miscellaneous

* **deps:** remove unused compose material3 dependency ([#2188](https://github.com/leboncoin/spark-android/issues/2188)) ([fef0b38](https://github.com/leboncoin/spark-android/commit/fef0b3860b4c3202448076c080bde70cfe9d0164))
* **divider:** remove commented-out debug text ([#2189](https://github.com/leboncoin/spark-android/issues/2189)) ([6e943b1](https://github.com/leboncoin/spark-android/commit/6e943b1c3c2c979c39689f7ec2f5d9e478d99147))
* **progress:** remove unused spinner animation constants ([#2183](https://github.com/leboncoin/spark-android/issues/2183)) ([6ae727f](https://github.com/leboncoin/spark-android/commit/6ae727ffcc1eb2e34549ae34eeeaa4600323dc72))
* **res:** remove unused large string annotation mapping ([#2185](https://github.com/leboncoin/spark-android/issues/2185)) ([c78484a](https://github.com/leboncoin/spark-android/commit/c78484a3d82818ce6064b96570be3904675f049a))


### Refactoring

* **dialog:** remove landscape illustration from ModalScaffold ([#2184](https://github.com/leboncoin/spark-android/issues/2184)) ([b3cedbc](https://github.com/leboncoin/spark-android/commit/b3cedbca1cde7a7e1785a3805ff8378dc466f18a))

## [3.5.0](https://github.com/leboncoin/spark-android/compare/3.4.0...3.5.0) (2026-08-18)


### Features

* **segmented-control:** Conform component shape and padding to specs ([#2169](https://github.com/leboncoin/spark-android/issues/2169)) ([5b93b52](https://github.com/leboncoin/spark-android/commit/5b93b52e7ae0d42c02923e3d0aa4dafdd4aaebf5))
* **stepper:** introduce Nudger and Input variants with new Stepper object API ([#2163](https://github.com/leboncoin/spark-android/issues/2163)) ([9a4094f](https://github.com/leboncoin/spark-android/commit/9a4094f6105c54494845dad8b2edad718b3c5622))
* **tokens:** make highlight text weight themeable ([#2175](https://github.com/leboncoin/spark-android/issues/2175)) ([59ccfc7](https://github.com/leboncoin/spark-android/commit/59ccfc7cad4dabdf293915b4f848770e5460c4b4))


### Bug Fixes

* **build:** support Gradle Isolated Projects ([#2168](https://github.com/leboncoin/spark-android/issues/2168)) ([b371dc2](https://github.com/leboncoin/spark-android/commit/b371dc2da8385c99781ea3942cd1e8efd5a19414))
* **ci:** restore credentials in dependabot baseline job ([#2164](https://github.com/leboncoin/spark-android/issues/2164)) ([9b44006](https://github.com/leboncoin/spark-android/commit/9b44006214ef5085ac57d79a7d89315c74fcab85))
* **lint:** remove unneeded Composable annotation from ComposeRedundantComposable rule ([#2006](https://github.com/leboncoin/spark-android/issues/2006)) ([a829e8a](https://github.com/leboncoin/spark-android/commit/a829e8a1fbfef3383854edc46e5056dc70fa03f5))


### Miscellaneous

* **deps:** bump actions/checkout from 7.0.0 to 7.0.1 in /.github/workflows ([#2083](https://github.com/leboncoin/spark-android/issues/2083)) ([78b3947](https://github.com/leboncoin/spark-android/commit/78b394700272583558f7ea984f8d11145f4a1524))
* **deps:** bump androidx-appCompat from 1.7.1 to 1.8.0 ([#2170](https://github.com/leboncoin/spark-android/issues/2170)) ([6668118](https://github.com/leboncoin/spark-android/commit/66681181ff32b8240133770e693639891460669b))
* **deps:** bump com.diffplug.spotless from 8.8.0 to 8.9.0 ([#2136](https://github.com/leboncoin/spark-android/issues/2136)) ([71230ca](https://github.com/leboncoin/spark-android/commit/71230ca56dadb5b988aa7038ad5b4d3b6fa2ec9d))
* **deps:** bump com.slack.lint.compose:compose-lint-checks from 1.4.3 to 1.5.4 ([#2171](https://github.com/leboncoin/spark-android/issues/2171)) ([1df7299](https://github.com/leboncoin/spark-android/commit/1df72992a19dac47e40329de4cf309b9bec2f2c4))
* **deps:** bump filekit from 0.14.2 to 0.15.0 ([#2162](https://github.com/leboncoin/spark-android/issues/2162)) ([410df35](https://github.com/leboncoin/spark-android/commit/410df3528722e83c09c33c052ee444bc74dd3bf3))
* **deps:** bump github/codeql-action from 4 to 4.37.4 in /.github/workflows ([#2154](https://github.com/leboncoin/spark-android/issues/2154)) ([8b2eb05](https://github.com/leboncoin/spark-android/commit/8b2eb05c8dd15a1201e8e24dffdf266695db0769))
* **deps:** bump github/codeql-action from 4.37.4 to 4.37.7 in /.github/workflows ([#2174](https://github.com/leboncoin/spark-android/issues/2174)) ([00d45a7](https://github.com/leboncoin/spark-android/commit/00d45a7cc421a21bc8a13998752c423f09660c23))
* **deps:** bump gradle-wrapper from 9.6.1 to 9.7.0 ([#2160](https://github.com/leboncoin/spark-android/issues/2160)) ([21d3bb5](https://github.com/leboncoin/spark-android/commit/21d3bb5a331b4eb8c558ca1a7e19ef4fa5f31b4f))
* **deps:** bump gradle/actions/setup-gradle from 6.2.0 to 6.3.0 in /.github/actions/setup-gradle ([#2156](https://github.com/leboncoin/spark-android/issues/2156)) ([63e3746](https://github.com/leboncoin/spark-android/commit/63e3746339496b6ee4497d01ac6edfbf6a8007f2))
* **deps:** bump org.jetbrains.kotlinx:kotlinx-collections-immutable from 0.5.0 to 0.5.1 ([#2097](https://github.com/leboncoin/spark-android/issues/2097)) ([79b22ad](https://github.com/leboncoin/spark-android/commit/79b22ad8473d8d41afcab7b78f78e297d7c3bde6))
* **deps:** bump toshimaru/auto-author-assign from 3.0.3 to 3.1.0 in /.github/workflows ([#2172](https://github.com/leboncoin/spark-android/issues/2172)) ([2319043](https://github.com/leboncoin/spark-android/commit/23190437e1e78525f644b7cd65ce76d00f2d77c9))
* **deps:** bump zizmorcore/zizmor-action from 0.6.1 to 0.6.2 in /.github/workflows ([#2155](https://github.com/leboncoin/spark-android/issues/2155)) ([e99a17e](https://github.com/leboncoin/spark-android/commit/e99a17e6ca360de162da8f4711c6d58f8e165107))
* **llm:** Ignore folder and files that contextualize the repo ([#2176](https://github.com/leboncoin/spark-android/issues/2176)) ([532139e](https://github.com/leboncoin/spark-android/commit/532139e52d709e44426a9a48bfb25c8ccfd8dc4c))


### Documentation

* fix KDoc URL in README ([#2159](https://github.com/leboncoin/spark-android/issues/2159)) ([dea36e4](https://github.com/leboncoin/spark-android/commit/dea36e45da58c5fe094cb07b8faf7f9a46b66b39))
* **progress:** add ProgressIndicators.md and update Spinner.md with … ([#2151](https://github.com/leboncoin/spark-android/issues/2151)) ([ccbae5c](https://github.com/leboncoin/spark-android/commit/ccbae5c3d533f19f90e8722bb7f18749f447e04a))
* standardize generator script command ([#2161](https://github.com/leboncoin/spark-android/issues/2161)) ([6819d15](https://github.com/leboncoin/spark-android/commit/6819d15436f499e950f7f1a5336a5f4e006abf40))

## [3.4.0](https://github.com/leboncoin/spark-android/compare/3.3.0...3.4.0) (2026-08-03)


### Features

* **icons:** update icons ([#2152](https://github.com/leboncoin/spark-android/issues/2152)) ([927fed6](https://github.com/leboncoin/spark-android/commit/927fed625e3f725d0565765a6f7c7cc3362fb373))


### Miscellaneous

* promote slider API to stable ([#2137](https://github.com/leboncoin/spark-android/issues/2137)) ([72889cc](https://github.com/leboncoin/spark-android/commit/72889cc56ee834d03949adea96a027826cbc420f))


### Documentation

* add 3.0 migration guide to UPGRADING.md ([#2139](https://github.com/leboncoin/spark-android/issues/2139)) ([3a2025b](https://github.com/leboncoin/spark-android/commit/3a2025ba158d2edb2a123da667863b9612dcecd4))
* add localisation change type to changelog guide ([#2141](https://github.com/leboncoin/spark-android/issues/2141)) ([5145100](https://github.com/leboncoin/spark-android/commit/5145100ce89e8344b97ed03d573cb819ae5aad53))
* add useRebrandedButtons to feature flag sample ([#2144](https://github.com/leboncoin/spark-android/issues/2144)) ([fda905a](https://github.com/leboncoin/spark-android/commit/fda905a773653f41d95f782eb5b0dbf42b8c31f2))
* fix ABI update task name ([#2145](https://github.com/leboncoin/spark-android/issues/2145)) ([0e2bf6f](https://github.com/leboncoin/spark-android/commit/0e2bf6f0186e632e444d9a6a4bd688fdc119f8b5))
* fix checkbox state sample ([#2146](https://github.com/leboncoin/spark-android/issues/2146)) ([eea1cc8](https://github.com/leboncoin/spark-android/commit/eea1cc853003d96f98dfd3b841c1e5738333925f))
* polish and correct code comments across the codebase ([#2098](https://github.com/leboncoin/spark-android/issues/2098)) ([dc534be](https://github.com/leboncoin/spark-android/commit/dc534bea0e9ac4650563531c5880bbeb27d207e8))
* standardise accessibility standard reference to RAAM ([#2134](https://github.com/leboncoin/spark-android/issues/2134)) ([854840a](https://github.com/leboncoin/spark-android/commit/854840a6e3f6c51d9d378eafe35262c67e1bb159))
* **tags:** fix code fence ([#2150](https://github.com/leboncoin/spark-android/issues/2150)) ([1347c22](https://github.com/leboncoin/spark-android/commit/1347c229ca44e75f2c467c9f07d3a30ab086ec37))

## [3.3.0](https://github.com/leboncoin/spark-android/compare/3.2.0...3.3.0) (2026-07-24)


### Features

* **button:** add a flag to map legacy to new buttons ([#2091](https://github.com/leboncoin/spark-android/issues/2091)) ([24546f4](https://github.com/leboncoin/spark-android/commit/24546f44733b52365650bd10ea228c3bc07d45ee))
* **button:** Add rebranded buttons ([#2081](https://github.com/leboncoin/spark-android/issues/2081)) ([c612bb4](https://github.com/leboncoin/spark-android/commit/c612bb4dd6567174feec84b67338e6246fe790f8))


### Bug Fixes

* **catalog:** use correct drawable prefix when navigating to icon detail ([#2093](https://github.com/leboncoin/spark-android/issues/2093)) ([0c75c5d](https://github.com/leboncoin/spark-android/commit/0c75c5d2c77b5d6184eaeb024388c8227e1383a9))


### Miscellaneous

* **deps:** bump actions/setup-python from 6 to 7 in /.github/workflows ([#2082](https://github.com/leboncoin/spark-android/issues/2082)) ([2114290](https://github.com/leboncoin/spark-android/commit/2114290273d4c443b0f97b921c54ce7e55fb37d2))
* **deps:** bump agp from 9.2.1 to 9.3.0 ([#2075](https://github.com/leboncoin/spark-android/issues/2075)) ([872a938](https://github.com/leboncoin/spark-android/commit/872a93808a2ad8b0d7677936f5573aa7e65be086))
* **deps:** bump agp from 9.3.0 to 9.3.1 ([#2095](https://github.com/leboncoin/spark-android/issues/2095)) ([2c53273](https://github.com/leboncoin/spark-android/commit/2c532733e781832e6f4191803b23be192d9f9d58))
* **deps:** bump com.composables:composeunstyled-disclosure from 2.8.2 to 2.9.0 ([#2084](https://github.com/leboncoin/spark-android/issues/2084)) ([d4e9d4c](https://github.com/leboncoin/spark-android/commit/d4e9d4c049cf626204c14dbe3971d28e6929fed2))
* **deps:** bump kotlin from 2.4.0 to 2.4.10 ([#2076](https://github.com/leboncoin/spark-android/issues/2076)) ([8d53fb3](https://github.com/leboncoin/spark-android/commit/8d53fb338dfd195df1d7c5df316c4d9f667c7368))
* **deps:** bump org.jetbrains.kotlinx:kotlinx-collections-immutable from 0.4.0 to 0.5.0 ([#2018](https://github.com/leboncoin/spark-android/issues/2018)) ([d725624](https://github.com/leboncoin/spark-android/commit/d725624e36e75404e38ff2dd0731d26786814fc0))
* **deps:** bump the android-build-tools group across 1 directory with 9 updates ([#2094](https://github.com/leboncoin/spark-android/issues/2094)) ([f95a492](https://github.com/leboncoin/spark-android/commit/f95a492642211ac56dd3e0bc7e1443b4e0c3cc00))
* **deps:** bump zizmorcore/zizmor-action from 0.5.7 to 0.6.0 in /.github/workflows ([#2077](https://github.com/leboncoin/spark-android/issues/2077)) ([4d2f686](https://github.com/leboncoin/spark-android/commit/4d2f686bbc4878b72b077ba9a481bb24fe12f2e4))
* **deps:** bump zizmorcore/zizmor-action from 0.6.0 to 0.6.1 in /.github/workflows ([#2096](https://github.com/leboncoin/spark-android/issues/2096)) ([dac75a7](https://github.com/leboncoin/spark-android/commit/dac75a74b5c528bfb9323eed6a1a805256c59658))

## [3.2.0](https://github.com/leboncoin/spark-android/compare/3.1.0...3.2.0) (2026-07-22)


### Features

* **card:** card highlight outlined ([#2089](https://github.com/leboncoin/spark-android/issues/2089)) ([8326aba](https://github.com/leboncoin/spark-android/commit/8326abafdf4e58b7d8380bbf77e79009a4bb9067))


### Miscellaneous

* **gradle:** enable parallel for android studio ([#2087](https://github.com/leboncoin/spark-android/issues/2087)) ([3a744e1](https://github.com/leboncoin/spark-android/commit/3a744e152ff869ee559835a3b266525829c242d6))

## [3.1.0](https://github.com/leboncoin/spark-android/compare/3.0.1...3.1.0) (2026-07-22)


### Features

* **icons:** update icons ([#2080](https://github.com/leboncoin/spark-android/issues/2080)) ([267c81f](https://github.com/leboncoin/spark-android/commit/267c81fc1f314761e56672a6c0906b3c9200e944))

## [3.0.1](https://github.com/leboncoin/spark-android/compare/3.0.0...3.0.1) (2026-07-16)


### Bug Fixes

* **toggle:** remove the horizontal padding on toggles with a label ([#2078](https://github.com/leboncoin/spark-android/issues/2078)) ([67ecb0e](https://github.com/leboncoin/spark-android/commit/67ecb0e08ae2e39b952c4c42124573c9aa6fcfc6))

## [3.0.0](https://github.com/leboncoin/spark-android/compare/2.7.0...3.0.0) (2026-07-15)


### ⚠ BREAKING CHANGES

* **toggles:** remove apis for content-side and deprecated intents ([#2032](https://github.com/leboncoin/spark-android/issues/2032))

### Features

* **buttons:** add new AI intent ([#2055](https://github.com/leboncoin/spark-android/issues/2055)) ([d2186fc](https://github.com/leboncoin/spark-android/commit/d2186fc52a3b104e4b6e08dab88a4e4efe83f958))
* **icons:** update icons ([#2068](https://github.com/leboncoin/spark-android/issues/2068)) ([ba18900](https://github.com/leboncoin/spark-android/commit/ba18900da05d7c383c61f84430576f900da04936))
* **segmentedcontrol:** extract animation logic as public API and adjust tokens ([#2070](https://github.com/leboncoin/spark-android/issues/2070)) ([c0ed16d](https://github.com/leboncoin/spark-android/commit/c0ed16d0274326d1fe46fb9a823c2ff0fcc16f8b))


### Bug Fixes

* **ci:** handle cherry-pick conflicts in icon hotfix workflow ([f614f5d](https://github.com/leboncoin/spark-android/commit/f614f5dd0cc744a3bbffeebf948dbbb1303d4557))
* **ci:** remove extra " that broke icon update pr creation ([7dcb7be](https://github.com/leboncoin/spark-android/commit/7dcb7be899b5c4f4594bb348cc3664dac7681e5e))
* **ci:** the push was not authenticated anymore with persist-credentials: false ([57eff4e](https://github.com/leboncoin/spark-android/commit/57eff4eed9bde882c628ef856ccfb91b6ca07de2))
* **ci:** update icon hotfix workflow trigger to github-actions[bot] ([95b3974](https://github.com/leboncoin/spark-android/commit/95b3974ccf7d50c1a62c71bc9002b2d8a7a1e252))
* **ci:** update the release-please last version sha to 2.7.0 ([9819f48](https://github.com/leboncoin/spark-android/commit/9819f48fc8e899795b7bc8cef28bde55565435e1))
* **ci:** use release tag instead of pushed tags to start the backmerge-hotfix workflow ([766731f](https://github.com/leboncoin/spark-android/commit/766731f4e08686478fa3cd4785fd10bc6c4fd67e))
* **icons:** update icons ([#2050](https://github.com/leboncoin/spark-android/issues/2050)) ([55f094a](https://github.com/leboncoin/spark-android/commit/55f094a5c5d14a293f847a06a88cde4394a6ce5d))
* **icons:** update icons ([#2050](https://github.com/leboncoin/spark-android/issues/2050)) ([de52d06](https://github.com/leboncoin/spark-android/commit/de52d06e7825ca0196203e12ab50e8a793b724d3))
* **icons:** update icons ([#2064](https://github.com/leboncoin/spark-android/issues/2064)) ([bc1821b](https://github.com/leboncoin/spark-android/commit/bc1821b2bf5948b32fa085d79e401190bc821d5c))
* **screenshot:** update the circular meter golden screenshots ([#2033](https://github.com/leboncoin/spark-android/issues/2033)) ([4004aed](https://github.com/leboncoin/spark-android/commit/4004aed5c5463198eca5b578761beb0b33b1602a))


### Miscellaneous

* **ci:** add `persist-credentials: false` to every checkout action that don't need credential propagation ([#2044](https://github.com/leboncoin/spark-android/issues/2044)) ([1d154cf](https://github.com/leboncoin/spark-android/commit/1d154cfe446f209cf39e0c86aab8cec3696d2f56))
* **ci:** add setup-kotlin action to install Kotlin 2.3.21 ([#2053](https://github.com/leboncoin/spark-android/issues/2053)) ([5ae4124](https://github.com/leboncoin/spark-android/commit/5ae4124e5f6c266fcd27b439fb217eb166ace2fd))
* **ci:** pin release please gha version ([#2043](https://github.com/leboncoin/spark-android/issues/2043)) ([56d2b39](https://github.com/leboncoin/spark-android/commit/56d2b395e71ed030b12fbf71dd31095252eaf97d))
* **ci:** remove the backmerge-workflow as it  is flawed for our process ([89478bb](https://github.com/leboncoin/spark-android/commit/89478bb8509383e8bfdbb46bb81b829d73bc2c96))
* **deps:** bump actions/cache from 5 to 6 in /.github/actions/diffuse-aar ([#2052](https://github.com/leboncoin/spark-android/issues/2052)) ([85bcf45](https://github.com/leboncoin/spark-android/commit/85bcf4503b878514ce6ee2e35f4a49ee70be018c))
* **deps:** bump actions/cache from 5 to 6 in /.github/actions/setup-kotlin ([#2057](https://github.com/leboncoin/spark-android/issues/2057)) ([7129459](https://github.com/leboncoin/spark-android/commit/7129459635086be1d653dea50cdd524bac70e8e1))
* **deps:** bump actions/checkout from 6 to 7 in /.github/actions/dependencyguard-baseline ([#2039](https://github.com/leboncoin/spark-android/issues/2039)) ([726f656](https://github.com/leboncoin/spark-android/commit/726f6562af106f4ba61fc24ef68199103f77f560))
* **deps:** bump actions/checkout from 6 to 7 in /.github/actions/paparazzi-golden-images ([#2040](https://github.com/leboncoin/spark-android/issues/2040)) ([fbdaf3f](https://github.com/leboncoin/spark-android/commit/fbdaf3f92913f56597390507a5af002c27a46838))
* **deps:** bump actions/checkout from 6 to 7 in /.github/actions/spotless-apply ([#2041](https://github.com/leboncoin/spark-android/issues/2041)) ([66a408c](https://github.com/leboncoin/spark-android/commit/66a408c837b43c14a6e82b0ad2ae1c7bc69e8388))
* **deps:** bump actions/checkout from 6 to 7 in /.github/workflows ([#2042](https://github.com/leboncoin/spark-android/issues/2042)) ([a44240c](https://github.com/leboncoin/spark-android/commit/a44240c93ba67d0e64ff5680caf188db8c39554d))
* **deps:** bump androidx.compose:compose-bom from 2026.05.01 to 2026.06.00 ([#2036](https://github.com/leboncoin/spark-android/issues/2036)) ([e7c533d](https://github.com/leboncoin/spark-android/commit/e7c533dfbde14279f17f83479ffb241c4712fbcd))
* **deps:** bump androidx.core:core-ktx from 1.18.0 to 1.19.0 ([#2012](https://github.com/leboncoin/spark-android/issues/2012)) ([d67f045](https://github.com/leboncoin/spark-android/commit/d67f045849a1bdb2939a9b425d624a267a414d19))
* **deps:** bump androidx.lifecycle:lifecycle-runtime-compose from 2.10.0 to 2.11.0 ([#2035](https://github.com/leboncoin/spark-android/issues/2035)) ([63e3862](https://github.com/leboncoin/spark-android/commit/63e386210ce61c65ac4da947166f46e71f670405))
* **deps:** bump androidx.lifecycle:lifecycle-viewmodel from 2.10.0 to 2.11.0 ([#2034](https://github.com/leboncoin/spark-android/issues/2034)) ([15bfe9f](https://github.com/leboncoin/spark-android/commit/15bfe9fe1cded5b308084e358c076898d6c312bd))
* **deps:** bump com.composables:composeunstyled-disclosure from 2.6.0 to 2.7.0 ([#2030](https://github.com/leboncoin/spark-android/issues/2030)) ([8b6115a](https://github.com/leboncoin/spark-android/commit/8b6115aa5460cebb62d2223076e4781b1696a0f5))
* **deps:** bump com.composables:composeunstyled-disclosure from 2.7.0 to 2.8.2 ([#2072](https://github.com/leboncoin/spark-android/issues/2072)) ([75ad7c0](https://github.com/leboncoin/spark-android/commit/75ad7c0c1dd02869bcfd1e7810b9f677fa535d2f))
* **deps:** bump com.diffplug.spotless from 8.6.0 to 8.7.0 ([#2031](https://github.com/leboncoin/spark-android/issues/2031)) ([92f23d6](https://github.com/leboncoin/spark-android/commit/92f23d6960d6d4baa633a796b97fb6e429cb7478))
* **deps:** bump com.diffplug.spotless from 8.7.0 to 8.8.0 ([#2061](https://github.com/leboncoin/spark-android/issues/2061)) ([337997c](https://github.com/leboncoin/spark-android/commit/337997c34a4001455b1b8cb2c5761aca4f56f5a5))
* **deps:** bump com.google.accompanist:accompanist-drawablepainter from 0.36.0 to 0.37.3 ([#2051](https://github.com/leboncoin/spark-android/issues/2051)) ([d202101](https://github.com/leboncoin/spark-android/commit/d20210122f6368eac28d6db58648ebd7466c8a08))
* **deps:** bump com.gradleup.nmcp from 1.5.0 to 1.6.0 ([#2046](https://github.com/leboncoin/spark-android/issues/2046)) ([c196eb6](https://github.com/leboncoin/spark-android/commit/c196eb6e6260e41f712b3cdd4195326b4e5e340d))
* **deps:** bump com.gradleup.nmcp from 1.6.0 to 1.6.1 ([#2063](https://github.com/leboncoin/spark-android/issues/2063)) ([96a3e8a](https://github.com/leboncoin/spark-android/commit/96a3e8ac65dbf08d9bec744b631e2d3530e9b7f0))
* **deps:** bump filekit from 0.14.1 to 0.14.2 ([#2025](https://github.com/leboncoin/spark-android/issues/2025)) ([d1ab2a8](https://github.com/leboncoin/spark-android/commit/d1ab2a819ec109ce10c26042cca525c93d68ebb2))
* **deps:** bump gradle-wrapper from 9.5.1 to 9.6.0 ([#2038](https://github.com/leboncoin/spark-android/issues/2038)) ([a59b8f8](https://github.com/leboncoin/spark-android/commit/a59b8f88db1eb2e4f923080441272dc6d1525dc8))
* **deps:** bump gradle-wrapper from 9.6.0 to 9.6.1 ([#2060](https://github.com/leboncoin/spark-android/issues/2060)) ([45fb6c6](https://github.com/leboncoin/spark-android/commit/45fb6c6f82e2943e0c01e935372595d1e1850c6e))
* **deps:** bump gradle/actions from 6.1.1 to 6.2.0 in /.github/actions/setup-gradle ([#2026](https://github.com/leboncoin/spark-android/issues/2026)) ([fc9e5df](https://github.com/leboncoin/spark-android/commit/fc9e5df5e0e938958e5293b65be733ee85cab45f))
* **deps:** bump io.coil-kt.coil3:coil-bom from 3.4.0 to 3.5.0 ([#2021](https://github.com/leboncoin/spark-android/issues/2021)) ([b564e8b](https://github.com/leboncoin/spark-android/commit/b564e8b26bb1d917eed94776eb5aafa30c299999))
* **deps:** bump kotlin from 2.3.21 to 2.4.0 ([#2009](https://github.com/leboncoin/spark-android/issues/2009)) ([9dbddc7](https://github.com/leboncoin/spark-android/commit/9dbddc7a47bd10f948cb027dfa3e0e4c83954d65))
* **deps:** bump toshimaru/auto-author-assign from 3.0.2 to 3.0.3 in /.github/workflows ([#2027](https://github.com/leboncoin/spark-android/issues/2027)) ([e1664b9](https://github.com/leboncoin/spark-android/commit/e1664b9b9c663661d35ea88a8e2a2c162ff03292))
* **deps:** bump zizmorcore/zizmor-action from 0.5.6 to 0.5.7 in /.github/workflows ([#2047](https://github.com/leboncoin/spark-android/issues/2047)) ([bd4d51d](https://github.com/leboncoin/spark-android/commit/bd4d51dce7602dc0b9e3bf0bd2e0c9ff93777d35))
* **deps:** cleanup unused dependencies ([#2049](https://github.com/leboncoin/spark-android/issues/2049)) ([8755023](https://github.com/leboncoin/spark-android/commit/8755023184bc67d1bd22f0ab4bdabc01927e6f21))
* **release:** exclude dependency updates from dependabot from the changelog ([222aee8](https://github.com/leboncoin/spark-android/commit/222aee8bfe4c2ba348023fb25e433ca5c948d0fb))
* remove `androidx.compose.material:material-icons*` dependencies ([#2029](https://github.com/leboncoin/spark-android/issues/2029)) ([fa3b51b](https://github.com/leboncoin/spark-android/commit/fa3b51b1ccfbbb62a1d404ce9da7dadc2367f9bb))
* remove dead comment ([#2048](https://github.com/leboncoin/spark-android/issues/2048)) ([b9a104a](https://github.com/leboncoin/spark-android/commit/b9a104ab32ec94e9156ae553e054866d463b7561))
* **toggles:** remove apis for content-side and deprecated intents ([#2032](https://github.com/leboncoin/spark-android/issues/2032)) ([469ede2](https://github.com/leboncoin/spark-android/commit/469ede2579a6bd5a696fbfc4013096df0dc8570e))
* upgrade compile sdk version to 37 ([#2045](https://github.com/leboncoin/spark-android/issues/2045)) ([f53a093](https://github.com/leboncoin/spark-android/commit/f53a09315f2af91e48d65a8a163a72f51bb37119))


### Documentation

* **release:** Update release doc ([402ce58](https://github.com/leboncoin/spark-android/commit/402ce584e91d4cd60f2181539a041be4e70c98a2))

## [2.7.0](https://github.com/leboncoin/spark-android/compare/2.6.0...2.7.0) (2026-06-12)


### Features

* **meter:** add circular meter component ([#2020](https://github.com/leboncoin/spark-android/issues/2020)) ([a31ed7b](https://github.com/leboncoin/spark-android/commit/a31ed7b54dcec93009fa0eaf62e777344686e976))


### Bug Fixes

* **ci:** improve size parsing logic ([#2022](https://github.com/leboncoin/spark-android/issues/2022)) ([09b4a0d](https://github.com/leboncoin/spark-android/commit/09b4a0df65aeef5628b8d93eff4404dd8d863e9c))
* remove duplicated `<hr>` in release-please configuration ([#2014](https://github.com/leboncoin/spark-android/issues/2014)) ([e280da4](https://github.com/leboncoin/spark-android/commit/e280da4262761d860f720d8ceb626c0b51a33202))


### Miscellaneous

* **deps:** bump com.composables:composeunstyled-disclosure from 2.5.0 to 2.6.0 ([#2024](https://github.com/leboncoin/spark-android/issues/2024)) ([c4847fb](https://github.com/leboncoin/spark-android/commit/c4847fb4732dff918efa37068777bebb506fa93b))
* **deps:** bump com.github.skydoves:colorpicker-compose from 1.1.4 to 1.2.0 ([#2015](https://github.com/leboncoin/spark-android/issues/2015)) ([92d2906](https://github.com/leboncoin/spark-android/commit/92d290662122f400b9c7a42a2ed4a9efc500229e))
* **deps:** bump compose-multiplatform from 1.11.0 to 1.11.1 ([#2010](https://github.com/leboncoin/spark-android/issues/2010)) ([fc723bc](https://github.com/leboncoin/spark-android/commit/fc723bcc814094bd3e5aa79f3cf089bf27b1b48c))
* **deps:** bump gradle/actions from 6.1.0 to 6.1.1 in /.github/actions/setup-gradle ([#2019](https://github.com/leboncoin/spark-android/issues/2019)) ([abc77b0](https://github.com/leboncoin/spark-android/commit/abc77b0b3783fcd18184dff0ddf25c7a8e451325))


### Refactoring

* **icons:** completly remove SparkIcons object and associated icons ([#2017](https://github.com/leboncoin/spark-android/issues/2017)) ([d84c700](https://github.com/leboncoin/spark-android/commit/d84c700162aa8fae6d940dcb44ef5fd825d9c97b))

## [2.6.0](https://github.com/leboncoin/spark-android/compare/2.5.0...2.6.0) (2026-06-03)


### Features

* **rebranding:** add segmented control component ([#1821](https://github.com/leboncoin/spark-android/issues/1821)) ([8e235ec](https://github.com/leboncoin/spark-android/commit/8e235ec62f7ab1aaab85311189d5efead6160d2e))
* **tokens:** add new ai color token group ([#2004](https://github.com/leboncoin/spark-android/issues/2004)) ([6f5e6b9](https://github.com/leboncoin/spark-android/commit/6f5e6b9e945e6386c1fd1c39bc56a5877fdb7131))


### Bug Fixes

* **image:** attempt to add composition stacktrace when no size is defined ([#2007](https://github.com/leboncoin/spark-android/issues/2007)) ([75a8415](https://github.com/leboncoin/spark-android/commit/75a841584b052deea9fa598d098e1df0bd86deaf))
* **release:** adjust the generated PR description message ([#2008](https://github.com/leboncoin/spark-android/issues/2008)) ([383ebf0](https://github.com/leboncoin/spark-android/commit/383ebf0ae1aaa36287cce50316069372309efa38))

## [2.5.0](https://github.com/leboncoin/spark-android/compare/2.4.2...2.5.0) (2026-06-01)


### Features

* **button:** add temporary restricted tertiary variant for A/B testing ([#2003](https://github.com/leboncoin/spark-android/issues/2003)) ([12ab81a](https://github.com/leboncoin/spark-android/commit/12ab81ab355ed03ccae465c7290d3e58e21b9ec6))


### Miscellaneous

* **deps:** bump com.composables:composeunstyled-disclosure from 2.4.0 to 2.5.0 ([#2001](https://github.com/leboncoin/spark-android/issues/2001)) ([e42cf52](https://github.com/leboncoin/spark-android/commit/e42cf5255b6e65c5d8bf6418df43d24633153714))

## [2.4.2](https://github.com/leboncoin/spark-android/compare/2.4.1...2.4.2) (2026-05-28)


### Miscellaneous

* **merge:** hotfix release 2.4.1 ([36e2b46](https://github.com/leboncoin/spark-android/commit/36e2b461d8e43629a3e334c453026fefa8bd55e8))
* **merge:** hotfix release 2.4.1 ([#1997](https://github.com/leboncoin/spark-android/issues/1997)) ([0b4aeb5](https://github.com/leboncoin/spark-android/commit/0b4aeb558fab3ab515c1bbd8e882abc4c741f775))


### Documentation

* **release:** require merge commit for hotfix merge-back ([#1999](https://github.com/leboncoin/spark-android/issues/1999)) ([978e3a7](https://github.com/leboncoin/spark-android/commit/978e3a7682386afc9f5d5daffca84419b2e8d109))

## [2.4.1](https://github.com/leboncoin/spark-android/compare/2.4.0...2.4.1) (2026-05-28)


### Bug Fixes

* **stepper:** the modifier is reused on the middle text ([#1995](https://github.com/leboncoin/spark-android/issues/1995)) ([6448239](https://github.com/leboncoin/spark-android/commit/6448239bab8cbd8c4512d96dc2025a23a7d55765))


### Miscellaneous

* **release:** remove dispatch capability from hotfix release workflow ([b24eda4](https://github.com/leboncoin/spark-android/commit/b24eda4bab860ef890c9809ae963b21c52414cbd))

## [2.4.0](https://github.com/leboncoin/spark-android/compare/2.3.0...2.4.0) (2026-05-28)


### Features

* **release:** use the github release description as a app distribution release note ([#1992](https://github.com/leboncoin/spark-android/issues/1992)) ([d5c4ed4](https://github.com/leboncoin/spark-android/commit/d5c4ed436113c3c8aaa4a88515eb3209ace4366d))


### Bug Fixes

* **ci:** update icons PR creation command to use convention commit  prefix ([#1991](https://github.com/leboncoin/spark-android/issues/1991)) ([8cdcec3](https://github.com/leboncoin/spark-android/commit/8cdcec3177bd5ddc4ae24f5e43e7d8501ea591aa))


### Documentation

* **release:** update the releasing documentation for the new process to create a release and a hotfix ([#1993](https://github.com/leboncoin/spark-android/issues/1993)) ([9e60780](https://github.com/leboncoin/spark-android/commit/9e60780f506187f0cec1ff72b758e2b57314cddc))

## [2.3.0](https://github.com/leboncoin/spark-android/compare/2.2.2...2.3.0) (2026-05-28)


### Features

* **ci:** add zizmor GitHub Actions security analysis ([#1899](https://github.com/leboncoin/spark-android/issues/1899)) ([38b63dc](https://github.com/leboncoin/spark-android/commit/38b63dcc522f81373a92522b11c6ee799445ba50))
* **spotless:** proper configuration ([#1986](https://github.com/leboncoin/spark-android/issues/1986)) ([23abc5d](https://github.com/leboncoin/spark-android/commit/23abc5dcd2a5bf8dbd70fd745c0097f913586708))
* **zizmor:** allow ref-pin on github-provided actions ([#1982](https://github.com/leboncoin/spark-android/issues/1982)) ([4ccdee2](https://github.com/leboncoin/spark-android/commit/4ccdee2746f281d79906b5157b1c72f4e1b280e7))


### Bug Fixes

* change the sha to try to improve the changelog ([6f1a9a8](https://github.com/leboncoin/spark-android/commit/6f1a9a8aa05a728beb87e0570dbb1d4ee20253da))
* **ci:** run zizmor workflow only on the upstream repo ([515e142](https://github.com/leboncoin/spark-android/commit/515e1428f8ddfe597c302da221f3f52309ed6a3e))
* **ci:** use release-please block markers in gradle.properties ([eec33cc](https://github.com/leboncoin/spark-android/commit/eec33cc7270161a81c6e8fadad97a2e61fc5b80c))


### Miscellaneous

* bump version to 2.3.0-alpha03 ([7eb6bc3](https://github.com/leboncoin/spark-android/commit/7eb6bc32ae7a8c34e1546e68ee2577749360b359))
* **deps:** bump com.composables:composeunstyled-disclosure from 2.1.0 to 2.3.0 ([#1965](https://github.com/leboncoin/spark-android/issues/1965)) ([471b13f](https://github.com/leboncoin/spark-android/commit/471b13f10279f8023a8d427d277b4861e2718c00))
* **deps:** bump com.composables:composeunstyled-disclosure from 2.3.0 to 2.4.0 ([#1974](https://github.com/leboncoin/spark-android/issues/1974)) ([f5ca3df](https://github.com/leboncoin/spark-android/commit/f5ca3df8e7a279f7d26c2cfc715c3a564a7adfeb))
* **deps:** bump com.diffplug.spotless from 8.5.1 to 8.6.0 ([#1987](https://github.com/leboncoin/spark-android/issues/1987)) ([1037149](https://github.com/leboncoin/spark-android/commit/1037149d1350a1a16bf67610eef183f3475ce2c7))
* **deps:** bump googleapis/release-please-action from 4 to 5 in /.github/workflows ([#1971](https://github.com/leboncoin/spark-android/issues/1971)) ([a95849e](https://github.com/leboncoin/spark-android/commit/a95849e1a64ef6ad65657d387ee18a2fa87a8b43))
* **deps:** bump zizmorcore/zizmor-action from 0.5.2 to 0.5.6 in /.github/workflows ([#1983](https://github.com/leboncoin/spark-android/issues/1983)) ([6a9dbe6](https://github.com/leboncoin/spark-android/commit/6a9dbe6bcdc0c30f44870789619cfb37b9ab23e2))
* **lint:** extract lint configuration ([#1985](https://github.com/leboncoin/spark-android/issues/1985)) ([6306f57](https://github.com/leboncoin/spark-android/commit/6306f579643f05d67fe0543735e26e85cfe22e1b))
* merge hotfix 2.2.2 back to main ([a8871ed](https://github.com/leboncoin/spark-android/commit/a8871ed901006362e344f9a6680febc59099241e))

- Expose as Experimental the SegmentedButton component for testing in some screens

## [2.3.0-alpha01]

_2026-04-16_

### Spark

- 🆕 `SwitchLabelled` now accepts a `verticalAlignment` parameter (`Alignment.Vertical`, defaults to `Alignment.CenterVertically`) to control how the switch widget aligns when the label content is taller than the switch, e.g. with multi-line text.
- 🆕 `RadioButtonLabelled` now accepts a `verticalAlignment` parameter (`Alignment.Vertical`, defaults to `Alignment.Top`) to control how the radio button widget aligns when the label content is taller than the widget, e.g. with multi-line text.
- 🆕 `CheckboxLabelled` now accepts a `verticalAlignment` parameter (`Alignment.Vertical`, defaults to `Alignment.Top`) to control how the checkbox widget aligns when the label content is taller than the widget, e.g. with multi-line text.

## [2.2.2]

_2026-05-20_

### Icons

- ✨ New `LeboncoinIcons`: `ThumbDownFill`, `ThumbDownOutline`, `BannedFill`, `BannedOutline`, `PaintPaletteCriteria`, `PeopleCriteria`, `PhoneCallSuccessFill`, `PhoneCallSuccessOutline`, `FloorPlan`
- 🐛 Fix typo in `LockOutline` icon file name (`lock_outilne` → `lock_outline`)
- 🐛 Fix `SparkIcons.MailOutline` `replaceWith` annotation pointing to `MailBoxOpenOutline` instead of `LetterOutline`

## [2.2.1]

_2026-04-16_

### Icons

- 🐛 Fix `spark-icons` JVM target not explicitly set for KMP Android compilation, causing the Compose Preview renderer to reject the class files with "Unsupported class file major version 69"

## [2.2.0]

_2026-04-14_

### Spark

- 🐛 Fix `ButtonFilled` disabled content colour using the wrong token (`dim3` instead of `disabled`), causing the disabled state to appear too faint on non-white backgrounds
- 🎨 Refactor `contrastLevel()` to remove a redundant `isContrastLevelAvailable` guard that was already ensured by the outer branch
- 🎨 Refactor `ButtonFilled` and `ButtonTinted` to resolve `intent.colors()` once per composition instead of multiple times, reducing redundant allocations per recomposition
- 🗑️ `Basic` intent has been deprecated across all components (`ButtonIntent`, `BadgeIntent`, `ChipIntent`, `TagIntent`, `ToggleIntent`, etc.) and replaced with `Support`, which was already identical in value. Usages of `Basic` will produce a compile error with an automatic migration hint to `Support`.

#### 🔧 Kelp IDE plugin support

Added `KelpInlayPreview` inner classes to `SparkColors`, `SparkShapes`, `SparkTypography`, and `ElevationTokens` so the [Kelp](https://github.com/ozontech/kelp) Android Studio plugin can render color swatches, corner-radius, font-size, and elevation inlay hints directly in the editor. Also added a `.idea/kelp/config.json` configuration file to enable Kelp out of the box for contributors.

#### 💄 Rebranded shapes extended to more components

Chips, icon buttons, and text fields now participate in the rebranding shape changes introduced in 2.1.0. The feature flag `SparkFeatureFlag.useNewButtonAndTagsShapes` has been renamed to `useRebrandedShapes` to reflect the broader scope.

#### ♻️ Component token objects for shape resolution

Shape (and spacing) resolution for Button, Chip, Tag, TextField, and IconButton components is now centralised in dedicated token objects — `ButtonTokens`, `ChipTokens`, `TagTokens`, `TextFieldTokens`, and `IconButtonTokens` — rather than scattered inline `if (LocalSparkFeatureFlag.current.useRebrandedShapes)` checks inside each composable. No behaviour change; the objects are public so consumers can reference the resolved values directly.

`TextFieldTokens` exposes a `shape` property. `IconButtonTokens` exposes `resolveShape(fallback)` and `resolveFullShape(fallback)` functions rather than plain properties because icon button composables accept a caller-supplied shape as the legacy fallback, which the token object cannot know without the argument.

> [!NOTE]
> This is the initial foundation of a broader component token layer. The pattern is not yet generalised to all components — further components will be migrated in follow-up changes.

### Icons

- ♻️ `spark-icons` is now a Kotlin Multiplatform module — icons are available to JVM/desktop targets in addition to Android
- ✨ New `LeboncoinIcons` alternative `DeprecateWith` for their deprecated `SparkIcons` counterparts

## [2.2.0-alpha05]

_2026-04-14_

- 🐛 Fix `USerAvatar` using wrong icons for its empty states

## [2.2.0-alpha04]

_2026-04-13_

### Spark

- 🐛 Fix `ButtonFilled` disabled content colour using the wrong token (`dim3` instead of `disabled`), causing the disabled state to appear too faint on non-white backgrounds
- 🎨 Refactor `contrastLevel()` to remove a redundant `isContrastLevelAvailable` guard that was already ensured by the outer branch
- 🎨 Refactor `ButtonFilled` and `ButtonTinted` to resolve `intent.colors()` once per composition instead of multiple times, reducing redundant allocations per recomposition
- 🗑️ `Basic` intent has been deprecated across all components (`ButtonIntent`, `BadgeIntent`, `ChipIntent`, `TagIntent`, `ToggleIntent`, etc.) and replaced with `Support`, which was already identical in value. Usages of `Basic` will produce a compile error with an automatic migration hint to `Support`.

#### 🔧 Kelp IDE plugin support

Added `KelpInlayPreview` inner classes to `SparkColors`, `SparkShapes`, `SparkTypography`, and `ElevationTokens` so the [Kelp](https://github.com/ozontech/kelp) Android Studio plugin can render color swatches, corner-radius, font-size, and elevation inlay hints directly in the editor. Also added a `.idea/kelp/config.json` configuration file to enable Kelp out of the box for contributors.

#### 💄 Rebranded shapes extended to more components

Chips, icon buttons, and text fields now participate in the rebranding shape changes introduced in 2.1.0. The feature flag `SparkFeatureFlag.useNewButtonAndTagsShapes` has been renamed to `useRebrandedShapes` to reflect the broader scope.

#### ♻️ Component token objects for shape resolution

Shape (and spacing) resolution for Button, Chip, Tag, TextField, and IconButton components is now centralised in dedicated token objects — `ButtonTokens`, `ChipTokens`, `TagTokens`, `TextFieldTokens`, and `IconButtonTokens` — rather than scattered inline `if (LocalSparkFeatureFlag.current.useRebrandedShapes)` checks inside each composable. No behaviour change; the objects are public so consumers can reference the resolved values directly.

`TextFieldTokens` exposes a `shape` property. `IconButtonTokens` exposes `resolveShape(fallback)` and `resolveFullShape(fallback)` functions rather than plain properties because icon button composables accept a caller-supplied shape as the legacy fallback, which the token object cannot know without the argument.

> [!NOTE]
> This is the initial foundation of a broader component token layer. The pattern is not yet generalised to all components — further components will be migrated in follow-up changes.

### Icons

- ♻️ `spark-icons` is now a Kotlin Multiplatform module — icons are available to JVM/desktop targets in addition to Android

## [2.1.1]

_2026-03-31_

### Icons

- 🆕 Add new `GraphicCursor`, `GraphicHand`, `OpenLetterFill`, and `OpenLetterOutline` icons
- 💄 Fix `LbcAccessoriesCriteria` and `Layer` icons

## [2.1.0]

_2026-03-12_

### Spark

#### 💄 Buttons and Tags have new shapes!

The **buttons** now have a full rounded shape and the **tags** use `SparkTheme.shapes.extraSmall`.
This change can be toggled via the `SparkFeatureFlag.useNewButtonAndTagsShapes` feature flag (renamed to `useRebrandedShapes` in a subsequent release).

#### 🆕 New Card specs

Card is now defined by clear variants discoverable on the `Card` object. Use `Card.Flat`, `Card.Elevated`, `Card.Outlined`, `Card.HighlightFlat`, or `Card.HighlightElevated` for the different styles.

#### 🆕 Component Generator Script

We now have a helper script to simplify the creation of a new components. To use it invoke it like this `./scripts/generate-component.main.kts [component-name] [package-name] [-v Variant1] [-v Variant2]`

### 📝 Documentation

We're testing new ways to better represent the components in our [documentation](https://leboncoin.github.io/spark-android/) by including dedicated screenshots generated from screenshot tests to ensure that you always get the up to date visuals.
We're also testing including these new screenshots in the kdoc directly.

## [2.1.0-alpha01]

_2026-03-11_

### Spark

#### 💄 Buttons and Tags have new shapes!

The **buttons** now have a full rounded shape and the **tags** use `SparkTheme.shapes.extraSmall`.
This change can be toggled via the `SparkFeatureFlag.useNewButtonAndTagsShapes` feature flag (renamed to `useRebrandedShapes` in a subsequent release).

#### 🆕 New Card specs

Card is now defined by clear variants discoverable on the `Card` object. Use `Card.Flat`, `Card.Elevated`, `Card.Outlined`, `Card.HighlightFlat`, or `Card.HighlightElevated` for the different styles.

#### 🆕 Component Generator Script

We now have a helper script to simplify the creation of a new components. To use it invoke it like this `./scripts/generate-component.main.kts [component-name] [package-name] [-v Variant1] [-v Variant2]`

## [2.0.1]

_2026-03-12_

### Icons
- 🐛 Fix an issue with the generation of `LeboncoinIcons` when new icons are merged in spark-tokens.
- 💄 Increase the decimal precisions for paths from 2 to 3 to avoid some paths malformations
- 🆕 Add new stop light icon
- 💄 Fix Cardboard icon missing the safe padding and the malformation of state criteria

## [2.0.0]

_2026-03-05_

### Spark

#### 🆕 Snackbar (breaking changes)

> [!CAUTION]
> `SnackbarStyle` (Filled / Tinted) has been **removed**. Snackbars now use a single visual style with a colored border and elevation. `SnackbarIntent` has been reduced from 10 values to **4**: Success, Alert, Error, Info (Neutral, Main, Basic, Support, Accent, SurfaceInverse are removed).

- **New visuals:** Single style with 2dp border using the intent color. Each intent has a default icon (e.g. Success → CircleCheckFill, Alert → WarningFill).
- **`Snackbar` composable:** `style` and `actionOnNewLine` parameters removed. New optional `title` parameter (displayed above the message). `icon` is now an optional override of the intent's default icon. Dismiss is done via `onDismissClick`.
- **`showSnackbar`:** `style` and `actionOnNewLine` removed; optional `title` added. Default intent changed from `SnackbarIntent.Neutral` to `SnackbarIntent.Info`.

## [2.0.0-alpha01]

_2026-02-24_

### Spark

#### 🆕 Snackbar (breaking changes)

> [!CAUTION]
> `SnackbarStyle` (Filled / Tinted) has been **removed**. Snackbars now use a single visual style with a colored border and elevation. `SnackbarIntent` has been reduced from 10 values to **4**: Success, Alert, Error, Info (Neutral, Main, Basic, Support, Accent, SurfaceInverse are removed).

- **New visuals:** Single style with 2dp border using the intent color. Each intent has a default icon (e.g. Success → CircleCheckFill, Alert → WarningFill).
- **`Snackbar` composable:** `style` and `actionOnNewLine` parameters removed. New optional `title` parameter (displayed above the message). `icon` is now an optional override of the intent’s default icon. Dismiss is done via `onDismissClick`.
- **`showSnackbar`:** `style` and `actionOnNewLine` removed; optional `title` added. Default intent changed from `SnackbarIntent.Neutral` to `SnackbarIntent.Info`.

- 🐛 Fix the missing links from the documentation
- 📝 Add the support for samples inside the documentation



## [1.8.0]

_2026-02-20_

### 🆕 LeboncoinIcons
Add `LeboncoinIcons` object as namespace for new static icons from Spark for leboncoin. This object provides access to all static vector icons as drawable resources, similar to `SparkIcons` but specifically for leboncoin-branded icons.

### Spark

- 📝 Add model in the exception message when an Image does not have a defined size
- 🐛 `ButtonContrast` and `ButtonGhost` were using `color` instead of `onContainerColor` values for their content colours
- 📝 Improve the message from the crash when using a Spark component outside a `SparkTheme`
- 🎨 Add new SurfaceDark color token to be used when we need a surface/background to remain dark in light and darkmode like the footer in the website or the drawer in dashboard pro
- Apply the MaterialComposableHasSparkReplacement in spark modules

## [1.8.0-alpha06]

_2026-02-20_

### Spark

#### 🆕 LeboncoinIcons
Add `LeboncoinIcons` object as namespace for new static icons from Spark for leboncoin. This object provides access to all static vector icons as drawable resources, similar to `SparkIcons` but specifically for leboncoin-branded icons.

## [1.8.0-alpha05]

_2026-02-18_

### Spark

- Since we have uncertainties regarding the usages of FileKit for the `FileUpload` we marked it as `@InternalSparkApi` until we decide how to handle the file selection

## [1.8.0-alpha04]

_2026-02-05_

### Spark

- 📝 Add model in the exception message when an Image does not have a defined size
- 🐛 `ButtonContrast` and `ButtonGhost` were using `color` instead of `onContainerColor` values for their content colours
- 📝 Improve the message from the crash when using a Spark component outside a `SparkTheme`

## [1.8.0-alpha03]

_2026-01-28_

### Spark

#### 🆕 FileUpload Component

- ✨ Add `FileUpload.Button` and `FileUpload.ButtonSingleSelect` composables for selecting files through a button trigger. Supports single or multiple file selection with images, videos, and generic files (with optional extension filtering). For images, you can choose between camera or gallery selection. Use `FileUploadList` or `PreviewFile` to display selected files with progress indicators, error states, and remove actions. The `FileUploadPattern` allows you to integrate file upload functionality into any custom component.

```kotlin
// Single file selection
var selectedFile by remember { mutableStateOf<UploadedFile?>(null) }

FileUpload.ButtonSingleSelect(
    onResult = { file -> selectedFile = file },
    label = "Select file",
    type = FileUploadType.Image(ImageSource.Gallery)
)
```

> [!NOTE]
> This component is experimental and marked with `@ExperimentalSparkApi`. Feedbacks are welcomed.

## [1.8.0-alpha02]

_2026-01-22_

### Spark
- Add new SurfaceDark color token to be used when we need a surface/background to remain dark in light and darkmode like the footer in the website or the drawer in dashboard pro

## [1.8.0-alpha01]
_2026-01-22_

### Spark
- Apply the MaterialComposableHasSparkReplacement in spark modules
- Add new SurfaceDark color token to be used when we need a surface/background to remain dark in light and darkmode like the footer in the website or the drawer in dashboard pro

### CI
- Run lint task on the `:spark-lint` module

## [1.7.1]

_2026-01-28_

### Spark

- 🐛 `Dropdown` Fix layout used in MultiChoice made the dropdown smaller than intended

## [1.7.0]

_2026-01-14_

### Spark

#### 🆕 SegmentedGauge Component

- ✨ Add `SegmentedGauge` and `SegmentedGaugeShort` composables for level indication
- Support for different sizes (Small, Medium) and custom colors

> [!NOTE]
> This component is experimental and marked with `@ExperimentalSparkApi`. Feedbacks are welcomed.

- 💄 Add intent surface for the filled tag as it was missing
- 📝 Fix wordings in the documentation
- ⚙️ Migrate lint rules that were present in the lbc app into spark

### Catalog

- ✨ Add color selector component for component configurators
- 🚀 Compress vignettes to reduce app weight and improve vignette loading speed

## [1.7.0-alpha01]

_2026-01-08_

### Spark

#### 🆕 SegmentedGauge Component

- ✨ Add `SegmentedGauge` and `SegmentedGaugeShort` composables for level indication
- Support for different sizes (Small, Medium) and custom colors

> [!NOTE]
> This component is experimental and marked with `@ExperimentalSparkApi`. Feedbacks are welcomed.

- 📝 Fix wordings in the documentation
- ⚙️ Migrate lint rules that were present in the lbc app into spark

### Catalog

- ✨ Add color selector component for component configurators
- 🚀 Compress vignettes to reduce app weight and improve vignette loading speed

## [1.6.2]

_2026-01-08_

### Spark

- 🔧 Migrated `bodyWidth()` modifier to use `bodyMaxWidth` based on window size class breakpoints, centering content horizontally with a max width of 840dp for expanded & large screens and 1040dp for extra large screens.

## [1.6.1]

_2026-01-08_

### Spark

- 🐛 Fixed the `Image` Composable to ensure it does not download images twice

#### ⬆️ Dependency Updates

- ⬆️ Bump `androidx.compose:compose-bom` from 2025.09.00 to 2025.12.01
- 🔧 Pin `androidx.compose.material3:material3` to version 1.3.2 (not using BOM version)

## [1.6.0]

_2025-11-12_

### Spark

- ✨ Add `TagHighlight` component for highlighting new features
- ✨ Add `highlight` extension on the `CornerShape` type

> [!NOTE]
> This component is experimental and marked with `@ExperimentalSparkApi`. It provides two variants:
`TagHighlight` for card integration and `TagHighlightBadge` for positioning near highlighted
> elements. Both include localized "New!" labels and should be used with an End-of-Life Remote Config
> to prevent indefinite production presence.

### Catalog

- 🎨 Update the Pro Theme colors to reflect the current one used in production
- ✨ Add new icon picker component to select any icon available in components configurator when available in the api
- ✨ Add Badge component examples
- ✨ Add AlertDialog component examples
- ✨ Add Placeholder/skeletons component examples
- ✨ Add new modal example demonstrating modal with no content to showcase Bottom App Bar behavior
- 💄 Update Backdrop component to use `background` color instead of `surface` for front layer
- 💄Add new vignettes illustrations to represent the components when browsing them in the app

## [1.6.0-alpha01]

_2025-10-30_

### Spark

- ✨ Add TagHighlight component for highlighting new features

> [!NOTE]
> This component is experimental and marked with `@ExperimentalSparkApi`. It provides two variants:
`TagHighlight` for card integration and `TagHighlightBadge` for positioning near highlighted
> elements. Both include localized "New!" labels and should be used with an End-of-Life Remote Config
> to prevent indefinite production presence.

### Catalog

- 💄Add new vignettes illustrations to represent the components when browsing them in the app

## [1.5.1]

_2025-11-26_

### Spark

- 🐛 Fixed the `Image` Composable to ensure it does not download images twice.

## [1.5.0]

_2025-10-29_

### Spark

- 🔧 Replace vector drawable animated icons by their vector painter alternative. They're still
  available through `SparkAnimatedIcons`
- ✨ Add more api to `ProgressTracker`, with a `readonly` mode & the possibility to change the icons
  for each steps.
- 🔧 Updated contrast level threshold in `LeboncoinTheme` from Material Medium to High as Users do
  not expect the drastic change in color

#### Rating

- ♿ `RatingInput` now behaves like a slider for accessibility, improving screen reader support and
  customisable state descriptions.
- 🔧 Added horizontal drag gesture to change the rating value, with haptic feedback for each change.
- ⌨️ Keyboard support: Shift + Arrow keys increment/decrement the rating for enhanced accessibility
  while still maintaining focus on each star for selection.
- 🧪 Added `testTag` parameter for UI testing and automation.

> [!CAUTION]
> If you use custom accessibility semantics or parent components, set `allowSemantics = false` to
> avoid duplicate announcements.

#### 🎨 Improvements

- 🎨 `Tab` now use a rounded shape for its top corners.
- 🎨 `TopAppBar` now supports a `colors` parameter for customisation, however note that tokens other
  than surface will not apply the elevation overlay.
- 🎨 `ProgressTracker` styles and animations enhanced to match new specs.
- 🎨 Added Sticky BottomAppBar examples and improved elevation behaviour.

#### 🐛 Bug Fixes

- 🐛 Fi xed `ModalScaffold` to allow proper scrollable popup behaviour.
- 💄`Scaffold` now correctly applies `containerColor` for its content's background.

#### ⬆️ Dependency Updates

- ⬆️ Bump `androidx.compose:compose-bom` from 2025.08.01 to 2025.09.00.
- ⬆️ Bump `kotlin` from 2.2.10 to 2.2.20.
- ⬆️ Bump `paparazzi` to 2.0.0-alpha02.
- ⬆️ Bump `io.coil-kt.coil3:coil-bom` from 3.2.0 to 3.3.0

## [1.5.0-beta02]

_2025-10-29_

### Spark

- 🐛 `SparkAnimatedIcons.searchIcon` was set to filled in its start state instead of outlined.

## [1.5.0-beta01]

_2025-10-28_

### Spark

- 🔧 Replace vector drawable animated icons by their vector painter alternative. They're still
  available through `SparkAnimatedIcons`
- 🔧 Revert the removal of the outline style for the `ProgressTracker`
- ✨ Add more api to `ProgressTracker`, with a `readonly` mode & the possibility to change the icons
  for each steps.

## [1.5.0-alpha03]

_2025-10-16_

### Spark

- 🔧 Updated contrast level threshold in `LeboncoinTheme` from Material Medium to High as Users do not expect the drastic change in color

## [1.5.0-alpha02]

_2025-10-03_

### Spark

#### Dependency Updates
- ⬇️ Revert "chore(deps): bump androidx.core:core-ktx from 1.16.0 to 1.17.0 (#1662)" because the version 1.17.0 require consumers to upgrade their compile sdk version to api 36 but this breaks the unit test for modules where a roboeletric & paparazzi test is present.

#### Scaffold

- `Scaffold` now correctly applies `containerColor` for its content's background.

## [1.5.0-alpha01]

_2025-09-18_

### Spark

#### Rating
- ♿ `RatingInput` now behaves like a slider for accessibility, improving screen reader support and customisable state descriptions.
- 🔧 Added horizontal drag gesture to change the rating value, with haptic feedback for each change.
- ⌨️ Keyboard support: Shift + Arrow keys increment/decrement the rating for enhanced accessibility while still maintaining focus on each star for selection.
- 🧪 Added `testTag` parameter for UI testing and automation.

> [!CAUTION]
> If you use custom accessibility semantics or parent components, set `allowSemantics = false` to avoid duplicate announcements.

#### 🎨 Improvements
- 🎨 `Tab` now use a rounded shape for its top corners.
- 🎨 `TopAppBar` now supports a `colors` parameter for customisation, however note that tokens other than surface will not apply the elevation overlay.
- 🎨 `ProgressTracker` styles and animations enhanced to match new specs.
- 🎨 Added Sticky BottomAppBar examples and improved elevation behaviour.

#### � Bug Fixes
- 🐛 Fixed `ModalScaffold` to allow proper scrollable popup behaviour.

#### ⬆️ Dependency Updates
- ⬆️ Bump `androidx.compose:compose-bom` from 2025.08.01 to 2025.09.00.
- ⬆️ Bump `kotlin` from 2.2.10 to 2.2.20.
- ⬆️ Bump `paparazzi` to 2.0.0-alpha02.
- ⬆️ Bump `io.coil-kt.coil3:coil-bom` from 3.2.0 to 3.3.0

## [1.4.2]

_2025-10-17_

### Spark

#### Scaffold

- `Scaffold` now correctly applies `containerColor` for its content's background.

## [1.4.1]

_2025-10-17_

### Spark

- 🔧 Updated contrast level threshold in `LeboncoinTheme` from Material Medium to High as Users do
  not expect the drastic change in color

## [1.4.0]

_2025-09-05_

### Spark

#### Animations

##### 🆕 Add new `pulse` modifier animation

This animation display a pulsating wave from the component to catch the attention of the user eyes.
THe color, scales, duration and shape are customizable.
```kotlin
ButtonTinted(
    modifier = Modifier
        .pulse(
            shape = SparkTheme.shapes.large,
        ),
    text = "Vibing",
)
```

##### 🆕 Add new `shake` modifier animation

This animation display a transformative animations using a spring animation spec.
It's ideal to indicate validation on user interaction.
```kotlin
 val vibrateController = rememberShakeController()

ButtonTinted(
    modifier = Modifier.shake(vibrateController),
    onClick = {
        vibrateController.shake(
            ShakeConfig(
                iterations = 8,
                intensity = 100_000f,
                translateX = -15f,
            ),
        )
    },
    text = "Vibrate me",
)
```

- 🆕 Add a `pulse` example and configurator
- Pulse now have a `enabled` argument to avoid making a complex modifier chain when we want to control the visibility of this animation

#### Popover

- 🔧 Add a `positionProvider` argument to change the spacing between a `Popover` and its anchor

#### Modal

- 🐛 Fixed ModalScaffold by removing `FLAG_LAYOUT_NO_LIMITS` window flag to allow proper scrollable popup behavior when it's used inside it

#### Checkbox, RadioButton & Switch: API changes

- The `intent` parameter for `Checkbox`, `RadioButton`, and `Switch` is now deprecated and will be removed in a future release. We are keeping only the "Basic" and "Error" colors to ensure better visual consistency.
- Use the new `error: Boolean` parameter to indicate error/validation state for `Checkbox` & `RadioButton` components.
- The `ContentSide` parameter will be deprecated in a future release to improve readability and accessibility (a11y). All content will be aligned to the right/end by default for better screen reader support.

> [!CAUTION]
> - If you use a color other than **"Basic"** or **"Error"**, consider replacing it and use the new `error` parameter.
> - If you use Start/left content side, update your usage to End/right alignment for improved accessibility.

## [1.4.0-beta01]

_2025-09-04_

### Spark

#### Animations

- 🆕 Add a `pulse` example and configurator
- Pulse now have a `enabled` argument to avoid making a complex modifier chain when we want to control the visibility of this animation

## [1.4.0-alpha03]

_2025-08-01_

### Spark

#### Animations

##### 🆕 Add new `pulse` modifier animation

This animation display a pulsating wave from the component to catch the attention of the user eyes.
THe color, scales, duration and shape are customizable.
```kotlin
ButtonTinted(
    modifier = Modifier
        .pulse(
            shape = SparkTheme.shapes.large,
        ),
    text = "Vibing",
)
```

##### 🆕 Add new `shake` modifier animation

This animation display a transformative animations using a spring animation spec.
It's ideal to indicate validation on user interaction.
```kotlin
 val vibrateController = rememberShakeController()

ButtonTinted(
    modifier = Modifier.shake(vibrateController),
    onClick = {
        vibrateController.shake(
            ShakeConfig(
                iterations = 8,
                intensity = 100_000f,
                translateX = -15f,
            ),
        )
    },
    text = "Vibrate me",
)
```

- 🔧 Add a `positionProvider` argument to change the spacing between a `Popover` and its anchor

## [1.4.0-alpha02]

_2025-07-29_

### Spark

#### Switch
- 🔧 Reverted the removal of `contentSide` parameter from `SwitchLabelled` components to maintain backward compatibility

#### Modal
- 🐛 Fixed ModalScaffold by removing `FLAG_LAYOUT_NO_LIMITS` window flag to allow proper scrollable popup behavior when it's used inside it

## [1.4.0-alpha01]

_2025-07-28_

### Spark

#### Checkbox, RadioButton & Switch: API changes

- The `intent` parameter for `Checkbox`, `RadioButton`, and `Switch` is now deprecated and will be removed in a future release. We are keeping only the "Basic" and "Error" colors to ensure better visual consistency.
- Use the new `error: Boolean` parameter to indicate error/validation state for `Checkbox` & `RadioButton` components.
- The `ContentSide` parameter will be deprecated in a future release to improve readability and accessibility (a11y). All content will be aligned to the right/end by default for better screen reader support.

> [!CAUTION]
> - If you use a color other than **"Basic"** or **"Error"**, consider replacing it and use the new `error` parameter.
> - If you use Start/left content side, update your usage to End/right alignment for improved accessibility.

## [1.3.0]

_2025-07-23_

### Spark

#### 🆕 High Color Contrast Support
> [!NOTE]
> This feature requires Android 14 (API level 34) or higher to access system contrast settings.

- ✨ High contrast color themes are now available for both light and dark modes

Call these new methods to get the basic colors in high contrast for light and dark mode:
```kotlin
if (useDarkColors) {
    darkHighContrastSparkColors()
} else {
    lightHighContrastSparkColors()
}
```

#### 🆕 ComboBox Component
> [!TIP]
> ComboBox uses the new TextFieldState API for improved state management.

- ✨ **Major API Upgrade**: ComboBox components now use `TextFieldState` instead of value/onValueChange pattern (#1572)
- ✨ **Enhanced Single Selection**: `SingleChoiceComboBox` with improved filtering and suggestion capabilities
- ✨ **Multi-Selection Support**: `MultiChoiceComboBox` with chip-based selection display and management

**Example: Real-time Filtering ComboBox**
```kotlin
val state = rememberTextFieldState()
var expanded by remember { mutableStateOf(false) }
var searchText by remember { mutableStateOf("") }

val filteredBooks by remember(searchText) {
    derivedStateOf {
        if (searchText.isBlank()) comboBoxSampleValues
        else comboBoxSampleValues.filter {
            it.title.contains(searchText, ignoreCase = true)
        }
    }
}

LaunchedEffect(Unit) {
    snapshotFlow { state.text }
        .debounce(300.milliseconds)
        .onEach { queryText -> searchText = queryText.toString() }
        .collect()
}

SingleChoiceComboBox(
    state = state,
    expanded = expanded,
    onExpandedChange = { expanded = it },
    onDismissRequest = { expanded = false },
    label = "Search books",
    placeholder = "Type to search...",
    helper = "Filter books by typing in the search box"
) {
    filteredBooks.forEach { book ->
        DropdownMenuItem(
            text = { Text(book.title) },
            onClick = {
                state.setTextAndPlaceCursorAtEnd(book.title)
                expanded = false
            },
            selected = book.title == state.text
        )
    }
}
```

**Example: Smart Suggestions ComboBox**
```kotlin
val state = rememberTextFieldState()
var searchText by remember { mutableStateOf("") }

val suggestedBooks by remember(searchText) {
    derivedStateOf {
        if (searchText.isBlank()) emptyList()
        else comboBoxSampleValues.filter {
            it.title.contains(searchText, ignoreCase = true)
        }.take(3) // Limit to top 3 suggestions
    }
}

var showDropdown by remember { mutableStateOf(false) }
val expanded by remember {
    derivedStateOf { showDropdown && suggestedBooks.isNotEmpty() }
}

SingleChoiceComboBox(
    state = state,
    expanded = expanded,
    onExpandedChange = { showDropdown = it },
    onDismissRequest = {
        searchText = ""
        showDropdown = false
    },
    label = "Search with suggestions",
    placeholder = "Type to see suggestions...",
    helper = "Get book suggestions as you type"
) {
    suggestedBooks.forEach { book ->
        DropdownMenuItem(
            text = { Text(book.title) },
            onClick = {
                state.setTextAndPlaceCursorAtEnd(book.title)
                searchText = ""
                showDropdown = false
            },
            selected = book.title == state.text
        )
    }
}
```

#### 🐛 Modal & Dialog Improvements
- 🐛 Modal components now pass correct insets as padding and don't take space when no footer is available (#1579)
- 🔧 Improved edge-to-edge support for modals with proper window flag handling
- 🔧 BottomAppBar now uses `heightIn` instead of fixed height for better responsive behavior

#### 🔧 Component Updates
- 🗑️ Remove deprecation on `IconToggleButton` (#1573)
- 🔧 Dropdown API enhanced to support both single and multi-selection patterns with improved `DropdownMenuItem` overloads thanks to the work done in the combobox
- 🐛 Fixed lint rule stubs used for testing (#1564)
- 🐛 Fixed popover hidden close button issue (#1570) by @amokhefi
- ♿ Removed duplicate content description for tab icons to improve accessibility (#1563)

### Catalog App

- 🗑️ Removed brand theming options to simplify the configuration (#1571)
- 🔧 Improved edge-to-edge modal examples with proper padding and inset handling
- 💬🇫🇷 The catalog app more text translated to french locale
- ✨ New stepper example for custom form usage (#1560)
- ✨ New support for high color contrast themes based on system accessibility settings (#1464)
- 🎨 The catalog app now includes a contrast level slider to test different contrast configurations

#### 🆕 Animation Enhancements
- ✨ New `AnimatedNullableVisibility` overloads that properly handle nullable content during exit animations (#1565)
- ✨ Added `pulse` animation modifier for creating pulsating visual effects
- 🎨 Enhanced animation support in preview environments with new composition locals
- ✨ Added shared transitions throughout the app to showcase how to use them (#1567)

### CI

- 🚀 Added custom job to simplify required status checks (#1586)
- 🚀 Enabled Gradle Configuration Cache on CI workflow for improved build performance (#1585)
- 🚀 Optimized CI workflow by splitting jobs for better parallelization (#1584)
- 🚀 Migrated publishing from OSSRH to Central Portal (#1581)

## [1.2.2]

_2025-04-28_

### Spark
* ✨ Introduce `SparkExceptionHandler` that allow users to control the behavior of some crashable unvalid events/states
* 🐛 Fix `Image` Icon Size leading to crash
* 🐛 `Image` will now signal that it's missing a defined size

## [1.2.1]

_2025-03-27_

### Spark
* 🐛 Ensure Modifiers are applied only once when using conditional Modifiers

## [1.2.0]

_2025-03-19_

### Spark
* ✨ New `Stepper` Component
* 🗑️ `includeFontPadding`  on Spark typographies is not removed since it's no longer needed since Compose 1.6

### Catalog

* 🔗 The catalog app now supports **deeplinks** to any pages! This allows us to redirect our user quickly to a component that has been introduced or changed.
* ✨ Now when a component is being worked on you will see a Work in Progress illustration.
* ✨ A new Catalog component has been created to simplify the uses & selection of enum for configuration.
* ✨ A component can now have more than 1 Configurator. This is to avoid configurators that are too complex and won't fit easily into one screen.
* 🚀 Material transitions can now be tested in the catalog app to showcase & test their behaviour.
* 🕶️ The screen reader navigation has been improved and we'll continue to improve it globally to meet the same standard as lbc

## [1.1.4]

_2025-02-19_

### Spark
- 🛠️ Modal `inEdgeToEdge` parameter was applied even when set to false.
- 🐛 Conditional modifiers were reapplying the chain instead of doing nothing when the predicate was false.

## [1.1.3]

_2025-01-29_

### Spark
- 🛠 Use latest and simpler workaround to display a Dialog in fullscreen with support to edge-to-edge.
- 🛠️ Modal `inEdgeToEdge` parameter now default to false.

## [1.1.2]

_2025-01-29_

### Spark
- 🐛 Conditional modifiers were not working as expected since they returned an empty modifier instead of modifier chain if the condition was not met.


## [1.1.1]

_2025-01-28_

### Spark
- 🐛 Conditional modifiers were not working as expected since they returned an empty.
- 🐛 `Image` no longer use a `BoxWithConstraint`as its root component which forbid intrinsic sizes
- 🐛 Revert `Image` behavior on sizing with empty/loading/error states.


## [1.1.0]

_2025-01-06_

### Animated Icons
> [!CAUTION]
> The api for `Icon`, `IconButton`, `IconToggleButton` , `Button`, `Tag` & `Chip` has their api modified to support animated vector icons

Animated Icons can now be used with spark components!

### Image
> [!IMPORTANT]
> Image component now has it's specs updated to the design ones! with new colors to its error state!

### TextField
> [!CAUTION]
> The position of the TextField status icon has been moved from the trailing addon to the support message which might impact your screens!

Now all textfields (not only the multi line one) can display a character count and their min width has been reduced to allow for side to side Textfield layout to be possible (previously it was too big to allow it)!

### Spark
- ✨ New icons available.
- 🥳 Showkase is no longer used in the catalog app which means it'll also no longer bleed in your code!
- 🎨 A new api allow you to convert a **Material Theme** to a **Spark theme** which could be used to support dynamic theming for ex.
- 🐛 `UserAvatar` badge position is now correctly positioned.
- ⬆️ The Compose BOM version has been upgraded from `2024.10.01` to `2024.12.01`.
- ⬆️  Bump compileSdk & targetSdk to API level 35 (Android 15).
- ⬆️  Bump kotlin from 2.0.21 to 2.1.0.
- ✨ A lint rule to detect wrong string annotation usages has been added by @EliottLujan!
- 🎨 Theme color has been updated.

### Catalog App

- 🥳 Showkase is no longer used to preview some of our caspule components.
- ✨ A `Modal` configurator as been added.
- 💄 IconScreen no longer has clipping with the search bar.
- 🛠️ Migrated from uri to the new Typesafe routes for navigation.
- ✨ New examples for the shape tokens has benn added by @EliottLujan!

## [1.0.2]

_2024-12-11_

### Spark

- ⬆️ Upgrade Compose BOM to `2024.11.00` since it only contains bugfixes changes.

 ## [1.0.1]

_2024-11-07_

### Spark

- 🐛 User Avatar presence badge was incorrectly placed, especially in big sizes.

## [1.0.0]

_2024-10-07_

### Spark
> [!CAUTION]
> All the code that was legacy, coming from brikke and was deprecated has been removed from Spark.
> This mean you build with break with this change

> [!CAUTION]
> Material 3 compose & Compose has been upgraded to version 1.3 and 1.7 which introduce compiling & visual breaking changes.
> Be sure to verify your UIs when upgrading.

- 🐛 Add statusBar size on the content padding on BottomSheet content.
- 🐛 One of TextLinkButton overloads was using intent Danger instead of Surface.
- 🐛 Dividers no longer have a minimum width/height of 40.dp.
- 💄 ModalScaffold now has a padding between its buttons when they overflow and stack each others.
- 🔧 Chips now have a leading/trailing icon slots to ensure these content are not hidden when the chip content is too big for the required width.
- 🔧 Components were missing `sparkUsageOverlay` so it has been added to them and remove on Icons to reduce the confusions with the huge amount of icons used in apps and our components.
- 🔧 `SparkTheme` now take a `SparkFeatureFlag` for the activation of the debug features.
- 📝 Documentation for `annotatedStringResource` has been improved with usage examples

### Catalog App

- ♿ A colorbliness filter has been added to improve testing of components for this disability.
- 💄 New examples for the elevation tokens have been added.

### CI
- Icons screenshot are not bound to the theme colors anymore to reduce invalidation not related to the icons themselves.

## [0.11.0]

_2024-08-13_

### Spark

#### 🆕 Divider
> [!WARNING]
> The Divider Component has been deprecated to use the `HorizontalDivider`

The divider component now has 2 fixed colors, `outline` and `outlineHigh`. I now accept a slot has a label indicator if you need to place a decorative text when separating your sections.

#### 🆕 New Dropdown specs
> [!WARNING]
> The previous SelectTextField Api has been deprecated but should still be used in Combobox usecases.

The Dropdown replace the existing SelectTextfield in readonly mode. It adds new api to handle item groupings with a proper title and remove the necessity to provide the `onValueChange` callback.

#### 🆕 Snackbar
> [!CAUTION]
> `SnackbarColors` & every colored Snackbar override have been deprecated as error as their api is not compatible with the new one. You'll need to migrate them to use this version.

The new Snackbar loses its title and icon slot to accept only a `SparkIcon`.
It has 2 styles, intents and the new dismiss action that are also available on the `showSnackbar` function.


- ⬆️ Spark now use Kotlin 2.0
- ⬆️ Compose BOM has been increased from 2024.05.00 to 2024.06.00
- 🐛 The Avatar component was using the color icon without tinting it rendering them incompatible with the dark mode
- 🐛 Chip doesn't have a max width anymore.
- 🐛 Textfield doesn't have a max width anymore.
- 🐛 Progress Tracker Indicator size now follow the font scaling
- 🐛 Textfield now correctly show the required indicator when the label fold in multiples lines

### Catalog App

- 🎨 KA theme colors for outline has been changed in light mode and in dark mode it's the background + variants color
- 🆕 Examples on how to make a Button Toggle has been added

## [0.10.1]

_2024-06-18_

### Spark
- 🐛 `ModalScaffold` can now take no actions and will hide the Bottom app Bar.
- 🐛 `ModalScaffold` in dialog layout was not respecting the correct min and max width.

### Catalog App
- `ModalScaffold` Added an example that will show the modal with no actions.

## [0.10.0]

_2024-05-16_

### Spark
- 🆕 `BottomSheetScaffold` now has a new sheetPeekHeight parameter
- 💄 `Chip` Change chip icon default size to be bigger
- 💄 `TextField` Change TextField Icon color from onSurface to neutral
- 💄 `Icons` Update some icons
- 🐛 `ProgressTracker` Fix clipped ProgressTracker indicator

### Catalog App
- 🐛 `Checkbox` Fix intents in CheckboxConfigurator

## [0.9.0]

_2024-04-23_

### Spark

#### 🆕 Chips can now be selectable and closed
> [!CAUTION]
> The `Filled` style has been removed and may break your build if used. You need to see with your ui to know which styles to use instead of this one

> [!WARNING]
> The styles for chips have been deprecated you now need to use either the `Chip` or the `ChipSelectable` components for your need and provide the style in argument

If you want to make your Chip closable then you will need to add a callback action in the new `onClose` parameter.

---

#### 🆕 BottomSheet now use the spark specs
> [!CAUTION]
> This change will most likely break your build since most of the api has changed.
> We now use the M3 `BottomSheet` instead of a fork from a alpha version of it we did when it was only available in M2.

> [!WARNING]
> The `BottomSheet` currently only accept M3 snackbars, you won't be able to display a SparkSnackbar

---

- 🆕 ProgressTracker is now available! it still has a few minor visual bugs but it can be tested by squads on their scope don't hesitate to give us feedbacks!
- 🆕 `TextLinkButton` will now use `LocalContentColor` when using the Surface intent. This will allow you to have a `onSurface` `TextLink` when needed
- 🆕 `Popover` can now take an intent for its surface color
- 🆕 `Image` has its `emptyIcon` and `errorIcon` parameters open now for special cases
- 💬 A11y have been translated to german
- 💄 `Rating` will now have a lisible color when disabled
- 💄 Badge now use surface instead of onColor for its border color
- 🐛 Filled and Contrast `Button` now have a clear disabled state when their content color is dark
- 💄 New icons have been added

### Catalog App

- 🎨 Brand colors has been updated to their latest values
- 🔧 All Configurators are now scrollable

### CI

- 🔧 Decorrelated spotless and ktlint
- 🆕 Added Paparazzi as a manual workflow
- 🆕 Ran Lava Vulnerability Scanner on CI workflow
- 🔧 Moved code formatting tasks first in the contributing list

## [0.8.0]

_2024-02-28_

### Spark

* 🆕 Create the base custom layout for horizontal progress tracker
* 🆕 Add `Slider` component
* 🐛 Fix the `Button` end icon being squished when content is too long

### Catalog App

* 🎨 Update `TextLink` configurator colors
* 🎨 Add Configurator for `Progressbar`
* 🚀 Replace deprecated actionsdesk/lfs-warning with composite action

## [0.7.0]

_2024-02-15_

### Spark

* 🆕 Add slots api to `Buttons` and `Tags`
* 🆕 Add new `TextLink` Component
* 🆕 Add Large `UserAvatarStyle` Component
* 🐛 Add `Info` as `IconButton` intent color
* 🐛 Fix `ConstraintLayout` Constraint not being applied to `IconButtons` & `IconToggleButton`
* 🐛 Fix `annotatedStringResource` with args don't render annotation style
* 🐛 Remove unexpected Compose tooling dependency on runtime classpath
* 🐛 Attempt to reduce letter spacing on callout typo
* 🚀 Update modifiers impl to use Node api


### Catalog App

* 💄 Theme settings are now saved between sessions
* 🎨 Add Configurator for `Popover`
* 🎨 Add Configurator for `Progressbar`
* 📝 We can now specify a group to whom the app is distributed
* 📝 A message can be specified when publishing the app


## [0.6.1]

_2023-12-21_

### Fix Modal reported issues
*  Fix the content padding not being passed to it's children.
* Invert the position of buttons.
* Inset for non edge to edge app was broken and displaying the content bellow the system bars.
*  Add the support for WindowHeightSizeClass.Expanded to show the fullscreen modal in portrait

## [0.6.0]

_2023-12-19_

### Spark

* 🆕 Add `TextField addons` api with premade addons
* 🆕 Add `Popover` component
* 🆕 Add new `Modal` Component
* 🆕 Add `Progressbar` Component
* 🆕 Update rating specs
* 🆕 Add `Rating` Input
* 💄 Add `Button Shapes` and unify the api for all button types
* 🐛 `Checkbox` checkmark was using `onPrimary` instead of `onColor` from intent
* 🎨 Screenshot tests for all `SparkIcon`s


### Catalog App

* 💄 Add `Subito` theme to catalog app
* 💄 Add `Milanuncios` theme to catalog app
* 🎨 Add examples ad configurator for `Rating`
* 🎨 Add a configurator for the `Tab`
* 🎨 Add missing test, examples, configurator for `Tag` component
* 🐛 Fix typos in `TabsExamples` and replace one icon to fit the style
* 📝 Replace `zeroheight` links with `spark.adevinta.com`

## [0.5.0]

_2023-09-26_

### Spark

* 🆕 Add `IconButtons` with all intents, shapes and sizes
* 🆕 Add loading state to the `IconButton` component
* 🆕 Add `IconToggleButton`
* 💄 Use M2 elevation system instead of the M3 one
* ⬆️ Bump `compileSdk` and `targetSdk` to 34
* 🎨 Change colors from LBC & KA
* 🐛 Make the readonly `Textfields` not take the focus look when focused
* 📝 Replace oneliner with two distinct commands
* 🐛 `ModalFullScreenScaffold` top padding issue when no illustration


### Catalog App

* 🆕 Add Icons demo to CatalogApp
* 🆕 Add examples for tab component
* 💄 Add Kleinanzeigen theme
* 🎨 Add illustrations for components item
* 🚀 Fetch icon resources in coroutines
* 🐛 Shorten catalog app name
* 🐛 Add proguard rules to keep the names of spark icons resources
* 🐛 Component Illustrations are too big
* 🐛 Minor fixes in CatalogApp
* 💄 Modify Segmented color to be more visible and make switch take full width
* 💄 Update catalog app to show `ExtraLarge` icons

## [0.4.2]

_2023-08-24_

* 🐛 Some color tokens were not updated on theme change

## [0.4.1]

_2023-08-17_

### Spark
* 🆕 Implement `Spark Tab` and `Tab Group`
* 💄 `Checkbox`, `Switch`, `RadioButton` now has intents support
* 💄 Disabled components now have use `dim3`
* 💄 `Button Outline` border size is now **1dp** instead of **2dp**
* 💄 Update `TextField` background color
* 💄 `TextField` leading content padding is adjusted
* 💄 `TextField` addons content color is always `onSurface` even when unfocused
* 💄 `ButtonContrast` in Surface intent is now readable
* 💄 `ModalFullScreenScaffold` spaces and layout has been adjusted
* 🗑️ Small size for `Button` has been removed
* 🐛 Replace `Modifier.autofill` by `Autofill` Composable


### Catalog App
* 🆕 Now have examples and a configurator for `Button`, `Checkbox`, `Switch`, `RadioButton` `TextField`
* 💄 The launcher icon now has a light and dark variant depending on the theme mode
* 🐛 The app state is saved on configuration change
* 🐛 Fix the link to component documentation

## [0.3.1]

_2023-07-31_

* 🆕 Added `Basic` and `Accent` intents to all released components.
* 💄Updated the default color intents to `Basic` for `Tag`, `Chip`, `Spinner`.
* 🗑️ Deprecated `Primary` and `Secondary` intents, `Main` and `Support`should be used instead.

## [0.3.0]

_2023-07-11_

* 🆕 Migrate `TextField` to the new spark spec with multiple sizes, styles and intents.
* 🔧 Add extensions to make usage of dims and highlights simpler.
* 💄 `Buttons` now have the correct color in disabled state.
* 💄 `Badges` now have all intents instead of `error` and `info`.
* 💄 `Snackbars` now have a bigger shape in new ui.
* 🐛 `Tags` now correctly expose its children with semantics.
* 🗑️ Deprecated `SparkIcons` are now removed.
* Update icon resources

## [0.2.0]

_2023-06-23_

* 🆕 Migrate `Badges` to the new spark spec with multiple sizes, styles and intents.
* 🆕 Migrate `Icons` to the new spark spec with multiple sizes, styles and intents.
* 🆕 Migrate `Chips` to the new spark spec with multiple sizes, styles and intents.
* 🆕 Migrate `Toggles` to the new spark spec with multiple sizes, styles and intents.
* 🆕 Add fullscreen modal component as experimental
* Update icon resources

## [0.1.1]

_2023-05-23_

* Add missing Categories/Family icon #388

## [0.1.0]

_2023-04-18_

### What's new since 0.0.3

* 🆕 Migrate `Button` to the new spark spec with multiple sizes, styles and intents.
* 🆕 Migrate `Tags` to the new spark spec with multiple styles and intents.
* 🆕 Migrate `RadioButton` to the new spark spec with the ability to have content on both side now.
* 🆕 Migrate `Checkbox` to the new spark spec with the ability to have content on both side now.
* 🆕 Add the ability for `PreviewWrapper` to specify a different background color
  than `SparkTheme.colors.background` which is useful to test custom surfaces for example.
* 💄Fix `callout` Typo having a size of `14.sp` instead of `16.sp`

## [0.0.3]

_2023-04-05_

* Modify the `Image` fallback states background and icon colors #306
* Integrate the new typography tokens #298
* Add Legacy option to use previous DS style #310

## [0.0.2]

_2023-03-30_

## [0.0.1]

_2023-03-29_

<!-- Links -->

[Unreleased]: https://github.com/leboncoin/spark-android/compare/2.2.2...HEAD

[2.2.2]: https://github.com/leboncoin/spark-android/compare/2.2.1...2.2.2

[2.2.1]: https://github.com/leboncoin/spark-android/compare/2.2.0...2.2.1

[2.2.0]: https://github.com/leboncoin/spark-android/compare/2.2.0-alpha05...2.2.0

[2.2.0-alpha05]: https://github.com/leboncoin/spark-android/compare/2.2.0-alpha05...2.2.0

[2.2.0-alpha05]: https://github.com/leboncoin/spark-android/compare/2.2.0-alpha04...2.2.0-alpha05

[2.2.0-alpha04]: https://github.com/leboncoin/spark-android/compare/2.1.1...2.2.0-alpha04

[2.1.1]: https://github.com/leboncoin/spark-android/compare/2.1.0...2.1.1

[2.1.0]: https://github.com/leboncoin/spark-android/compare/2.0.1...2.1.0

[2.1.0-alpha01]: https://github.com/leboncoin/spark-android/compare/2.0.1...2.1.0-alpha01

[2.0.1]: https://github.com/leboncoin/spark-android/compare/2.0.0...2.0.1

[2.0.0]: https://github.com/leboncoin/spark-android/compare/2.0.0-alpha01...2.0.0

[2.0.0-alpha01]: https://github.com/leboncoin/spark-android/releases/tag/2.0.0-alpha01

[1.8.0]: https://github.com/leboncoin/spark-android/releases/tag/1.8.0

[1.8.0-alpha06]: https://github.com/leboncoin/spark-android/releases/tag/1.8.0-alpha06

[1.8.0-alpha05]: https://github.com/leboncoin/spark-android/releases/tag/1.8.0-alpha05

[1.8.0-alpha04]: https://github.com/leboncoin/spark-android/releases/tag/1.8.0-alpha04

[1.8.0-alpha03]: https://github.com/leboncoin/spark-android/releases/tag/1.8.0-alpha03

[1.8.0-alpha02]: https://github.com/leboncoin/spark-android/releases/tag/1.8.0-alpha02

[1.8.0-alpha01]: https://github.com/leboncoin/spark-android/releases/tag/1.8.0-alpha01

[1.7.1]: https://github.com/leboncoin/spark-android/releases/tag/1.7.1

[1.7.0]: https://github.com/leboncoin/spark-android/releases/tag/1.7.0

[1.7.0-alpha01]: https://github.com/leboncoin/spark-android/releases/tag/1.7.0-alpha01

[1.6.2]: https://github.com/leboncoin/spark-android/releases/tag/1.6.2

[1.6.1]: https://github.com/leboncoin/spark-android/releases/tag/1.6.1

[1.6.0]: https://github.com/leboncoin/spark-android/releases/tag/1.6.0

[1.6.0-alpha01]: https://github.com/leboncoin/spark-android/releases/tag/1.6.0-alpha01

[1.5.1]: https://github.com/leboncoin/spark-android/releases/tag/1.5.1

[1.5.0]: https://github.com/leboncoin/spark-android/releases/tag/1.5.0

[1.5.0-beta02]: https://github.com/leboncoin/spark-android/releases/tag/1.5.0-beta02

[1.5.0-beta01]: https://github.com/leboncoin/spark-android/releases/tag/1.5.0-beta01

[1.5.0-alpha03]: https://github.com/leboncoin/spark-android/releases/tag/1.5.0-alpha03

[1.5.0-alpha02]: https://github.com/leboncoin/spark-android/releases/tag/1.5.0-alpha02

[1.5.0-alpha01]: https://github.com/leboncoin/spark-android/releases/tag/1.5.0-alpha01

[1.4.2]: https://github.com/leboncoin/spark-android/releases/tag/1.4.2

[1.4.1]: https://github.com/leboncoin/spark-android/releases/tag/1.4.1

[1.4.0]: https://github.com/leboncoin/spark-android/releases/tag/1.4.0

[1.4.0-beta01]: https://github.com/leboncoin/spark-android/releases/tag/1.4.0-beta01

[1.4.0-alpha03]: https://github.com/leboncoin/spark-android/releases/tag/1.4.0-alpha03

[1.4.0-alpha02]: https://github.com/leboncoin/spark-android/releases/tag/1.4.0-alpha02

[1.4.0-alpha01]: https://github.com/leboncoin/spark-android/releases/tag/1.4.0-alpha01

[1.3.0]: https://github.com/leboncoin/spark-android/releases/tag/1.3.0

[1.2.2]: https://github.com/leboncoin/spark-android/releases/tag/1.2.2

[1.2.1]: https://github.com/leboncoin/spark-android/releases/tag/1.2.1

[1.2.0]: https://github.com/leboncoin/spark-android/releases/tag/1.2.0

[1.1.4]: https://github.com/leboncoin/spark-android/releases/tag/1.1.4

[1.1.3]: https://github.com/leboncoin/spark-android/releases/tag/1.1.3

[1.1.2]: https://github.com/leboncoin/spark-android/releases/tag/1.1.2

[1.1.1]: https://github.com/leboncoin/spark-android/releases/tag/1.1.1

[1.1.0]: https://github.com/leboncoin/spark-android/releases/tag/1.1.0

[1.0.2]: https://github.com/leboncoin/spark-android/releases/tag/1.0.2

[1.0.1]: https://github.com/leboncoin/spark-android/releases/tag/1.0.1

[1.0.0]: https://github.com/leboncoin/spark-android/releases/tag/1.0.0

[0.11.0]: https://github.com/leboncoin/spark-android/releases/tag/0.11.0

[0.10.1]: https://github.com/leboncoin/spark-android/releases/tag/0.10.1

[0.10.0]: https://github.com/leboncoin/spark-android/releases/tag/0.10.0

[0.9.0]: https://github.com/leboncoin/spark-android/releases/tag/0.9.0

[0.8.0]: https://github.com/leboncoin/spark-android/releases/tag/0.8.0

[0.7.0]: https://github.com/leboncoin/spark-android/releases/tag/0.7.0

[0.6.1]: https://github.com/leboncoin/spark-android/releases/tag/0.6.1

[0.6.0]: https://github.com/leboncoin/spark-android/releases/tag/0.6.0

[0.5.0]: https://github.com/leboncoin/spark-android/releases/tag/0.5.0

[0.4.2]: https://github.com/leboncoin/spark-android/releases/tag/0.4.2

[0.4.1]: https://github.com/leboncoin/spark-android/releases/tag/0.4.1

[0.3.1]: https://github.com/leboncoin/spark-android/releases/tag/0.3.1

[0.3.0]: https://github.com/leboncoin/spark-android/releases/tag/0.3.0

[0.2.0]: https://github.com/leboncoin/spark-android/releases/tag/0.2.0

[0.1.1]: https://github.com/leboncoin/spark-android/releases/tag/0.1.1

[0.1.0]: https://github.com/leboncoin/spark-android/releases/tag/0.1.0

[0.0.3]: https://github.com/leboncoin/spark-android/releases/tag/0.0.3

[0.0.2]: https://github.com/leboncoin/spark-android/releases/tag/0.0.2

[0.0.1]: https://github.com/leboncoin/spark-android/releases/tag/0.0.1
