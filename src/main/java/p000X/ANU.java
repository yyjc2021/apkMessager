package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ANU implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final InterfaceC875945w A01;
    public final InterfaceC22136AgM A02;
    public final AbstractC90674Kz A03;
    public final C168117th A04;

    @NeverInline
    public ANU(AbstractC90674Kz abstractC90674Kz, InterfaceC875945w interfaceC875945w, InterfaceC22136AgM interfaceC22136AgM, boolean z) {
        C18P.A1I(abstractC90674Kz, interfaceC875945w);
        this.A03 = abstractC90674Kz;
        this.A01 = interfaceC875945w;
        this.A02 = interfaceC22136AgM;
        this.A00 = EnumC149266xR.A0n;
        this.A04 = new C168117th(z);
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0W(c6ba, c1gb, interfaceC21908AcS);
        C24750yX.A0G(list, 5);
        if (this.A04.BZY(interfaceC21908AcS, i)) {
            InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
            C131036Em c131036Em = (C131036Em) interfaceC164647mX.B09(C5WK.A00);
            if (c131036Em != null) {
                AbstractC90674Kz abstractC90674Kz = this.A03;
                Context contextA00 = C41681s6.A00(c44101wk);
                C145126pz c145126pz = (C145126pz) abstractC90674Kz.A00(67286);
                FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(contextA00);
                EnumC113145Sj enumC113145Sj = c131036Em.A01;
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                String str = abstractC187088rA.A0A;
                if (str == null) {
                    str = abstractC187088rA.A08;
                }
                BTS bts = c131036Em.A00;
                InterfaceC22206Ahh interfaceC22206AhhA00 = c145126pz.A00(bts != null ? (Uri) bts.A01 : null, fbUserSessionA08, enumC113145Sj, str);
                if (interfaceC22206AhhA00 != null) {
                    C22394Aku c22394Aku = new C22394Aku(34, interfaceC22206AhhA00, this, c131036Em);
                    C187128rE c187128rEA00 = C187128rE.A00(this, interfaceC21908AcS, 8);
                    C1932399s c1932399s = new C1932399s();
                    c1932399s.A02 = c22394Aku;
                    c1932399s.A01 = c187128rEA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C9OZ c9oz = new C9OZ(contextA00, c1932399s);
                    c9oz.A00 = c1932399s;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C2GO c2goA00 = C2GL.A00(c44101wk);
                    c2goA00.A2P(interfaceC22206AhhA00.AJk(fbUserSessionA08, c1gb, c44101wk));
                    C29Y c29y = C29X.A02;
                    AbstractC49322Fi.A00(c2goA00, AbstractC165627oS.A0Y(null, C0RG.A00, C187128rE.A00(this, interfaceC22206AhhA00, 7)));
                    c2goA00.A1i(AbstractC165607oQ.A0b(new C187238rR(c9oz, 47)));
                    return c2goA00.A2N();
                }
            }
        }
        return c1gb;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
