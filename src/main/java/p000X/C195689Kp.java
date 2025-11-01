package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.9Kp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195689Kp extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public C6Fb A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        double d;
        C24750yX.A0G(c479229a, 0);
        int i2 = C18O.A08(AbstractC480329m.A00(c479229a)).heightPixels;
        double d2 = 1.5d;
        switch (this.A00) {
            case 0:
            case 1:
                d = i2;
                i = (int) (d / d2);
                break;
            case 2:
                d = i2;
                d2 = 1.6d;
                i = (int) (d / d2);
                break;
            case 3:
                d = i2;
                d2 = 1.7d;
                i = (int) (d / d2);
                break;
            case 4:
                d = i2;
                d2 = 1.8d;
                i = (int) (d / d2);
                break;
            case 5:
                d = i2;
                d2 = 1.9d;
                i = (int) (d / d2);
                break;
            case 6:
                i = i2 / 2;
                break;
            default:
                i = i2 / 4;
                break;
        }
        AbstractC272018e.A05(101105);
        List list = this.A03.A08;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            if (i3 == 1) {
                C6FX c6fx = (C6FX) list.get(i3);
                CharSequence charSequence = c6fx.A02;
                if (c6fx.A04 == null) {
                    i3 = 1;
                    C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
                    c2heA0p.A2v(AnonymousClass001.A1P(c6fx.A00, C0RG.A01.intValue() == 0 ? 0 : 1));
                    c2heA0p.A2Z();
                    Integer num = c6fx.A03;
                    c2heA0p.A2g(num != null ? num.intValue() : 4);
                    c2heA0p.A2p(this.A02);
                    c2heA0p.A2n(c6fx.A00 == (C0RG.A00.intValue() != 0 ? 1 : 0) ? C29V.A09 : C29V.A0B);
                    c2heA0p.A2q(charSequence);
                    c2heA0p.A2Q();
                    c2heA0p.A2C(AbstractC10760Rg.A0V("context_item", 1));
                    AbstractC93744aC.A1H(c2h4A0V, c2heA0p);
                }
            }
            i3++;
        }
        C26T c26tA03 = C2H5.A03(c41681s6, c2h4A0V);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0u, 0, AbstractC165617oR.A07(i));
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V2.A00(c26tA03);
        return C2H5.A05(c41681s6, c2h4A0V2, c29xA00);
    }
}
