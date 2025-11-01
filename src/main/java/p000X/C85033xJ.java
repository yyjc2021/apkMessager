package p000X;

import java.util.Set;

/* renamed from: X.3xJ */
/* loaded from: classes3.dex */
public final class C85033xJ {
    public final C0K4 A00;
    public final C0K4 A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;

    public C85033xJ(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A03 = z;
        this.A04 = z2;
        this.A02 = z3;
        this.A01 = AnonymousClass016.A01(new C85043xK(str));
        this.A00 = AnonymousClass016.A01(new C85053xL(z4, str2));
    }

    public final boolean A00(InterfaceC89604Fx interfaceC89604Fx) {
        C24750yX.A0G(interfaceC89604Fx, 0);
        AbstractC91064Mx abstractC91064Mx = interfaceC89604Fx instanceof C84793wt ? (AbstractC91064Mx) interfaceC89604Fx : null;
        if (abstractC91064Mx == null || !abstractC91064Mx.A0M) {
            String str = ((C84783ws) interfaceC89604Fx.getQuery()).A08;
            C24750yX.A0C(str);
            if (!A01(str)) {
                return false;
            }
        }
        return true;
    }

    public final boolean A01(String str) {
        C24750yX.A0G(str, 0);
        if (((Set) this.A01.getValue()).contains(str)) {
            return false;
        }
        if (this.A03) {
            return true;
        }
        return ((Set) this.A00.getValue()).contains(str);
    }
}
