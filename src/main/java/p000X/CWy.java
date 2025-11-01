package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class CWy {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;

    /* JADX WARN: Removed duplicated region for block: B:95:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Context context, View view, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, CommunityChannelPrivacyType communityChannelPrivacyType, ThreadKey threadKey, Long l, String str, String str2, String str3, String str4) {
        CLR clr;
        String str5;
        InterfaceC76673fl interfaceC76673fl = this.A01.A00.A00;
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl, fbUserSession, 67855);
        if (communityChannelPrivacyType == CommunityChannelPrivacyType.BROADCAST || l == null || !((C52712Wn) c29931Lm.get()).A00(18, l.longValue())) {
            if (C24750yX.areEqual(str3, "community_settings")) {
                ((InputMethodManager) C273418w.A0D(this.A02)).hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
                ((Activity) context).finish();
                ((C1289265n) C273418w.A0D(this.A03)).A05(threadKey, null, EnumC28021Bz.A0a, "CM channel creation");
                return;
            } else {
                ((C1289265n) C273418w.A0D(this.A03)).A05(threadKey, null, EnumC28021Bz.A0a, "CM channel creation");
                if (interfaceC875145m.Baj()) {
                    ((InputMethodManager) C273418w.A0D(this.A02)).hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
                    interfaceC875145m.Coh(str);
                    return;
                }
                return;
            }
        }
        InterfaceC76673fl interfaceC76673fl2 = this.A01.A00.A00;
        ((C22724AqU) AbstractC272018e.A09(interfaceC76673fl2, 83048)).A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(l), str2, null, null, "create_chat_button", "chat_creation_sheet", "direct_invite_chat_sheet_rendered", str3, null, communityChannelPrivacyType != null ? C18O.A0x("privacy", communityChannelPrivacyType.toString()) : null));
        if (interfaceC875145m.Baj()) {
            ((InputMethodManager) C273418w.A0D(this.A02)).hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
            interfaceC875145m.Coh(str);
        }
        EBI ebi = (EBI) AbstractC272018e.A09(interfaceC76673fl2, 81953);
        String strValueOf = String.valueOf(l);
        C24750yX.A0G(strValueOf, 2);
        String strA0i = C18P.A0i();
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(((C28079DKz) ebi).A00);
        String str6 = str3 == null ? "channel_list" : str3;
        Pj8 pj8 = Pj8.A0u;
        DAA.A01(context, pj8, fbUserSession, threadKey, strValueOf, str2, strA0i, str6, "chat_creation_sheet", "invite_button", "render_direct_invite_sheet");
        c0m4A0I.get();
        if (str3 == null) {
            clr = CLR.A0D;
        } else {
            int iHashCode = str3.hashCode();
            if (iHashCode == -1613155401) {
                str5 = "first_chat_creation_sheet";
            } else if (iHashCode == 1544344914) {
                str5 = "community_creation_sheet_guided";
            } else if (iHashCode == 1935643577 && str3.equals("community_settings")) {
                clr = CLR.A0C;
            }
            if (str3.equals(str5)) {
                clr = CLR.A05;
            }
        }
        DAA.A02(pj8, fbUserSession, interfaceC875145m, clr, threadKey, str2, strA0i, str4, null);
    }
}
