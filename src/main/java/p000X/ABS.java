package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.mdotme.model.PlatformRefParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.platformmetadata.types.webhook.IgnoreForWebhookPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.webhook.WebhookPlatformPostbackMetadata;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ABS implements InterfaceC36336HOl {
    public final C49Y A00;
    public final C0M4 A01 = C271818c.A00(100191);
    public final C0M4 A02;
    public final Context A03;

    public ABS() {
        Context contextA00 = AbstractC272018e.A00();
        this.A03 = contextA00;
        C27801Bb c27801Bb = new C27801Bb(contextA00, 69572);
        C49Y c49y = (C49Y) C28231Dh.A01(contextA00, 65619);
        this.A02 = c27801Bb;
        this.A00 = c49y;
    }

    @Override // p000X.InterfaceC36336HOl
    public C3jX AdM() {
        return C3jX.A0N;
    }

    @Override // p000X.InterfaceC36336HOl
    public boolean BQ4(Context context, FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, CallToAction callToAction) {
        String str = callToAction.A0E;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        InterfaceC21947Ad6 interfaceC21947Ad6 = callToActionContextParams.A04;
        if (interfaceC21947Ad6 != null) {
            interfaceC21947Ad6.BsN();
        }
        NavigationTrigger navigationTriggerA03 = callToActionContextParams.A08;
        if (navigationTriggerA03 == null) {
            navigationTriggerA03 = NavigationTrigger.A03("MESSENGER_PLATFORM_POSTBACK");
        }
        if (!callToAction.A0K) {
            String str2 = null;
            String str3 = null;
            String str4 = null;
            Message message = callToActionContextParams.A05;
            String str5 = message != null ? message.A1f : null;
            PlatformRefParams platformRefParams = callToAction.A09;
            if (platformRefParams != null) {
                String str6 = platformRefParams.A00;
                if (str6 != null && str6.length() != 0) {
                    str2 = str6;
                }
                String str7 = platformRefParams.A01;
                if (str7 != null && str7.length() != 0) {
                    str3 = str7;
                }
                String str8 = platformRefParams.A02;
                if (str8 != null && str8.length() != 0) {
                    str4 = str8;
                }
            }
            WebhookPlatformPostbackMetadata webhookPlatformPostbackMetadata = new WebhookPlatformPostbackMetadata(str, str2, str3, null, str4, str5, false, true);
            IgnoreForWebhookPlatformMetadata ignoreForWebhookPlatformMetadata = new IgnoreForWebhookPlatformMetadata();
            ignoreForWebhookPlatformMetadata.A00 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ImmutableMap immutableMapA03 = AbstractC126755xw.A03(webhookPlatformPostbackMetadata, ignoreForWebhookPlatformMetadata);
            A6P a6p = (A6P) this.A02.get();
            ThreadKey threadKey = callToActionContextParams.A06;
            String str9 = callToAction.A0I;
            C5QF c5qfA03 = A6P.A03(fbUserSession, threadKey, a6p);
            C5QF.A00(c5qfA03, str9);
            c5qfA03.A0L(immutableMapA03);
            Message messageA0g = AbstractC93734aB.A0g(c5qfA03);
            C5QQ c5qq = (C5QQ) C1C7.A04(fbUserSession, 49653);
            C5QV c5qv = C5QV.A17;
            this.A01.get();
            c5qq.A0P(c5qv, messageA0g, navigationTriggerA03, "MESSENGER_PLATFORM_POSTBACK", C35571gD.A00(fbUserSession));
        }
        this.A00.Cur(AnonymousClass001.A08("platform_postback_finished"));
        return true;
    }
}
