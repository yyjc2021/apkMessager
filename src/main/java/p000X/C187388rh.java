package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.unseencount.SecurityAlertsUnseenCountProvider;
import com.facebook.messaging.privacyframework.cmcd.messenger.plugins.cmcddbsource.cmcddbsource.CMCDDBSourceImplementation;
import com.facebook.messaging.quickpromotion.chatentity.plugins.usercontrol.usercontroldataload.UserControlDataLoad;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Map;
import java.util.Set;

/* renamed from: X.8rh */
/* loaded from: classes5.dex */
public final class C187388rh implements InterfaceC76223ei {

    /* renamed from: $t */
    public final int f496$t;
    public final Object A00;

    public C187388rh(Object obj, int i) {
        this.f496$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC76223ei
    public final void CXC(Set set) {
        C119785km c119785km;
        FbUserSession fbUserSession;
        switch (this.f496$t) {
            case 0:
                if (set.contains("avatars_info_values")) {
                    C141316jM c141316jM = (C141316jM) this.A00;
                    c141316jM.A00(new C186608qJ(c141316jM, 1));
                    return;
                }
                return;
            case 1:
                C24750yX.A0G(set, 0);
                if (set.contains("SecureMessageFetchUnreadPeerDeviceChangeAlert")) {
                    C119755kj c119755kj = (C119755kj) this.A00;
                    c119785km = c119755kj.A01;
                    fbUserSession = c119755kj.A00;
                    break;
                } else {
                    return;
                }
            case 2:
                C24750yX.A0G(set, 0);
                if (set.contains("SecureMessageFetchUnreadPeerDeviceChangeAlert")) {
                    SecurityAlertsUnseenCountProvider securityAlertsUnseenCountProvider = (SecurityAlertsUnseenCountProvider) this.A00;
                    c119785km = (C119785km) C273418w.A0D(securityAlertsUnseenCountProvider.A06);
                    fbUserSession = securityAlertsUnseenCountProvider.A03;
                    break;
                } else {
                    return;
                }
            case 3:
                if (set.contains("in_thread_banners_list") || set.contains("gcu_countdown_banner") || set.contains("top_banners_list")) {
                    C173998Ak c173998Ak = (C173998Ak) this.A00;
                    if (c173998Ak.A06.isEmpty()) {
                        return;
                    }
                    C173998Ak.A00(c173998Ak);
                    return;
                }
                return;
            case 4:
                if (set.contains("story_settings_by_owner_id")) {
                    C131226Fj c131226Fj = (C131226Fj) this.A00;
                    if (c131226Fj.A01 != null) {
                        c131226Fj.A00();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                C5OK c5ok = (C5OK) this.A00;
                boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317174012129383L);
                if (set.contains("typing_indicator_list_by_client_thread")) {
                    C5OK.A00(c5ok);
                    return;
                } else {
                    if (zAc4 && set.contains("typing_indicator_list_by_thread")) {
                        C5OK.A01(c5ok);
                        return;
                    }
                    return;
                }
            case 6:
                CMCDDBSourceImplementation cMCDDBSourceImplementation = (CMCDDBSourceImplementation) this.A00;
                if (((C1LO) C273418w.A0D(cMCDDBSourceImplementation.A02)).A05 && set.contains(C18M.A00(1946))) {
                    ((C37771kB) AbstractC29061Hl.A06(cMCDDBSourceImplementation.A01, 98354)).A04(cMCDDBSourceImplementation.A05, 4, cMCDDBSourceImplementation.A03.A0x());
                    return;
                }
                return;
            default:
                if (set.contains("chat_entity_user_control_by_message_id")) {
                    UserControlDataLoad userControlDataLoad = (UserControlDataLoad) this.A00;
                    C479629e c479629e = (C479629e) C273418w.A0D(userControlDataLoad.A02);
                    String str = userControlDataLoad.A08;
                    if (str == null) {
                        C24750yX.A0O("mostRecentMessageId");
                        throw C0RU.createAndThrow();
                    }
                    c479629e.A02(userControlDataLoad.A07, str);
                    return;
                }
                return;
        }
        c119785km.A00(fbUserSession);
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
