package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.Emoji;
import java.util.List;

/* renamed from: X.9M3 */
/* loaded from: classes5.dex */
public final class C9M3 extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C89744Gn A02;
    public InterfaceC77103i2 A03;
    public Integer A04;
    public List A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c9n5;
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(this.A00), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        for (Emoji emoji : this.A05) {
            String strA0V = AbstractC10760Rg.A0V("skin_tone_emoji", System.identityHashCode(emoji));
            if (this.A06) {
                C169157vS c169157vS = new C169157vS(c2h4A0V.A00, new C169127vP());
                C169127vP c169127vP = c169157vS.A01;
                c169127vP.A03 = true;
                c169157vS.A29(strA0V);
                String strA00 = emoji.A00();
                c169127vP.A01 = new C9N5(((C2IP) this.A03).Alb(emoji, AbstractC143086mX.A01), C29X.A02, this.A04, strA00).makeShallowCopy();
                c169157vS.A02.set(0);
                c169127vP.A02 = AbstractC165607oQ.A0b(new C22394Aku(14, emoji, this, c2h4A0V));
                AbstractC165617oR.A1L(c169157vS, new C22394Aku(15, emoji, this, c2h4A0V));
                c9n5 = c169157vS.A2N();
            } else {
                String strA002 = emoji.A00();
                c9n5 = new C9N5(((C2IP) this.A03).Alb(emoji, AbstractC143086mX.A01), C61692qy.A01(null, C0RG.A1G, new C22394Aku(16, emoji, this, c2h4A0V), 2), this.A04, strA002);
                AbstractC138016dJ.A01(c9n5, strA0V);
            }
            c2h4A0V.A00(c9n5);
        }
        return new C2YA(C2H5.A0Y(c41681s6, c2h4A0V, c29xA0d), null, c03rArrA1R);
    }
}
