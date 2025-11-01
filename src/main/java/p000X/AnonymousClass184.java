package p000X;

import java.io.File;
import java.io.FileFilter;
import java.util.List;

/* renamed from: X.184 */
/* loaded from: classes.dex */
public final class AnonymousClass184 implements FileFilter {

    /* renamed from: $t */
    public final int f70$t;

    public AnonymousClass184(int i) {
        this.f70$t = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0049, code lost:
    
        if (r3 != null) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    @Override // java.io.FileFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean accept(File file) {
        String name;
        String str;
        boolean zStartsWith;
        switch (this.f70$t) {
            case 0:
                List list = C0q2.A05;
                if (file != null) {
                    if (file.isDirectory()) {
                        return true;
                    }
                    zStartsWith = file.getName().endsWith("_attach.txt");
                    return zStartsWith;
                }
                C0OO.A00(file);
                throw C0RU.createAndThrow();
            case 1:
                List list2 = C0q2.A05;
                break;
            case 2:
                return file.getName().endsWith(".dmp");
            case 3:
                if (file == null) {
                    return false;
                }
                name = file.getName();
                str = "_attempt";
                zStartsWith = name.startsWith(str);
                if (zStartsWith) {
                }
                break;
            case 4:
                if (file == null || !file.isDirectory()) {
                    return false;
                }
                if (file.getName().startsWith("session_")) {
                    return true;
                }
                name = file.getName();
                str = "sess_";
                zStartsWith = name.startsWith(str);
                if (zStartsWith) {
                }
                break;
            default:
                return false;
        }
    }
}
