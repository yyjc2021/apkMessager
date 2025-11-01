package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6rA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145726rA extends C0JW implements InterfaceC161477hB {
    public static final AnonymousClass289 A07;
    public final CQB A00;
    public final Long A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A07 = new AnonymousClass289(C145726rA.class, null);
    }

    public C145726rA(CQB cqb, Long l, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A04 = z;
        this.A06 = z2;
        this.A03 = z3;
        this.A02 = z4;
        this.A05 = z5;
        this.A01 = l;
        this.A00 = cqb;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C145726rA) {
                C145726rA c145726rA = (C145726rA) obj;
                if (this.A04 != c145726rA.A04 || this.A06 != c145726rA.A06 || this.A03 != c145726rA.A03 || this.A02 != c145726rA.A02 || this.A05 != c145726rA.A05 || !C24750yX.areEqual(this.A01, c145726rA.A01) || !C24750yX.areEqual(this.A00, c145726rA.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = ((((((((AbstractC56782gY.A02(this.A04) * 31) + AbstractC56782gY.A02(this.A06)) * 31) + AbstractC56782gY.A02(this.A03)) * 31) + AbstractC56782gY.A02(this.A02)) * 31) + AbstractC56782gY.A02(this.A05)) * 31;
        Long l = this.A01;
        int iHashCode = (iA02 + (l == null ? 0 : l.hashCode())) * 31;
        CQB cqb = this.A00;
        return iHashCode + (cqb != null ? cqb.hashCode() : 0);
    }
}
