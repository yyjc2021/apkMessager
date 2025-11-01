package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.expression.ExpressionListControl;

/* loaded from: classes6.dex */
public final class DSV implements E8T {

    /* renamed from: $t */
    public final int f1318$t;
    public final Object A00;
    public final Object A01;

    public DSV(Object obj, Object obj2, int i) {
        this.f1318$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.E8T
    public final void CZ9(int i) {
        switch (this.f1318$t) {
            case 0:
                HTZ htz = (HTZ) this.A01;
                InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(43);
                C36443HSz c36443HSz = new C36443HSz();
                C118825ig c118825ig = (C118825ig) this.A00;
                c36443HSz.A02(c118825ig);
                c36443HSz.A03(C24750yX.A07(Integer.valueOf(i)));
                AbstractC22353AkE.A1S(htz, c118825ig, c36443HSz, interfaceC44543KyPAnO);
                break;
            case 1:
                ((C873844v) this.A00).A04(((int[]) this.A01)[i], 0);
                break;
            case 2:
                ExpressionListControl.A01(AbstractC165607oQ.A0C(((ExpressionListControl) this.A01).A07), (C8I3) AbstractC93744aC.A0g(((C21227ADi) this.A00).A00(), i));
                break;
            default:
                SIQ.A0C((FbUserSession) this.A01, (SIQ) this.A00, i, false, false);
                break;
        }
    }
}
