package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes7.dex */
public final class GRg {
    public final C273418w A01 = AbstractC93734aB.A0X();
    public final C273418w A00 = C18N.A0L();

    /* JADX WARN: Removed duplicated region for block: B:28:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(EnumC32498FMq enumC32498FMq, C62112rg c62112rg, String str) {
        FOG fog;
        c62112rg.A7f(TraceFieldType.RequestID, str);
        c62112rg.A5q(FNX.MESSENGER_SETTINGS_PAGE, "entry_point");
        if (enumC32498FMq != null) {
            switch (enumC32498FMq.ordinal()) {
                case 1:
                    fog = FOG.FULL_ACCESS;
                    break;
                case 2:
                    fog = FOG.GUARDIAN_MODIFY_PENDING_REQUEST;
                    break;
                case 3:
                    fog = FOG.GUARDIAN_MODIFY_RESTRICTED;
                    break;
                case 4:
                    fog = FOG.GUARDIAN_VIEW_ONLY;
                    break;
                case 5:
                    fog = FOG.NO_ACCESS;
                    break;
                case 6:
                    fog = FOG.TEEN_MODIFY_RESTRICTED;
                    break;
                case 7:
                    fog = FOG.TEEN_MODIFY_RESTRICTED_NEED_GS;
                    break;
                case 8:
                    fog = FOG.TEEN_MODIFY_RESTRICTED_NEED_GS_PENDING_PARENT_ACCEPT_INVITE;
                    break;
                case 9:
                    fog = FOG.TEEN_MODIFY_RESTRICTED_NEED_GS_PENDING_TEEN_ACCEPT_INVITE;
                    break;
                case 10:
                    fog = FOG.TEEN_VIEW_ONLY_BLOCKED_BY_GUARDIAN_MODIFICATION;
                    break;
                case 11:
                    fog = FOG.TEEN_VIEW_ONLY_IN_COOLDOWN;
                    break;
                case 12:
                    fog = FOG.TEEN_VIEW_ONLY_PENDING_REQUEST;
                    break;
                case 13:
                    fog = FOG.TIME_CONTROLS_CONSOLIDATION;
                    break;
                default:
                    fog = null;
                    break;
            }
        }
        c62112rg.A5q(fog, "teen_setting_access");
        c62112rg.Beo();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(AnonymousClass088 anonymousClass088, C62112rg c62112rg, String str) {
        FO2 fo2;
        c62112rg.A5q(anonymousClass088, "event_type");
        switch (str.hashCode()) {
            case -622385630:
                if (!str.equals("FB_HAS_PHONE_NUMBER")) {
                    fo2 = FO2.UNSET;
                    break;
                } else {
                    fo2 = FO2.MESSENGER_NIDO_MESSAGE_REACHABILITY_PEOPLE_WITH_PHONE_NUMBER_SCREEN;
                    break;
                }
            case 161374330:
                if (str.equals("FB_FRIENDS_OF_FRIENDS")) {
                    fo2 = FO2.MESSENGER_NIDO_MESSAGE_REACHABILITY_FRIENDS_OF_FRIENDS_SCREEN;
                    break;
                }
                break;
            case 1027977726:
                if (str.equals("STORY_PRIVACY")) {
                    fo2 = FO2.MESSENGER_NIDO_STORY_CONTROL_SCREEN;
                    break;
                }
                break;
            case 2143567942:
                if (str.equals("FB_OTHERS")) {
                    fo2 = FO2.MESSENGER_NIDO_MESSAGE_REACHABILITY_OTHERS_SCREEN;
                    break;
                }
                break;
        }
        c62112rg.A5q(fo2, "current_module");
    }

    public static final boolean A02(GRg gRg, String str) {
        return C273418w.A0B(gRg.A00).Ac7(AbstractC93744aC.A0N(C28061Ce.A01, AbstractC28041Cc.A0A, "has_nido_functionality", str), false);
    }

    public final void A03(EnumC32498FMq enumC32498FMq, FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        if (A02(this, ((FbUserSessionImpl) fbUserSession).A02)) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), "msgr_teen_accounts_settings_client_events");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A5q(FO3.SETTING_IMPRESSION, TraceFieldType.AdhocEventName);
                A01(EnumC32515FNr.MSGR_NIDO_SETTINGS_IMPRESSION, c62112rgA0A, str);
                A00(enumC32498FMq, c62112rgA0A, "");
            }
        }
    }

    public final void A04(EnumC32498FMq enumC32498FMq, FbUserSession fbUserSession, String str, String str2) {
        C24750yX.A0G(fbUserSession, 0);
        if (A02(this, ((FbUserSessionImpl) fbUserSession).A02)) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), "msgr_teen_accounts_settings_client_events");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A5q(FO3.CHANGE_ATTEMPT, TraceFieldType.AdhocEventName);
                A01(EnumC32515FNr.MSGR_NIDO_SETTINGS_CLICK, c62112rgA0A, str);
                A00(enumC32498FMq, c62112rgA0A, str2);
            }
        }
    }

    public final void A05(EnumC32498FMq enumC32498FMq, String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), "msgr_teen_accounts_settings_client_events");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(FO3.BANNER_CLICK, TraceFieldType.AdhocEventName);
            A01(EnumC32515FNr.MSGR_NIDO_SETTINGS_CHANGE, c62112rgA0A, str);
            A00(enumC32498FMq, c62112rgA0A, str2);
        }
    }

    public final void A06(EnumC32498FMq enumC32498FMq, String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), "msgr_teen_accounts_settings_client_events");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(FO3.BANNER_IMPRESSION, TraceFieldType.AdhocEventName);
            A01(EnumC32515FNr.MSGR_NIDO_SETTINGS_IMPRESSION, c62112rgA0A, str);
            A00(enumC32498FMq, c62112rgA0A, str2);
        }
    }
}
