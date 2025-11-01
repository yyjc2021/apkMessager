package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class ITH extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C39070Ifg A02;

    public ITH() {
        super("SurveyRadioButtonQuestionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C41681s6 c41681s6;
        C52122Sr c52122SrA0U;
        String str;
        int i = c89744Gn.A01;
        if (i == -1888361214) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            c41681s6 = c1gf.A00;
            String str2 = ((C27484Cvt) obj).A01;
            C39070Ifg c39070Ifg = (C39070Ifg) c89744Gn.A03[0];
            C38714IWd c38714IWd = (C38714IWd) AbstractC165617oR.A0K(c41681s6);
            C89744Gn c89744Gn2 = ((ITH) c4aq).A01;
            int i2 = c38714IWd.A00;
            boolean z = c38714IWd.A01;
            AbstractC93744aC.A17(c41681s6.A0C);
            C39073Ifj c39073Ifj = (C39073Ifj) ((JS4) ImmutableList.copyOf((Collection) c39070Ifg.A02).get(ECF.A06(ImmutableList.copyOf((Collection) c39070Ifg.A02))));
            if (!AbstractC29281Ij.A0A(str2)) {
                c39073Ifj.A02 = str2;
                c39073Ifj.A00 = str2;
            }
            c39070Ifg.A04(((JS4) ImmutableList.copyOf((Collection) c39070Ifg.A02).get(ECF.A06(ImmutableList.copyOf((Collection) c39070Ifg.A02)))).A00);
            boolean zIsEmpty = str2.isEmpty();
            if (zIsEmpty && c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC22361AkM.A0H(1, false), "updateState:SurveyRadioButtonQuestionComponent.updateWriteInState");
            }
            int i3 = c39070Ifg.A03().A00;
            if (!zIsEmpty && ((!z || i2 != i3) && c41681s6.A02 != null)) {
                c52122SrA0U = AbstractC22352AkD.A0U(new Object[]{true, Integer.valueOf(i3), c89744Gn2}, 2);
                str = "updateState:SurveyRadioButtonQuestionComponent.updateWriteInStateFilled";
                c41681s6.A0T(c52122SrA0U, str);
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 675808851) {
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                c41681s6 = c1gf2.A00;
                Object[] objArr = c89744Gn.A03;
                C39070Ifg c39070Ifg2 = (C39070Ifg) objArr[0];
                JS4 js4 = (JS4) objArr[1];
                C89744Gn c89744Gn3 = ((ITH) c4aq2).A01;
                c39070Ifg2.A04(js4.A00);
                int iA00 = C39070Ifg.A00(c39070Ifg2);
                if (c41681s6.A02 != null) {
                    c52122SrA0U = AbstractC22352AkD.A0U(new Object[]{Integer.valueOf(iA00), c89744Gn3}, 0);
                    str = "updateState:SurveyRadioButtonQuestionComponent.updateAnswerState";
                    c41681s6.A0T(c52122SrA0U, str);
                }
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C38714IWd c38714IWd = (C38714IWd) AbstractC165617oR.A0K(c41681s6);
        C39070Ifg c39070Ifg = this.A02;
        int i = this.A00;
        int i2 = c38714IWd.A00;
        HashMap mapA0w = AnonymousClass001.A0w();
        C4GG c4ggA0p = AbstractC36437HSs.A0p(c39070Ifg.A02);
        while (c4ggA0p.hasNext()) {
            JS4 js4A11 = AbstractC36435HSq.A11(c4ggA0p);
            mapA0w.put(Integer.valueOf(js4A11.A00), c41681s6.A0G(ITH.class, "SurveyRadioButtonQuestionComponent", new Object[]{c39070Ifg, js4A11}, 675808851));
        }
        C89744Gn c89744GnA0G = c41681s6.A0G(ITH.class, "SurveyRadioButtonQuestionComponent", new Object[]{c39070Ifg}, -1888361214);
        C26u c26uA0N = AbstractC36440HSv.A0N(c41681s6);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0K();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) c39070Ifg.A02);
        C26u c26uA0h = AbstractC36436HSr.A0h(c41681s6, null, 0);
        Iterator<E> it = immutableListCopyOf.iterator();
        while (it.hasNext()) {
            JS4 js4A112 = AbstractC36435HSq.A11(it);
            boolean z = false;
            C38374IIx c38374IIxA05 = IVP.A05(c41681s6, i);
            IVP ivp = c38374IIxA05.A01;
            ivp.A05 = js4A112;
            BitSet bitSet = c38374IIxA05.A02;
            bitSet.set(2);
            int i3 = js4A112.A00;
            if (i3 == i2) {
                z = true;
            }
            ivp.A07 = z;
            bitSet.set(0);
            C89744Gn c89744Gn = (C89744Gn) mapA0w.get(Integer.valueOf(i3));
            IVP ivp2 = c38374IIxA05.A01;
            ivp2.A04 = c89744Gn;
            BitSet bitSet2 = c38374IIxA05.A02;
            bitSet2.set(1);
            ivp2.A03 = c89744GnA0G;
            AbstractC88894Cm.A03(bitSet2, c38374IIxA05.A03);
            c38374IIxA05.A0D();
            c26uA0h.A2P(c38374IIxA05.A01);
        }
        AbstractC22355AkG.A1D(c26uA0N, c26uA0h.A00, anonymousClass273A01);
        return c26uA0N.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38714IWd();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C38714IWd c38714IWd = (C38714IWd) abstractC64162vT;
        C39070Ifg c39070Ifg = this.A02;
        Integer numValueOf = Integer.valueOf(C39070Ifg.A00(c39070Ifg));
        Boolean boolA0q = AbstractC22353AkE.A0q(c39070Ifg.A03);
        if (numValueOf != null) {
            c38714IWd.A00 = numValueOf.intValue();
        }
        if (boolA0q != null) {
            c38714IWd.A01 = boolA0q.booleanValue();
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A02, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
