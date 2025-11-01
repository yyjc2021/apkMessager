package p000X;

import java.util.Set;

/* renamed from: X.OhA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50928OhA {
    public final /* synthetic */ C116475dj A00;
    public final /* synthetic */ Set A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;

    public C50928OhA(C116475dj c116475dj, Set set, boolean z, boolean z2, boolean z3) {
        this.A00 = c116475dj;
        this.A01 = set;
        this.A04 = z;
        this.A03 = z2;
        this.A02 = z3;
    }

    public boolean equals(Object obj) {
        C131986Jb c131986Jb;
        String str;
        if (obj == null) {
            return false;
        }
        C139376fn c139376fnA00 = AbstractC157587aH.A00(obj);
        C116475dj c116475dj = this.A00;
        Set set = this.A01;
        boolean z = this.A04;
        boolean z2 = this.A03;
        boolean z3 = this.A02;
        if (c139376fnA00 == null) {
            return false;
        }
        String str2 = c139376fnA00.A0R;
        boolean z4 = ((z && c139376fnA00.A0D.A0U) || (z2 && (C116475dj.A0C(c116475dj, str2) || ((c131986Jb = c139376fnA00.A0D) != null && (str = c131986Jb.A0D) != null && AbstractC18130li.A0V(C24750yX.A04(str), "fb_shorts", false))))) ? false : true;
        boolean zContains = set.contains(str2);
        if (z3) {
            if (zContains) {
                return false;
            }
        } else if (!zContains) {
            return false;
        }
        return z4;
    }

    public int hashCode() {
        hashCode();
        throw null;
    }
}
