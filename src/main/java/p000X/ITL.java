package p000X;

import android.content.res.Resources;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$style.C01942;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes8.dex */
public final class ITL extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C39071Ifh A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JS4 A03;

    public ITL() {
        super("SurveyRatingMatrixSubquestionComponent");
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
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 622935872) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            if (((C38715IWe) AbstractC165617oR.A0K(c41681s6)).A00 != -1 && c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC22359AkK.A0N(), "updateState:SurveyRatingMatrixSubquestionComponent.toggleCollapsed");
                return null;
            }
        } else if (i == 675808851) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s62 = c1gf.A00;
            Object[] objArr = c89744Gn.A03;
            C39071Ifh c39071Ifh = (C39071Ifh) AbstractC36435HSq.A1I(objArr);
            int iA0N = AbstractC36437HSs.A0N(objArr, 1);
            int iA0N2 = AbstractC36437HSs.A0N(objArr, 2);
            C89744Gn c89744Gn2 = ((ITL) c4aq).A01;
            c39071Ifh.A06(iA0N, iA0N2);
            int i2 = ((JS4) c39071Ifh.A03().get(iA0N2)).A00;
            if (c41681s62.A02 != null) {
                c41681s62.A0T(AbstractC165627oS.A0W(Integer.valueOf(i2), 1), "updateState:SurveyRatingMatrixSubquestionComponent.updateAnsweredColumnOptionCode");
            }
            if (c41681s62.A02 != null) {
                c41681s62.A0T(AbstractC22359AkK.A0N(), "updateState:SurveyRatingMatrixSubquestionComponent.toggleCollapsed");
            }
            C41115JcO.A00(c89744Gn2);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2GF c2gfA0E;
        C38715IWe c38715IWe = (C38715IWe) AbstractC165617oR.A0K(c41681s6);
        Boolean bool = c38715IWe.A01;
        int i = c38715IWe.A00;
        JS4 js4 = this.A03;
        C39071Ifh c39071Ifh = this.A02;
        int i2 = js4.A00;
        Iterator<E> it = c39071Ifh.A04().iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            if (AbstractC36435HSq.A11(it).A00 == i2) {
                break;
            }
            i3++;
        }
        ImmutableList immutableListA03 = c39071Ifh.A03();
        HashMap mapA0w = AnonymousClass001.A0w();
        C4GG it2 = immutableListA03.iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            AnonymousClass001.A1E(Integer.valueOf(AbstractC36435HSq.A11(it2).A00), mapA0w, i4);
            i4++;
        }
        HashMap mapA0w2 = AnonymousClass001.A0w();
        C4GG it3 = immutableListA03.iterator();
        while (it3.hasNext()) {
            Integer numValueOf = Integer.valueOf(AbstractC36435HSq.A11(it3).A00);
            mapA0w2.put(numValueOf, c41681s6.A0G(ITL.class, "SurveyRatingMatrixSubquestionComponent", new Object[]{c39071Ifh, Integer.valueOf(i3), mapA0w.get(numValueOf)}, 675808851));
        }
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        Resources.Theme theme = c41681s6.A0C.getTheme();
        EnumC41571rt enumC41571rt = EnumC41571rt.A1X;
        theme.resolveAttribute(enumC41571rt.attr, typedValueA0g, true);
        C26u c26uA0h = AbstractC36436HSr.A0h(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        c26uA0h.A1t(anonymousClass277, 10.0f);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2S(EnumC49622Gn.SPACE_BETWEEN);
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A34(js4.A01);
        c2imA05.A2t(C01882._name_removed__res_0x7f1900c6);
        c2imA05.A2p(enumC41571rt.attr);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.LEFT;
        c2imA05.A1r(anonymousClass2772);
        c2imA05.A1N(C01882._name_removed__res_0x7f19002c);
        c2imA05.A21(anonymousClass277, C01882._name_removed__res_0x7f190004);
        anonymousClass273A01.A2O(c2imA05);
        if (i == -1) {
            c2gfA0E = null;
        } else {
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2S(C01892.msgr_ic_down_chevron);
            c2ggA05.A2P(typedValueA0g.data);
            c2ggA05.A1s(AnonymousClass277.RIGHT, 22.0f);
            c2ggA05.A0Z(0.0f);
            c2ggA05.A0j(bool.booleanValue() ? 0.0f : 180.0f);
            c2gfA0E = AbstractC22352AkD.A0E(c2ggA05);
        }
        anonymousClass273A01.A2P(c2gfA0E);
        c26uA0h.A2O(anonymousClass273A01);
        AbstractC22354AkF.A1H(c26uA0h, c41681s6, ITL.class, "SurveyRatingMatrixSubquestionComponent", 622935872);
        boolean zBooleanValue = bool.booleanValue();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C4GG it4 = immutableListA03.iterator();
        if (zBooleanValue) {
            while (it4.hasNext()) {
                JS4 js4A11 = AbstractC36435HSq.A11(it4);
                if (i == js4A11.A00) {
                    C2IM c2imA052 = C2IK.A05(c41681s6, C01942._name_removed__res_0x7f1f0456);
                    c2imA052.A34(js4A11.A01);
                    c2imA052.A1r(anonymousClass2772);
                    c2imA052.A21(anonymousClass277, 2132344837);
                    c26uA01.A2P(c2imA052.A2N());
                }
            }
        } else {
            while (it4.hasNext()) {
                JS4 js4A112 = AbstractC36435HSq.A11(it4);
                int i5 = js4A112.A00;
                C89744Gn c89744Gn = (C89744Gn) mapA0w2.get(Integer.valueOf(i5));
                C38374IIx c38374IIxA05 = IVP.A05(c41681s6, 0);
                IVP ivp = c38374IIxA05.A01;
                ivp.A05 = js4A112;
                BitSet bitSet = c38374IIxA05.A02;
                bitSet.set(2);
                ivp.A07 = AnonymousClass001.A1P(i, i5);
                bitSet.set(0);
                ivp.A06 = true;
                ivp.A04 = c89744Gn;
                bitSet.set(1);
                AbstractC88894Cm.A03(bitSet, c38374IIxA05.A03);
                c38374IIxA05.A0D();
                c26uA01.A2P(c38374IIxA05.A01);
            }
        }
        AbstractC22352AkD.A1G(c26uA01, c26uA0h);
        return c26uA0h.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38715IWe();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        Integer numValueOf;
        boolean z;
        C38715IWe c38715IWe = (C38715IWe) abstractC64162vT;
        JS4 js4 = this.A03;
        C39071Ifh c39071Ifh = this.A02;
        int i = js4.A00;
        Iterator<E> it = c39071Ifh.A04().iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (AbstractC36435HSq.A11(it).A00 == i) {
                break;
            } else {
                i2++;
            }
        }
        if (c39071Ifh.A05().size() <= i2) {
            numValueOf = AbstractC22354AkF.A0r();
            z = false;
        } else {
            numValueOf = Integer.valueOf(((JS4) ((Map.Entry) c39071Ifh.A05().get(i2)).getValue()).A00);
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (numValueOf != null) {
            c38715IWe.A00 = numValueOf.intValue();
        }
        if (boolValueOf != null) {
            c38715IWe.A01 = boolValueOf;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A01, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
