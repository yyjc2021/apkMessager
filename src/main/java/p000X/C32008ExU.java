package p000X;

import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.montageads.models.MontageAdsMediaInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import org.json.JSONException;

/* renamed from: X.ExU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32008ExU extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public GDI A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MontageAdsMediaInfo A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    public C32008ExU() {
        super("MontageAdsButtonStyleCTAComponent");
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        boolean z = this.A05;
        int i = this.A01;
        if (!z) {
            return null;
        }
        C51932Rw c51932RwA02 = AbstractC51872Rq.A02("button_cta_moves_up_transition_key");
        c51932RwA02.A03(C2IU.A08);
        c51932RwA02.A01(i);
        c51932RwA02.A02 = new C2S0(800);
        c51932RwA02.A03(C2IU.A00);
        c51932RwA02.A01(0.0f);
        c51932RwA02.A02 = new C2S0(800);
        return c51932RwA02;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        NMA nma = ((C32085Eyj) AbstractC165617oR.A0K(c41681s6)).A00;
        C24750yX.A0G(nma, 1);
        NMA nmaA00 = AbstractC47004MaQ.A00(nma, 86, -2);
        C24750yX.A0C(nmaA00);
        c45111yWA00.A03(NMA.class, nmaA00);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) throws JSONException {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C32085Eyj c32085Eyj = (C32085Eyj) AbstractC165617oR.A0K(c1gf.A00);
            GDI gdi = ((C32008ExU) c4aq).A03;
            NMA nma = c32085Eyj.A00;
            C18P.A1I(gdi, nma);
            gdi.A01(nma, C0RG.A0C, C0RG.A00, "cta_click");
            return null;
        }
        if (i != -1336101728) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C1GF c1gf2 = c89744Gn.A00;
        C4AQ c4aq2 = c1gf2.A01;
        C41681s6 c41681s6 = c1gf2.A00;
        MotionEvent motionEvent = ((C112665Pu) obj).A00;
        C32085Eyj c32085Eyj2 = (C32085Eyj) AbstractC165617oR.A0K(c41681s6);
        GDI gdi2 = ((C32008ExU) c4aq2).A03;
        C40891JWu c40891JWu = c32085Eyj2.A01;
        NMA nma2 = c32085Eyj2.A00;
        boolean z = true;
        C18Q.A0J(1, gdi2, c40891JWu, motionEvent, nma2);
        if (c40891JWu.A00.onTouchEvent(motionEvent)) {
            gdi2.A01(nma2, C0RG.A0C, C0RG.A00, "swipe_up");
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        String string;
        C32085Eyj c32085Eyj = (C32085Eyj) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A02;
        MontageAdsMediaInfo montageAdsMediaInfo = this.A04;
        int i = this.A00;
        GDI gdi = this.A03;
        NMA nma = c32085Eyj.A00;
        C18P.A1I(fbUserSession, montageAdsMediaInfo);
        AbstractC22360AkL.A1P(gdi, nma);
        int i2 = montageAdsMediaInfo.A01;
        C29V c29v = i2 == -1 ? C29V.A04 : C29V.A0G;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1A(C01882._name_removed__res_0x7f190122);
        c26uA01.A1I(C01882._name_removed__res_0x7f190123);
        C28u c28u = C28u.CENTER;
        c26uA01.A2R(c28u);
        c26uA01.A2S(EnumC49622Gn.FLEX_END);
        c26uA01.A21(AnonymousClass277.BOTTOM, 2132344901);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2S(C01892.fb_ic_chevron_up_filled_24);
        c2ggA05.A2P(i2);
        c2ggA05.A1K(C01882._name_removed__res_0x7f190015);
        c2ggA05.A1A(C01882._name_removed__res_0x7f190015);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.VERTICAL;
        c2ggA05.A21(anonymousClass277, 2132344832);
        c26uA01.A2P(AbstractC165617oR.A0C(c2ggA05));
        AdCallToAction adCallToAction = montageAdsMediaInfo.A03;
        if (adCallToAction == null || (string = adCallToAction.A0I) == null || string.length() == 0) {
            string = AbstractC165607oQ.A09(c41681s6).getString(2132026975);
        }
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66203);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A1A(C01882._name_removed__res_0x7f19000b);
        anonymousClass273A01.A21(AnonymousClass277.HORIZONTAL, C01882._name_removed__res_0x7f19000e);
        anonymousClass273A01.A21(anonymousClass277, 2132344837);
        anonymousClass273A01.A2R(c28u);
        anonymousClass273A01.A2Q(c28u);
        anonymousClass273A01.A2V();
        C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorSchemeA0d, string, 0);
        c2heA0h.A2n(c29v);
        c2heA0h.A2b();
        c2heA0h.A2Q();
        c2heA0h.A2m(EnumC49722Gy.A03);
        AbstractC165607oQ.A1M(c2heA0h);
        AbstractC22355AkG.A1O(anonymousClass273A01, c2heA0h);
        C62O c62o = new C62O(GradientDrawable.Orientation.TOP_BOTTOM, null);
        c62o.setColor(i2);
        c62o.setCornerRadius(2.1323448E9f);
        anonymousClass273A01.A1Q(c62o);
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        c26uA01.A2C("button_cta_moves_up_transition_key");
        c26uA01.A0S();
        c26uA01.A22(anonymousClass277, i);
        AbstractC165607oQ.A1N(c26uA01, c41681s6, C32008ExU.class, "MontageAdsButtonStyleCTAComponent");
        c26uA01.A1i(c41681s6.A0E(C32008ExU.class, "MontageAdsButtonStyleCTAComponent", -1336101728));
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32085Eyj();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        Object obj;
        C32085Eyj c32085Eyj = (C32085Eyj) abstractC64162vT;
        FbUserSession fbUserSession = this.A02;
        NMA nma = (NMA) c41681s6.A0L(NMA.class);
        C24750yX.A0G(fbUserSession, 1);
        AbstractC272018e.A05(101261);
        C40891JWu c40891JWu = new C40891JWu(fbUserSession, c41681s6.A0C);
        C47645Mlo c47645Mlo = null;
        if (nma == null) {
            obj = null;
        } else {
            obj = nma.A00;
            c47645Mlo = nma.A03;
        }
        c32085Eyj.A00 = new NMA(c47645Mlo, nma, obj, "MontageAdsButtonStyleCTAComponent");
        c32085Eyj.A01 = c40891JWu;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, Integer.valueOf(this.A00), this.A02, this.A04, Boolean.valueOf(this.A05), Integer.valueOf(this.A01)};
    }
}
