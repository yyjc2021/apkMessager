package p000X;

import android.graphics.Paint;
import android.graphics.drawable.StateListDrawable;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class I19 extends AbstractC37931I1b {
    public static final int[] A0C;
    public int A00;
    public C41673JlX A01;
    public EnumC39791Iuy A02;
    public EnumC39940IxN A03;
    public EnumC39866IwB A04;
    public C37934I1e A05;
    public C89744Gn A06;
    public ImmutableList A07;
    public CharSequence A08;
    public Integer A09;
    public Integer A0A;
    public boolean A0B;

    static {
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        // fill-array-data instruction
        iArrA1Z[0] = 16842919;
        iArrA1Z[1] = 16842910;
        A0C = iArrA1Z;
    }

    private final void A00(C40334JAd c40334JAd, AbstractC88894Cm abstractC88894Cm) {
        if (abstractC88894Cm == null || !this.A0B) {
            return;
        }
        C62O c62oA0j = AbstractC36438HSt.A0j();
        c62oA0j.setShape(1);
        c62oA0j.setColor(c40334JAd.A00(EnumC41571rt.A0v));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(A0C, c62oA0j);
        stateListDrawable.setEnterFadeDuration(0);
        stateListDrawable.setExitFadeDuration(100);
        abstractC88894Cm.A1R(stateListDrawable);
    }

    private final void A01(C37937I1h c37937I1h, AbstractC88894Cm abstractC88894Cm) {
        CharSequence charSequence = c37937I1h.A02;
        if (this.A0B) {
            abstractC88894Cm.A1a(this.A06);
            abstractC88894Cm.A28(this.A06 != null ? "android.widget.Button" : null);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
            EnumC39940IxN enumC39940IxN = this.A03;
            abstractC88894Cm.A1x(anonymousClass277, 34 - (enumC39940IxN != null ? enumC39940IxN.sizeDip : 0) > 0 ? r0 / 2 : 0);
            CharSequence charSequence2 = this.A08;
            if (charSequence2 != null || charSequence == null) {
                charSequence = charSequence2;
            }
            abstractC88894Cm.A2L(charSequence);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v23, types: [X.62O, android.graphics.drawable.GradientDrawable] */
    /* JADX WARN: Type inference failed for: r24v0, types: [X.I19, X.I1b] */
    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        Integer num;
        C4KA c4ka;
        IEI iei;
        C1GB c1gbA2N;
        C37072Hi5 c37072Hi5;
        C24750yX.A0G(c40334JAd, 0);
        ImmutableList immutableList = this.A07;
        if (immutableList == null || this.A00 <= 0 || immutableList.isEmpty() || (num = this.A09) == null || num.intValue() <= 0) {
            return null;
        }
        EnumC39940IxN enumC39940IxN = this.A03;
        if (enumC39940IxN == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        J7c j7cA02 = c40334JAd.A02();
        C41673JlX c41673JlX = this.A01;
        if (c41673JlX != null) {
            j7cA02.A01 = c41673JlX;
        }
        C40334JAd c40334JAdA00 = j7cA02.A00();
        C41681s6 c41681s6 = this.A04;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, "FDSFacepile");
        anonymousClass273A01.A00.A05 = true;
        anonymousClass273A01.A2S(EnumC49622Gn.FLEX_END);
        anonymousClass273A01.A0Z(0.0f);
        anonymousClass273A01.A2A("FDSFacepile");
        int size = immutableList.size();
        Integer num2 = this.A09;
        if (num2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int iMin = Math.min(size, num2.intValue());
        long jA05 = AbstractC22352AkD.A05(enumC39940IxN.size.sizeDip);
        C41731sB c41731sB = this.A05;
        int iA00 = C2H6.A00(c41731sB, jA05);
        float fA01 = AbstractC41930Jrv.A01(this.A0B ? EnumC40031Iyv.A0i : EnumC40031Iyv.A0h, c41681s6);
        int iA002 = C2H6.A00(c41731sB, AbstractC22352AkD.A04((fA01 - 3.0f) * (-1.0f)));
        int i = iMin - 1;
        while (-1 < i) {
            boolean zA1P = AnonymousClass001.A1P(i, i);
            boolean zA00 = AbstractC49292Ff.A00(C41681s6.A00(c41681s6));
            if (this.A0B && i != 0 && this.A04 == EnumC39866IwB.A03) {
                iei = new IEI();
                iei.A01 = iA00;
                iei.A00 = iA002;
                iei.A02 = zA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                iei = null;
            }
            I1Y i1y = ((C40125J1o) immutableList.get(i)).A00;
            i1y.A0r(EnumC39932IxF.A02);
            i1y.A0q(enumC39940IxN.size);
            i1y.A0F = true;
            i1y.A0A = iei;
            if (zA1P && this.A00 > iMin) {
                C17340kF c17340kF = AbstractC41831JpM.A00;
                I1T i1t = new I1T(c41681s6);
                i1t.A0s(SY2.A7k);
                i1t.A0r();
                i1t.A0t(enumC39940IxN.overflowIconSize);
                ((I13) i1t).A00 = c40334JAdA00.A00(EnumC41571rt.A1W);
                i1t.A0j(C2GD.ABSOLUTE);
                if (this.A03 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                i1t.A0Z(r0.sizeDip);
                if (this.A03 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                i1t.A0X(r0.sizeDip);
                AbstractC37931I1b.A02(i1t).A0C();
                AbstractC88894Cm abstractC88894CmACd = i1t.ACd(c40334JAdA00);
                if (abstractC88894CmACd != null) {
                    if (this.A04 != EnumC39866IwB.A03) {
                        ?? A0T = AbstractC22353AkE.A0T();
                        A0T.setColor(c40334JAdA00.A00(EnumC41571rt.A15));
                        A0T.setShape(1);
                        c37072Hi5 = A0T;
                    } else {
                        int iA003 = c40334JAdA00.A00(EnumC41571rt.A15);
                        C37072Hi5 c37072Hi52 = new C37072Hi5();
                        c37072Hi52.A02 = iA00;
                        c37072Hi52.A00 = iA002;
                        c37072Hi52.A01 = iA003;
                        Paint paintA0V = AbstractC36435HSq.A0V(1);
                        paintA0V.setColor(iA003);
                        c37072Hi52.A03 = paintA0V;
                        c37072Hi52.A06 = AbstractC40383JCa.A00(AbstractC22355AkG.A01(c37072Hi52), AbstractC36437HSs.A0C(c37072Hi52), iA00, iA002, zA00);
                        c37072Hi52.A04 = AbstractC36435HSq.A0W();
                        c37072Hi52.A05 = AbstractC36435HSq.A0Y();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c37072Hi5 = c37072Hi52;
                    }
                    abstractC88894CmACd.A1Q(c37072Hi5);
                    abstractC88894CmACd.A2N();
                    c1gbA2N = abstractC88894CmACd.A2N();
                } else {
                    c1gbA2N = null;
                }
                i1y.A0B = c1gbA2N;
                i1y.A0n("FDSFacepileOverflow");
                if (!this.A0B) {
                    C89744Gn c89744Gn = this.A06;
                    CharSequence charSequence = this.A08;
                    i1y.A0C = c89744Gn;
                    if (c89744Gn != null) {
                        if (charSequence == null) {
                            ((AbstractC42040JuP) i1y).A00 = true;
                            charSequence = null;
                        }
                        i1y.A0D = charSequence;
                    }
                }
            }
            if (this.A0B) {
                C62O c62oA0T = AbstractC22353AkE.A0T();
                c62oA0T.setShape(1);
                c62oA0T.setColor(c40334JAdA00.A01(c40334JAdA00.A01));
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, "FDSFacepilePhoto");
                anonymousClass273A012.A0v(-2.0f);
                anonymousClass273A012.A0w(-2.0f);
                anonymousClass273A012.A0t(zA1P ? -2.0f : fA01 - 2.0f);
                AbstractC37931I1b.A02(i1y).A0C();
                i1y.A0e(AnonymousClass277.ALL, 2.0f);
                AbstractC88894Cm abstractC88894CmACd2 = i1y.ACd(c40334JAdA00);
                A00(c40334JAdA00, abstractC88894CmACd2);
                anonymousClass273A012.A2O(abstractC88894CmACd2);
                anonymousClass273A012.A0Y(0.0f);
                anonymousClass273A012.A0Z(0.0f);
                anonymousClass273A012.A0C();
                if (this.A03 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                anonymousClass273A012.A0p(r0.sizeDip + 4);
                if (this.A03 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                anonymousClass273A012.A0a(r0.sizeDip + 4);
                if (this.A04 == EnumC39866IwB.A03) {
                    c62oA0T = null;
                }
                anonymousClass273A012.A1Q(c62oA0T);
                anonymousClass273A01.A2P(anonymousClass273A012.A00);
            } else {
                AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
                float f = fA01;
                if (zA1P) {
                    f = 0.0f;
                }
                i1y.A0e(anonymousClass277, f);
                AbstractC88894Cm abstractC88894CmACd3 = i1y.ACd(c40334JAdA00);
                A00(c40334JAdA00, abstractC88894CmACd3);
                anonymousClass273A01.A2O(abstractC88894CmACd3);
            }
            i--;
        }
        C37937I1h c37937I1h = new C37937I1h(this.A05);
        CharSequence charSequence2 = c37937I1h.A02;
        if (charSequence2 == null) {
            A01(c37937I1h, anonymousClass273A01);
            return anonymousClass273A01;
        }
        C41921Jrm c41921JrmA00 = C41921Jrm.A00();
        c41921JrmA00.A06(this.A04.usageColor);
        c37937I1h.A00(c41921JrmA00);
        I14 i14A08 = AbstractC42040JuP.A08(c41681s6, 0);
        i14A08.A06 = charSequence2;
        i14A08.A04 = AbstractC41012Jaj.A00(this.A02);
        AbstractC42040JuP.A0O(i14A08, c41921JrmA00);
        AbstractC37931I1b.A02(i14A08).A1B(AbstractC36437HSs.A02(this.A0B ? 1 : 0));
        AbstractC37931I1b.A02(i14A08).A0C();
        Integer num3 = this.A0A;
        if (num3 == C0RG.A00) {
            i14A08.A0s(AnonymousClass277.TOP, 8.0f);
            AbstractC88894Cm abstractC88894CmACd4 = i14A08.ACd(c40334JAdA00);
            C4KA c4kaA01 = C26D.A01(c41681s6, "FDSFacepileWithText", 0);
            c4kaA01.A2O(anonymousClass273A01);
            c4kaA01.A1x(AnonymousClass277.ALL, 34 - enumC39940IxN.sizeDip > 0 ? r0 / 2 : 0);
            if (abstractC88894CmACd4 != null) {
                abstractC88894CmACd4.A1a(this.A06);
            } else {
                abstractC88894CmACd4 = null;
            }
            c4kaA01.A2O(abstractC88894CmACd4);
            c4ka = c4kaA01;
        } else {
            i14A08.A0s(AnonymousClass277.START, 1 - num3.intValue() != 0 ? 8 : 4);
            AbstractC88894Cm abstractC88894CmACd5 = i14A08.ACd(c40334JAdA00);
            AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, "FDSFacepileWithText");
            anonymousClass273A013.A2U();
            anonymousClass273A013.A2O(anonymousClass273A01);
            anonymousClass273A013.A1x(AnonymousClass277.ALL, 34 - enumC39940IxN.sizeDip > 0 ? r0 / 2 : 0);
            if (abstractC88894CmACd5 != null) {
                abstractC88894CmACd5.A1a(this.A06);
            } else {
                abstractC88894CmACd5 = null;
            }
            anonymousClass273A013.A2O(abstractC88894CmACd5);
            c4ka = anonymousClass273A013;
        }
        A01(c37937I1h, c4ka);
        return c4ka;
    }

    @Override // p000X.AbstractC37931I1b
    public /* bridge */ /* synthetic */ void A0k(CharSequence charSequence) {
        this.A08 = charSequence;
    }
}
