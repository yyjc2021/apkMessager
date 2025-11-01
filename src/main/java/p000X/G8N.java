package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G8N {
    public C0M4 A00;

    public static final G8N A00() {
        G8N g8n = new G8N();
        g8n.A00 = C271918d.A00(98361);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return g8n;
    }

    public void A01(Context context, FbUserSession fbUserSession, String str, String str2, String str3) {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(AbstractC22351AkC.A00(549), str);
        try {
            Uri uriA04 = C0C4.A04((((C45611zV) this.A00.get()).A0I() && C18N.A1X(C1CO.A08(), 36318879110281922L)) ? StringFormatUtil.formatStrLocaleSafe(C33651cP.A0x, str) : StringFormatUtil.formatStrLocaleSafe("fbinternal://profile_about?profileID=%s&viewerID=%s&sessionID=%s&entryPoint=%s&isInViewAsMode=%s", str, str2, str3, "messenger_contextual_profile", ConstantsKt.CAMERA_ID_FRONT));
            if (uriA04 != null) {
                C45611zV c45611zV = (C45611zV) this.A00.get();
                Integer num = C0RG.A0A;
                Uri uriA042 = null;
                try {
                    uriA042 = C0C4.A04(strLocaleSafe);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                c45611zV.A0C(context, uriA04, uriA042, fbUserSession, num);
            }
        } catch (SecurityException | UnsupportedOperationException unused2) {
        }
    }
}
