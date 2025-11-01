package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.6wS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148696wS {
    public String A00(Context context, FbUserSession fbUserSession, C51R c51r, InterfaceC164647mX interfaceC164647mX) {
        EnumC28021Bz enumC28021Bz;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(interfaceC164647mX, 2);
        if (c51r == C51R.A6d) {
            return "messenger_inbox:meta_ai_invocation";
        }
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315739503339775L) && c51r != null) {
            AbstractC272018e.A05(83293);
            String strA00 = C152377Au.A00(c51r);
            if (strA00 != null) {
                return strA00;
            }
        }
        if ((interfaceC164647mX instanceof C5W2) && ((C5W2) interfaceC164647mX).A01 != null) {
            return "external_from_inbox_of_composer";
        }
        if (AbstractC31971Xk.A00(context)) {
            enumC28021Bz = EnumC28021Bz.A0Y;
        } else {
            if (!AbstractC40721qH.A00(context)) {
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
                C28061Ce c28061CeA03 = C28061Ce.A01.A03(C1DM.A7c, ((FbUserSessionImpl) fbUserSession).A00);
                String strBGH = fbSharedPreferences.BGH(c28061CeA03);
                if (strBGH == null || strBGH.length() == 0) {
                    return "MESSENGER_INBOX_IN_THREAD";
                }
                C48c c48cEdit = fbSharedPreferences.edit();
                c48cEdit.Co4(c28061CeA03);
                c48cEdit.commit();
                return strBGH.equals(EnumC28021Bz.A2V.toString()) ? "MESSENGER_INBOX" : strBGH;
            }
            enumC28021Bz = EnumC28021Bz.A0T;
        }
        return enumC28021Bz.toString();
    }
}
