package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.IUy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38683IUy extends AbstractC63432tz {
    public static final CallerContext A03 = CallerContext.A0B("NTTypeaheadInputComponentSpec");
    public C52052Sj A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public C38683IUy() {
        super("NTTypeaheadInputComponent");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        Boolean boolValueOf;
        AbstractC41993JtO abstractC41993JtOA04;
        switch (c89744Gn.A01) {
            case -1974694341:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                Object[] objArr = c89744Gn.A03;
                Object obj2 = objArr[0];
                C118825ig c118825ig = (C118825ig) objArr[1];
                L02 l02 = (L02) objArr[2];
                L02 l022 = (L02) objArr[3];
                boolean z = ((C123565ri) obj).A01;
                c41681s6.A0I();
                if (!"WHILE-EDITING".equals(obj2)) {
                    if ("UNLESS-EDITING".equals(obj2)) {
                        boolValueOf = null;
                    }
                    if (l022 != null || z) {
                        if (l02 != null && z) {
                            abstractC41993JtOA04 = C36597Ha8.A04(l02, c118825ig);
                        }
                        return null;
                    }
                    abstractC41993JtOA04 = C36597Ha8.A04(l022, c118825ig);
                    abstractC41993JtOA04.A06();
                    return null;
                }
                boolValueOf = Boolean.valueOf(z);
                if ("UNLESS-EDITING".equals(obj2)) {
                    boolValueOf = AbstractC22353AkE.A0q(z);
                }
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    if (c41681s6.A02 != null) {
                        c41681s6.A0S(AbstractC22361AkM.A0H(0, zBooleanValue), "updateState:NTTypeaheadInputComponent.updateIsClearTextButtonVisible");
                    }
                }
                if (l022 != null) {
                }
                if (l02 != null) {
                    abstractC41993JtOA04 = C36597Ha8.A04(l02, c118825ig);
                    abstractC41993JtOA04.A06();
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 378110312:
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                Object obj3 = c89744Gn.A03[0];
                String str = ((C27484Cvt) obj).A01;
                C38726IWp c38726IWp = (C38726IWp) AbstractC165617oR.A0K(c41681s62);
                C41965Jsa c41965Jsa = c38726IWp.A00;
                boolean z2 = c38726IWp.A02;
                if (c41681s62.A02 != null) {
                    AbstractC22364AkP.A10(c41681s62, str);
                }
                c41965Jsa.A03(str);
                if ("ALWAYS".equals(obj3)) {
                    if (TextUtils.isEmpty(str) && z2) {
                        if (c41681s62.A02 != null) {
                            c41681s62.A0S(AbstractC165627oS.A0W(false, 0), "updateState:NTTypeaheadInputComponent.updateIsClearTextButtonVisible");
                            return null;
                        }
                    } else if (!TextUtils.isEmpty(str) && !z2 && c41681s62.A02 != null) {
                        c41681s62.A0T(AbstractC22361AkM.A0H(0, true), "updateState:NTTypeaheadInputComponent.updateIsClearTextButtonVisible");
                        return null;
                    }
                }
                return null;
            case 542582362:
                C41681s6 c41681s63 = c89744Gn.A00.A00;
                c41681s63.A0I();
                C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s63, 638451776, "edit_text_key");
                if (eventTrigger != null) {
                    AnonymousClass815 anonymousClass815 = new AnonymousClass815();
                    anonymousClass815.A00 = "";
                    eventTrigger.A00(anonymousClass815, new Object[0]);
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA0T;
        C38726IWp c38726IWp = (C38726IWp) AbstractC165617oR.A0K(c41681s6);
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        String str = c38726IWp.A01;
        boolean z = c38726IWp.A02;
        L02 l02B0l = l02.B0l(65);
        L02 l02B0l2 = l02.B0l(63);
        String strBGC = l02.BGC(81, "NEVER");
        C38391IJo c38391IJoA05 = C38692IVh.A05(c41681s6, 0);
        c38391IJoA05.A29("edit_text_key");
        c38391IJoA05.A01.A0V = str;
        c38391IJoA05.A01.A0T = l02.BGC(66, "");
        c38391IJoA05.A2O((int) l02.Ap7(54, 13.0f));
        c38391IJoA05.A01.A0L = AbstractC41841JqM.A01(l02.BGC(56, "START"));
        c38391IJoA05.A01.A0K = AbstractC41841JqM.A00(l02, 55);
        c38391IJoA05.A27(L02.A03(l02));
        c38391IJoA05.A01.A0B = l02.getInt(61, Integer.MAX_VALUE);
        c38391IJoA05.A01.A0A = l02.getInt(59, Integer.MAX_VALUE);
        c38391IJoA05.A01.A0a = AbstractC93754aD.A1R(l02.getInt(61, Integer.MAX_VALUE));
        c38391IJoA05.A01.A0P = c41681s6.A0G(C38683IUy.class, "NTTypeaheadInputComponent", new Object[]{strBGC}, 378110312);
        String string = l02.getString(82);
        int i = 0;
        if (string != null) {
            try {
                int iA0A = AbstractC36439HSu.A0A(string);
                if (iA0A == 2177) {
                    i = 6;
                } else if (iA0A == 2280) {
                    i = 2;
                } else if (iA0A == 2487) {
                    i = 1;
                } else if (iA0A == 2502) {
                    i = 5;
                } else if (iA0A == 2563) {
                    i = 7;
                } else if (iA0A == 2641) {
                    i = 4;
                } else if (iA0A == 2645) {
                    i = 3;
                }
            } catch (Exception unused) {
            }
        }
        c38391IJoA05.A01.A07 = i;
        Context context = c118825ig.A00;
        EnumC41571rt enumC41571rt = EnumC41571rt.A1D;
        C41611rx c41611rx = C41601rw.A02;
        c38391IJoA05.A01.A06 = l02.Af3(c118825ig, 67, 80, c41611rx.A03(context, enumC41571rt));
        c38391IJoA05.A01.A0F = l02.Af3(c118825ig, 50, 79, c41611rx.A02(context));
        if (l02.getBoolean(74, false)) {
            c38391IJoA05.A15(0);
        }
        c38391IJoA05.A1b(c41681s6.A0G(C38683IUy.class, "NTTypeaheadInputComponent", new Object[]{strBGC, c118825ig, l02B0l, l02B0l2}, -1974694341));
        if ("NEVER".equals(strBGC)) {
            C38391IJo.A06(c38391IJoA05);
            c38391IJoA05.A0D();
            return c38391IJoA05.A01;
        }
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        c38391IJoA05.A0K();
        c38391IJoA05.A01.A0W = C0RG.A0N;
        C38391IJo.A06(c38391IJoA05);
        c38391IJoA05.A0D();
        anonymousClass273A0S.A2P(c38391IJoA05.A01);
        if (z) {
            I1N i1nA00 = AbstractC40391JCi.A00(c41681s6);
            C17340kF c17340kF = AbstractC41831JpM.A00;
            I1T i1t = new I1T(c41681s6);
            i1t.A0s(SY2.A6a);
            i1t.A0r();
            i1t.A0t(EnumC40079Izt.SIZE_16);
            i1t.A0v(EnumC41571rt.A1x);
            i1t.A89(C28u.CENTER);
            i1t.A0Z(24.0f);
            i1t.A0X(24.0f);
            AbstractC37926I0w abstractC37926I0wA0q = i1nA00.A0q(i1t.A0T(A03));
            abstractC37926I0wA0q.A06 = c41681s6.A0E(C38683IUy.class, "NTTypeaheadInputComponent", 542582362);
            abstractC37926I0wA0q.A08 = c41681s6.A0P(2132017790);
            C37911I0e c37911I0e = new C37911I0e(EnumC39897Iwg.A06, c41681s6);
            c37911I0e.A02 = EnumC39736Iu5.A02;
            abstractC37926I0wA0q.A0s(c37911I0e);
            AbstractC42040JuP.A0M(abstractC37926I0wA0q);
            abstractC37926I0wA0q.A09 = "android.widget.Button";
            c1gbA0T = abstractC37926I0wA0q.A0T(CallerContext.A08);
        } else {
            c1gbA0T = null;
        }
        return AbstractC22352AkD.A0S(c1gbA0T, anonymousClass273A0S);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38726IWp();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 == -1738163875) {
            C41681s6 c41681s6 = c52052Sj.A00;
            CharSequence charSequence = ((AnonymousClass815) obj).A00;
            C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 638451776, "edit_text_key");
            if (eventTrigger != null) {
                AnonymousClass815 anonymousClass815 = new AnonymousClass815();
                anonymousClass815.A00 = charSequence;
                AbstractC165617oR.A1N(eventTrigger, anonymousClass815);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A00;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C38726IWp c38726IWp = (C38726IWp) abstractC64162vT;
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        HTL htlA0H = AbstractC22355AkG.A0H(647);
        L02 l02B0l = l02.B0l(69);
        Preconditions.checkNotNull(l02B0l);
        C41965Jsa c41965JsaA19 = htlA0H.A19(AbstractC40439JEi.A00(c118825ig, AbstractC93724aA.A00(210)), L02.A04(l02B0l), L02.A05(l02B0l), l02.getString(70), JG7.A00(l02B0l, 41), JG7.A00(l02B0l, 40), l02.getBoolean(84, false));
        boolean zEquals = l02.BGC(81, "NEVER").equals("UNLESS-EDITING");
        Preconditions.checkNotNull(c41965JsaA19);
        String str = c41965JsaA19.A07;
        if (AbstractC29281Ij.A0A(str)) {
            C18960nH.A0F("NTTypeaheadSource", "Received null or empty mBootstrapQuery");
        } else {
            SettableFuture settableFutureA00 = C41965Jsa.A00(AbstractC36939Hfp.A00(c41965JsaA19.A05), c41965JsaA19, str, "");
            C1E6.A0C(c41965JsaA19.A02, KJX.A01(c41965JsaA19, 14), settableFutureA00);
        }
        c38726IWp.A00 = c41965JsaA19;
        c38726IWp.A01 = "";
        c38726IWp.A02 = zEquals;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
