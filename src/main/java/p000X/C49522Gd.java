package p000X;

/* renamed from: X.2Gd */
/* loaded from: classes2.dex */
public final class C49522Gd {
    public static final C49522Gd A00 = new C49522Gd();

    public final long A00(int i, int i2, int i3, int i4) {
        C4A7 c4a7 = i == i2 ? C49562Gh.A00 : i == 0 ? C49532Ge.A00 : C35P.A00;
        C4A7 c4a72 = i3 == i4 ? C49562Gh.A00 : i3 == 0 ? C49532Ge.A00 : C35P.A00;
        C066307b c066307b = c4a7.A01;
        int i5 = c066307b.A00;
        int i6 = c066307b.A01;
        C066307b c066307b2 = c4a72.A01;
        int i7 = c066307b2.A00;
        int i8 = c066307b2.A01;
        if (i < 0) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("minWidth must be >= 0, but was: ");
            sbA0k.append(i);
            C18P.A1M(". minWidth=", ", maxWidth=", sbA0k, i, i2);
            C18P.A1M(", minHeight=", ", maxHeight=", sbA0k, i3, i4);
            throw C18O.A0R(sbA0k);
        }
        if (i3 < 0) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            C18P.A1M("minHeight must be >= 0, but was: ", ". minWidth=", sbA0k2, i3, i);
            C18P.A1M(", maxWidth=", ", minHeight=", sbA0k2, i2, i3);
            sbA0k2.append(", maxHeight=");
            sbA0k2.append(i4);
            throw C18O.A0R(sbA0k2);
        }
        if (i > i5 && i != Integer.MAX_VALUE) {
            StringBuilder sbA0k3 = AnonymousClass001.A0k();
            C18P.A1M("minWidth must be <= ", ", but was: ", sbA0k3, i5, i);
            C18P.A1M(". Components this big may affect performance and lead to out of memory errors. minWidth=", ", maxWidth=", sbA0k3, i, i2);
            C18P.A1M(", minHeight=", ", maxHeight=", sbA0k3, i3, i4);
            throw C18O.A0R(sbA0k3);
        }
        if (i2 > i6 && i2 != Integer.MAX_VALUE) {
            StringBuilder sbA0k4 = AnonymousClass001.A0k();
            C18P.A1M("maxWidth must be <= ", ", but was: ", sbA0k4, i6, i2);
            C18P.A1M(". Components this big may affect performance and lead to out of memory errors. minWidth=", ", maxWidth=", sbA0k4, i, i2);
            C18P.A1M(", minHeight=", ", maxHeight=", sbA0k4, i3, i4);
            throw C18O.A0R(sbA0k4);
        }
        if (i3 > i7 && i3 != Integer.MAX_VALUE) {
            StringBuilder sbA0k5 = AnonymousClass001.A0k();
            C18P.A1M("minHeight must be <= ", ", but was: ", sbA0k5, i7, i3);
            C18P.A1M(". Components this big may affect performance and lead to out of memory errors. minWidth=", ", maxWidth=", sbA0k5, i, i2);
            C18P.A1M(", minHeight=", ", maxHeight=", sbA0k5, i3, i4);
            throw C18O.A0R(sbA0k5);
        }
        if (i4 > i8 && i4 != Integer.MAX_VALUE) {
            StringBuilder sbA0k6 = AnonymousClass001.A0k();
            C18P.A1M("maxHeight must be <= ", ", but was: ", sbA0k6, i8, i4);
            C18P.A1M(". Components this big may affect performance and lead to out of memory errors. minWidth=", ", maxWidth=", sbA0k6, i, i2);
            C18P.A1M(", minHeight=", ", maxHeight=", sbA0k6, i3, i4);
            throw C18O.A0R(sbA0k6);
        }
        if (i > i2) {
            StringBuilder sbA0k7 = AnonymousClass001.A0k();
            sbA0k7.append("maxWidth must be >= minWidth, but was: maxWidth=");
            sbA0k7.append(i2);
            sbA0k7.append("; minWidth=");
            sbA0k7.append(i);
            C18P.A1M(". minWidth=", ", maxWidth=", sbA0k7, i, i2);
            C18P.A1M(", minHeight=", ", maxHeight=", sbA0k7, i3, i4);
            throw C18O.A0R(sbA0k7);
        }
        if (i3 <= i4) {
            return (c4a7.A04(i, i2) << 32) | c4a72.A04(i3, i4);
        }
        StringBuilder sbA0k8 = AnonymousClass001.A0k();
        sbA0k8.append("maxHeight must be >= minHeight, but was: maxHeight=");
        sbA0k8.append(i4);
        C18P.A1M("; minHeight=", ". minWidth=", sbA0k8, i3, i);
        C18P.A1M(", maxWidth=", ", minHeight=", sbA0k8, i2, i3);
        sbA0k8.append(", maxHeight=");
        sbA0k8.append(i4);
        throw C18O.A0R(sbA0k8);
    }
}
