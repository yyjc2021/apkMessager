package p000X;

import android.widget.ImageView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class ITD extends AbstractC63432tz {

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C39070Ifg A01;

    public ITD() {
        super("SurveyLikertQuestionComponent");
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
            C89744Gn c89744Gn2 = ((ITD) c4aq).A00;
            c39070Ifg.A04(js4.A00);
            int iA00 = C39070Ifg.A00(c39070Ifg);
            if (c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC165627oS.A0W(Integer.valueOf(iA00), 0), "updateState:SurveyLikertQuestionComponent.updateAnswerState");
            }
            C41115JcO.A00(c89744Gn2);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        IW9 iw9 = (IW9) AbstractC165617oR.A0K(c41681s6);
        C39070Ifg c39070Ifg = this.A01;
        int i = iw9.A00;
        HashMap mapA0w = AnonymousClass001.A0w();
        C4GG c4ggA0p = AbstractC36437HSs.A0p(c39070Ifg.A02);
        while (c4ggA0p.hasNext()) {
            JS4 js4A11 = AbstractC36435HSq.A11(c4ggA0p);
            mapA0w.put(Integer.valueOf(js4A11.A00), c41681s6.A0G(ITD.class, "SurveyLikertQuestionComponent", new Object[]{c39070Ifg, js4A11}, 675808851));
        }
        C26u c26uA0N = AbstractC36440HSv.A0N(c41681s6);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0K();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) c39070Ifg.A02);
        C26u c26uA0h = AbstractC36436HSr.A0h(c41681s6, null, 0);
        c26uA0h.A1M(C01882._name_removed__res_0x7f190002);
        c26uA0h.A1z(AnonymousClass277.TOP, C01882._name_removed__res_0x7f19000e);
        for (int i2 = 0; i2 < immutableListCopyOf.size(); i2++) {
            JS4 js4 = (JS4) immutableListCopyOf.get(i2);
            C38374IIx c38374IIxA05 = IVP.A05(c41681s6, 0);
            IVP ivp = c38374IIxA05.A01;
            ivp.A05 = js4;
            BitSet bitSet = c38374IIxA05.A02;
            bitSet.set(2);
            ivp.A07 = AnonymousClass001.A1P(js4.A00, i);
            bitSet.set(0);
            ivp.A06 = true;
            c38374IIxA05.A01.A04 = (C89744Gn) mapA0w.get(Integer.valueOf(js4.A00));
            BitSet bitSet2 = c38374IIxA05.A02;
            bitSet2.set(1);
            AbstractC88894Cm.A03(bitSet2, c38374IIxA05.A03);
            c38374IIxA05.A0D();
            c26uA0h.A2P(c38374IIxA05.A01);
            if (i2 != AbstractC22353AkE.A05(immutableListCopyOf, 1)) {
                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                c49312FhA05.A2R(C01903.remix_likert_line);
                c49312FhA05.A2T(ImageView.ScaleType.CENTER);
                c49312FhA05.A0K();
                c49312FhA05.A1J(4);
                c49312FhA05.A19(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                c49312FhA05.A1z(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f190014);
                c26uA0h.A2P(c49312FhA05.A2N());
            }
        }
        AbstractC22355AkG.A1D(c26uA0N, c26uA0h.A00, anonymousClass273A01);
        return c26uA0N.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IW9();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IW9 iw9 = (IW9) abstractC64162vT;
        Integer numValueOf = Integer.valueOf(C39070Ifg.A00(this.A01));
        if (numValueOf != null) {
            iw9.A00 = numValueOf.intValue();
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
