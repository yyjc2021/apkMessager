package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9L0, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9L0 extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public ThreadKey A02;
    public C181708gt A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C181708gt c181708gt = this.A03;
        if (c181708gt.A02.isEmpty()) {
            C41681s6 c41681s6 = c479229a.A06;
            C196699Oo c196699Oo = new C196699Oo();
            C9J3 c9j3 = new C9J3(c196699Oo, c41681s6, 0, 0);
            String[] strArr = {"fbUserSession", "userKeys"};
            c9j3.A03 = strArr;
            BitSet bitSetA1D = AbstractC93734aB.A1D(2);
            c9j3.A02 = bitSetA1D;
            c9j3.A01 = c196699Oo;
            c9j3.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c196699Oo.A00 = this.A00;
            bitSetA1D.set(0);
            c196699Oo.A01 = c181708gt.A01;
            bitSetA1D.set(1);
            AbstractC88894Cm.A00(bitSetA1D, strArr);
            c9j3.A0D();
            C196699Oo c196699Oo2 = c9j3.A01;
            C24750yX.A0F(c196699Oo2);
            return c196699Oo2;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A00, new ED7(18, c479229a, this));
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C9PK c9pk = new C9PK();
        C9J4 c9j4 = new C9J4(c9pk, c41681s63, 0, 0);
        String[] strArr2 = {"fbUserSession", "item", "threadViewTheme"};
        c9j4.A03 = strArr2;
        BitSet bitSetA1D2 = AbstractC93734aB.A1D(3);
        c9j4.A02 = bitSetA1D2;
        c9j4.A01 = c9pk;
        c9j4.A00 = c41681s63;
        bitSetA1D2.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9pk.A00 = this.A00;
        bitSetA1D2.set(0);
        c9pk.A02 = c181708gt;
        bitSetA1D2.set(1);
        c9pk.A01 = this.A01;
        bitSetA1D2.set(2);
        AbstractC88894Cm.A03(bitSetA1D2, strArr2);
        c9j4.A0D();
        return AbstractC165617oR.A0J(c9j4.A01, c41681s62, c2h4A0V, c29xA0Y);
    }
}
