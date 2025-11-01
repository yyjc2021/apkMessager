package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.adminactions.admodremovemessagecta.AdmodRemoveMessageCtaImplementation;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.polling.plugins.core.adminmessagecta.AdminMessageCTAHandler;
import com.facebook.messaging.threadview.plugins.defaults.weburl.AdminMessageWebUrlHandler;

/* loaded from: classes5.dex */
public final class A7i implements View.OnClickListener {

    /* renamed from: $t */
    public final int f723$t;
    public final int A00;
    public final Object A01;

    public A7i(int i, int i2, Object obj) {
        this.f723$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        String strA0g;
        Long lValueOf;
        C8Y9 c8y9;
        int i;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        switch (this.f723$t) {
            case 0:
                iA05 = C0DX.A05(1882152695);
                AdmodRemoveMessageCtaImplementation admodRemoveMessageCtaImplementation = (AdmodRemoveMessageCtaImplementation) this.A01;
                C22724AqU c22724AqU = (C22724AqU) C273418w.A0D(admodRemoveMessageCtaImplementation.A03);
                ThreadSummary threadSummary = admodRemoveMessageCtaImplementation.A06;
                String strA0g2 = null;
                if (threadSummary == null || (threadKey2 = threadSummary.A0g) == null) {
                    strA0g = null;
                    if (threadSummary == null) {
                        lValueOf = null;
                    }
                    String strValueOf = String.valueOf(lValueOf);
                    if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                        strA0g2 = C18O.A0g(threadKey);
                    }
                    c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf, strA0g2, null, "message_remove_tombstone", "thread_view", "message_removed_more_actions_sheet_rendered", null, null, null));
                    c8y9 = admodRemoveMessageCtaImplementation.A05.A00;
                    if (c8y9 != null || c8y9.A0A("action_url") == null) {
                        ((C2S9) AbstractC29061Hl.A06(admodRemoveMessageCtaImplementation.A02, 65705)).A00(null, this.A00).addResultCallback(AbstractC93734aB.A1F(16398), new C187208rO(admodRemoveMessageCtaImplementation, 3));
                    } else {
                        AbstractC93734aB.A1F(16398).execute(new RunnableC21558ARi(admodRemoveMessageCtaImplementation, c8y9));
                    }
                    i = -1699559107;
                    break;
                } else {
                    strA0g = C18O.A0g(threadKey2);
                }
                lValueOf = Long.valueOf(threadSummary.A06);
                String strValueOf2 = String.valueOf(lValueOf);
                if (threadSummary != null) {
                    strA0g2 = C18O.A0g(threadKey);
                }
                c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf2, strA0g2, null, "message_remove_tombstone", "thread_view", "message_removed_more_actions_sheet_rendered", null, null, null));
                c8y9 = admodRemoveMessageCtaImplementation.A05.A00;
                if (c8y9 != null) {
                }
                ((C2S9) AbstractC29061Hl.A06(admodRemoveMessageCtaImplementation.A02, 65705)).A00(null, this.A00).addResultCallback(AbstractC93734aB.A1F(16398), new C187208rO(admodRemoveMessageCtaImplementation, 3));
                i = -1699559107;
                break;
            case 1:
                iA05 = C0DX.A05(639658768);
                C209359xQ c209359xQ = new C209359xQ(null, null, "xma_action_open_polling_details");
                AdminMessageCTAHandler adminMessageCTAHandler = (AdminMessageCTAHandler) this.A01;
                C8Y9 c8y92 = adminMessageCTAHandler.A03.A00;
                if (c8y92 == null || !(!c8y92.A00.isNull("target_id"))) {
                    ((C2S9) AbstractC29061Hl.A06(adminMessageCTAHandler.A02, 65705)).A00(new C187678sK(c209359xQ, adminMessageCTAHandler, 14), this.A00);
                } else {
                    String strValueOf3 = String.valueOf(c8y92.A00.optLong("target_id"));
                    ExtensionParams extensionParamsA00 = GPQ.A00(adminMessageCTAHandler.A01, adminMessageCTAHandler.A04, strValueOf3, c8y92.A0A("target_title"));
                    Bundle bundle = c209359xQ.A00;
                    bundle.putParcelable("extra_polling_extension_params", extensionParamsA00);
                    ExtensionParams extensionParams = (ExtensionParams) bundle.getParcelable("extra_polling_extension_params");
                    ((TTy) AbstractC272018e.A05(163932)).A05(adminMessageCTAHandler.A01, adminMessageCTAHandler.A02, adminMessageCTAHandler.A04, strValueOf3);
                    adminMessageCTAHandler.A06.Cfe(extensionParams);
                }
                i = 1601192756;
                break;
            case 2:
                iA05 = AbstractC165627oS.A09(view, -1104955454);
                C39319Imt.A01(view, this.A00).A06();
                i = 309014254;
                break;
            default:
                iA05 = C0DX.A05(-1140863649);
                AdminMessageWebUrlHandler adminMessageWebUrlHandler = (AdminMessageWebUrlHandler) this.A01;
                ((C2S9) AbstractC29061Hl.A06(adminMessageWebUrlHandler.A01, 65705)).A00(new ECr(adminMessageWebUrlHandler, 98), this.A00);
                i = 285670848;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
