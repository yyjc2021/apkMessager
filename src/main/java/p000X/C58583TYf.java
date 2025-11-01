package p000X;

import android.content.Context;

/* renamed from: X.TYf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58583TYf implements InterfaceC60044U5e {
    public long A00;
    public Context A01;
    public UBB A02;
    public InterfaceC60178UCi A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type androidx.compose.foundation.AndroidEdgeEffectOverscrollFactory");
                C58583TYf c58583TYf = (C58583TYf) obj;
                if (C24750yX.areEqual(this.A01, c58583TYf.A01) && C24750yX.areEqual(this.A03, c58583TYf.A03)) {
                    long j = this.A00;
                    long j2 = c58583TYf.A00;
                    long j3 = TVs.A01;
                    if (j != j2 || !C24750yX.areEqual(this.A02, c58583TYf.A02)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A03, C18N.A06(this.A01));
        long j = this.A00;
        long j2 = TVs.A01;
        return C18N.A07(this.A02, AbstractC22364AkP.A00(j, iA03));
    }
}
