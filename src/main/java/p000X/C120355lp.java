package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsItem;
import com.facebook.messaging.business.inboxads.renderstate.InboxAdsPostclickRenderState;

/* renamed from: X.5lp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120355lp {
    public C44791xx A00;
    public final Context A01;
    public final FbUserSession A03;
    public final C273418w A04 = C273518x.A00(131200);
    public final C273418w A05 = C273518x.A00(65892);
    public final C273418w A07 = C273318u.A00(101262);
    public final C273418w A06 = C273518x.A00(115248);
    public final C120365lq A08 = new C120365lq(this);
    public final AbstractC12040Wu A02 = new C64562wC(this, 2);

    public C120355lp(FbUserSession fbUserSession, Context context) {
        this.A01 = context;
        this.A03 = fbUserSession;
    }

    public static final void A00(InboxAdsData inboxAdsData, C65D c65d, C65K c65k, C120355lp c120355lp, InboxAdsPostclickRenderState inboxAdsPostclickRenderState, C65I c65i) {
        C36831iR c36831iR = (C36831iR) C273418w.A0D(c120355lp.A05);
        C62112rg c62112rgA0K = AbstractC93734aB.A0K(C1OD.A03, C36831iR.A00(c36831iR), C18M.A00(1411));
        if (c62112rgA0K.isSampled()) {
            c62112rgA0K.A7f("client_token", inboxAdsData.A0F);
            c62112rgA0K.A6X(C18M.A00(541), C18N.A0l(c65i.A01));
            c62112rgA0K.A6X("ui_format", C18N.A0l(c65i.A03));
            c62112rgA0K.A6X("creative_format", C18N.A0l(inboxAdsPostclickRenderState.A01));
            c62112rgA0K.A6X("ctm_postclick", Long.valueOf(AbstractC93754aD.A07(inboxAdsPostclickRenderState.A07 ? 1 : 0)));
            c62112rgA0K.A7f("tap_surface", c65k.toString());
            c62112rgA0K.A7f(AbstractC36434HSp.A00(25), c65d.toString());
            c62112rgA0K.A6X("ad_position", C18N.A0l(AbstractC121995on.A00(inboxAdsData).A01));
            c62112rgA0K.A7f("item_id", AbstractC121995on.A00(inboxAdsData).A0A);
            c62112rgA0K.A7f("end_point", C36831iR.A01(c36831iR));
            c62112rgA0K.Beo();
        }
    }

    public final void A01(FbUserSession fbUserSession, InboxAdsItem inboxAdsItem) {
        C44791xx c44791xx = this.A00;
        if (c44791xx == null) {
            throw AnonymousClass001.A0P("setImpressionTracker() was not called");
        }
        c44791xx.A02(fbUserSession, inboxAdsItem);
        C124695ty c124695ty = (C124695ty) C1C7.A05(fbUserSession, 49454);
        c124695ty.A00 = C18P.A0E(c124695ty.A01);
        ((C28291Dn) C273418w.A0D(this.A04)).A02(AnonymousClass001.A08("com.facebook.orca.ACTION_MESSENGER_ADS_HIDDEN"));
    }
}
