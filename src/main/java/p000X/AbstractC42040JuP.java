package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.JuP */
/* loaded from: classes8.dex */
public abstract class AbstractC42040JuP {
    public boolean A00;

    public static JWP A03(SY2 sy2, AbstractC37931I1b abstractC37931I1b) {
        C24750yX.A0G(sy2, 0);
        JWP jwpA0Q = abstractC37931I1b.A0Q(sy2);
        if (jwpA0Q != null) {
            return jwpA0Q;
        }
        ((AbstractC42040JuP) abstractC37931I1b).A00 = true;
        return null;
    }

    public static I0O A04(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        return new I0O(c41681s6);
    }

    public static I1Q A05(I1E i1e, C41681s6 c41681s6, int i) {
        i1e.A0r(i);
        return JCI.A00(c41681s6);
    }

    public static C37917I0k A06(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        C37917I0k c37917I0k = new C37917I0k(c41681s6);
        C37935I1f c37935I1f = new C37935I1f();
        ((JSV) c37935I1f).A00 = 2;
        c37935I1f.A00 = C0RG.A0C;
        c37917I0k.A01 = c37935I1f;
        C37936I1g c37936I1g = new C37936I1g();
        ((JSV) c37936I1g).A00 = 1;
        c37917I0k.A02 = c37936I1g;
        return c37917I0k;
    }

    public static C41693Jlu A07(C41681s6 c41681s6, CharSequence charSequence) {
        I10 i10A00 = AbstractC40385JCc.A00(c41681s6);
        C24750yX.A0G(charSequence, 0);
        i10A00.A04.A02 = charSequence;
        C41693Jlu c41693JluA00 = AbstractC40386JCd.A00(c41681s6);
        c41693JluA00.A00 = i10A00;
        return c41693JluA00;
    }

    public static I14 A08(C41681s6 c41681s6, int i) {
        C24750yX.A0G(c41681s6, i);
        return new I14(c41681s6);
    }

    public static C41921Jrm A09(I14 i14, EnumC40022Iym enumC40022Iym) {
        i14.A04 = enumC40022Iym;
        return new C41921Jrm();
    }

    public static C41921Jrm A0A(I14 i14, EnumC40022Iym enumC40022Iym, C28u c28u, AnonymousClass277 anonymousClass277) {
        i14.A04 = enumC40022Iym;
        i14.A0v(anonymousClass277, C01882._name_removed__res_0x7f19000e);
        i14.A89(c28u);
        return new C41921Jrm();
    }

    public static void A0B(CallerContext callerContext, AbstractC37931I1b abstractC37931I1b, C26u c26u) {
        c26u.A2P(abstractC37931I1b.A0T(callerContext));
    }

    public static void A0C(CallerContext callerContext, AbstractC37931I1b abstractC37931I1b, C2H4 c2h4) {
        c2h4.A00(abstractC37931I1b.A0T(callerContext));
    }

    public static void A0D(CallerContext callerContext, AbstractC37931I1b abstractC37931I1b, AnonymousClass273 anonymousClass273) {
        anonymousClass273.A2P(abstractC37931I1b.A0T(callerContext));
    }

    public static void A0E(SY2 sy2, I1E i1e, AbstractC37923I0t abstractC37923I0t) {
        abstractC37923I0t.A0q(sy2);
        C40117J1g c40117J1g = new C40117J1g();
        c40117J1g.A00 = abstractC37923I0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        i1e.A03 = c40117J1g;
    }

    public static void A0F(SY2 sy2, I1F i1f, EnumC41571rt enumC41571rt, C41681s6 c41681s6) {
        C37914I0h c37914I0h = new C37914I0h(c41681s6);
        c37914I0h.A00 = sy2;
        c37914I0h.A01 = enumC41571rt;
        i1f.A01 = new C40601JKs(c37914I0h);
    }

    public static void A0G(I1C i1c, C41681s6 c41681s6, Class cls, String str, int i) {
        i1c.A06 = c41681s6.A0E(cls, str, i);
    }

    public static void A0H(I1C i1c, Function1 function1) {
        i1c.A06 = new C49332Fj(function1);
    }

    public static void A0I(AbstractC37931I1b abstractC37931I1b, EnumC45451zD enumC45451zD, AnonymousClass277 anonymousClass277) {
        abstractC37931I1b.A0e(anonymousClass277, enumC45451zD.A00());
    }

    public static void A0J(AbstractC37931I1b abstractC37931I1b, C41731sB c41731sB, AnonymousClass277 anonymousClass277, float f) {
        AbstractC37931I1b.A02(abstractC37931I1b).A20(anonymousClass277, c41731sB.A01(f));
    }

    public static void A0K(EnumC41571rt enumC41571rt, I14 i14, C41921Jrm c41921Jrm) {
        c41921Jrm.A06(enumC41571rt);
        i14.A05 = c41921Jrm.A02();
    }

    public static void A0L(EnumC41571rt enumC41571rt, I14 i14, C41921Jrm c41921Jrm, EnumC49722Gy enumC49722Gy) {
        c41921Jrm.A06(enumC41571rt);
        c41921Jrm.A03();
        c41921Jrm.A09(enumC49722Gy);
        i14.A05 = c41921Jrm.A02();
    }

    public static void A0M(AbstractC37926I0w abstractC37926I0w) {
        abstractC37926I0w.A02 = new JXE(C0RG.A00).A00();
    }

    public static void A0N(I14 i14, C41921Jrm c41921Jrm) {
        c41921Jrm.A03();
        i14.A05 = c41921Jrm.A02();
    }

    public static void A0O(I14 i14, C41921Jrm c41921Jrm) {
        i14.A05 = c41921Jrm.A02();
    }

    public final void A0P(boolean z, String str) {
        C24750yX.A0G(str, 1);
        if (z) {
            return;
        }
        this.A00 = true;
    }
}
