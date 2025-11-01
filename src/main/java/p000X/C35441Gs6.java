package p000X;

import android.os.Bundle;
import android.text.Spannable;
import android.text.style.URLSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.LinkShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.TextShareIntentModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gs6 */
/* loaded from: classes7.dex */
public final class C35441Gs6 implements InterfaceC36309HNk {
    public static final NavigationTrigger A01 = NavigationTrigger.A03("browser_share");
    public final C177588Vv A00 = (C177588Vv) C272118f.A01(66526);

    @Override // p000X.InterfaceC36309HNk
    public BroadcastFlowIntentModel AIP(Bundle bundle, FbUserSession fbUserSession) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, bundle);
        String string = bundle.getString("share_link_url");
        if (string == null || string.length() == 0) {
            String string2 = bundle.getString("android.intent.extra.TEXT");
            if (string2 == null || string2.length() == 0) {
                return null;
            }
            Spannable spannableA05 = ECH.A05(string2);
            if (!C8Vw.A00(spannableA05, null, null, null, zA0Q ? 1 : 0)) {
                return null;
            }
            URLSpan uRLSpan = ((URLSpan[]) spannableA05.getSpans(0, spannableA05.length(), URLSpan.class))[0];
            String str = !string2.equals(uRLSpan.getURL()) ? string2 : "";
            EnumC32463FLf enumC32463FLfA00 = AbstractC34268GFr.A00(bundle);
            String url = uRLSpan.getURL();
            return (url == null || url.length() == 0 || str.length() != 0) ? new TextShareIntentModel(AbstractC34291GGt.A00(bundle, A01), enumC32463FLfA00, string2) : new LinkShareIntentModel(AbstractC34291GGt.A00(bundle, A01), enumC32463FLfA00, url);
        }
        NavigationTrigger navigationTriggerA06 = ECL.A06(bundle, AbstractC34291GGt.A00(bundle, A01));
        FLY flyA00 = AbstractC33350Fo5.A00(bundle.getString("attribution_id_v2"));
        String string3 = bundle.getString(AbstractC76793hO.A00(657));
        EnumC32463FLf enumC32463FLfA002 = bundle.getString(AbstractC76793hO.A00(10)) != null ? EnumC32463FLf.A06 : AbstractC34268GFr.A00(bundle);
        String str2 = flyA00.shareType;
        C24750yX.A0G(enumC32463FLfA002, 4);
        LinkShareIntentModel linkShareIntentModel = new LinkShareIntentModel();
        linkShareIntentModel.A04 = string;
        linkShareIntentModel.A02 = string3;
        linkShareIntentModel.A00 = navigationTriggerA06;
        linkShareIntentModel.A01 = enumC32463FLfA002;
        linkShareIntentModel.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return linkShareIntentModel;
    }
}
