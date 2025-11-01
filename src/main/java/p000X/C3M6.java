package p000X;

import java.io.File;
import java.util.Comparator;

/* renamed from: X.3M6 */
/* loaded from: classes2.dex */
public final class C3M6 {
    public static final Comparator A02 = new C21670AVq(0);
    public C055101i A00;
    public File A01;

    public static File A00(C3M6 c3m6) {
        File file = c3m6.A01;
        if (file == null) {
            C055101i c055101i = c3m6.A00;
            if (c055101i == null) {
                c055101i = C01l.A00().A03;
                c3m6.A00 = c055101i;
            }
            if (c055101i != null) {
                file = c055101i.A03;
                if (file.isDirectory() || file.mkdirs()) {
                    c3m6.A01 = file;
                }
            }
            return null;
        }
        return file;
    }
}
