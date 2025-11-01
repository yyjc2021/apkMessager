package p000X;

import java.io.File;

/* renamed from: X.1A8 */
/* loaded from: classes2.dex */
public final class C1A8 {
    public final C45H A00;
    public final File A01;

    public C1A8(C45H c45h, File file) {
        this.A00 = c45h;
        this.A01 = file;
    }

    public static C19Y A00(C1A8 c1a8, String str) {
        File fileA0F = AnonymousClass001.A0F(AnonymousClass001.A0F(c1a8.A01, "users"), str);
        if (fileA0F.exists() || fileA0F.mkdirs()) {
            return new C19Y(c1a8.A00, fileA0F);
        }
        return null;
    }
}
