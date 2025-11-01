package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class DAF {
    public static final Map A00 = C05A.A0D(C18N.A17("copy_link", "COPY_LINK"), C18N.A17("share_to_page", "SHARE_TO_PAGE"), C18N.A17("message", "NATIVE_MESSAGING_APP"), C18N.A17("os_share", "NATIVE_SHARE_SHEET"), C18N.A17("qr_code", "QR_CODE"), C18N.A17("instagram", "SHARE_TO_INSTAGRAM"), C18N.A17(Property.SYMBOL_PLACEMENT_LINE, "SHARE_TO_LINE"), C18N.A17("share_to_story", "SHARE_TO_STORY"), C18N.A17("telegram", "SHARE_TO_TELEGRAM"), C18N.A17("whatsapp", "SHARE_TO_WHATSAPP"));

    public static final void A00(Context context, String str, String str2, boolean z) {
        Intent intentA08;
        if (str.length() != 0) {
            boolean zA04 = C0Nt.A04(context.getPackageManager(), str2);
            C271918d c271918dA00 = C271918d.A00(67683);
            if (zA04) {
                intentA08 = AnonymousClass001.A08("android.intent.action.SEND");
                intentA08.setType("text/plain");
                intentA08.putExtra("android.intent.extra.TEXT", str);
                intentA08.setPackage(str2);
                if (z) {
                    AbstractC10200Or.A08(context, intentA08);
                    return;
                }
            } else {
                intentA08 = C111455Kn.A01((C111455Kn) c271918dA00.get(), str2, null, null, null, false);
            }
            AbstractC10200Or.A0B(context, intentA08);
        }
    }

    public static final void A01(Pj8 pj8, FbUserSession fbUserSession, ThreadSummary threadSummary, String str, String str2) {
        C24750yX.A0G(fbUserSession, 0);
        if (A03(threadSummary)) {
            C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
            ThreadKey threadKey = threadSummary.A0i;
            c22724AqUA0a.A02(threadKey.A17() ? new CommunityMessagingLoggerModel(null, pj8, AbstractC22362AkN.A10(threadSummary), null, AbstractC22353AkE.A0x(threadKey), null, null, "direct_invite_sheet", str2, str, null, null) : new CommunityMessagingLoggerModel(null, pj8, C18O.A0g(threadKey), null, null, null, null, ECE.A00(147), str2, str, null, null));
        }
    }

    public static final void A02(FbUserSession fbUserSession, ThreadSummary threadSummary, String str, String str2) {
        C24750yX.A0G(fbUserSession, 0);
        if (A03(threadSummary)) {
            C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
            ThreadKey threadKey = threadSummary.A0i;
            c22724AqUA0a.A03(threadKey.A17() ? new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary), null, AbstractC22353AkE.A0x(threadKey), null, null, "direct_invite_sheet", str, str2, null, null) : new CommunityMessagingLoggerModel(null, null, C18O.A0g(threadKey), null, null, null, null, ECE.A00(147), str, str2, null, null));
        }
    }

    public static final boolean A03(ThreadSummary threadSummary) {
        if (threadSummary == null) {
            return false;
        }
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey.A17()) {
            return true;
        }
        return C1289065j.A01(AbstractC165617oR.A0j(threadKey), threadSummary.A06);
    }
}
