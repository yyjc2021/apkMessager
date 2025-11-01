package p000X;

/* renamed from: X.EKu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC30387EKu {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Integer A00(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        if (str != null) {
            switch (str.hashCode()) {
                case -2037861481:
                    if (str.equals("FETCH_MESSAGE_IMAGE_ACTION")) {
                        return C0RG.A04;
                    }
                    break;
                case -1999701223:
                    if (str.equals("FETCH_GROUPS")) {
                        return C0RG.A1O;
                    }
                    break;
                case -1582098194:
                    str2 = "incoming_message";
                    if (str.equals(str2)) {
                        return C0RG.A0D;
                    }
                    break;
                case -1559967952:
                    str3 = "com.facebook.stella.ipc.instagram.ACTION_CALL_ENGINE_STATE";
                    if (str.equals(str3)) {
                        return C0RG.A0C;
                    }
                    break;
                case -1551326476:
                    str4 = "com.facebook.stella.ipc.messenger.ACTION_REVOKE_MESSAGE";
                    if (str.equals(str4)) {
                        return C0RG.A0P;
                    }
                    break;
                case -1549350201:
                    if (str.equals("com.facebook.stella.ipc.messenger.ACTION_GROUP_THREADS_CHANGE_EVENT")) {
                        return C0RG.A09;
                    }
                    break;
                case -1273282485:
                    if (str.equals("SEARCH_MESSAGE_OVER_PSI_ACTION")) {
                        return C0RG.A0l;
                    }
                    break;
                case -1249772606:
                    str5 = "opt_out";
                    if (str.equals(str5)) {
                        return C0RG.A0L;
                    }
                    break;
                case -1211783387:
                    if (str.equals("SEND_MESSAGE_ACTION")) {
                        return C0RG.A0Q;
                    }
                    break;
                case -1031987972:
                    if (str.equals("MARK_THREAD_READ_ACTION")) {
                        return C0RG.A0H;
                    }
                    break;
                case -888945261:
                    str5 = "OPT_OUT_ACTION";
                    if (str.equals(str5)) {
                    }
                    break;
                case -814812433:
                    str3 = "com.facebook.stella.ipc.messenger.ACTION_CALL_ENGINE_STATE";
                    if (str.equals(str3)) {
                    }
                    break;
                case -747763178:
                    str6 = "com.facebook.stella.ipc.messenger.ACTION_CALL_STATE";
                    if (str.equals(str6)) {
                        return C0RG.A0N;
                    }
                    break;
                case -683996235:
                    str7 = "log_call_event_data";
                    if (str.equals(str7)) {
                        return C0RG.A0G;
                    }
                    break;
                case -615377759:
                    if (str.equals("FETCH_LOGS_ACTION")) {
                        return C0RG.A02;
                    }
                    break;
                case -515411495:
                    if (str.equals("GET_CALL_HISTORY_ACTION")) {
                        return C0RG.A06;
                    }
                    break;
                case -304269513:
                    if (str.equals("CALL_ACTION")) {
                        return C0RG.A0W;
                    }
                    break;
                case -274517184:
                    if (str.equals("STOP_SHARING_LOCATION_ACTION")) {
                        return C0RG.A0n;
                    }
                    break;
                case -137035184:
                    str8 = "com.facebook.stella.ipc.messenger.ACTION_CONTACT_CHANGE_EVENT";
                    if (str.equals(str8)) {
                        return C0RG.A0j;
                    }
                    break;
                case -133906216:
                    str5 = "authorization_revoked";
                    if (str.equals(str5)) {
                    }
                    break;
                case -120878971:
                    if (str.equals("LOAD_MESSAGES")) {
                        return C0RG.A0E;
                    }
                    break;
                case -101944730:
                    str4 = "message_revoked";
                    if (str.equals(str4)) {
                    }
                    break;
                case 72487100:
                    if (str.equals("FETCH_MESSAGE_AUDIO_ACTION")) {
                        return C0RG.A03;
                    }
                    break;
                case 197090608:
                    if (str.equals("LOAD_THREADS")) {
                        return C0RG.A0F;
                    }
                    break;
                case 214200535:
                    if (str.equals("CHECK_STATE_FOR_ENABLE_STELLA_ACTION")) {
                        return C0RG.A0Y;
                    }
                    break;
                case 231616915:
                    if (str.equals("STELLA_OPT_IN_OUT_ACTION")) {
                        return C0RG.A0K;
                    }
                    break;
                case 329451507:
                    if (str.equals("share_stories")) {
                        return C0RG.A0S;
                    }
                    break;
                case 365956412:
                    if (str.equals("GET_CALL_STATE_ACTION")) {
                        return C0RG.A07;
                    }
                    break;
                case 399258430:
                    if (str.equals("FETCH_UNREAD_MESSAGES_ACTION")) {
                        return C0RG.A05;
                    }
                    break;
                case 446971776:
                    if (str.equals("START_SHARING_LOCATION_ACTION")) {
                        return C0RG.A0m;
                    }
                    break;
                case 481649001:
                    if (str.equals("igd_message_sent")) {
                        return C0RG.A0g;
                    }
                    break;
                case 682479438:
                    str4 = "revoke_message";
                    if (str.equals(str4)) {
                    }
                    break;
                case 733774521:
                    if (str.equals("device_connection_state")) {
                        return C0RG.A0f;
                    }
                    break;
                case 760111539:
                    str9 = "END_CALL_ACTION";
                    if (str.equals(str9)) {
                        return C0RG.A0u;
                    }
                    break;
                case 856685307:
                    str6 = "call_state_updates";
                    if (str.equals(str6)) {
                    }
                    break;
                case 865465166:
                    if (str.equals("DECLINE_CALL_ACTION")) {
                        return C0RG.A15;
                    }
                    break;
                case 942742582:
                    if (str.equals("ANSWER_CALL_ACTION")) {
                        return C0RG.A00;
                    }
                    break;
                case 947358635:
                    str8 = "contact_updates";
                    if (str.equals(str8)) {
                    }
                    break;
                case 1076397649:
                    if (str.equals("com.facebook.stella.ipc.messenger.ACTION_INCOMING_CALL")) {
                        return C0RG.A0B;
                    }
                    break;
                case 1142886164:
                    str2 = "com.facebook.stella.ipc.messenger.ACTION_INCOMING_MESSAGE";
                    if (str.equals(str2)) {
                    }
                    break;
                case 1266685440:
                    str7 = "LOG_CALL_EVENT_DATA_ACTION";
                    if (str.equals(str7)) {
                    }
                    break;
                case 1358643288:
                    if (str.equals("FETCH_CONTACTS")) {
                        return C0RG.A1G;
                    }
                    break;
                case 1830059237:
                    str6 = "call_state_changed";
                    if (str.equals(str6)) {
                    }
                    break;
                case 1900621316:
                    str4 = "revoke_notification";
                    if (str.equals(str4)) {
                    }
                    break;
                case 1918101913:
                    str9 = "call_ended";
                    if (str.equals(str9)) {
                    }
                    break;
                case 1966489759:
                    if (str.equals("CALL_ENGINE_DISPATCH_ACTION")) {
                        return C0RG.A01;
                    }
                    break;
                case 1982916708:
                    str2 = "incoming_notification";
                    if (str.equals(str2)) {
                    }
                    break;
                case 2050355068:
                    if (str.equals("com.facebook.stella.ipc.messenger.ACTION_MISSED_CALL")) {
                        return C0RG.A0J;
                    }
                    break;
            }
        }
        C18960nH.A0F("IpcQplConsts", AbstractC10760Rg.A0Z("Unhandled action: ", str));
        return C0RG.A0a;
    }
}
