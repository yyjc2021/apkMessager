package p000X;

import java.io.File;

/* renamed from: X.028, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass028 {
    public final void A00(File file) {
        C24750yX.A0G(file, 0);
        if (file.isDirectory()) {
            file.setWritable(true);
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                C09U c09u = new C09U(fileArrListFiles);
                while (c09u.hasNext()) {
                    File file2 = (File) c09u.next();
                    C24750yX.A0F(file2);
                    A00(file2);
                }
            }
        }
        file.delete();
    }
}
