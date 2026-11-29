# Adds the fingerprint and QR-scanner libraries to the app's build.gradle (plain Python, no sed tricks).
p = "android/app/build.gradle"
g = open(p, encoding="utf-8").read()
libs = ['androidx.biometric:biometric:1.1.0', 'com.google.android.gms:play-services-code-scanner:16.1.0']
add = "".join('    implementation "%s"\n' % x for x in libs if x.split(":")[1] not in g)
if add:
    i = g.find("dependencies {")
    while i != -1 and not (i == 0 or g[i - 1] == "\n"):      # the app-level block starts at the beginning of a line
        i = g.find("dependencies {", i + 1)
    if i == -1:
        g += "\ndependencies {\n" + add + "}\n"
    else:
        j = i + len("dependencies {")
        g = g[:j] + "\n" + add.rstrip("\n") + g[j:]
open(p, "w", encoding="utf-8").write(g)
print([l for l in g.splitlines() if "biometric" in l or "code-scanner" in l])
