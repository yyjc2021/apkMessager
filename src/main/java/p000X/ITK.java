package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ITK extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C39068Ife A03;

    public ITK() {
        super("SurveyCheckboxQuestionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C41681s6 c41681s6;
        C39068Ife c39068Ife;
        C89744Gn c89744Gn2;
        int i;
        int i2 = c89744Gn.A01;
        if (i2 != -1888361214) {
            if (i2 == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i2 == 675808851) {
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                c41681s6 = c1gf.A00;
                Object[] objArr = c89744Gn.A03;
                c39068Ife = (C39068Ife) objArr[0];
                JS4 js4 = (JS4) objArr[1];
                c89744Gn2 = ((ITK) c4aq).A02;
                i = js4.A00;
            }
            return null;
        }
        C1GF c1gf2 = c89744Gn.A00;
        C4AQ c4aq2 = c1gf2.A01;
        c41681s6 = c1gf2.A00;
        String str = ((C27484Cvt) obj).A01;
        c39068Ife = (C39068Ife) c89744Gn.A03[0];
        c89744Gn2 = ((ITK) c4aq2).A02;
        C39073Ifj c39073Ifj = (C39073Ifj) ((JS4) ImmutableList.copyOf((Collection) c39068Ife.A00).get(ECF.A06(ImmutableList.copyOf((Collection) c39068Ife.A00))));
        if (!AbstractC29281Ij.A0A(str)) {
            c39073Ifj.A02 = str;
            c39073Ifj.A00 = str;
        }
        List listA04 = AbstractC29301Ir.A04(new KJ7(c39068Ife, 14), c39068Ife.A07());
        i = ((JS4) ImmutableList.copyOf((Collection) c39068Ife.A00).get(ECF.A06(ImmutableList.copyOf((Collection) c39068Ife.A00)))).A00;
        if (!listA04.contains(Integer.valueOf(i))) {
        }
        List listA042 = AbstractC29301Ir.A04(new C42725KIx(12), c39068Ife.A07());
        if (c41681s6.A02 != null) {
            c41681s6.A0T(AbstractC165627oS.A0W(listA042, 0), "updateState:SurveyCheckboxQuestionComponent.updateAnswerState");
        }
        C41115JcO.A00(c89744Gn2);
        return null;
        c39068Ife.A08(i);
        List listA0422 = AbstractC29301Ir.A04(new C42725KIx(12), c39068Ife.A07());
        if (c41681s6.A02 != null) {
        }
        C41115JcO.A00(c89744Gn2);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        IW7 iw7 = (IW7) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        C39068Ife c39068Ife = this.A03;
        int i = this.A00;
        List list = iw7.A00;
        HashMap mapA0w = AnonymousClass001.A0w();
        C4GG c4ggA0p = AbstractC36437HSs.A0p(c39068Ife.A00);
        while (c4ggA0p.hasNext()) {
            JS4 js4A11 = AbstractC36435HSq.A11(c4ggA0p);
            mapA0w.put(Integer.valueOf(js4A11.A00), c41681s6.A0G(ITK.class, "SurveyCheckboxQuestionComponent", new Object[]{c39068Ife, js4A11}, 675808851));
        }
        C89744Gn c89744GnA0G = c41681s6.A0G(ITK.class, "SurveyCheckboxQuestionComponent", new Object[]{c39068Ife}, -1888361214);
        C26u c26uA0N = AbstractC36440HSv.A0N(c41681s6);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0K();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) c39068Ife.A00);
        C26u c26uA0h = AbstractC36436HSr.A0h(c41681s6, null, 0);
        c26uA0h.A1M(C01882._name_removed__res_0x7f190002);
        Iterator<E> it = immutableListCopyOf.iterator();
        while (it.hasNext()) {
            JS4 js4A112 = AbstractC36435HSq.A11(it);
            IUR iur = new IUR();
            C38358IIh c38358IIh = new C38358IIh(iur, c41681s6, 0, i);
            c38358IIh.A03 = new String[]{"fbUserSession", "isSelected", "onWriteInTextChangedHandler", "optionClickHandler", "responseOption"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(5);
            c38358IIh.A02 = bitSetA1D;
            c38358IIh.A01 = iur;
            c38358IIh.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            iur.A03 = fbUserSession;
            bitSetA1D.set(0);
            iur.A06 = js4A112;
            bitSetA1D.set(4);
            Integer numValueOf = Integer.valueOf(js4A112.A00);
            c38358IIh.A01.A07 = list.contains(numValueOf);
            c38358IIh.A02.set(1);
            C89744Gn c89744Gn = (C89744Gn) mapA0w.get(numValueOf);
            IUR iur2 = c38358IIh.A01;
            iur2.A05 = c89744Gn;
            BitSet bitSet = c38358IIh.A02;
            bitSet.set(3);
            iur2.A04 = c89744GnA0G;
            bitSet.set(2);
            AbstractC88894Cm.A05(bitSet, c38358IIh.A03, 5);
            c38358IIh.A0D();
            c26uA0h.A2P(c38358IIh.A01);
        }
        AbstractC22355AkG.A1D(c26uA0N, c26uA0h.A00, anonymousClass273A01);
        return c26uA0N.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IW7();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((IW7) abstractC64162vT).A00 = AbstractC29301Ir.A04(new C42725KIx(12), this.A03.A07());
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A01, this.A03, this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
