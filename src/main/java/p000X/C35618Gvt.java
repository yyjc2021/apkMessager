package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.pagesurface.sharebubble.PageShareView;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.Gvt */
/* loaded from: classes7.dex */
public final class C35618Gvt implements InterfaceC187018r0 {
    public final FbUserSession A00;
    public final InterfaceC187018r0 A01;
    public final /* synthetic */ PageShareView A02;

    public C35618Gvt(FbUserSession fbUserSession, PageShareView pageShareView, InterfaceC187018r0 interfaceC187018r0) {
        this.A02 = pageShareView;
        this.A00 = fbUserSession;
        this.A01 = interfaceC187018r0;
    }

    @Override // p000X.InterfaceC187018r0
    public void CfV(View view, AbstractC48312Ay abstractC48312Ay) {
        this.A01.CfV(view, abstractC48312Ay);
    }

    @Override // p000X.InterfaceC187018r0
    public boolean Ch1(View view, C209359xQ c209359xQ) {
        CallToAction callToAction;
        C34375GKo c34375GKo;
        long jA01;
        Integer num;
        Pi8 pi8;
        ImmutableMap immutableMapM424of;
        I8V i8vBHs;
        I8V i8vBHs2;
        I8V i8vBHs3;
        C24750yX.A0G(c209359xQ, 0);
        Parcelable parcelable = c209359xQ.A00.getParcelable(AbstractC93724aA.A00(1140));
        Parcelable parcelable2 = parcelable instanceof Bundle ? ((Bundle) parcelable).getParcelable("cta") : null;
        if ((parcelable2 instanceof CallToAction) && (callToAction = (CallToAction) parcelable2) != null) {
            PageShareView pageShareView = this.A02;
            C3jX c3jX = C3jX.A0E;
            C3jX c3jX2 = callToAction.A07;
            if (c3jX == c3jX2) {
                GIE gie = (GIE) C273418w.A0D(pageShareView.A07);
                C118265hN c118265hN = pageShareView.A00;
                immutableMapM424of = null;
                GIE.A00(c118265hN, gie, "page_share_xma_about_tapped", null);
                c34375GKo = gie.A00;
                jA01 = ECL.A01((c118265hN == null || (i8vBHs3 = c118265hN.BHs()) == null) ? null : i8vBHs3.A0m());
                num = C0RG.A01;
                pi8 = Pi8.A01;
            } else if (C3jX.A0H == c3jX2) {
                Uri uri = callToAction.A00;
                immutableMapM424of = null;
                if (uri == null || !"m.me".equals(uri.getHost())) {
                    GIE gie2 = (GIE) C273418w.A0D(pageShareView.A07);
                    C118265hN c118265hN2 = pageShareView.A00;
                    String string = uri != null ? uri.toString() : null;
                    GIE.A00(c118265hN2, gie2, "page_share_xma_url_tapped", string);
                    c34375GKo = gie2.A00;
                    String strA0m = null;
                    if (c118265hN2 != null && (i8vBHs = c118265hN2.BHs()) != null) {
                        strA0m = i8vBHs.A0m();
                    }
                    jA01 = ECL.A01(strA0m);
                    num = C0RG.A01;
                    pi8 = Pi8.A04;
                    if (string == null) {
                        string = "";
                    }
                    immutableMapM424of = ImmutableMap.m424of((Object) "url", (Object) string);
                } else {
                    GIE gie3 = (GIE) C273418w.A0D(pageShareView.A07);
                    C118265hN c118265hN3 = pageShareView.A00;
                    GIE.A00(c118265hN3, gie3, "page_share_xma_message_tapped", null);
                    c34375GKo = gie3.A00;
                    jA01 = ECL.A01((c118265hN3 == null || (i8vBHs2 = c118265hN3.BHs()) == null) ? null : i8vBHs2.A0m());
                    num = C0RG.A01;
                    pi8 = Pi8.A05;
                }
            }
            c34375GKo.A02(pi8, num, "messenger_page_share_attachment", immutableMapM424of, jA01);
        }
        return this.A01.Ch1(view, c209359xQ);
    }
}
