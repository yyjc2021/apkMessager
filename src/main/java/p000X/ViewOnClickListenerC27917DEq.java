package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.business.plugins.b2pcallconsent.threadsettings.B2PCallConsentThreadSettingsRow;
import com.facebook.messaging.business.plugins.marketingmessaging.threadsettings.MarketingMessagesStatusHubThreadSettingsRow;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.adscontextprovider.threadviewbanner.CTMAdsThreadViewBannerImplementation;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.BitSet;
import java.util.HashMap;

/* renamed from: X.DEq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC27917DEq implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1179$t;
    public final Object A00;
    public final String A01;
    public final String A02;

    public ViewOnClickListenerC27917DEq(Object obj, String str, String str2, int i) {
        this.f1179$t = i;
        this.A00 = obj;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        switch (this.f1179$t) {
            case 0:
                iA05 = C0DX.A05(-907724905);
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA00.Baj()) {
                    boolean zA1Y = AbstractC22359AkK.A1Y(B2PCallConsentThreadSettingsRow.A00.get(this.A02));
                    ThreadSummary threadSummary = (ThreadSummary) this.A00;
                    interfaceC875145mA00.DA6(AbstractC26292Cb1.A00(this.A01, threadSummary.A1s, threadSummary.A0i.A0x(), zA1Y), C0RG.A0u, "b2p_call_consent_content_tag");
                }
                i = 1404699433;
                break;
            case 1:
                iA05 = C0DX.A05(-257746262);
                InterfaceC875145m interfaceC875145mA002 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA002.Baj()) {
                    boolean zA1Y2 = AbstractC22359AkK.A1Y(MarketingMessagesStatusHubThreadSettingsRow.A00.get(this.A02));
                    ThreadSummary threadSummary2 = (ThreadSummary) this.A00;
                    String str = this.A01;
                    long jA0x = threadSummary2.A0i.A0x();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putLong("marketing_message_opt_in_status_hub_fragment_thread_key", jA0x);
                    bundleA0G.putBoolean("isToggled", zA1Y2);
                    bundleA0G.putString("pageId", str);
                    C25723C6u c25723C6u = new C25723C6u();
                    c25723C6u.setArguments(bundleA0G);
                    interfaceC875145mA002.DA6(c25723C6u, C0RG.A0u, "marketing_messaging_opt_in_status_hub_fragment_content_tag");
                }
                i = -1255013319;
                break;
            case 2:
                iA05 = C0DX.A05(1263662550);
                C25705C6c c25705C6c = (C25705C6c) this.A00;
                String str2 = this.A01;
                String str3 = this.A02;
                c25705C6c.A03 = true;
                c25705C6c.A1d();
                String str4 = c25705C6c.A02;
                if (str4 == null) {
                    str4 = "";
                }
                c25705C6c.A02 = str4;
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("support_inbox_item_id", str2);
                C24750yX.A0G(str3, 0);
                graphQlQueryParamSetA0U.A06("message", str3);
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23617BFe.class, "SupportInboxItemActionReportAppealExecuteMutation", null, null, "fbandroid", 927467557, 0, 3029939430L, 3029939430L, false, true));
                FbUserSession fbUserSession = c25705C6c.A00;
                AnonymousClass066.A00(fbUserSession);
                c25705C6c.requireContext();
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c99824lLA02);
                C1E6.A0C(c25705C6c.A04, C28534DcO.A00(c25705C6c, 42), settableFutureA0T);
                i = 925000139;
                break;
            default:
                iA05 = C0DX.A05(676200163);
                CTMAdsThreadViewBannerImplementation cTMAdsThreadViewBannerImplementation = (CTMAdsThreadViewBannerImplementation) this.A00;
                String str5 = this.A02;
                String str6 = this.A01;
                Context context = cTMAdsThreadViewBannerImplementation.A01;
                HXU.A00(context);
                C49946O5f c49946O5fA0M = AbstractC165627oS.A0M();
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                HashMap mapA0w3 = AnonymousClass001.A0w();
                new BitSet(0);
                mapA0w.put("consumer_id", str5);
                mapA0w.put(AbstractC165597oP.A00(MapboxConstants.ANIMATION_DURATION_SHORT), str6);
                AbstractC204359mu.A00(context, c49946O5fA0M, mapA0w3, mapA0w2, mapA0w);
                FbUserSession fbUserSession2 = cTMAdsThreadViewBannerImplementation.A02;
                String strA0n = AbstractC93744aC.A0n(cTMAdsThreadViewBannerImplementation.A04);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_business_ctm_in_thread_banner_click");
                if (c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, "biim_ctm_in_thread_banner");
                    B0S b0s = new B0S();
                    b0s.A07("thread_id", strA0n);
                    b0s.A07("ad_id", "");
                    C62112rg.A03(b0s, c62112rgA0A, fbUserSession2);
                }
                i = -80538087;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
