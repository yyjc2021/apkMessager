package p000X;

import java.io.File;
import java.io.IOException;

/* renamed from: X.MhI, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47387MhI {
    public static final C09370Kj A00(File file, String str) {
        try {
            String canonicalPath = file.getCanonicalPath();
            C0MD c0md = new C0MD();
            C24750yX.A0F(canonicalPath);
            C24750yX.A0G(canonicalPath, 1);
            C46435M0v c46435M0v = new C46435M0v(canonicalPath);
            c0md.A05 = new File(canonicalPath, str);
            c0md.A01 = c46435M0v;
            c0md.A06 = true;
            return c0md.A0A();
        } catch (IOException e) {
            throw C18N.A0r("Failed to create SecureFile", e);
        }
    }
}
