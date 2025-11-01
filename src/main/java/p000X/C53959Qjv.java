package p000X;

import java.io.File;

/* renamed from: X.Qjv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53959Qjv {
    public static final C53959Qjv A00 = new C53959Qjv();

    private final void A00(File file) {
        File[] fileArrListFiles;
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            C09U c09u = new C09U(fileArrListFiles);
            while (c09u.hasNext()) {
                File file2 = (File) c09u.next();
                if (file2.isDirectory()) {
                    A00(file2);
                } else if (!file2.delete()) {
                    file2.delete();
                }
            }
        }
        if (file.delete()) {
            return;
        }
        file.delete();
    }

    public static final void A01(String str) {
        C24750yX.A0G(str, 0);
        C53959Qjv c53959Qjv = A00;
        File fileA0G = AnonymousClass001.A0G(str);
        if (fileA0G.exists()) {
            if (fileA0G.isDirectory()) {
                c53959Qjv.A00(fileA0G);
            } else {
                if (fileA0G.delete()) {
                    return;
                }
                fileA0G.delete();
            }
        }
    }
}
