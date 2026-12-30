# Changelog

## [1.11.0](https://github.com/prometheus/client_java/compare/v1.10.0...v1.11.0) (2026-12-30)


### Features

* bind exposition writers to negotiated escaping ([#2642](https://github.com/prometheus/client_java/issues/2642)) ([92c50f8](https://github.com/prometheus/client_java/commit/92c50f84f84659bb1d6e927ebc3dc19b32239a19))
* expose the Prometheus Metrics library version ([#2654](https://github.com/prometheus/client_java/issues/2654)) ([744b536](https://github.com/prometheus/client_java/commit/744b536e2b8f52b16e0f6745d7f24355f46a15ab))


### Bug Fixes

* add created timestamps to protobuf histograms and summaries ([#2709](https://github.com/prometheus/client_java/issues/2709)) ([9d2138e](https://github.com/prometheus/client_java/commit/9d2138efd3a8bdd6041c82e94d00136bd9e46684))
* add native histogram exemplars to protobuf histograms ([#2797](https://github.com/prometheus/client_java/issues/2797)) ([a31c2c5](https://github.com/prometheus/client_java/commit/a31c2c5a15e8b3c4c8241a7e509dac6df0fd8a68))
* add scrape timestamps to protobuf untyped metrics ([#2718](https://github.com/prometheus/client_java/issues/2718)) ([455ae31](https://github.com/prometheus/client_java/commit/455ae31c8b2819466d6f10d3ce92801ef6628861))
* address flint errors causing all prs to fail ([#2798](https://github.com/prometheus/client_java/issues/2798)) ([b1cd014](https://github.com/prometheus/client_java/commit/b1cd0146dcb53505b3feef9108f91f6a6e5e3eec))
* base64-encode "." and ".." in Pushgateway URL path segments ([#2633](https://github.com/prometheus/client_java/issues/2633)) ([7e30a7e](https://github.com/prometheus/client_java/commit/7e30a7e29451d448c20bdc974396126af7ac7ff3))
* **config:** keep metric name case in metric-specific properties ([#2588](https://github.com/prometheus/client_java/issues/2588)) ([e319d3b](https://github.com/prometheus/client_java/commit/e319d3bea875fd218ffcac2f2d8a2020e9854dc6))
* **deps:** update dependency com.google.guava:guava to v33.8.0 ([#2641](https://github.com/prometheus/client_java/issues/2641)) ([8cb2abb](https://github.com/prometheus/client_java/commit/8cb2abbb54b2f0743d9b85a163f7209143528d89))
* **deps:** update dependency io.opentelemetry:opentelemetry-bom to v1.68.0 ([#2662](https://github.com/prometheus/client_java/issues/2662)) ([d83ae67](https://github.com/prometheus/client_java/commit/d83ae67fefb5d8e7f70472eb20a52bddfa37d8b4))
* **deps:** update dependency io.opentelemetry:opentelemetry-bom to v1.69.0 ([#2781](https://github.com/prometheus/client_java/issues/2781)) ([6c6d318](https://github.com/prometheus/client_java/commit/6c6d3185a8776473ebdde41de6f39d9e99d50dae))
* **deps:** update dependency io.opentelemetry:opentelemetry-bom to v1.69.1 ([#2793](https://github.com/prometheus/client_java/issues/2793)) ([4b1ddfb](https://github.com/prometheus/client_java/commit/4b1ddfbf700753858654a80dbf7bcee6bc5729fb))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.33.0-alpha ([#2601](https://github.com/prometheus/client_java/issues/2601)) ([45eb063](https://github.com/prometheus/client_java/commit/45eb06385c1c1a15c38578d35b09d75063ec3489))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.33.1-alpha ([#2612](https://github.com/prometheus/client_java/issues/2612)) ([aa78cf4](https://github.com/prometheus/client_java/commit/aa78cf4d2b6a8c8a4765be7f814bfbeea097da1e))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.34.0-alpha ([#2707](https://github.com/prometheus/client_java/issues/2707)) ([c3ad6dd](https://github.com/prometheus/client_java/commit/c3ad6ddc2f02e483e27a85e9957267ac3f1fbd6a))
* **deps:** update dependency org.apache.tomcat.embed:tomcat-embed-core to v11.0.29 ([#2686](https://github.com/prometheus/client_java/issues/2686)) ([607c26d](https://github.com/prometheus/client_java/commit/607c26d259e1a8a9b3f3cf235a29a8287127be11))
* **deps:** update dependency org.apache.tomcat.embed:tomcat-embed-core to v11.0.30 ([#2756](https://github.com/prometheus/client_java/issues/2756)) ([b2fdcd7](https://github.com/prometheus/client_java/commit/b2fdcd72df6669cb93ec976db4f11bc63487bc62))
* **deps:** update dependency org.springframework.boot:spring-boot-starter-parent to v4.1.2 ([#2596](https://github.com/prometheus/client_java/issues/2596)) ([b347b8d](https://github.com/prometheus/client_java/commit/b347b8d258b51673e6669daed0cf6a0ab6e6b229))
* **deps:** update dependency org.springframework.boot:spring-boot-starter-parent to v4.2.0 ([#2713](https://github.com/prometheus/client_java/issues/2713)) ([976ef13](https://github.com/prometheus/client_java/commit/976ef13e6831424335b6f58f7301152d745a5346))
* **deps:** update dependency org.springframework.boot:spring-boot-starter-parent to v4.2.1 ([#2792](https://github.com/prometheus/client_java/issues/2792)) ([f136f68](https://github.com/prometheus/client_java/commit/f136f68a0d5044cdd7548958578713c8ecaf0d31))
* **deps:** update dependency renovate to v44.155.2 ([#2566](https://github.com/prometheus/client_java/issues/2566)) ([eadfb6d](https://github.com/prometheus/client_java/commit/eadfb6d550809340c24ed2a78b33ce30587a0364))
* **deps:** update dependency renovate to v44.155.4 ([#2570](https://github.com/prometheus/client_java/issues/2570)) ([3788feb](https://github.com/prometheus/client_java/commit/3788feb9e64df6aa60947945bb5ee7520a31e171))
* **deps:** update dependency renovate to v44.164.10 ([#2577](https://github.com/prometheus/client_java/issues/2577)) ([16ee497](https://github.com/prometheus/client_java/commit/16ee4972d1e960a6bcd7a868bc337e6943fd8c00))
* **deps:** update dependency renovate to v44.166.0 ([#2578](https://github.com/prometheus/client_java/issues/2578)) ([95d2ec2](https://github.com/prometheus/client_java/commit/95d2ec2ac93b2cef20e1006716e75eb23ea0dd83))
* **deps:** update dependency renovate to v44.167.1 ([#2583](https://github.com/prometheus/client_java/issues/2583)) ([fe74098](https://github.com/prometheus/client_java/commit/fe740982bed6669582ca7420556f77b9e6d6d579))
* **deps:** update dependency renovate to v44.171.1 ([#2598](https://github.com/prometheus/client_java/issues/2598)) ([533375f](https://github.com/prometheus/client_java/commit/533375f65bc9130d9ea88ca139784bfb966b04f7))
* **deps:** update dependency renovate to v44.171.5 ([#2599](https://github.com/prometheus/client_java/issues/2599)) ([8fb5748](https://github.com/prometheus/client_java/commit/8fb57485f5eb483d4aa81c58c593eb116cc9eda5))
* **deps:** update dependency renovate to v44.180.0 ([#2610](https://github.com/prometheus/client_java/issues/2610)) ([7695470](https://github.com/prometheus/client_java/commit/76954702079ded14718b84cbdde7f3bcf1bc03bd))
* **deps:** update dependency renovate to v44.181.3 ([#2618](https://github.com/prometheus/client_java/issues/2618)) ([c3c4958](https://github.com/prometheus/client_java/commit/c3c4958edded42e6550ba5907db4295ad07b68b1))
* **deps:** update dependency renovate to v44.181.6 ([#2622](https://github.com/prometheus/client_java/issues/2622)) ([8bf646b](https://github.com/prometheus/client_java/commit/8bf646bd84a41709036be9facd33245e8149f3f8))
* **deps:** update dependency renovate to v44.182.2 ([#2624](https://github.com/prometheus/client_java/issues/2624)) ([6d27435](https://github.com/prometheus/client_java/commit/6d274350ef8c6bacee3dab4d77608b2f9b8bbe39))
* **deps:** update dependency renovate to v44.183.0 ([#2625](https://github.com/prometheus/client_java/issues/2625)) ([1eb3d84](https://github.com/prometheus/client_java/commit/1eb3d8452e9fb1362b845aac4fedde843f29f1eb))
* **deps:** update dependency renovate to v44.190.0 ([#2628](https://github.com/prometheus/client_java/issues/2628)) ([75d3195](https://github.com/prometheus/client_java/commit/75d31956834a516a86e91901645537ac34c4f7ee))
* **deps:** update dependency renovate to v44.198.1 ([#2638](https://github.com/prometheus/client_java/issues/2638)) ([7911c52](https://github.com/prometheus/client_java/commit/7911c52e92b69b379bedc02d19a11c09d484eb64))
* **deps:** update dependency renovate to v44.198.3 ([#2640](https://github.com/prometheus/client_java/issues/2640)) ([d27efaf](https://github.com/prometheus/client_java/commit/d27efaf31783001cbb7374d9d374f7fdab6c7d50))
* **deps:** update dependency renovate to v44.199.0 ([#2648](https://github.com/prometheus/client_java/issues/2648)) ([7cf5dbf](https://github.com/prometheus/client_java/commit/7cf5dbf02c1c5553a74890ba94ce399dc66bb03e))
* **deps:** update dependency renovate to v44.199.2 ([#2651](https://github.com/prometheus/client_java/issues/2651)) ([4c68242](https://github.com/prometheus/client_java/commit/4c682424ec40305ae0822d84ed6aa3b6811d3177))
* **deps:** update dependency renovate to v44.201.1 ([#2653](https://github.com/prometheus/client_java/issues/2653)) ([456dda7](https://github.com/prometheus/client_java/commit/456dda7309ad554cffea3c3a97451b460a6a3a75))
* **deps:** update dependency renovate to v44.206.2 ([#2656](https://github.com/prometheus/client_java/issues/2656)) ([13ca939](https://github.com/prometheus/client_java/commit/13ca93997002aff1bfd7b564a338803fb49d8978))
* **deps:** update dependency renovate to v44.210.0 ([#2663](https://github.com/prometheus/client_java/issues/2663)) ([2d52e3b](https://github.com/prometheus/client_java/commit/2d52e3bda0a725a430bcdd0334103130915d14f6))
* **deps:** update dependency renovate to v44.221.6 ([#2672](https://github.com/prometheus/client_java/issues/2672)) ([d0ed282](https://github.com/prometheus/client_java/commit/d0ed282620bd9fe7d92747ebcc995ca3be303a4f))
* **deps:** update dependency renovate to v44.222.2 ([#2678](https://github.com/prometheus/client_java/issues/2678)) ([6d8fac2](https://github.com/prometheus/client_java/commit/6d8fac28033f502b48a740535727321f93b8d454))
* **deps:** update dependency renovate to v44.222.5 ([#2681](https://github.com/prometheus/client_java/issues/2681)) ([802ed73](https://github.com/prometheus/client_java/commit/802ed7360d37687539cce5433aaef48f592d5cfa))
* **deps:** update dependency renovate to v44.223.0 ([#2682](https://github.com/prometheus/client_java/issues/2682)) ([6b9ce82](https://github.com/prometheus/client_java/commit/6b9ce82cc06606ac7cb1ee6c7d5ed4aefe436210))
* **deps:** update dependency renovate to v44.224.1 ([#2684](https://github.com/prometheus/client_java/issues/2684)) ([fe72093](https://github.com/prometheus/client_java/commit/fe72093fa6f01ee66218121a0907cafe3c41865d))
* **deps:** update dependency renovate to v44.244.2 ([#2708](https://github.com/prometheus/client_java/issues/2708)) ([f9a5e9d](https://github.com/prometheus/client_java/commit/f9a5e9dcb08428432f7745e9d78116334c9483a6))
* **deps:** update dependency renovate to v44.245.0 ([#2711](https://github.com/prometheus/client_java/issues/2711)) ([9dba0e1](https://github.com/prometheus/client_java/commit/9dba0e1c6af9eadca2db23ecbdcb7fb151c11cdb))
* **deps:** update jetty monorepo to v12.1.15 ([#2674](https://github.com/prometheus/client_java/issues/2674)) ([25905af](https://github.com/prometheus/client_java/commit/25905af0dbb1e3fa2465519530dd973df04a11cf))
* **deps:** update jetty monorepo to v12.1.16 ([#2747](https://github.com/prometheus/client_java/issues/2747)) ([bb60f49](https://github.com/prometheus/client_java/commit/bb60f49319bfabf2dd1b388f94b5df2fa878616c))
* **deps:** update OpenTelemetry instrumentation and repair exemplar tests ([#2690](https://github.com/prometheus/client_java/issues/2690)) ([4109b30](https://github.com/prometheus/client_java/commit/4109b30f8a4bd4257299208d3159d25ba9abce0a))
* **dropwizard5:** use locale-independent placeholder keys in GraphiteNamePattern ([#2619](https://github.com/prometheus/client_java/issues/2619)) ([852d26c](https://github.com/prometheus/client_java/commit/852d26ca36660349f44025857148227da9b7f23c))
* make clear() safe against concurrent inc() on unlabeled metrics ([#2752](https://github.com/prometheus/client_java/issues/2752)) ([afb3852](https://github.com/prometheus/client_java/commit/afb3852b8cc784fd25f6c20f43fc64c6745c4881))
* omit OpenMetrics histogram sums for negative buckets ([#2643](https://github.com/prometheus/client_java/issues/2643)) ([532ff1e](https://github.com/prometheus/client_java/commit/532ff1e9f674ed8cf05a61c420ae70166382440d))
* omit response bodies for gzip HEAD requests ([#2666](https://github.com/prometheus/client_java/issues/2666)) ([376e5a2](https://github.com/prometheus/client_java/commit/376e5a297394ef3c62fab18c20f405a0ff07ca5c))
* preserve existing exposition names after registration failures ([#2668](https://github.com/prometheus/client_java/issues/2668)) ([add8f7f](https://github.com/prometheus/client_java/commit/add8f7feb2ca6e9bbae49659d255a62a0b59b30d))
* read the Pushgateway scheme property ([#2692](https://github.com/prometheus/client_java/issues/2692)) ([7cf92fe](https://github.com/prometheus/client_java/commit/7cf92fe6d122d8ec5130a4fd930a822cb614376a))
* reject units in StateSet builder ([#2635](https://github.com/prometheus/client_java/issues/2635)) ([1d2b279](https://github.com/prometheus/client_java/commit/1d2b279ffff01c0b309d04fffa19cbe84794cb37))


### Internal

* cleanup zizmor CI ([#2785](https://github.com/prometheus/client_java/issues/2785)) ([f71d1c1](https://github.com/prometheus/client_java/commit/f71d1c134881c0163bae067ca20a4757fc23e589))
* **deps:** bump Flint to v0.22.15 ([#2620](https://github.com/prometheus/client_java/issues/2620)) ([e01e95d](https://github.com/prometheus/client_java/commit/e01e95d45f1771aa36740b7e331729bf8caa7577))
* **deps:** update actions/setup-java digest to d1374f8 ([#2689](https://github.com/prometheus/client_java/issues/2689)) ([3ea508f](https://github.com/prometheus/client_java/commit/3ea508f61ddaa1f8b43266e3bf378d7f60e14f25))
* **deps:** update actions/upload-pages-artifact digest to 184611a ([#2780](https://github.com/prometheus/client_java/issues/2780)) ([458b1be](https://github.com/prometheus/client_java/commit/458b1be7970b052e0683ac3660c7deda7e882ecf))
* **deps:** update dependency aqua:grafana/gcx to latest ([#2585](https://github.com/prometheus/client_java/issues/2585)) ([47addcd](https://github.com/prometheus/client_java/commit/47addcd64ea343c14d648ea41efcc996aaa21821))
* **deps:** update dependency aqua:grafana/gcx to latest ([#2696](https://github.com/prometheus/client_java/issues/2696)) ([a5fd6a0](https://github.com/prometheus/client_java/commit/a5fd6a0e13f29d04a5adf26fd088af2b170294ce))
* **deps:** update dependency aqua:grafana/gcx to latest ([#2730](https://github.com/prometheus/client_java/issues/2730)) ([4b8f7b7](https://github.com/prometheus/client_java/commit/4b8f7b7e9d7944ebbfa05666ecf3ae2a98cbe432))
* **deps:** update dependency aqua:grafana/gcx to latest ([#2753](https://github.com/prometheus/client_java/issues/2753)) ([03f3123](https://github.com/prometheus/client_java/commit/03f312331f498765d1d8a4f5df4fe420921baf37))
* **deps:** update dependency aqua:grafana/gcx to latest ([#2769](https://github.com/prometheus/client_java/issues/2769)) ([13e0cd1](https://github.com/prometheus/client_java/commit/13e0cd1edc209d43b0bb2014497ac6a542a7acba))
* **deps:** update dependency aqua:grafana/gcx to latest ([#2784](https://github.com/prometheus/client_java/issues/2784)) ([9c02a24](https://github.com/prometheus/client_java/commit/9c02a241cb90a9b693d071d99df2312c78f27c9b))
* **deps:** update dependency aqua:grafana/oats to latest ([#2657](https://github.com/prometheus/client_java/issues/2657)) ([ac431c3](https://github.com/prometheus/client_java/commit/ac431c3c29427d63d55e43d7d466679e1d48d3b7))
* **deps:** update dependency com.github.siom79.japicmp:japicmp-maven-plugin to v0.26.5 ([#2572](https://github.com/prometheus/client_java/issues/2572)) ([09778a0](https://github.com/prometheus/client_java/commit/09778a0f547a9185bb3f7e5ba351f6ba9a6f0ac1))
* **deps:** update dependency com.github.siom79.japicmp:japicmp-maven-plugin to v0.27.0 ([#2652](https://github.com/prometheus/client_java/issues/2652)) ([996ce96](https://github.com/prometheus/client_java/commit/996ce96d6e04921ec6b2f126a494c83b8a2c3dab))
* **deps:** update dependency com.github.siom79.japicmp:japicmp-maven-plugin to v0.28.0 ([#2738](https://github.com/prometheus/client_java/issues/2738)) ([e2eb96e](https://github.com/prometheus/client_java/commit/e2eb96e9256c26c990278f97d69a1bb2cb7e9548))
* **deps:** update dependency com.github.siom79.japicmp:japicmp-maven-plugin to v1 ([#2795](https://github.com/prometheus/client_java/issues/2795)) ([d1b5400](https://github.com/prometheus/client_java/commit/d1b54006045e4ae5c6b4e583c826854f3dddfe44))
* **deps:** update dependency com.github.siom79.japicmp:japicmp-maven-plugin to v1.1.0 ([#2804](https://github.com/prometheus/client_java/issues/2804)) ([bcbbf94](https://github.com/prometheus/client_java/commit/bcbbf946913981fc11da2facb8542d37e2f1c861))
* **deps:** update dependency com.google.errorprone:error_prone_core to v2.51.0 ([#2597](https://github.com/prometheus/client_java/issues/2597)) ([ffabc10](https://github.com/prometheus/client_java/commit/ffabc1000eaec178e027b95dcfc42559fc871404))
* **deps:** update dependency com.google.errorprone:error_prone_core to v2.53.0 ([#2731](https://github.com/prometheus/client_java/issues/2731)) ([60713bf](https://github.com/prometheus/client_java/commit/60713bfdd2615116839f25fd50cff59a7a9927c0))
* **deps:** update dependency com.google.errorprone:error_prone_core to v2.54.0 ([#2779](https://github.com/prometheus/client_java/issues/2779)) ([153a6c8](https://github.com/prometheus/client_java/commit/153a6c87e4a1f4fde3050482349314e521d77c67))
* **deps:** update dependency com.uber.nullaway:nullaway to v0.14.3 ([#2592](https://github.com/prometheus/client_java/issues/2592)) ([73c0f8e](https://github.com/prometheus/client_java/commit/73c0f8ec6193d30a6ecff1e74231dcacadeb0baf))
* **deps:** update dependency com.uber.nullaway:nullaway to v0.14.4 ([#2694](https://github.com/prometheus/client_java/issues/2694)) ([b6885ae](https://github.com/prometheus/client_java/commit/b6885aec8e4df15153f8c7929ee9cb7ca0eabcec))
* **deps:** update dependency grafana/docker-otel-lgtm to v0.37.0 ([#2564](https://github.com/prometheus/client_java/issues/2564)) ([c01a2c0](https://github.com/prometheus/client_java/commit/c01a2c0f9e251c27f9d2d08a6f8e3900a09ecd0e))
* **deps:** update dependency grafana/docker-otel-lgtm to v0.38.0 ([#2600](https://github.com/prometheus/client_java/issues/2600)) ([c645dee](https://github.com/prometheus/client_java/commit/c645dee63553dcb3c48ce07309c00fab1f400a81))
* **deps:** update dependency grafana/docker-otel-lgtm to v0.38.1 ([#2611](https://github.com/prometheus/client_java/issues/2611)) ([dd9fe6d](https://github.com/prometheus/client_java/commit/dd9fe6d487d556060296cec77c79cde882147e41))
* **deps:** update dependency grafana/docker-otel-lgtm to v0.39.0 ([#2627](https://github.com/prometheus/client_java/issues/2627)) ([e574d32](https://github.com/prometheus/client_java/commit/e574d3226951fbecda109554024dc1f99eb8d5d5))
* **deps:** update dependency grafana/docker-otel-lgtm to v0.40.0 ([#2658](https://github.com/prometheus/client_java/issues/2658)) ([917fcf6](https://github.com/prometheus/client_java/commit/917fcf63ef16c2be254c95b510e0ad03326c1cf1))
* **deps:** update dependency grafana/docker-otel-lgtm to v0.41.0 ([#2687](https://github.com/prometheus/client_java/issues/2687)) ([d65fddd](https://github.com/prometheus/client_java/commit/d65fdddb6e9c77ac954cbc0cbeeb503b78ba5242))
* **deps:** update dependency grafana/docker-otel-lgtm to v0.41.1 ([#2714](https://github.com/prometheus/client_java/issues/2714)) ([5dd95dd](https://github.com/prometheus/client_java/commit/5dd95dda8d80d4ac7c66580562e67ba78408d804))
* **deps:** update dependency grafana/docker-otel-lgtm to v0.41.2 ([#2733](https://github.com/prometheus/client_java/issues/2733)) ([1ec8e20](https://github.com/prometheus/client_java/commit/1ec8e20f7460bb8ae2a5025f662efdea6751195d))
* **deps:** update dependency grafana/docker-otel-lgtm to v0.42.0 ([#2748](https://github.com/prometheus/client_java/issues/2748)) ([96d88ed](https://github.com/prometheus/client_java/commit/96d88edde678fff224eaa7fef8de15f1084a5f23))
* **deps:** update dependency grafana/docker-otel-lgtm to v0.43.0 ([#2770](https://github.com/prometheus/client_java/issues/2770)) ([718cdc3](https://github.com/prometheus/client_java/commit/718cdc315278598e373be1cd70181e0956d7094f))
* **deps:** update dependency grafana/docker-otel-lgtm to v0.44.0 ([#2786](https://github.com/prometheus/client_java/issues/2786)) ([c235d73](https://github.com/prometheus/client_java/commit/c235d7370de36240c5794e1df902f02224ae244b))
* **deps:** update dependency hugo to latest ([#2617](https://github.com/prometheus/client_java/issues/2617)) ([37557b1](https://github.com/prometheus/client_java/commit/37557b1f81d4cfa0bc90f3359d33dfab002a0cbe))
* **deps:** update dependency hugo to latest ([#2688](https://github.com/prometheus/client_java/issues/2688)) ([029772b](https://github.com/prometheus/client_java/commit/029772bf52404a33f194c6d28a9394a435253d7f))
* **deps:** update dependency hugo to latest ([#2741](https://github.com/prometheus/client_java/issues/2741)) ([2aad67a](https://github.com/prometheus/client_java/commit/2aad67a71db8e61c17604e5d1fce4a6ea6af3f5f))
* **deps:** update dependency hugo to latest ([#2787](https://github.com/prometheus/client_java/issues/2787)) ([2e480b5](https://github.com/prometheus/client_java/commit/2e480b51e6a13f543e858a10d84d89578782583e))
* **deps:** update dependency hugo to latest ([#2800](https://github.com/prometheus/client_java/issues/2800)) ([0cc08be](https://github.com/prometheus/client_java/commit/0cc08bed15f7cf2cb268eee41afd4ea043e60880))
* **deps:** update dependency hugo to latest ([#2802](https://github.com/prometheus/client_java/issues/2802)) ([d5d8b57](https://github.com/prometheus/client_java/commit/d5d8b57116f05f6301ec6088789bf54dcddd9060))
* **deps:** update dependency java to oracle-graalvm-25 ([#2702](https://github.com/prometheus/client_java/issues/2702)) ([bc80ef2](https://github.com/prometheus/client_java/commit/bc80ef26f9d9eb0c9f243dea254a246d7f2540b3))
* **deps:** update dependency java to temurin-25 ([#2593](https://github.com/prometheus/client_java/issues/2593)) ([edc6a7f](https://github.com/prometheus/client_java/commit/edc6a7f4eee3815253cf4a77fdd87006add11854))
* **deps:** update dependency java-jdk to v25.0.5+8.0.lts ([#2594](https://github.com/prometheus/client_java/issues/2594)) ([ec8f77b](https://github.com/prometheus/client_java/commit/ec8f77be4fde2997cba9ce40fd523f8805bd1f0a))
* **deps:** update dependency jdx/mise to v2026.10.14 ([#2575](https://github.com/prometheus/client_java/issues/2575)) ([e1b4ad2](https://github.com/prometheus/client_java/commit/e1b4ad2c47ff4e16988ade345b3ec752d6dd04fc))
* **deps:** update dependency jdx/mise to v2026.10.19 ([#2606](https://github.com/prometheus/client_java/issues/2606)) ([6a614d1](https://github.com/prometheus/client_java/commit/6a614d126e482182216a3952fbb6a86005b20312))
* **deps:** update dependency jdx/mise to v2026.11.15 ([#2737](https://github.com/prometheus/client_java/issues/2737)) ([57d72cc](https://github.com/prometheus/client_java/commit/57d72ccd83c99176ed660f11e02fd413781fdc93))
* **deps:** update dependency jdx/mise to v2026.11.5 ([#2671](https://github.com/prometheus/client_java/issues/2671)) ([743bbab](https://github.com/prometheus/client_java/commit/743bbab03410082675b1203566ed65a84a5512d6))
* **deps:** update dependency maven to v3.10.1 ([#2691](https://github.com/prometheus/client_java/issues/2691)) ([56c1b5a](https://github.com/prometheus/client_java/commit/56c1b5a465c727b3794e91d5e3c39559708872eb))
* **deps:** update dependency maven to v3.10.2 ([#2721](https://github.com/prometheus/client_java/issues/2721)) ([c0cbb18](https://github.com/prometheus/client_java/commit/c0cbb18fc32488fe6660e221213b5998aa9f49c8))
* **deps:** update dependency maven to v3.10.3 ([#2764](https://github.com/prometheus/client_java/issues/2764)) ([3b572d3](https://github.com/prometheus/client_java/commit/3b572d340c9075845d43cb36c37a969914f59fd7))
* **deps:** update dependency micrometer-metrics/micrometer to v1.17.2 ([#2595](https://github.com/prometheus/client_java/issues/2595)) ([67b4d95](https://github.com/prometheus/client_java/commit/67b4d95eec8a26e76e23ee0cc2aeb3ac46b45d75))
* **deps:** update dependency micrometer-metrics/micrometer to v1.18.0 ([#2712](https://github.com/prometheus/client_java/issues/2712)) ([edd07e3](https://github.com/prometheus/client_java/commit/edd07e36b87789e091daad8d46084aa032607b55))
* **deps:** update dependency micrometer-metrics/micrometer to v1.18.1 ([#2783](https://github.com/prometheus/client_java/issues/2783)) ([7ca79eb](https://github.com/prometheus/client_java/commit/7ca79eb445a17d9455b12737a98a4c7c55b57011))
* **deps:** update dependency org.apache.maven.plugins:maven-enforcer-plugin to v3.7.0 ([#2629](https://github.com/prometheus/client_java/issues/2629)) ([f260abd](https://github.com/prometheus/client_java/commit/f260abdbea13a3a4f7eecb59296dc9a5cc89bc43))
* **deps:** update dependency org.apache.maven.plugins:maven-enforcer-plugin to v3.8.0 ([#2806](https://github.com/prometheus/client_java/issues/2806)) ([e9db682](https://github.com/prometheus/client_java/commit/e9db6822741841709e981f0e44c5d38831197aa1))
* **deps:** update dependency org.apache.maven.plugins:maven-failsafe-plugin to v3.6.1 ([#2607](https://github.com/prometheus/client_java/issues/2607)) ([032247d](https://github.com/prometheus/client_java/commit/032247ddfcd26b7c676fbc3220f77521a0b4d6b9))
* **deps:** update dependency org.apache.maven.plugins:maven-failsafe-plugin to v3.7.0 ([#2771](https://github.com/prometheus/client_java/issues/2771)) ([13b329c](https://github.com/prometheus/client_java/commit/13b329c6c54f996a7e23f31c28514b07c4f6694a))
* **deps:** update dependency org.apache.maven.plugins:maven-source-plugin to v3.5.0 ([#2807](https://github.com/prometheus/client_java/issues/2807)) ([401f1e2](https://github.com/prometheus/client_java/commit/401f1e2622ded7bf2a07fc9a5acb7bbeb5aad3ca))
* **deps:** update dependency org.apache.maven.plugins:maven-surefire-plugin to v3.6.1 ([#2608](https://github.com/prometheus/client_java/issues/2608)) ([37ae46a](https://github.com/prometheus/client_java/commit/37ae46ab11640d7c6804d7c0debf487483c1fde4))
* **deps:** update dependency org.apache.maven.plugins:maven-surefire-plugin to v3.7.0 ([#2775](https://github.com/prometheus/client_java/issues/2775)) ([aff868c](https://github.com/prometheus/client_java/commit/aff868cd39322539e958cf3abed4d7787d9a3c1f))
* **deps:** update dependency org.awaitility:awaitility to v4.4.0 ([#2734](https://github.com/prometheus/client_java/issues/2734)) ([2272f18](https://github.com/prometheus/client_java/commit/2272f18aeb1dbf446e488cf4803766e7dca74122))
* **deps:** update dependency org.awaitility:awaitility to v4.4.1 ([#2790](https://github.com/prometheus/client_java/issues/2790)) ([1431ebb](https://github.com/prometheus/client_java/commit/1431ebb64aa19e868efa76eba60925f9d392d81a))
* **deps:** update dependency org.codehaus.mojo:build-helper-maven-plugin to v3.7.0 ([#2659](https://github.com/prometheus/client_java/issues/2659)) ([4ce2be6](https://github.com/prometheus/client_java/commit/4ce2be6478c25852e030c844a9db54b5bc23a41f))
* **deps:** update dependency org.codehaus.mojo:build-helper-maven-plugin to v3.8.0 ([#2675](https://github.com/prometheus/client_java/issues/2675)) ([47bc9c7](https://github.com/prometheus/client_java/commit/47bc9c7ae40c20715b8eb3bdc65d40f4c2327ded))
* **deps:** update dependency org.codehaus.mojo:build-helper-maven-plugin to v3.9.0 ([#2739](https://github.com/prometheus/client_java/issues/2739)) ([54c91ed](https://github.com/prometheus/client_java/commit/54c91edbdb7611f36f21164963ed4e0b96fe93a9))
* **deps:** update dependency org.codehaus.mojo:exec-maven-plugin to v3.7.0 ([#2676](https://github.com/prometheus/client_java/issues/2676)) ([17b2c36](https://github.com/prometheus/client_java/commit/17b2c36a74e03f8fe6b5323333ee361a2c40a9d2))
* **deps:** update dependency org.codehaus.mojo:exec-maven-plugin to v3.8.0 ([#2740](https://github.com/prometheus/client_java/issues/2740)) ([7040dbb](https://github.com/prometheus/client_java/commit/7040dbb224577ba7bde9d05133a55a53c1bf0e33))
* **deps:** update dependency org.codehaus.mojo:versions-maven-plugin to v2.24.0 ([#2660](https://github.com/prometheus/client_java/issues/2660)) ([85d9fb0](https://github.com/prometheus/client_java/commit/85d9fb0dca9f064c746470e91b924d253abf8d30))
* **deps:** update dependency org.codehaus.mojo:versions-maven-plugin to v2.25.0 ([#2673](https://github.com/prometheus/client_java/issues/2673)) ([2c5bfcc](https://github.com/prometheus/client_java/commit/2c5bfccc6b8e13aea834dfb58c92117b1bf7c314))
* **deps:** update dependency org.codehaus.mojo:versions-maven-plugin to v2.25.2 ([#2695](https://github.com/prometheus/client_java/issues/2695)) ([7508902](https://github.com/prometheus/client_java/commit/750890254758b30bfd146b9f0b68d1f8c4273c30))
* **deps:** update dependency org.codehaus.mojo:versions-maven-plugin to v2.25.3 ([#2722](https://github.com/prometheus/client_java/issues/2722)) ([6551bab](https://github.com/prometheus/client_java/commit/6551babb10128e489c740d295db15da679ebdc83))
* **deps:** update dependency org.codehaus.mojo:versions-maven-plugin to v2.26.0 ([#2750](https://github.com/prometheus/client_java/issues/2750)) ([f072c2f](https://github.com/prometheus/client_java/commit/f072c2f5d8b2bdb04fdde92e959db1b66dfb93db))
* **deps:** update dependency org.jacoco:jacoco-maven-plugin to v0.8.16 ([#2609](https://github.com/prometheus/client_java/issues/2609)) ([64374d7](https://github.com/prometheus/client_java/commit/64374d7c46fd357eeff39be072a33f2c0cd42cdb))
* **deps:** update dependency org.mock-server:mockserver-netty-no-dependencies to v9.1.0 ([#2579](https://github.com/prometheus/client_java/issues/2579)) ([eace5ad](https://github.com/prometheus/client_java/commit/eace5ad016f5fa42323d9b1613c4d4c3bed19132))
* **deps:** update dependency org.mock-server:mockserver-netty-no-dependencies to v9.2.0 ([#2613](https://github.com/prometheus/client_java/issues/2613)) ([fa6d9c8](https://github.com/prometheus/client_java/commit/fa6d9c843cfdba25ca54db1666c99407d9b12a00))
* **deps:** update dependency org.mock-server:mockserver-netty-no-dependencies to v9.3.0 ([#2697](https://github.com/prometheus/client_java/issues/2697)) ([9792218](https://github.com/prometheus/client_java/commit/979221898309303c1f3d5bf0931ada1aa5a32cd4))
* **deps:** update dependency org.mock-server:mockserver-netty-no-dependencies to v9.4.0 ([#2717](https://github.com/prometheus/client_java/issues/2717)) ([c7ab992](https://github.com/prometheus/client_java/commit/c7ab992f93c71dc6f31e1280fd11a53078693658))
* **deps:** update dependency org.mock-server:mockserver-netty-no-dependencies to v9.4.1 ([#2745](https://github.com/prometheus/client_java/issues/2745)) ([692d41e](https://github.com/prometheus/client_java/commit/692d41ec32dad3d7793e76870bc4206ea738c1f5))
* **deps:** update dependency org.mockito:mockito-core to v5.25.0 ([#2732](https://github.com/prometheus/client_java/issues/2732)) ([8a84e87](https://github.com/prometheus/client_java/commit/8a84e87c887d060f9cabe4ca8d3fbc6ca3c705ae))
* **deps:** update dependency org.wiremock:wiremock to v3.13.3 ([#2778](https://github.com/prometheus/client_java/issues/2778)) ([a2f15f0](https://github.com/prometheus/client_java/commit/a2f15f02070278da56689d868303a53c20680f2a))
* **deps:** update eclipse-temurin docker tag to v25.0.5_8-jre ([#2626](https://github.com/prometheus/client_java/issues/2626)) ([732d7c5](https://github.com/prometheus/client_java/commit/732d7c5b89caff3fadd985b9fd3752d9d8fa875b))
* **deps:** update eclipse-temurin docker tag to v25.0.5.1_2-jre ([#2715](https://github.com/prometheus/client_java/issues/2715)) ([b26631d](https://github.com/prometheus/client_java/commit/b26631de075b6032834d9c3d27886772742a64e6))
* **deps:** update eclipse-temurin:25.0.5_8-jre docker digest to 945247f ([#2693](https://github.com/prometheus/client_java/issues/2693)) ([f7c940c](https://github.com/prometheus/client_java/commit/f7c940cbc8b62ff0caa4d55346e5362e26a54e89))
* **deps:** update eclipse-temurin:25.0.5_8-jre docker digest to 9c1a869 ([#2679](https://github.com/prometheus/client_java/issues/2679)) ([3d95490](https://github.com/prometheus/client_java/commit/3d95490f7bbccb162de448903e2b737946b8fa59))
* **deps:** update eclipse-temurin:25.0.5.1_2-jre docker digest to 9d77fb5 ([#2746](https://github.com/prometheus/client_java/issues/2746)) ([f26187d](https://github.com/prometheus/client_java/commit/f26187d14dc03102534e841d417665aedcd48d3b))
* **deps:** update eclipse-temurin:25.0.5.1_2-jre docker digest to dfc3c9a ([#2757](https://github.com/prometheus/client_java/issues/2757)) ([9e20632](https://github.com/prometheus/client_java/commit/9e20632097a1027d58d6409351b666ac2189ec84))
* **deps:** update ghcr.io/zizmorcore/zizmor docker tag to v1.32.0 ([#2698](https://github.com/prometheus/client_java/issues/2698)) ([2a6b1ee](https://github.com/prometheus/client_java/commit/2a6b1ee9172db78fe8afd873d463152100aca58c))
* **deps:** update ghcr.io/zizmorcore/zizmor docker tag to v1.33.1 ([#2727](https://github.com/prometheus/client_java/issues/2727)) ([ba62c2d](https://github.com/prometheus/client_java/commit/ba62c2df3f0e4d5bb4e0323d9da2eec273feb7ec))
* **deps:** update github/codeql-action action to v4.39.1 ([#2584](https://github.com/prometheus/client_java/issues/2584)) ([4abaf15](https://github.com/prometheus/client_java/commit/4abaf156a10a1952a86d9b3ec3b75d30b08c3dd4))
* **deps:** update github/codeql-action action to v4.39.2 ([#2647](https://github.com/prometheus/client_java/issues/2647)) ([5c3d2c0](https://github.com/prometheus/client_java/commit/5c3d2c01497e0f6a5ae7709d023255529468171c))
* **deps:** update github/codeql-action action to v4.39.3 ([#2650](https://github.com/prometheus/client_java/issues/2650)) ([d1170f0](https://github.com/prometheus/client_java/commit/d1170f0bf120ce8387552c15a5581bd5b1f1ae0b))
* **deps:** update github/codeql-action action to v4.39.4 ([#2716](https://github.com/prometheus/client_java/issues/2716)) ([7e79743](https://github.com/prometheus/client_java/commit/7e797430939f5110b630ebce9f9a892ac236721c))
* **deps:** update github/codeql-action action to v4.39.5 ([#2724](https://github.com/prometheus/client_java/issues/2724)) ([bd7a717](https://github.com/prometheus/client_java/commit/bd7a717aecae96517595e397bc1b128940c2c728))
* **deps:** update github/codeql-action action to v4.39.6 ([#2759](https://github.com/prometheus/client_java/issues/2759)) ([e6fa122](https://github.com/prometheus/client_java/commit/e6fa1227d0354f30aa1c39e940b6b317112f6009))
* **deps:** update github/codeql-action action to v4.39.7 ([#2768](https://github.com/prometheus/client_java/issues/2768)) ([1001214](https://github.com/prometheus/client_java/commit/1001214f2febe2b0296092589d1c717357d22a33))
* **deps:** update googleapis/release-please-action digest to 21a2b05 ([#2755](https://github.com/prometheus/client_java/issues/2755)) ([c14394d](https://github.com/prometheus/client_java/commit/c14394dd467f39367e012b1b38e0d3081c97adf5))
* **deps:** update googleapis/release-please-action digest to 27f1e90 ([#2789](https://github.com/prometheus/client_java/issues/2789)) ([16e5dc8](https://github.com/prometheus/client_java/commit/16e5dc8a64729755bd3040b01d7ab62845f0979b))
* **deps:** update googleapis/release-please-action digest to 551209b ([#2767](https://github.com/prometheus/client_java/issues/2767)) ([419c3bb](https://github.com/prometheus/client_java/commit/419c3bb6f848574442f9982c105ea447d3b27905))
* **deps:** update grafana/grafana docker tag to v13.3.0 ([#2616](https://github.com/prometheus/client_java/issues/2616)) ([9458639](https://github.com/prometheus/client_java/commit/94586397644b7152fe7b09b0b55f051075a27935))
* **deps:** update grafana/grafana docker tag to v13.3.1 ([#2677](https://github.com/prometheus/client_java/issues/2677)) ([29710d9](https://github.com/prometheus/client_java/commit/29710d9cde98e1b599e7a36a15bbb888c527fd4d))
* **deps:** update grafana/grafana docker tag to v13.3.2 ([#2725](https://github.com/prometheus/client_java/issues/2725)) ([fa74366](https://github.com/prometheus/client_java/commit/fa743662ee9f8ddc116f050dd094dcbeb91c4f52))
* **deps:** update grafana/grafana docker tag to v13.4.0 ([#2754](https://github.com/prometheus/client_java/issues/2754)) ([872addb](https://github.com/prometheus/client_java/commit/872addb827dc9b7059c9523e62bfed5d3d8bbd63))
* **deps:** update grafana/grafana docker tag to v13.4.1 ([#2799](https://github.com/prometheus/client_java/issues/2799)) ([7764064](https://github.com/prometheus/client_java/commit/7764064a0138e760a13288280a3da5a0d8d011b1))
* **deps:** update grafana/k6 docker digest to 3d8e5c7 ([#2683](https://github.com/prometheus/client_java/issues/2683)) ([37243f3](https://github.com/prometheus/client_java/commit/37243f3bb25014747f16bdacb8d988b4179e54a3))
* **deps:** update grafana/k6 docker digest to 3e4186a ([#2604](https://github.com/prometheus/client_java/issues/2604)) ([e17ce97](https://github.com/prometheus/client_java/commit/e17ce97d16de1b1b171a89b401918dd92497aa2f))
* **deps:** update grafana/tempo docker tag to v3.1.1 ([#2586](https://github.com/prometheus/client_java/issues/2586)) ([0ba19db](https://github.com/prometheus/client_java/commit/0ba19db41b1740807ff17008cf9e072be869557a))
* **deps:** update grafana/tempo docker tag to v3.1.2 ([#2762](https://github.com/prometheus/client_java/issues/2762)) ([6a49532](https://github.com/prometheus/client_java/commit/6a4953209519dbfd8e8878cdb88671116e23f096))
* **deps:** update java to temurin-21 ([#2704](https://github.com/prometheus/client_java/issues/2704)) ([d9979ad](https://github.com/prometheus/client_java/commit/d9979ad44b0889363ba32372671d0f6e7b6b0f8d))
* **deps:** update jdx/mise-action action to v5.2.0 ([#2568](https://github.com/prometheus/client_java/issues/2568)) ([ad8cdfe](https://github.com/prometheus/client_java/commit/ad8cdfe0429c22b289c9b50c1e5f9f81769b0b3c))
* **deps:** update jdx/mise-action action to v5.2.1 ([#2576](https://github.com/prometheus/client_java/issues/2576)) ([cbc983d](https://github.com/prometheus/client_java/commit/cbc983d6dab9fa972b148d10bce1ea40e9138543))
* **deps:** update jdx/mise-action action to v5.2.10 ([#2700](https://github.com/prometheus/client_java/issues/2700)) ([a6614b6](https://github.com/prometheus/client_java/commit/a6614b6778d9e27b4e8d8c8e5fc8ce41f6575c3f))
* **deps:** update jdx/mise-action action to v5.2.2 ([#2580](https://github.com/prometheus/client_java/issues/2580)) ([ec63f9b](https://github.com/prometheus/client_java/commit/ec63f9be83f5f079424be2a29f319f7175f54c9e))
* **deps:** update jdx/mise-action action to v5.2.3 ([#2603](https://github.com/prometheus/client_java/issues/2603)) ([7402f75](https://github.com/prometheus/client_java/commit/7402f75c469ccb3339c1184b975ce08802511a9b))
* **deps:** update jdx/mise-action action to v5.2.4 ([#2615](https://github.com/prometheus/client_java/issues/2615)) ([a87a355](https://github.com/prometheus/client_java/commit/a87a35545e4389c29a7404e5d1f0f90d9a7a20e2))
* **deps:** update jdx/mise-action action to v5.2.5 ([#2630](https://github.com/prometheus/client_java/issues/2630)) ([50d834a](https://github.com/prometheus/client_java/commit/50d834a2e55c2fb8c2b978b6e145b876b78027e8))
* **deps:** update jdx/mise-action action to v5.2.6 ([#2639](https://github.com/prometheus/client_java/issues/2639)) ([18f5840](https://github.com/prometheus/client_java/commit/18f58404e7f524bacb341ad505f9843108286be3))
* **deps:** update jdx/mise-action action to v5.2.7 ([#2661](https://github.com/prometheus/client_java/issues/2661)) ([0971fa9](https://github.com/prometheus/client_java/commit/0971fa9131cb7cc557ce990b257491530fde956c))
* **deps:** update jdx/mise-action action to v5.2.8 ([#2685](https://github.com/prometheus/client_java/issues/2685)) ([a002519](https://github.com/prometheus/client_java/commit/a0025197cdcb367f82cf4f90225d504458116d78))
* **deps:** update jdx/mise-action action to v5.3.0 ([#2719](https://github.com/prometheus/client_java/issues/2719)) ([e307496](https://github.com/prometheus/client_java/commit/e307496ad36cb0f9a0572d42fc2c1608d264e1ff))
* **deps:** update jdx/mise-action action to v5.4.0 ([#2735](https://github.com/prometheus/client_java/issues/2735)) ([c15dae1](https://github.com/prometheus/client_java/commit/c15dae10bdef57dcb562af3dc5e83a090976ac8b))
* **deps:** update jdx/mise-action action to v5.5.0 ([#2744](https://github.com/prometheus/client_java/issues/2744)) ([f7cd0d8](https://github.com/prometheus/client_java/commit/f7cd0d81d669d6b588743a5097f1eec3be3698c7))
* **deps:** update jdx/mise-action action to v5.6.1 ([#2765](https://github.com/prometheus/client_java/issues/2765)) ([136aa32](https://github.com/prometheus/client_java/commit/136aa329a959e4f1e757f32d185655254d44e877))
* **deps:** update jdx/mise-action action to v5.6.2 ([#2774](https://github.com/prometheus/client_java/issues/2774)) ([15c5313](https://github.com/prometheus/client_java/commit/15c5313ea22f55514888ccbf5d0e47dcf7d357b4))
* **deps:** update jdx/mise-action action to v5.7.0 ([#2801](https://github.com/prometheus/client_java/issues/2801)) ([995dbcd](https://github.com/prometheus/client_java/commit/995dbcd3b52c241765388a19694918eb93468fee))
* **deps:** update micrometer-metrics/micrometer digest to 1c3f37f ([#2634](https://github.com/prometheus/client_java/issues/2634)) ([472b448](https://github.com/prometheus/client_java/commit/472b448814f44c29536f340a3c81db7b4865dd6c))
* **deps:** update micrometer-metrics/micrometer digest to 29cfb5c ([#2574](https://github.com/prometheus/client_java/issues/2574)) ([d9babf1](https://github.com/prometheus/client_java/commit/d9babf193374331f5e7d9ea73e6b97f1b2c9891d))
* **deps:** update micrometer-metrics/micrometer digest to 500bba1 ([#2669](https://github.com/prometheus/client_java/issues/2669)) ([6b84b7c](https://github.com/prometheus/client_java/commit/6b84b7c1ba0fa6eec7463c75b184a996050d72d1))
* **deps:** update micrometer-metrics/micrometer digest to 9b87e69 ([#2794](https://github.com/prometheus/client_java/issues/2794)) ([5382bf5](https://github.com/prometheus/client_java/commit/5382bf5b84b038ac1aa3be415397d0d612bfe18c))
* **deps:** update micrometer-metrics/micrometer digest to a3b9f2e ([#2736](https://github.com/prometheus/client_java/issues/2736)) ([e2704d5](https://github.com/prometheus/client_java/commit/e2704d52e7732d57dcac89ffbb6756b87a032adf))
* **deps:** update micrometer-metrics/micrometer digest to be69208 ([#2803](https://github.com/prometheus/client_java/issues/2803)) ([91e27a5](https://github.com/prometheus/client_java/commit/91e27a54c2401449ce6518c18ed1532cb1a5dc95))
* **deps:** update micrometer-metrics/micrometer digest to bf2d2f5 ([#2749](https://github.com/prometheus/client_java/issues/2749)) ([7421317](https://github.com/prometheus/client_java/commit/7421317ed0818fc39fa32d634a2741d016cc2647))
* **deps:** update micrometer-metrics/micrometer digest to d3a519c ([#2720](https://github.com/prometheus/client_java/issues/2720)) ([7b1619b](https://github.com/prometheus/client_java/commit/7b1619b36de940e9388075cf31888ce926dbec7c))
* **deps:** update micrometer-metrics/micrometer digest to eed083c ([#2605](https://github.com/prometheus/client_java/issues/2605)) ([bca8124](https://github.com/prometheus/client_java/commit/bca81249c150ded1f8c83e1019c494ec9447df06))
* **deps:** update node.js to lts ([#2581](https://github.com/prometheus/client_java/issues/2581)) ([1337691](https://github.com/prometheus/client_java/commit/13376918f1c7144c098c204482fece486c0d3c75))
* **deps:** update node.js to lts ([#2621](https://github.com/prometheus/client_java/issues/2621)) ([aee95f5](https://github.com/prometheus/client_java/commit/aee95f5eded8097eac9d51374d4cd2cced2b743d))
* **deps:** update node.js to lts ([#2680](https://github.com/prometheus/client_java/issues/2680)) ([a545da7](https://github.com/prometheus/client_java/commit/a545da7cdf351eb6c8e69f3bb1a623805cd3e3b4))
* **deps:** update node.js to lts ([#2743](https://github.com/prometheus/client_java/issues/2743)) ([1fefab8](https://github.com/prometheus/client_java/commit/1fefab8e17f51811621b3d79b8f42e60b5699fdf))
* **deps:** update node.js to lts ([#2760](https://github.com/prometheus/client_java/issues/2760)) ([e80d9cb](https://github.com/prometheus/client_java/commit/e80d9cb2f4c49925ea743e4cc180eb522bd0d3b9))
* **deps:** update ossf/scorecard-action action to v2.6.0 ([#2705](https://github.com/prometheus/client_java/issues/2705)) ([248d25a](https://github.com/prometheus/client_java/commit/248d25a9255fdc6d41d30cc0d05c52c1083056d2))
* **deps:** update otel/opentelemetry-collector-contrib docker tag to v0.163.1 ([#2573](https://github.com/prometheus/client_java/issues/2573)) ([7d79d30](https://github.com/prometheus/client_java/commit/7d79d30e711acb3ab401eff16e050f4caa268aa0))
* **deps:** update otel/opentelemetry-collector-contrib docker tag to v0.163.2 ([#2587](https://github.com/prometheus/client_java/issues/2587)) ([7795ab6](https://github.com/prometheus/client_java/commit/7795ab6cc743b9bac7d459333eecc9a7450777e9))
* **deps:** update otel/opentelemetry-collector-contrib docker tag to v0.164.0 ([#2614](https://github.com/prometheus/client_java/issues/2614)) ([bc16a8b](https://github.com/prometheus/client_java/commit/bc16a8b1390c162512a2984c7fc58f5a7505550a))
* **deps:** update otel/opentelemetry-collector-contrib docker tag to v0.165.0 ([#2664](https://github.com/prometheus/client_java/issues/2664)) ([2696b4a](https://github.com/prometheus/client_java/commit/2696b4a756fe544c2575629cb8a1c20e052907f1))
* **deps:** update otel/opentelemetry-collector-contrib docker tag to v0.166.0 ([#2728](https://github.com/prometheus/client_java/issues/2728)) ([bda86a1](https://github.com/prometheus/client_java/commit/bda86a1f3a83fc4d7eed7cfbe1f9248d9202b258))
* **deps:** update otel/opentelemetry-collector-contrib docker tag to v0.167.0 ([#2763](https://github.com/prometheus/client_java/issues/2763)) ([808423d](https://github.com/prometheus/client_java/commit/808423d4022a880e61fbf6ddcc873aad21f8cb60))
* **deps:** update prom/prometheus docker tag to v3.15.1 ([#2582](https://github.com/prometheus/client_java/issues/2582)) ([1469fe5](https://github.com/prometheus/client_java/commit/1469fe5d7de1bc38f648f8bf6525d6c65af0a8b5))
* **deps:** update prom/prometheus docker tag to v3.16.0 ([#2655](https://github.com/prometheus/client_java/issues/2655)) ([92961b8](https://github.com/prometheus/client_java/commit/92961b8d57af07fa19eb4d41ec0a90b6706ef4d1))
* **deps:** update prom/prometheus docker tag to v3.17.0 ([#2772](https://github.com/prometheus/client_java/issues/2772)) ([b4d3fd6](https://github.com/prometheus/client_java/commit/b4d3fd65b96d4743c6815c19f2172f683b12a690))
* **deps:** update zizmorcore/zizmor-action action to v0.8.1 ([#2699](https://github.com/prometheus/client_java/issues/2699)) ([00833b8](https://github.com/prometheus/client_java/commit/00833b891da266477dc42564d7cc3562ca14464a))
* **deps:** update zizmorcore/zizmor-action action to v0.9.2 ([#2729](https://github.com/prometheus/client_java/issues/2729)) ([d7b4faf](https://github.com/prometheus/client_java/commit/d7b4faf4097af1dc01e2c84a89b31519ced18c31))
* describe configuration sources and exporter options ([#2644](https://github.com/prometheus/client_java/issues/2644)) ([ef59bff](https://github.com/prometheus/client_java/commit/ef59bfffc9f565cb5145c16fd7cf256a27afda01))
* disable major Node.js updates via mise ([#2636](https://github.com/prometheus/client_java/issues/2636)) ([9dbae93](https://github.com/prometheus/client_java/commit/9dbae93f17c49c5a03d221db89b7fed1c32c00ae))
* explain quoted Unicode metric names ([#2571](https://github.com/prometheus/client_java/issues/2571)) ([7f0e5bc](https://github.com/prometheus/client_java/commit/7f0e5bc818cfb277fc9047e59626ea8ada2065b1))
* fail CKMSQuantiles test if nothing throws ([#2649](https://github.com/prometheus/client_java/issues/2649)) ([bc51df8](https://github.com/prometheus/client_java/commit/bc51df8a0071d91b082d533586902c74430b7f9b))
* **main:** release 1.10.1-SNAPSHOT ([#2562](https://github.com/prometheus/client_java/issues/2562)) ([e1529cf](https://github.com/prometheus/client_java/commit/e1529cfe450e0033b9adaf0b7641fe0f5f133f28))
* pin Renovate version and update weekly ([#2710](https://github.com/prometheus/client_java/issues/2710)) ([6da3b32](https://github.com/prometheus/client_java/commit/6da3b327d518c55d8ccb3f95d748a86315e94c54))
* separate dependency release notes ([#2563](https://github.com/prometheus/client_java/issues/2563)) ([bbf119f](https://github.com/prometheus/client_java/commit/bbf119f3e7348ac49301702df69c315d32e74bae))
* speed up PR compatibility checks ([#2567](https://github.com/prometheus/client_java/issues/2567)) ([59f50f1](https://github.com/prometheus/client_java/commit/59f50f197ad113bc8ba236fca6fae86aa308598e))
* synchronize common files from prometheus/prometheus ([#2637](https://github.com/prometheus/client_java/issues/2637)) ([04d78c0](https://github.com/prometheus/client_java/commit/04d78c0877ea84007474ee747588f05dc13c0a00))
* synchronize common files from prometheus/prometheus ([#2723](https://github.com/prometheus/client_java/issues/2723)) ([776543d](https://github.com/prometheus/client_java/commit/776543d5dc0d52ecb22c4885b58531885073b3ca))
* Synchronize common files from prometheus/prometheus ([#2788](https://github.com/prometheus/client_java/issues/2788)) ([c5022ca](https://github.com/prometheus/client_java/commit/c5022cad9558058f23e91ff1c4e8897bb29a2e2d))
* update MAINTAINERS.md ([#2742](https://github.com/prometheus/client_java/issues/2742)) ([cbbae53](https://github.com/prometheus/client_java/commit/cbbae536abe55842d8f9323258af793ed56f8000))

## [1.10.0](https://github.com/prometheus/client_java/compare/v1.9.0...v1.10.0) (2026-10-16)


### Features

* preserve metric suffixes in OpenMetrics 2.0 ([#2529](https://github.com/prometheus/client_java/issues/2529)) ([b1aa8b3](https://github.com/prometheus/client_java/commit/b1aa8b38be304b7c935da77014afb02267ed01a6))


### Bug Fixes

* **deps:** update dependency com.github.ben-manes.caffeine:caffeine to v3.3.0 ([#2493](https://github.com/prometheus/client_java/issues/2493)) ([5bf31dc](https://github.com/prometheus/client_java/commit/5bf31dc287edac5eb052f57a561b61b8a3309133))
* **deps:** update dependency com.github.ben-manes.caffeine:caffeine to v3.3.1 ([#2548](https://github.com/prometheus/client_java/issues/2548)) ([72afa41](https://github.com/prometheus/client_java/commit/72afa4199731ef18b251ccba8ff6d270baf1c0c5))
* **deps:** update dependency com.google.guava:guava to v33.7.2-jre ([#2510](https://github.com/prometheus/client_java/issues/2510)) ([78820b0](https://github.com/prometheus/client_java/commit/78820b069d07909c40a329922d99a2768959a9b4))
* **deps:** update dependency io.opentelemetry:opentelemetry-bom to v1.67.0 ([#2547](https://github.com/prometheus/client_java/issues/2547)) ([4c9bf78](https://github.com/prometheus/client_java/commit/4c9bf78055019b5d460a5f1a4e1899cfb6fca275))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.32.0-alpha ([#2523](https://github.com/prometheus/client_java/issues/2523)) ([933c38b](https://github.com/prometheus/client_java/commit/933c38b32853bacd8001db10a4c6511fc483b0e6))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.32.0-alpha ([#2524](https://github.com/prometheus/client_java/issues/2524)) ([d7c3286](https://github.com/prometheus/client_java/commit/d7c3286f0967ae390ecf0611243c16f3d4ceab17))
* **deps:** update dependency org.apache.tomcat.embed:tomcat-embed-core to v11.0.27 ([#2543](https://github.com/prometheus/client_java/issues/2543)) ([48c768a](https://github.com/prometheus/client_java/commit/48c768aee1a3d79cc482acfc030c2ce32ce23d1a))
* **deps:** update dependency renovate to v44.149.1 ([#2549](https://github.com/prometheus/client_java/issues/2549)) ([2edf838](https://github.com/prometheus/client_java/commit/2edf838fa0f734b74beda1e228861bde6018468c))
* **deps:** update dependency renovate to v44.150.1 ([#2555](https://github.com/prometheus/client_java/issues/2555)) ([7eaa0bd](https://github.com/prometheus/client_java/commit/7eaa0bdfd902a4b6bcd538de0f0da81d97cf53dd))
* **deps:** update dependency renovate to v44.151.5 ([#2558](https://github.com/prometheus/client_java/issues/2558)) ([52e07ad](https://github.com/prometheus/client_java/commit/52e07ad457afdbb9b2731699e270286454f4f6c1))
* **deps:** update dependency renovate to v44.153.1 ([#2559](https://github.com/prometheus/client_java/issues/2559)) ([daa9f3a](https://github.com/prometheus/client_java/commit/daa9f3a829bd77edb376081b722b7032f6baad42))
* **deps:** update dependency renovate to v44.154.0 ([#2560](https://github.com/prometheus/client_java/issues/2560)) ([068ad4e](https://github.com/prometheus/client_java/commit/068ad4e355e97e9183cda5a529dd9a7f0b3c7b20))
* **deps:** update jetty monorepo to v12.1.14 ([#2527](https://github.com/prometheus/client_java/issues/2527)) ([3fb8ccc](https://github.com/prometheus/client_java/commit/3fb8ccca65cdc176e3015f6038f41a425e481216))
* don't escape UTF-8 names by default for OpenMetrics 2.0 ([#2519](https://github.com/prometheus/client_java/issues/2519)) ([513a2d7](https://github.com/prometheus/client_java/commit/513a2d79b17ec0438e823e9bce15f8635f029ca3))
* exclude non-release modules from Maven deployment ([#2481](https://github.com/prometheus/client_java/issues/2481)) ([f27baf4](https://github.com/prometheus/client_java/commit/f27baf4196aea08304df67124e84af4d7e102bab))
* mark tracer initializer OSGi import optional ([#2528](https://github.com/prometheus/client_java/issues/2528)) ([fc5d0ba](https://github.com/prometheus/client_java/commit/fc5d0ba6fad6c9cb26e455139accd446d250ac08))


### Performance Improvements

* scan metric name validity once per metric family ([#2443](https://github.com/prometheus/client_java/issues/2443)) ([5d36228](https://github.com/prometheus/client_java/commit/5d36228aeddfbd7d9160fe7398fa07121431d20c))
* update otel benchmark dependencies, add otel bound instrument scenarios ([#2451](https://github.com/prometheus/client_java/issues/2451)) ([fd343a2](https://github.com/prometheus/client_java/commit/fd343a2b42a34011fb67fddbca279067e94fb2ab))

## [1.9.0](https://github.com/prometheus/client_java/compare/v1.8.0...v1.9.0) (2026-09-16)


### Features

* support metric name filtering in OpenTelemetry exporter ([#2344](https://github.com/prometheus/client_java/issues/2344)) ([9b0ede8](https://github.com/prometheus/client_java/commit/9b0ede830fcf233fb9f9c4cb08ed91ef21fbd667))


### Bug Fixes

* avoid protobuf debug reflection in native images ([#2251](https://github.com/prometheus/client_java/issues/2251)) ([7f899e7](https://github.com/prometheus/client_java/commit/7f899e79ded325256bd0e444e33696b5f194700d))
* bound HTTPServer request resources ([#2333](https://github.com/prometheus/client_java/issues/2333)) ([33ec556](https://github.com/prometheus/client_java/commit/33ec5565227ff60345496edf0186934fc39df25b))
* bound observation buffering during collection ([#2336](https://github.com/prometheus/client_java/issues/2336)) ([43788f5](https://github.com/prometheus/client_java/commit/43788f583a9078b1be2dc81b22d8645461739523))
* bound scrape query parameters ([#2334](https://github.com/prometheus/client_java/issues/2334)) ([27e1912](https://github.com/prometheus/client_java/commit/27e19125668227fac1f39599a93efa2d60cb41a5))
* **ci:** skip benchmark report for skipped runs ([#2422](https://github.com/prometheus/client_java/issues/2422)) ([40eddb0](https://github.com/prometheus/client_java/commit/40eddb060f21054a439bf07961cf55473cb35507))
* clarify benchmark regression report verdicts ([#2394](https://github.com/prometheus/client_java/issues/2394)) ([e5fa067](https://github.com/prometheus/client_java/commit/e5fa067fec3e07270ebd273cb6903b1f819b1bc6))
* **deps:** update dependency com.google.guava:guava to v33.7.0-jre ([#2387](https://github.com/prometheus/client_java/issues/2387)) ([bf0db49](https://github.com/prometheus/client_java/commit/bf0db49a9f921d1372edbe0eab554ec50743cd77))
* **deps:** update dependency io.dropwizard.metrics:metrics-core to v4.2.40 ([#2432](https://github.com/prometheus/client_java/issues/2432)) ([dd88326](https://github.com/prometheus/client_java/commit/dd88326fa9113aadf55627856d788deda42982d8))
* **deps:** update dependency io.dropwizard.metrics5:metrics-core to v5.0.8 ([#2433](https://github.com/prometheus/client_java/issues/2433)) ([42f3c8a](https://github.com/prometheus/client_java/commit/42f3c8a0d11af4bc5afa84c79b4de7dc16d32e6e))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.29.0-alpha ([#2235](https://github.com/prometheus/client_java/issues/2235)) ([cf9f702](https://github.com/prometheus/client_java/commit/cf9f70219e103c6004d8c315fdcfab2cfd7c447d))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.30.0-alpha ([#2328](https://github.com/prometheus/client_java/issues/2328)) ([1ca2716](https://github.com/prometheus/client_java/commit/1ca27164b646266a10ead6ad1e2e6b5648567b2f))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.30.0-alpha ([#2330](https://github.com/prometheus/client_java/issues/2330)) ([07623c1](https://github.com/prometheus/client_java/commit/07623c14dedfeffed3eace5b8718127add250668))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.31.0-alpha ([#2401](https://github.com/prometheus/client_java/issues/2401)) ([6c26619](https://github.com/prometheus/client_java/commit/6c2661975277a04b6931e8063c3123ac0cf16a69))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.31.0-alpha ([#2402](https://github.com/prometheus/client_java/issues/2402)) ([ac0d68a](https://github.com/prometheus/client_java/commit/ac0d68a62886473ac4afd736602760e97024b528))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.31.1-alpha ([#2409](https://github.com/prometheus/client_java/issues/2409)) ([5eea652](https://github.com/prometheus/client_java/commit/5eea652d80b0c5fdfce1f7e071cdd55cc624ce01))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.31.1-alpha ([#2410](https://github.com/prometheus/client_java/issues/2410)) ([0bcef89](https://github.com/prometheus/client_java/commit/0bcef891b2ada3d684266b6cbaf5d373ece7cd84))
* **deps:** update dependency org.apache.tomcat.embed:tomcat-embed-core to v11.0.23 ([#2241](https://github.com/prometheus/client_java/issues/2241)) ([a017f80](https://github.com/prometheus/client_java/commit/a017f80980d91a5fa8ffe930c820f836c3d1b2ff))
* **deps:** update dependency org.apache.tomcat.embed:tomcat-embed-core to v11.0.24 ([#2294](https://github.com/prometheus/client_java/issues/2294)) ([63967bd](https://github.com/prometheus/client_java/commit/63967bd36ebc638234742ec58ad28f6098a92b3a))
* **deps:** update dependency org.apache.tomcat.embed:tomcat-embed-core to v11.0.25 ([#2389](https://github.com/prometheus/client_java/issues/2389)) ([92f8344](https://github.com/prometheus/client_java/commit/92f834476837cab3d281d4b435937e11a2ff7729))
* **deps:** update dependency org.apache.tomcat.embed:tomcat-embed-core to v11.0.26 ([#2477](https://github.com/prometheus/client_java/issues/2477)) ([05146c0](https://github.com/prometheus/client_java/commit/05146c03858be86fcd88d5d0a90a1073d4e29ec9))
* **deps:** update dependency org.springframework.boot:spring-boot-starter-parent to v4.1.1 ([#2399](https://github.com/prometheus/client_java/issues/2399)) ([a0b0880](https://github.com/prometheus/client_java/commit/a0b0880cecf00484d610b529a7ffbb5b2c98a65e))
* **deps:** update jetty monorepo to v12.1.11 ([#2279](https://github.com/prometheus/client_java/issues/2279)) ([4dc54da](https://github.com/prometheus/client_java/commit/4dc54da0c5b768fd66710bd3736b95116df445c5))
* **deps:** update jetty monorepo to v12.1.12 ([#2371](https://github.com/prometheus/client_java/issues/2371)) ([08967e0](https://github.com/prometheus/client_java/commit/08967e0aca1442935f2052f59f10df66c807ca0b))
* **deps:** update jetty monorepo to v12.1.13 ([#2459](https://github.com/prometheus/client_java/issues/2459)) ([b217f05](https://github.com/prometheus/client_java/commit/b217f0529e7c2ee11a3883684d767e3744ec7304))
* **deps:** update junit-framework monorepo to v6.1.2 ([#2300](https://github.com/prometheus/client_java/issues/2300)) ([5966d1d](https://github.com/prometheus/client_java/commit/5966d1d4fdfc30e3a7eb09b0a88da5b2e9dc07c5))
* **deps:** update junit-framework monorepo to v6.1.3 ([#2374](https://github.com/prometheus/client_java/issues/2374)) ([d1ade52](https://github.com/prometheus/client_java/commit/d1ade5280bdc613d3c7fc5f231ead1e2dca9882e))
* **deps:** update otel.instrumentation.version ([#2236](https://github.com/prometheus/client_java/issues/2236)) ([158230d](https://github.com/prometheus/client_java/commit/158230d2418a0b6d1b80c590e8fc63c9e444072c))
* **deps:** update protobuf ([#2400](https://github.com/prometheus/client_java/issues/2400)) ([e2db1ed](https://github.com/prometheus/client_java/commit/e2db1edadbfd87cf284ff72ab7c333d742866d9c))
* **deps:** update protobuf ([#2438](https://github.com/prometheus/client_java/issues/2438)) ([8ad6fa8](https://github.com/prometheus/client_java/commit/8ad6fa846ab557a020f8805eb5515b0773f11068))
* **deps:** update protobuf to v4.35.1 ([#2221](https://github.com/prometheus/client_java/issues/2221)) ([cf17073](https://github.com/prometheus/client_java/commit/cf17073eebbdf67bc67dcbea2af30f27a0190079))
* disable micrometer compat build cache ([#2457](https://github.com/prometheus/client_java/issues/2457)) ([6a40eda](https://github.com/prometheus/client_java/commit/6a40eda1af7dceda5b1f6e1dd9f8aabbce5a189f))
* drop +Inf bound from OpenTelemetry classic histogram boundaries ([#2458](https://github.com/prometheus/client_java/issues/2458)) ([a3bce9a](https://github.com/prometheus/client_java/commit/a3bce9aafebefedd5020c81965e89c0c608ed9d8))
* **exposition:** export internal package for OSGi resolution ([#2415](https://github.com/prometheus/client_java/issues/2415)) ([28b503d](https://github.com/prometheus/client_java/commit/28b503df2e9da44a4e26a09f97ed5dfcdca3b19b))
* **httpserver:** make scrape error responses secure and configurable ([f6d9df5](https://github.com/prometheus/client_java/commit/f6d9df52bc022bfabaa82fd67375f529e4371038))
* include counter names in negative value errors ([#2315](https://github.com/prometheus/client_java/issues/2315)) ([ea8f935](https://github.com/prometheus/client_java/commit/ea8f935c2112bf511210a065d74e6e3292067e9f))
* include license files in release source jars ([#2250](https://github.com/prometheus/client_java/issues/2250)) ([08cf925](https://github.com/prometheus/client_java/commit/08cf925b564247a497437e29e4a64ebb335cd328)), closes [#2216](https://github.com/prometheus/client_java/issues/2216)
* keep late observations out of subsequent collection buffers ([#2471](https://github.com/prometheus/client_java/issues/2471)) ([d78b149](https://github.com/prometheus/client_java/commit/d78b149c8d25bb3ad967e41b4682f8a23423a9f2))
* keep PR title check required after rebases ([#2414](https://github.com/prometheus/client_java/issues/2414)) ([e3d4c3b](https://github.com/prometheus/client_java/commit/e3d4c3ba66b1e92078cd2f1c8ccc38a803ac3a07))
* prevent buffer stripe index overflow ([#2331](https://github.com/prometheus/client_java/issues/2331)) ([b6cd000](https://github.com/prometheus/client_java/commit/b6cd000a39f9bbf78cf0ae1209c60910219c9cbf))
* redact invalid configuration values ([#2335](https://github.com/prometheus/client_java/issues/2335)) ([7e7e533](https://github.com/prometheus/client_java/commit/7e7e53364496a1dd6d21d2c01c59219166d7826d))
* show uncertainty in benchmark comparisons ([#2476](https://github.com/prometheus/client_java/issues/2476)) ([398d087](https://github.com/prometheus/client_java/commit/398d0872d640d879e9d7207c88ad468b4c170ba9))
* stabilize OpenTelemetry exporter builder API ([#2257](https://github.com/prometheus/client_java/issues/2257)) ([09e6e2d](https://github.com/prometheus/client_java/commit/09e6e2de9261122b2e03620f9c6264f389f2fd25))
* Summary quantiles collapsing for targeted quantiles with 2*epsilon &gt;= 1-quantile ([#2396](https://github.com/prometheus/client_java/issues/2396)) ([9c7479f](https://github.com/prometheus/client_java/commit/9c7479fd11beadd70a7c7ea76d40b70f1e3dcc8c))
* update component-prefixed action tags ([#2419](https://github.com/prometheus/client_java/issues/2419)) ([4acf481](https://github.com/prometheus/client_java/commit/4acf48149bc5e7f1e7ade2d0dbe123a48765c7c1))


### Performance Improvements

* skip snapshot rebuild in mergeDuplicates when names are unique ([#2441](https://github.com/prometheus/client_java/issues/2441)) ([8722230](https://github.com/prometheus/client_java/commit/87222302c46c529c8a6f0c1b84fb787a5ba6a963))


### Documentation

* add API design guideline to contributing docs ([#2350](https://github.com/prometheus/client_java/issues/2350)) ([23ae29a](https://github.com/prometheus/client_java/commit/23ae29aa71825c2a83abf249fc45cca2a46e3c8b))
* document scrape query limits in request API ([#2391](https://github.com/prometheus/client_java/issues/2391)) ([ba8f5eb](https://github.com/prometheus/client_java/commit/ba8f5eb121cd4f68574c9657bf86cf42ae5edb93))
* document semantic PR title guidance ([#2318](https://github.com/prometheus/client_java/issues/2318)) ([5e813a0](https://github.com/prometheus/client_java/commit/5e813a0a8cd488b678fcc55dca85bb8d5c84dbad))

## [1.8.0](https://github.com/prometheus/client_java/compare/v1.7.0...v1.8.0) (2026-06-11)


### Features

* Add custom labels to exemplars ([#2191](https://github.com/prometheus/client_java/issues/2191)) ([fd1f3e8](https://github.com/prometheus/client_java/commit/fd1f3e85177ec4d4e4922f22f3aa79dc2dd7e17e))
* add MetricMetadata.Builder, deprecate wide constructors ([#2202](https://github.com/prometheus/client_java/issues/2202)) ([adeef32](https://github.com/prometheus/client_java/commit/adeef32f303a9dfadee9b7702b255db193c9c533))


### Bug Fixes

* Avoid unnuecessary exemplar allocations ([#2209](https://github.com/prometheus/client_java/issues/2209)) ([0b6a91f](https://github.com/prometheus/client_java/commit/0b6a91f2bafe0fa15f6fe828f315103d8c20f9f9))
* **deps:** update spring boot to v4.1.0 ([#2213](https://github.com/prometheus/client_java/issues/2213)) ([df25c08](https://github.com/prometheus/client_java/commit/df25c0821605b7edf7b87b9874a65d3d529592a5))


### Documentation

* cover typed family descriptors and @StableApi since v1.6.1 ([#2181](https://github.com/prometheus/client_java/issues/2181)) ([7ca9f99](https://github.com/prometheus/client_java/commit/7ca9f99b8f1731315d2cf8f68247fc94174a8b3b))

## [1.7.0](https://github.com/prometheus/client_java/compare/v1.6.1...v1.7.0) (2026-06-03)


### Features

* Add StableApi marker and API diff check ([#2168](https://github.com/prometheus/client_java/issues/2168)) ([768fd3a](https://github.com/prometheus/client_java/commit/768fd3a7aab5f11f3558a35c0d6257b5a217a078))
* add typed metric family descriptors ([#2114](https://github.com/prometheus/client_java/issues/2114)) ([9c3b097](https://github.com/prometheus/client_java/commit/9c3b097f6842ffc08fb3a2ed00217c73a6c2b191))
* track api-diff baseline via Renovate and store diffs in docs/apidiffs ([#2174](https://github.com/prometheus/client_java/issues/2174)) ([3adb890](https://github.com/prometheus/client_java/commit/3adb89078df4bf3d7739886612d4cf051176a6f3))


### Bug Fixes

* **deps:** update dependency com.github.ben-manes.caffeine:caffeine to v3.2.4 ([#2088](https://github.com/prometheus/client_java/issues/2088)) ([144eb61](https://github.com/prometheus/client_java/commit/144eb61030d412afe83631b8f341d2cb1595ab1c))
* **deps:** update dependency io.dropwizard.metrics:metrics-core to v4.2.39 ([#2139](https://github.com/prometheus/client_java/issues/2139)) ([5817d13](https://github.com/prometheus/client_java/commit/5817d1395dc348b6634ea169264fd13f4ad56e82))
* **deps:** update dependency io.dropwizard.metrics5:metrics-core to v5.0.7 ([#2140](https://github.com/prometheus/client_java/issues/2140)) ([261c451](https://github.com/prometheus/client_java/commit/261c4510eefe156ad688e019b9239cfcfd39bd2b))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.28.0-alpha ([#2126](https://github.com/prometheus/client_java/issues/2126)) ([b62b5d0](https://github.com/prometheus/client_java/commit/b62b5d0ab4b8d3a1335286bd3d36e8c9ac5aa269))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.28.0-alpha ([#2127](https://github.com/prometheus/client_java/issues/2127)) ([e11ce3d](https://github.com/prometheus/client_java/commit/e11ce3de19daf5acd2f73ffb90c96689c172f3c3))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.28.1-alpha ([#2132](https://github.com/prometheus/client_java/issues/2132)) ([b09be38](https://github.com/prometheus/client_java/commit/b09be3882f0ad95ff299db41d706a2e52faa7525))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.28.1-alpha ([#2133](https://github.com/prometheus/client_java/issues/2133)) ([a241c16](https://github.com/prometheus/client_java/commit/a241c165927d3cbb91b97eedd52de9c9eff595d0))
* **deps:** update dependency org.apache.tomcat.embed:tomcat-embed-core to v11.0.22 ([#2099](https://github.com/prometheus/client_java/issues/2099)) ([22125c5](https://github.com/prometheus/client_java/commit/22125c5f531467030793fc48cb2308ff14bbcaa7))
* **deps:** update jetty monorepo to v12.1.10 ([#2169](https://github.com/prometheus/client_java/issues/2169)) ([ddd3991](https://github.com/prometheus/client_java/commit/ddd3991096d409a3e58ae2003ce13457a51b8876))
* **deps:** update jetty monorepo to v12.1.9 ([#2102](https://github.com/prometheus/client_java/issues/2102)) ([04bee70](https://github.com/prometheus/client_java/commit/04bee70efff866f8c4966643926905c28a4eae3a))
* **deps:** update protobuf ([#2129](https://github.com/prometheus/client_java/issues/2129)) ([320538a](https://github.com/prometheus/client_java/commit/320538a09efad128c6d80bcc3d6eecca394603db))
* Reduce allocations for classic histogram buckets  ([#2081](https://github.com/prometheus/client_java/issues/2081)) ([edd160a](https://github.com/prometheus/client_java/commit/edd160ab93254c80250d7cf58a1dcb399fef67a1))
* restore legacy suffix compatibility ([#2100](https://github.com/prometheus/client_java/issues/2100)) ([b2ae70f](https://github.com/prometheus/client_java/commit/b2ae70ffd4ac0830fb567319beae9d1c3ad8bc2f))
* restore reserved suffix stripping in `PrometheusNaming.sanitizeMetricName()` ([#2124](https://github.com/prometheus/client_java/issues/2124)) ([2d0f508](https://github.com/prometheus/client_java/commit/2d0f508efd2f5e009b6f09f6a9ccb451cf9f3b6f))


### Performance Improvements

* Refactored sorting to use optimized sort algorithms ([#2161](https://github.com/prometheus/client_java/issues/2161)) ([25b94fc](https://github.com/prometheus/client_java/commit/25b94fc16273659892af0132cedb71f57597adf7))


### Documentation

* clarify downstream adapter validation requirements ([#2101](https://github.com/prometheus/client_java/issues/2101)) ([ef8c75c](https://github.com/prometheus/client_java/commit/ef8c75cf352bddd0d3a2052c3f1b0c8b6103a6f4))
* Document OM2  ([#2059](https://github.com/prometheus/client_java/issues/2059)) ([45d753c](https://github.com/prometheus/client_java/commit/45d753c418f005fbb17bf7caca3dc94655717687))
* document PushGateway shading workaround ([#2106](https://github.com/prometheus/client_java/issues/2106)) ([8ca0eb8](https://github.com/prometheus/client_java/commit/8ca0eb8d79b800ad8d7a08f10762ed631f4f2a70))

## [1.6.1](https://github.com/prometheus/client_java/compare/v1.6.0...v1.6.1) (2026-04-27)

> Note: With the OM2 metric-name preservation fix in this release, OpenMetrics 2.0 can now be
> tested. It is still in progress and not ready for general use yet.

### Bug Fixes

* Preserve original metric names in OM2 output ([#2058](https://github.com/prometheus/client_java/issues/2058)) ([59a7a6d](https://github.com/prometheus/client_java/commit/59a7a6d4d5a9eb31c33167764b11ba96d6625b74))


### Documentation

* clarify 1.6.0 release notes ([#2062](https://github.com/prometheus/client_java/issues/2062)) ([9e5d591](https://github.com/prometheus/client_java/commit/9e5d591f4c2e8e0d39ce5141ac14fff057b09c67))
* Document semantic PR title guidance ([#2060](https://github.com/prometheus/client_java/issues/2060)) ([7277889](https://github.com/prometheus/client_java/commit/727788942cccbecfa57d75eee9fb3e942083a95e))

## [1.6.0](https://github.com/prometheus/client_java/compare/v1.5.1...v1.6.0) (2026-04-25)

> Note: OpenMetrics 2.0 support is still in progress and not ready for general use yet.
>
> As part of the OM2 work, metric-name suffix handling moved from metric creation time to scrape
> time. A positive side effect is that metric names are now more flexible across the board, for
> example names ending in suffixes like `_total` are accepted where they were previously rejected.
> To keep the Prometheus and OM1 output unambiguous, the registry tracks claimed exposition names
> and still rejects registrations that would collide at scrape time.
>
> Downstream adapter libraries that implement `MultiCollector` need their registration-time
> metadata to match the metric families they emit at scrape time. When upgrading to 1.6.0+, adapter
> registration metadata needs to stay aligned with emitted names, types, label names, and suffix
> behavior under the new collision model.
> See also: [Validation at registration only](docs/content/getting-started/registry.md#validation-at-registration-only)
>
> | Example | Before 1.6.0 | Since 1.6.0 | Reason |
> | --- | --- | --- | --- |
> | `Gauge("foo_total")` | Rejected | Allowed | Not breaking because this previously failed at registration, so no working setup changes behavior, and safe because `_total` suffix expansion applies to counters, not gauges. |
> | `Counter("events_total")` | Rejected | Allowed | Not breaking because the OM1 output is still `events_total`; only the builder now accepts the name. |
> | `Gauge("foo_total")` + `Histogram("foo")` | Rejected | Allowed | Not breaking because this combination used to be blocked even though the exposed names do not overlap. |
> | `Gauge("events_total")` + `Counter("events")` | Rejected | Rejected | Not breaking because the ambiguous OM1 output would still expose two `events_total` series. |
> | `Gauge("foo_count")` + `Histogram("foo")` | Allowed | Rejected | Intentionally breaking because the old behavior could expose a conflicting `foo_count` name at scrape time. |

### Features

* Relax metric name validation in Dropwizard5 ([#1985](https://github.com/prometheus/client_java/issues/1985)) ([deb782f](https://github.com/prometheus/client_java/commit/deb782f9fce60ffb1308a98b661c0a1ccb79a82b))


### Bug Fixes

* **deps:** update dependency com.google.guava:guava to v33.6.0-jre ([#2021](https://github.com/prometheus/client_java/issues/2021)) ([1382693](https://github.com/prometheus/client_java/commit/13826930b9c2f566040a6929090ef23c94e81796))
* **deps:** update dependency commons-io:commons-io to v2.22.0 ([#2044](https://github.com/prometheus/client_java/issues/2044)) ([9e05c1d](https://github.com/prometheus/client_java/commit/9e05c1d56b7b0de17ba5aaaa300eb6433cc70824))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.27.0-alpha ([#2022](https://github.com/prometheus/client_java/issues/2022)) ([30ac534](https://github.com/prometheus/client_java/commit/30ac534d860fb7c60a1e7835723a6cf0035ea7f7))
* **deps:** update dependency io.opentelemetry.instrumentation:opentelemetry-instrumentation-bom-alpha to v2.27.0-alpha ([#2023](https://github.com/prometheus/client_java/issues/2023)) ([2d51a32](https://github.com/prometheus/client_java/commit/2d51a3251f6943cf1b03ba9ea8778ff052f83ef9))
* **deps:** update dependency io.prometheus:prometheus-metrics-bom to v1.5.1 ([#2004](https://github.com/prometheus/client_java/issues/2004)) ([650ce4b](https://github.com/prometheus/client_java/commit/650ce4b677f2ca65f5877e77260e403fa85533db))
* **deps:** update dependency org.apache.tomcat.embed:tomcat-embed-core to v11.0.21 ([#2005](https://github.com/prometheus/client_java/issues/2005)) ([7a36df7](https://github.com/prometheus/client_java/commit/7a36df7151e55adafd5bb5a72af81fd7bf8f1133))
* **deps:** update dependency org.springframework.boot:spring-boot-starter-parent to v4.0.5 ([#2006](https://github.com/prometheus/client_java/issues/2006)) ([0106c18](https://github.com/prometheus/client_java/commit/0106c18adffd6d3e829f73979917bdf7cc5f53dd))
* **deps:** update dependency org.springframework.boot:spring-boot-starter-parent to v4.0.6 ([#2046](https://github.com/prometheus/client_java/issues/2046)) ([40a9db8](https://github.com/prometheus/client_java/commit/40a9db868805e36fbaa0f9ac3d02becb17104cd0))
* **deps:** update jetty monorepo to v12.1.8 ([#2007](https://github.com/prometheus/client_java/issues/2007)) ([acab5b2](https://github.com/prometheus/client_java/commit/acab5b213e7661818470716158b3cfe67caae9da))
* **deps:** update protobuf ([#2024](https://github.com/prometheus/client_java/issues/2024)) ([8e2214e](https://github.com/prometheus/client_java/commit/8e2214e0a3ac2fe8a9194d9519dcee10f6c9a694))
* pass release tag as input to deploy workflow ([#1982](https://github.com/prometheus/client_java/issues/1982)) ([165c921](https://github.com/prometheus/client_java/commit/165c921c2508e073baa8f403b30e536ba9b43df9))
* pin grafana/otel-lgtm to 0.7.2 in OATs acceptance test ([#1992](https://github.com/prometheus/client_java/issues/1992)) ([f17ad9a](https://github.com/prometheus/client_java/commit/f17ad9ad9be2ed0a8519db094f9d8fe9a8a83c48))
* stabilize flaky timer and thread count tests ([#1973](https://github.com/prometheus/client_java/issues/1973)) ([ce5867b](https://github.com/prometheus/client_java/commit/ce5867b3e25e10c68a6face275732b994a80ec98))
* trigger Maven deploy from release-please via workflow_dispatch ([#1981](https://github.com/prometheus/client_java/issues/1981)) ([698f956](https://github.com/prometheus/client_java/commit/698f9565e825cdb0f58d2782131cb152cc13894a))

## [1.5.1](https://github.com/prometheus/client_java/compare/v1.5.0...v1.5.1) (2026-03-20)


### Bug Fixes

* **deps:** update dependency io.prometheus:prometheus-metrics-bom to v1.5.0 ([#1877](https://github.com/prometheus/client_java/issues/1877)) ([043fc57](https://github.com/prometheus/client_java/commit/043fc5742752fdc2f67f0219418030a190c53bde))
* **deps:** update dependency org.springframework.boot:spring-boot-starter-parent to v4.0.3 ([#1900](https://github.com/prometheus/client_java/issues/1900)) ([0d800d0](https://github.com/prometheus/client_java/commit/0d800d0a91578e48f34909472c183174fdf1d83e))
* **deps:** update jetty monorepo to v12.1.7 ([#1932](https://github.com/prometheus/client_java/issues/1932)) ([5bd3b79](https://github.com/prometheus/client_java/commit/5bd3b7932f454f3ed2cf55f26d6e1e1908d9ad16))
* **deps:** update junit-framework monorepo to v6.0.3 ([#1880](https://github.com/prometheus/client_java/issues/1880)) ([05ad751](https://github.com/prometheus/client_java/commit/05ad751a40053f11eae90b9e6cbd741814ca71a7))
* exclude standalone examples from `mise run format` ([#1931](https://github.com/prometheus/client_java/issues/1931)) ([537fb88](https://github.com/prometheus/client_java/commit/537fb88aae4048ab36041268f902afbbdce54a96))
* fix release-please PR title pattern and permissions ([#1978](https://github.com/prometheus/client_java/issues/1978)) ([d737978](https://github.com/prometheus/client_java/commit/d7379780f1351a1521c8d93d0544bffce49d02a6))
* Handle empty datapoints in otel exporter ([#1898](https://github.com/prometheus/client_java/issues/1898)) ([59c8552](https://github.com/prometheus/client_java/commit/59c8552f3d67c06d82344383b45e07fea8ed88b9))
* inline set-version logic in build-release.sh ([#1884](https://github.com/prometheus/client_java/issues/1884)) ([c050435](https://github.com/prometheus/client_java/commit/c050435a4153046c72d158991c4c8e064dfb24ec))
* reduce lychee retries to avoid compounding GitHub 429s ([#1940](https://github.com/prometheus/client_java/issues/1940)) ([cc17d6e](https://github.com/prometheus/client_java/commit/cc17d6e4346c9d51e054010fddc75cf8935cbc7d))
* remove version manipulation from build-release.sh ([#1886](https://github.com/prometheus/client_java/issues/1886)) ([93e2b6d](https://github.com/prometheus/client_java/commit/93e2b6da48abc03ba7d96ffff5020ab73c1ee8c1))
* trigger Maven deploy on release-please published events ([#1966](https://github.com/prometheus/client_java/issues/1966)) ([643d0e7](https://github.com/prometheus/client_java/commit/643d0e70c274e2a55024611c73a53545a65e94a0))
* use /tree/ instead of /blob/ for directory URL ([#1944](https://github.com/prometheus/client_java/issues/1944)) ([b81332e](https://github.com/prometheus/client_java/commit/b81332e3a09e465f956f118a2403e64b83771ae5))
* use maven release type for release-please ([#1967](https://github.com/prometheus/client_java/issues/1967)) ([ff3bd2d](https://github.com/prometheus/client_java/commit/ff3bd2d329acdb6761044846559c353a526c0384))


### Documentation

* document DCO sign-off requirement for contributions ([#1937](https://github.com/prometheus/client_java/issues/1937)) ([0860e77](https://github.com/prometheus/client_java/commit/0860e7742b08ab019d129ea24c348191c3f9e0da))
