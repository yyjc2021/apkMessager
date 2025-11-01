package p000X;

import java.io.File;

/* renamed from: X.McB */
/* loaded from: classes9.dex */
public abstract class AbstractC47093McB {
    /* JADX WARN: Removed duplicated region for block: B:28:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final File A00(File file, String str) {
        File fileA0F;
        File file2 = null;
        try {
            fileA0F = AnonymousClass001.A0F(file, str);
        } catch (NullPointerException e) {
            e = e;
        }
        try {
            if (!fileA0F.exists()) {
                boolean z = fileA0F.mkdirs();
                if (z) {
                    return fileA0F;
                }
            }
        } catch (NullPointerException e2) {
            e = e2;
            file2 = fileA0F;
            C18960nH.A05(NNX.class, "Exception caught in createDirectory", e);
            return file2;
        }
        return file2;
    }
}
