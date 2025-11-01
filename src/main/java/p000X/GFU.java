package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* loaded from: classes7.dex */
public final class GFU {
    public static final void A00(Context context, EnumC52224Pgn enumC52224Pgn, FbUserSession fbUserSession, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i) {
        C24750yX.A0I(fbUserSession, context);
        C45611zV c45611zVA0f = AbstractC22358AkJ.A0f();
        if (c45611zVA0f.A0I() || !c45611zVA0f.A0J(context, fbUserSession)) {
            if (!C18P.A1O()) {
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(C33651cP.A1D, str, str2, Integer.valueOf(i), Uri.encode(str3), str4, ((FbUserSessionImpl) fbUserSession).A00, num.intValue() != 0 ? "message" : "channel", str5, str6, Uri.encode(str7), str8, String.valueOf(enumC52224Pgn), Uri.encode(str9));
                C24750yX.A0C(strLocaleSafe);
                Integer num2 = C0RG.A06;
                try {
                    Uri uriA04 = C0C4.A04(strLocaleSafe);
                    if (uriA04 != null) {
                        c45611zVA0f.A0E(context, uriA04, null, fbUserSession, num2);
                        return;
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            String strBGD = mobileConfigUnsafeContext.BGD(36875803226800760L);
            C24750yX.A0C(strBGD);
            String strBGD2 = mobileConfigUnsafeContext.BGD(36875803226866297L);
            C24750yX.A0C(strBGD2);
            String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe(C33651cP.A1D, str, str2, Integer.valueOf(i), Uri.encode(str3), str4, strBGD2, num.intValue() != 0 ? "message" : "channel", str5, str6, Uri.encode(str7), str8, String.valueOf(enumC52224Pgn), Uri.encode(str9));
            C24750yX.A0C(strLocaleSafe2);
            Integer num3 = C0RG.A06;
            try {
                Uri uriA042 = C0C4.A04(strLocaleSafe2);
                if (uriA042 != null) {
                    c45611zVA0f.A0G(context, uriA042, fbUserSession, num3, strBGD);
                    return;
                }
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
    }
}
