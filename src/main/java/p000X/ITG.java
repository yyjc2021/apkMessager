package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ITG extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C39070Ifg A02;

    public ITG() {
        super("SurveyIconScaleQuestionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 675808851) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            Object[] objArr = c89744Gn.A03;
            C39070Ifg c39070Ifg = (C39070Ifg) objArr[0];
            JS4 js4 = (JS4) objArr[1];
            C89744Gn c89744Gn2 = ((ITG) c4aq).A01;
            c39070Ifg.A04(js4.A00);
            int iA00 = C39070Ifg.A00(c39070Ifg);
            if (c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC165627oS.A0W(Integer.valueOf(iA00), 0), "updateState:SurveyIconScaleQuestionComponent.updateAnswerState");
            }
            C41115JcO.A00(c89744Gn2);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        IW8 iw8 = (IW8) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C39070Ifg c39070Ifg = this.A02;
        int i = iw8.A00;
        HashMap mapA0w = AnonymousClass001.A0w();
        C4GG c4ggA0p = AbstractC36437HSs.A0p(c39070Ifg.A02);
        while (c4ggA0p.hasNext()) {
            JS4 js4A11 = AbstractC36435HSq.A11(c4ggA0p);
            mapA0w.put(Integer.valueOf(js4A11.A00), c41681s6.A0G(ITG.class, "SurveyIconScaleQuestionComponent", new Object[]{c39070Ifg, js4A11}, 675808851));
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2V();
        c26uA01.A2U();
        c26uA01.A0K();
        c26uA01.A0L();
        c26uA01.A1z(AnonymousClass277.TOP, C01882._name_removed__res_0x7f19001b);
        c26uA01.A1M(C01882._name_removed__res_0x7f190002);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) c39070Ifg.A02);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        int i2 = 0;
        do {
            JS4 js4 = (JS4) immutableListCopyOf.get(i2);
            IST ist = new IST();
            C38363IIm c38363IIm = new C38363IIm(ist, c41681s6, 0, 0);
            c38363IIm.A03 = new String[]{"fbUserSession", "iconIndex", "isSelected", "optionClickHandler", "responseOptions"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(5);
            c38363IIm.A02 = bitSetA1D;
            c38363IIm.A01 = ist;
            c38363IIm.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ist.A01 = fbUserSession;
            bitSetA1D.set(0);
            ist.A03 = immutableListCopyOf;
            bitSetA1D.set(4);
            ist.A00 = i2;
            bitSetA1D.set(1);
            ist.A04 = AnonymousClass001.A1P(js4.A00, i);
            bitSetA1D.set(2);
            c38363IIm.A01.A02 = (C89744Gn) mapA0w.get(Integer.valueOf(js4.A00));
            BitSet bitSet = c38363IIm.A02;
            bitSet.set(3);
            AbstractC88894Cm.A05(bitSet, c38363IIm.A03, 5);
            c38363IIm.A0D();
            anonymousClass273A01.A2P(c38363IIm.A01);
            i2++;
        } while (i2 < 3);
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IW8();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IW8 iw8 = (IW8) abstractC64162vT;
        Integer numValueOf = Integer.valueOf(C39070Ifg.A00(this.A02));
        if (numValueOf != null) {
            iw8.A00 = numValueOf.intValue();
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
