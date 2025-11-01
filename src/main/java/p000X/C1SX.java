package p000X;

import java.io.File;
import java.io.IOException;

/* renamed from: X.1SX, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1SX {
    public static final String A00(File file) throws IOException {
        C24750yX.A0G(file, 0);
        try {
            String canonicalPath = file.getCanonicalPath();
            if (canonicalPath != null) {
                return canonicalPath;
            }
            C24750yX.A08();
            throw C0RU.createAndThrow();
        } catch (IOException unused) {
            String absolutePath = file.getAbsolutePath();
            C24750yX.A0F(absolutePath);
            return absolutePath;
        }
    }
}
