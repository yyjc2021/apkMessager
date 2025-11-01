package p000X;

import android.view.View;
import com.facebook.user.model.UserKey;

/* loaded from: classes6.dex */
public final class DRO implements UBW {

    /* renamed from: $t */
    public final int f1290$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;

    public DRO(Object obj, Object obj2, Object obj3, Object obj4, String str, int i, int i2, int i3) {
        this.f1290$t = i3;
        this.A05 = obj2;
        this.A03 = obj3;
        this.A02 = obj4;
        this.A04 = obj;
        this.A06 = str;
        this.A00 = i;
        this.A01 = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0044  */
    @Override // p000X.UBW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        DAH dah = this.f1290$t != 0 ? ((Bs5) this.A05).A06 : ((C25189Bru) this.A05).A01;
        InterfaceC30048E6l interfaceC30048E6l = (InterfaceC30048E6l) this.A03;
        CLL cll = (CLL) this.A02;
        EnumC81763qp enumC81763qp = (EnumC81763qp) this.A04;
        String str = this.A06;
        int i = this.A00;
        int i2 = this.A01;
        C24750yX.A0I(interfaceC30048E6l, cll);
        if (interfaceC30048E6l instanceof C23976BVw) {
            if (C18N.A1X(AbstractC165617oR.A0Q(dah.A07), 72342595184436138L)) {
                boolean z = C18N.A1X(C1CO.A03(), 72342595184763821L);
                UserKey userKey = ((C23976BVw) interfaceC30048E6l).A02;
                if (z) {
                    DAH.A03(dah, cll, userKey);
                } else {
                    DAH.A02(dah, cll, userKey);
                }
            }
        } else if (interfaceC30048E6l instanceof BVv) {
            DAH.A01(((BVv) interfaceC30048E6l).A01, dah, cll);
        }
        DAH.A00(null, null, enumC81763qp, C2KS.A12, dah, interfaceC30048E6l, cll, str, i, i2);
    }
}
