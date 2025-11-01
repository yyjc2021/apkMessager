package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BvC */
/* loaded from: classes6.dex */
public final class C25350BvC extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Function0 A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    public C25350BvC() {
        super("GamesDiscoveryDrawerContainerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1880249661) {
            C25350BvC c25350BvC = (C25350BvC) c89744Gn.A00.A01;
            FbUserSession fbUserSession = c25350BvC.A00;
            Function0 function0 = c25350BvC.A02;
            C24750yX.A0G(fbUserSession, 1);
            C27776D3o c27776D3oA0c = AbstractC22359AkK.A0c();
            Integer num = C0RG.A01;
            c27776D3oA0c.A01(fbUserSession, num, num);
            if (function0 != null) {
                function0.invoke();
                return null;
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 1790650814) {
                FbUserSession fbUserSession2 = ((C25350BvC) c89744Gn.A00.A01).A00;
                C24750yX.A0G(fbUserSession2, 1);
                AbstractC22359AkK.A0c().A01(fbUserSession2, C0RG.A01, C0RG.A0C);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C26u c26uA00;
        C52082Sn c52082Sn = ((C25525By1) AbstractC165617oR.A0K(c41681s6)).A00;
        FbUserSession fbUserSession = this.A00;
        String str = this.A01;
        boolean z = this.A03;
        int iA0A = AbstractC165627oS.A0A(fbUserSession, str, 2);
        if (c52082Sn != null) {
            C2Sd c2SdA05 = C2SV.A05(c41681s6);
            c2SdA05.A2X(c52082Sn);
            c2SdA05.A2a(true);
            c2SdA05.A2T(C26D.A00(c41681s6).A00);
            AbstractC22352AkD.A1I(c41681s6);
            C25628Bzg c25628Bzg = new C25628Bzg();
            c25628Bzg.A00 = fbUserSession;
            c25628Bzg.A01 = c52082Sn;
            c25628Bzg.A02 = str;
            c25628Bzg.A03 = z;
            c2SdA05.A2W(c25628Bzg);
            C59F c59f = new C59F();
            c59f.A01 = iA0A;
            C2SX c2sx = new C2SX();
            C44261x0 c44261x0A00 = AbstractC1287864x.A00();
            c44261x0A00.A01(EnumC44251wz.A03);
            c2sx.A00 = c44261x0A00.A00();
            c59f.A08 = c2sx.A00();
            c2SdA05.A2Y(c59f.ACS());
            if (C18N.A1X(C1CO.A08(), 36321868407720348L)) {
                c2SdA05.A2P(new C1520479l());
            }
            c26uA00 = C26D.A00(c41681s6);
            c26uA00.A1j(c41681s6.A0E(C25350BvC.class, "GamesDiscoveryDrawerContainerComponent", 1790650814));
            c26uA00.A1c(c41681s6.A0E(C25350BvC.class, "GamesDiscoveryDrawerContainerComponent", -1880249661));
            c26uA00.A2O(c2SdA05);
            c26uA00.A10(12.0f);
        } else {
            c26uA00 = C26D.A00(c41681s6);
        }
        return c26uA00.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25525By1();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25525By1) abstractC64162vT).A00 = new C52082Sn();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, Boolean.valueOf(this.A03), this.A02, this.A01};
    }
}
