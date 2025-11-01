package p000X;

import java.io.File;
import java.io.FilenameFilter;

/* renamed from: X.Dcr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28563Dcr implements FilenameFilter {

    /* renamed from: $t */
    public final int f1398$t;
    public final String A00;

    public C28563Dcr(String str, int i) {
        this.f1398$t = i;
        this.A00 = str;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        C24750yX.A0F(str);
        return AbstractC18140lj.A0d(str, this.A00, false);
    }
}
