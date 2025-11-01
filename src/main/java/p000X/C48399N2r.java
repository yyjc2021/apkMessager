package p000X;

import com.facebook.dsp.core.ColorData;
import redex.C$StoreFenceHelper;

/* renamed from: X.N2r, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48399N2r {
    public ColorData A00 = null;
    public ColorData A01 = null;

    public C48399N2r() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C48399N2r) {
                C48399N2r c48399N2r = (C48399N2r) obj;
                if (!C24750yX.areEqual(this.A00, c48399N2r.A00) || !C24750yX.areEqual(this.A01, c48399N2r.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.A00) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BottomSheetBackgroundUpdate(dimmedBackgroundColor=");
        sbA0k.append(this.A00);
        sbA0k.append(", solidBackgroundColor=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
