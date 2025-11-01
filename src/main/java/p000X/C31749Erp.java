package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Erp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31749Erp extends C0JW {
    public final int A00;
    public final HOY A01;
    public final EnumC146436sZ A02;

    @NeverInline
    public C31749Erp(HOY hoy, EnumC146436sZ enumC146436sZ, int i) {
        C24750yX.A0G(hoy, 3);
        this.A00 = i;
        this.A02 = enumC146436sZ;
        this.A01 = hoy;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31749Erp) {
                C31749Erp c31749Erp = (C31749Erp) obj;
                if (this.A00 != c31749Erp.A00 || this.A02 != c31749Erp.A02 || !C24750yX.areEqual(this.A01, c31749Erp.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A02, this.A00 * 31));
    }
}
