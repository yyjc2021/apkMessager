package p000X;

import java.io.File;
import java.io.FileFilter;

/* renamed from: X.183, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass183 implements FileFilter {

    /* renamed from: $t */
    public final int f69$t;
    public final Object A00;

    public AnonymousClass183(Object obj, int i) {
        this.f69$t = i;
        this.A00 = obj;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        String name;
        String str;
        switch (this.f69$t) {
            case 0:
                if (!file.getName().startsWith("anr_report_")) {
                    return false;
                }
                name = file.getName();
                str = ".dmp";
                break;
            case 1:
                if (!file.getName().startsWith("large_")) {
                    return false;
                }
                name = file.getName();
                str = "_anr_prop.txt";
                break;
            default:
                return file.isFile();
        }
        return name.endsWith(str);
    }
}
