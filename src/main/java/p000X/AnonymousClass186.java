package p000X;

import java.io.File;
import java.io.FileFilter;
import java.util.List;

/* renamed from: X.186 */
/* loaded from: classes.dex */
public final class AnonymousClass186 implements FileFilter {

    /* renamed from: $t */
    public final int f72$t;
    public final String A00;

    public AnonymousClass186(String str, int i) {
        this.f72$t = i;
        this.A00 = str;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        boolean zEndsWith;
        switch (this.f72$t) {
            case 0:
                String str = this.A00;
                List list = C0q2.A05;
                if (file != null) {
                    return file.getName().startsWith(str);
                }
                C0OO.A00(file);
                throw C0RU.createAndThrow();
            case 1:
                String str2 = this.A00;
                if (file == null) {
                    return false;
                }
                zEndsWith = file.getName().endsWith(str2);
                break;
            default:
                String str3 = this.A00;
                if (file == null || !file.isDirectory()) {
                    return false;
                }
                if (!file.getName().startsWith(AbstractC10760Rg.A0k("session_", str3, "_"))) {
                    zEndsWith = file.getName().startsWith(AbstractC10760Rg.A0k("sess_", str3, "_"));
                    break;
                } else {
                    return true;
                }
                break;
        }
        return zEndsWith;
    }
}
