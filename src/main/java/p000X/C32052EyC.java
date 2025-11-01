package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.EyC */
/* loaded from: classes7.dex */
public final class C32052EyC extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36311HNm A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;
    public static final int A08 = C2IH.A07.textSizeSp;
    public static final int A07 = EnumC45451zD.A06.A00();
    public static final MigColorScheme A09 = LightColorScheme.A00();

    public C32052EyC() {
        super("BroadcastFlowCaptionComposerComponent");
        this.A02 = A09;
    }

    public static C31857Eua A05(C41681s6 c41681s6) {
        C32052EyC c32052EyC = new C32052EyC();
        C31857Eua c31857Eua = new C31857Eua(c32052EyC, c41681s6, 0, 0);
        c31857Eua.A03 = new String[]{"captionComposerEnvironment", "fbUserSession", "preFillCaptionText"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c31857Eua.A02 = bitSetA1D;
        c31857Eua.A01 = c32052EyC;
        c31857Eua.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31857Eua;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        String str;
        switch (c89744Gn.A01) {
            case -1974694341:
                C4AQ c4aq = c89744Gn.A00.A01;
                boolean z = ((C123565ri) obj).A01;
                C32052EyC c32052EyC = (C32052EyC) c4aq;
                FbUserSession fbUserSession = c32052EyC.A00;
                InterfaceC36311HNm interfaceC36311HNm = c32052EyC.A01;
                C18P.A1I(fbUserSession, interfaceC36311HNm);
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 67152);
                C34416GQh c34416GQh = ((InterfaceC36404HRe) interfaceC36311HNm).B0k().A0G;
                if (c34416GQh.A0E && z && (str = c34416GQh.A08) != null) {
                    C185128nE c185128nE = (C185128nE) C273418w.A0D(c273418wA02);
                    C209149wt c209149wt = new C209149wt();
                    c209149wt.A00 = FOS.A04;
                    c209149wt.A02 = FOQ.A03;
                    C34416GQh.A00(c209149wt, c185128nE, c34416GQh, str);
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 378110312:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                String str2 = ((C27484Cvt) obj).A01;
                InterfaceC36311HNm interfaceC36311HNm2 = ((C32052EyC) c4aq2).A01;
                AbstractC93764aE.A13(c41681s6, interfaceC36311HNm2, str2);
                if (c41681s6.A02 != null) {
                    c41681s6.A0R(new C52122Sr(new Object[]{str2}, Process.WAIT_RESULT_STOPPED));
                }
                interfaceC36311HNm2.BtP(str2);
                return null;
            case 435584735:
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                int i = ((C127395zN) obj).A01;
                C24750yX.A0G(c41681s62, 0);
                if (c41681s62.A02 != null) {
                    AbstractC22364AkP.A10(c41681s62, Integer.valueOf(i));
                    return null;
                }
                return null;
            case 1803022739:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf2.A01;
                C41681s6 c41681s63 = c1gf2.A00;
                C24750yX.A0I(c41681s63, ((C32052EyC) c4aq3).A00);
                C273418w.A0C(((C3IP) AbstractC22356AkH.A0m(c41681s63, 100036)).A02).markerPoint(21430273, "caption_composer_rendered");
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C32095Eyt c32095Eyt = (C32095Eyt) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        InterfaceC36311HNm interfaceC36311HNm = this.A01;
        String str = this.A03;
        MigColorScheme migColorScheme = this.A02;
        boolean z = this.A05;
        boolean z2 = this.A06;
        String str2 = c32095Eyt.A01;
        int i = c32095Eyt.A00;
        C24750yX.A0G(fbUserSession, 1);
        C18O.A1M(interfaceC36311HNm, 2, migColorScheme);
        C24750yX.A0G(str2, 8);
        C272118f.A01(68201);
        C38391IJo c38391IJoA05 = C38692IVh.A05(c41681s6, 0);
        c38391IJoA05.A1t(AnonymousClass277.HORIZONTAL, A07);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.VERTICAL;
        C18O.A13(c38391IJoA05, EnumC45451zD.A07, anonymousClass277);
        c38391IJoA05.A01.A0V = str2;
        int iB7S = migColorScheme.B7S();
        C38692IVh c38692IVh = c38391IJoA05.A01;
        c38692IVh.A0F = iB7S;
        c38692IVh.A0T = str;
        c38692IVh.A08 = 16385;
        c38391IJoA05.A2O(A08);
        c38391IJoA05.A01.A06 = migColorScheme.B5o();
        c38391IJoA05.A15(0);
        C38692IVh c38692IVh2 = c38391IJoA05.A01;
        c38692IVh2.A0D = i;
        c38692IVh2.A0W = C0RG.A0N;
        c38391IJoA05.A0c(120.0f);
        c38391IJoA05.A1b(interfaceC36311HNm instanceof C35465Gsm ? c41681s6.A0A(C32052EyC.class, "BroadcastFlowCaptionComposerComponent") : null);
        c38391IJoA05.A01.A0P = c41681s6.A07(C32052EyC.class, "BroadcastFlowCaptionComposerComponent");
        C89744Gn c89744GnA0E = c41681s6.A0E(C32052EyC.class, "BroadcastFlowCaptionComposerComponent", 435584735);
        C38692IVh c38692IVh3 = c38391IJoA05.A01;
        c38692IVh3.A0O = c89744GnA0E;
        if (z2) {
            c38692IVh3.A0a = true;
        }
        if (C31351Sk.A01() && z) {
            c38391IJoA05.A2H(true);
            c38391IJoA05.A01.A0b = true;
            InputMethodManager inputMethodManager = (InputMethodManager) c41681s6.A0C.getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.toggleSoftInput(2, 1);
            }
            if (str != null && str.length() != 0) {
                c38391IJoA05.A01.A06 = -7829368;
            }
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2O(c38391IJoA05);
        c26uA01.A1l(c41681s6.A0C(C32052EyC.class, "BroadcastFlowCaptionComposerComponent"));
        if (ECJ.A1N()) {
            c26uA01.A0a(42.0f);
            c26uA01.A1M(EnumC45451zD.A05.sizeRes);
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.START;
            EnumC45451zD enumC45451zD = EnumC45451zD.A03;
            ECF.A1R(c26uA01, enumC45451zD, anonymousClass2772);
            ECF.A1R(c26uA01, enumC45451zD, AnonymousClass277.END);
        }
        if (C31351Sk.A01() && z) {
            c26uA01.A1s(anonymousClass277, 8.0f);
            c26uA01.A0K();
            c26uA01.A0O();
            C62O c62o = new C62O(GradientDrawable.Orientation.TOP_BOTTOM, null);
            Context context = c41681s6.A0C;
            c62o.setColor(C41601rw.A02.A03(context, EnumC41571rt.A2M));
            C24750yX.A0C(context);
            c62o.setCornerRadius(C0CS.A00(context, 20.0f));
            c26uA01.A1Q(c62o);
        }
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32095Eyt();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C32095Eyt c32095Eyt = (C32095Eyt) abstractC64162vT;
        String str = this.A04;
        C24750yX.A0G(str, 3);
        int length = str.length();
        Integer numValueOf = Integer.valueOf(length);
        c32095Eyt.A01 = str;
        if (numValueOf != null) {
            c32095Eyt.A00 = length;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, this.A00, this.A03, C18N.A0g(), Boolean.valueOf(this.A05), Boolean.valueOf(this.A06), this.A04};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
