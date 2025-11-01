package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.BrowserLiteFullScreenMainProcessActivity;
import com.facebook.browser.lite.BrowserLiteInMainProcessActivity;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import java.util.Iterator;

/* renamed from: X.Ezz */
/* loaded from: classes7.dex */
public final class C32156Ezz extends AbstractC32952Ffu {
    public C1CI A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public GLN A06;
    public C32698FYf A07;
    public C93784aG A08;

    public static final void A00(Context context, Intent intent, Uri uri, FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, C32156Ezz c32156Ezz) {
        C273418w.A0G(c32156Ezz.A02);
        MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParamA00 = GEU.A00(fbUserSession, callToActionContextParams);
        ThreadKey threadKey = callToActionContextParams.A06;
        String str = (c32156Ezz.A01(fbUserSession, threadKey) || C273418w.A0D(c32156Ezz.A05) == C02P.A0X) ? callToActionContextParams.A0F : (String) AbstractC93744aC.A0g(uri.getPathSegments(), 0);
        EnumC32459FLb enumC32459FLb = callToActionContextParams.A03;
        boolean zA01 = c32156Ezz.A01(fbUserSession, threadKey);
        boolean zA1W = C18O.A1W(C273418w.A0D(c32156Ezz.A05), C02P.A0X);
        if (str != null && (zA01 || zA1W)) {
            C32698FYf c32698FYf = c32156Ezz.A07;
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "element_id");
            if (enumC32459FLb != null) {
                C06T.A00(c06tA0Q, enumC32459FLb.dbValue, AbstractC93724aA.A00(132));
            }
            C30644EZe c30644EZe = new C30644EZe();
            GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c30644EZe).A00, "inputs");
            EnumC32464FLg enumC32464FLg = EnumC32464FLg.A02;
            ECH.A0d(c32698FYf.A03).A08(new C30616EWi(c32698FYf, enumC32464FLg, 4), AbstractC10760Rg.A0k(enumC32464FLg.taskKey, "_interaction_", str), new HGI(2, fbUserSession, c30644EZe, c32698FYf));
            if (!zA1W) {
                C1080155h c1080155h = (C1080155h) AbstractC165617oR.A0m(c32156Ezz.A01, fbUserSession, 100859);
                EnumC1080255i enumC1080255i = enumC32464FLg.badgingType;
                C24750yX.A0G(enumC1080255i, 0);
                Iterator it = C273418w.A0B(c1080155h.A01).AvC(C1080155h.A00(c1080155h.A00, enumC1080255i, C0RG.A01)).iterator();
                while (it.hasNext()) {
                    AbstractC22359AkK.A1Q(C273418w.A0A(c1080155h.A01), (C28051Cd) it.next());
                }
            }
        }
        GTB gtb = (GTB) C273418w.A0D(c32156Ezz.A03);
        boolean z = intent.getComponent() != null && (BrowserLiteInMainProcessActivity.class.getName().equals(intent.getComponent().getClassName()) || BrowserLiteFullScreenMainProcessActivity.class.getName().equals(intent.getComponent().getClassName()));
        if (intent.getComponent() == null || !z) {
            C18N.A0I(gtb.A07).DBR("MessengerBrowserLauncher", AbstractC10760Rg.A0Z("Intent is not valid: ", intent.getComponent() == null ? "Intent component is null." : intent.getComponent().getClassName()));
        } else {
            GTB.A03(null, context, intent, intent.getData(), fbUserSession, gtb, null, messengerInAppBrowserLaunchParamA00, null, GTB.A08(fbUserSession, messengerInAppBrowserLaunchParamA00));
        }
    }

    private final boolean A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        User userA0f;
        return threadKey != null && ThreadKey.A0q(threadKey) && (userA0f = ECI.A0f((C48332Ba) AbstractC165617oR.A0m(this.A01, fbUserSession, 65744), AbstractC93734aB.A15(threadKey))) != null && userA0f.A0D();
    }
}
