package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileFilter;

/* renamed from: X.185, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass185 implements FileFilter {

    /* renamed from: $t */
    public final int f71$t;
    public final Object A00;

    @NeverInline
    public AnonymousClass185(Object obj, int i) {
        this.f71$t = i;
        this.A00 = obj;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        String name;
        String str;
        if (this.f71$t != 0) {
            EnumC20320pd enumC20320pd = (EnumC20320pd) this.A00;
            if (file == null) {
                return false;
            }
            if ((!file.getName().startsWith(enumC20320pd.prefix) && enumC20320pd != EnumC20320pd.LARGE_REPORT) || !file.getName().contains("suppl_")) {
                return false;
            }
            name = file.getName();
            str = "_prop.txt";
        } else {
            if (!file.getName().startsWith("anr_report_")) {
                return false;
            }
            name = file.getName();
            str = ".dmp";
        }
        return name.endsWith(str);
    }
}
