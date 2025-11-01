package p000X;

import java.io.File;
import java.util.Comparator;

/* renamed from: X.17n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C270417n implements Comparator {

    /* renamed from: $t */
    public final int f53$t;
    public final Object A00;

    public C270417n(C055101i c055101i, int i) {
        this.f53$t = i;
        this.A00 = c055101i;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return ((File) obj).getName().compareTo(((File) obj2).getName());
    }
}
