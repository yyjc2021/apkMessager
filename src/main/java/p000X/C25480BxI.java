package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxI */
/* loaded from: classes6.dex */
public final class C25480BxI extends AbstractC63432tz {
    public static final MigColorScheme A0F = LightColorScheme.A00();

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29T A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C3GU A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30140EAa A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ThreadThemeInfo A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public Integer A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    public C25480BxI() {
        super("MessengerUnifiedSearchBar");
        this.A07 = A0F;
        this.A01 = 3;
    }

    public static BZZ A05(C41681s6 c41681s6) {
        C25480BxI c25480BxI = new C25480BxI();
        BZZ bzz = new BZZ(c25480BxI, c41681s6, 0, 0);
        bzz.A03 = new String[]{"clearIcon", "fbUserSession", "hint", "listener", "textStyle"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        bzz.A02 = bitSetA1D;
        bzz.A01 = c25480BxI;
        bzz.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzz;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00ad  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        String str;
        InterfaceC30140EAa interfaceC30140EAa;
        switch (c89744Gn.A01) {
            case -1974694341:
                C123565ri c123565ri = (C123565ri) obj;
                C4AQ c4aq = c89744Gn.A00.A01;
                View view = c123565ri.A00;
                boolean z = c123565ri.A01;
                InterfaceC30140EAa interfaceC30140EAa2 = ((C25480BxI) c4aq).A06;
                C18P.A1I(interfaceC30140EAa2, view);
                interfaceC30140EAa2.C6T(view, z);
                return null;
            case -1932591986:
                C24750yX.A0G(c89744Gn.A00.A00, 0);
                return null;
            case -1786875001:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                interfaceC30140EAa = ((C25480BxI) c4aq2).A06;
                boolean zA0Q = C24750yX.A0Q(0, c41681s6, interfaceC30140EAa);
                if (c41681s6.A02 != null) {
                    c41681s6.A0T(AbstractC22361AkM.A0H(0, zA0Q), "updateState:MessengerUnifiedSearchBar.updateIsQueryNullOrEmpty");
                }
                str = "";
                C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 270236861, "search_bar");
                if (eventTrigger != null) {
                    C27095Com c27095Com = new C27095Com();
                    c27095Com.A00 = "";
                    c27095Com.A01 = zA0Q;
                    AbstractC22352AkD.A1J(eventTrigger, c27095Com);
                    break;
                }
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 96515278:
                C4AQ c4aq3 = c89744Gn.A00.A01;
                CharSequence charSequence = ((JRS) obj).A02;
                InterfaceC30140EAa interfaceC30140EAa3 = ((C25480BxI) c4aq3).A06;
                C18P.A1J(interfaceC30140EAa3, charSequence);
                interfaceC30140EAa3.CNb(charSequence);
                return null;
            case 609316320:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq4 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                str = ((C26741Cio) obj).A00;
                interfaceC30140EAa = ((C25480BxI) c4aq4).A06;
                C18O.A1K(c41681s62, 0, interfaceC30140EAa);
                if (str != null) {
                    boolean z2 = AbstractC18130li.A0Q(str);
                    if (c41681s62.A02 != null) {
                        c41681s62.A0T(AbstractC22361AkM.A0H(0, z2), "updateState:MessengerUnifiedSearchBar.updateIsQueryNullOrEmpty");
                    }
                    if (str == null) {
                        str = "";
                        break;
                    }
                }
                break;
            case 1803022739:
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq5 = c1gf3.A01;
                C41681s6 c41681s63 = c1gf3.A00;
                C3GU c3gu = ((C25480BxI) c4aq5).A05;
                C24750yX.A0G(c41681s63, 0);
                if (c3gu != null) {
                    final C34291di c34291di = c3gu.A00;
                    LithoView lithoView = c34291di.A05;
                    if (lithoView == null) {
                        C24750yX.A0O("searchBarView");
                        throw C0RU.createAndThrow();
                    }
                    lithoView.postDelayed(new Runnable() { // from class: X.3WT
                        public static final String __redex_internal_original_name = "SearchInAllContactsFragment$editTextBarVisibilityListener$1$onVisible$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            LithoView lithoView2 = c34291di.A05;
                            if (lithoView2 == null) {
                                C24750yX.A0O("searchBarView");
                                throw C0RU.createAndThrow();
                            }
                            AbstractC1072652a.A02(lithoView2.findFocus());
                        }
                    }, 300L);
                    return null;
                }
            default:
                return null;
        }
        interfaceC30140EAa.CSP(str);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int iCsG;
        C2GF c2gfA0C;
        C25534ByA c25534ByA = (C25534ByA) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A03;
        InterfaceC30140EAa interfaceC30140EAa = this.A06;
        C29T c29t = this.A04;
        CharSequence charSequence = this.A09;
        CharSequence charSequence2 = this.A0A;
        Integer num = this.A0B;
        int i = this.A00;
        int i2 = this.A01;
        boolean z = this.A0D;
        boolean z2 = this.A0E;
        String str = this.A0C;
        MigColorScheme migColorScheme = this.A07;
        ThreadThemeInfo threadThemeInfo = this.A08;
        Drawable drawable = this.A02;
        boolean z3 = c25534ByA.A00;
        C18Q.A0J(1, fbUserSession, interfaceC30140EAa, c29t, charSequence);
        C24750yX.A0G(migColorScheme, 12);
        C24750yX.A0G(drawable, 14);
        C84583wT c84583wT = (C84583wT) AbstractC272018e.A05(67372);
        int iA00 = C84583wT.A00(migColorScheme, threadThemeInfo);
        int iIntValue = num != null ? num.intValue() : c84583wT.A04(migColorScheme, threadThemeInfo);
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        anonymousClass273A0S.A0K();
        C38390IJn c38390IJnA05 = C38693IVi.A05(c41681s6);
        c38390IJnA05.A29("search_bar");
        c38390IJnA05.A15(iA00);
        C38693IVi c38693IVi = c38390IJnA05.A01;
        c38693IVi.A0S = charSequence;
        c38693IVi.A0T = charSequence2;
        c38693IVi.A06 = i;
        c38390IJnA05.A01.A0G = AbstractC49822Hj.A03(c29t).textSizeSp;
        if (threadThemeInfo == null || (iCsG = threadThemeInfo.A0Q) == 0) {
            iCsG = migColorScheme.CsG(C29V.A09);
        }
        C38693IVi c38693IVi2 = c38390IJnA05.A01;
        c38693IVi2.A0F = iCsG;
        c38693IVi2.A0B = 1;
        c38390IJnA05.A01.A0P = c41681s6.A0E(C25480BxI.class, "MessengerUnifiedSearchBar", 609316320);
        c38390IJnA05.A01.A0O = c41681s6.A0E(C25480BxI.class, "MessengerUnifiedSearchBar", 96515278);
        c38390IJnA05.A1b(c41681s6.A0A(C25480BxI.class, "MessengerUnifiedSearchBar"));
        C38693IVi c38693IVi3 = c38390IJnA05.A01;
        c38693IVi3.A0W = z2;
        c38693IVi3.A0V = z;
        c38390IJnA05.A1l(c41681s6.A0C(C25480BxI.class, "MessengerUnifiedSearchBar"));
        c38390IJnA05.A1f(c41681s6.A09(C25480BxI.class, "MessengerUnifiedSearchBar"));
        c38390IJnA05.A01.A07 = i2;
        c38390IJnA05.A27(str);
        c38390IJnA05.A0K();
        anonymousClass273A0S.A2O(c38390IJnA05);
        if (z3) {
            c2gfA0C = null;
        } else {
            int iB7P = migColorScheme.B7P();
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2T(drawable);
            c2ggA05.A2P(iB7P);
            c2ggA05.A14(R.attr._name_removed__res_0x7f040bcc);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.RIGHT;
            EnumC45451zD enumC45451zD = EnumC45451zD.A05;
            AbstractC165617oR.A1J(c2ggA05, enumC45451zD, anonymousClass277);
            AbstractC93744aC.A1D(c2ggA05, enumC45451zD);
            AbstractC22354AkF.A1H(c2ggA05, c41681s6, C25480BxI.class, "MessengerUnifiedSearchBar", -1786875001);
            c2ggA05.A17(2132026089);
            AbstractC165607oQ.A1M(c2ggA05);
            c2ggA05.A2H(true);
            c2gfA0C = AbstractC165617oR.A0C(c2ggA05);
        }
        anonymousClass273A0S.A2P(c2gfA0C);
        C93994ad c93994adA05 = C93974ab.A05(c41681s6);
        c93994adA05.A2P(fbUserSession);
        C93974ab c93974ab = c93994adA05.A01;
        c93974ab.A0G = false;
        c93994adA05.A2E(true);
        c93994adA05.A2R(migColorScheme);
        c93994adA05.A2Q(anonymousClass273A0S.A00);
        c93994adA05.A2S(EnumC34121dP.A02);
        c93974ab.A00 = iA00;
        c93974ab.A02 = iIntValue;
        c93974ab.A01 = iIntValue;
        c93994adA05.A2T(C28260DSg.A00(interfaceC30140EAa, 38));
        return c93994adA05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25534ByA();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x000d  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        boolean z;
        C25534ByA c25534ByA = (C25534ByA) abstractC64162vT;
        CharSequence charSequence = this.A0A;
        if (charSequence != null) {
            z = AbstractC18130li.A0Q(charSequence);
        }
        c25534ByA.A00 = Boolean.valueOf(z).booleanValue();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A07, this.A03, this.A09, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A0A, this.A06, this.A0B, Boolean.valueOf(this.A0D), Boolean.valueOf(this.A0E), this.A0C, this.A04, this.A08, this.A05};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
