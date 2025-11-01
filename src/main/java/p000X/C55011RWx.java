package p000X;

import java.util.Comparator;

/* renamed from: X.RWx */
/* loaded from: classes10.dex */
public final class C55011RWx implements Comparator {

    /* renamed from: $t */
    public final int f3207$t;
    public final Object A00;
    public final String A01;

    public C55011RWx(String str, Object obj, int i) {
        this.f3207$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A00(C116975eZ c116975eZ) {
        boolean z;
        int i;
        C54279QzZ c54279QzZ = (C54279QzZ) this.A00;
        int i2 = 0;
        if (c54279QzZ.A03 && c116975eZ.A07) {
            i2 = 1;
        }
        if (!"video/av01".equals(this.A01)) {
            return i2;
        }
        boolean z2 = c54279QzZ.A04;
        boolean z3 = c54279QzZ.A02;
        String str = c116975eZ.A03;
        if (str != null) {
            z = str.equals(AbstractC93724aA.A00(130));
        }
        if (!z3 || str == null) {
            i = 0;
        } else {
            i = 1;
            if (!str.equals("meta.dav1d.av1.decoder")) {
            }
        }
        return (c116975eZ.A07 ? 3 : 0) + (z2 != z ? 2 : 0) + (i ^ 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A01(C116975eZ c116975eZ) {
        boolean z;
        int i;
        C54278QzY c54278QzY = (C54278QzY) this.A00;
        int i2 = 0;
        if (c54278QzY.A01 && c116975eZ.A07) {
            i2 = 1;
        }
        if (!"video/av01".equals(this.A01)) {
            return i2;
        }
        boolean z2 = c54278QzY.A02;
        boolean z3 = c54278QzY.A00;
        String str = c116975eZ.A03;
        if (str != null) {
            z = str.equals(AbstractC93724aA.A00(130));
        }
        if (!z3 || str == null) {
            i = 0;
        } else {
            i = 1;
            if (!str.equals("meta.dav1d.av1.decoder")) {
            }
        }
        return (c116975eZ.A07 ? 0 : 3) + (z2 != z ? 2 : 0) + (i ^ 1);
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        int iA00;
        int iA002;
        C116975eZ c116975eZ = (C116975eZ) obj;
        C116975eZ c116975eZ2 = (C116975eZ) obj2;
        if (this.f3207$t != 0) {
            iA00 = A01(c116975eZ);
            iA002 = A01(c116975eZ2);
        } else {
            iA00 = A00(c116975eZ);
            iA002 = A00(c116975eZ2);
        }
        return iA00 - iA002;
    }
}
