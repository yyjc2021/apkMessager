package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.2j1 */
/* loaded from: classes2.dex */
public final class C58162j1 {
    public final C273418w A00 = C273318u.A00(67397);
    public final AtomicBoolean A03 = new AtomicBoolean(false);
    public final AtomicLong A02 = new AtomicLong(0);
    public final C273418w A01 = C273518x.A00(16604);

    public static final void A00(C58162j1 c58162j1, Boolean bool, Boolean bool2, Boolean bool3, Integer num, Integer num2, Integer num3, Long l, String str, boolean z) {
        String str2;
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "msgr_presence_update");
        if (c62112rgA00.isSampled()) {
            c58162j1.A00.A00.get();
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313068019522096L)) {
                switch (num.intValue()) {
                    case 0:
                        str2 = "MQTT_CONNECT";
                        break;
                    case 1:
                        str2 = "MQTT_DISCONNECT";
                        break;
                    case 2:
                        str2 = "APP_STATE_UPDATE";
                        break;
                    case 3:
                        str2 = "APP_STATE_UPDATE_TO_MQTT";
                        break;
                    case 4:
                        str2 = "SETTING_UPDATE";
                        break;
                    case 5:
                        str2 = "SETTING_UPDATE_TO_MQTT";
                        break;
                    case 6:
                        str2 = "BATCH_RECEIVED";
                        break;
                    case 7:
                        str2 = "REALTIME_UPDATE_RECEIVED";
                        break;
                    case 8:
                        str2 = "CONNECT_SENT";
                        break;
                    case 9:
                        str2 = "CONNECT_ACK";
                        break;
                    case 10:
                        str2 = "SESSION_UPDATE_SENT";
                        break;
                    default:
                        str2 = "DISCONNECT";
                        break;
                }
                c62112rgA00.A7f("event_type", str2);
                c62112rgA00.A6X("mqtt_session_id", l);
                c62112rgA00.A7f("client_request_id", str);
                c62112rgA00.A5N("is_foregrounded", bool);
                c62112rgA00.A5N("is_presence_enabled", bool2);
                c62112rgA00.A5N("is_co_presence_enabled", bool3);
                c62112rgA00.A5N("is_new_ls_presence_reporting", Boolean.valueOf(z));
                c62112rgA00.A7f("gateway", num3 != null ? 1 - num3.intValue() != 0 ? "mqtt" : "dgw" : null);
                c62112rgA00.A7f("trigger", num2 != null ? AbstractC53116Q2l.A00(num2) : null);
                c62112rgA00.Beo();
            }
        }
    }

    public final void A01(FbUserSession fbUserSession, Integer num, String str, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(num, 1);
        A00(this, null, null, null, C0RG.A02, num, null, null, str, z);
    }

    public final void A02(FbUserSession fbUserSession, boolean z) {
        String strA03;
        Integer num;
        boolean z2;
        C24750yX.A0G(fbUserSession, 0);
        if (this.A03.compareAndSet(!z, z)) {
            C08310Eq c08310EqA00 = C08310Eq.A00();
            if (z) {
                strA03 = c08310EqA00.A04(true);
                C24750yX.A0C(strA03);
                num = C0RG.A0C;
                z2 = true;
            } else {
                strA03 = c08310EqA00.A03(true);
                C24750yX.A0C(strA03);
                num = C0RG.A0C;
                z2 = false;
            }
            A00(this, z2, null, null, num, null, null, null, strA03, false);
        }
    }

    public final void A03(FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C08310Eq c08310EqA00 = C08310Eq.A00();
        String strA04 = z ? c08310EqA00.A04(false) : c08310EqA00.A03(false);
        if (strA04 == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        A00(this, Boolean.valueOf(z), null, null, C0RG.A0N, null, null, null, strA04, false);
    }

    public final void A04(FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C08310Eq c08310EqA00 = C08310Eq.A00();
        String strA04 = z ? c08310EqA00.A04(false) : c08310EqA00.A03(false);
        C24750yX.A0F(strA04);
        A00(this, Boolean.valueOf(z), null, null, C0RG.A0N, null, null, null, strA04, true);
    }

    public final void A05(FbUserSession fbUserSession, boolean z) {
        Integer num;
        String strValueOf;
        boolean zA0K;
        C24750yX.A0G(fbUserSession, 0);
        C08310Eq c08310EqA00 = C08310Eq.A00();
        if (z) {
            Long lA02 = c08310EqA00.A02(false);
            C24750yX.A0C(lA02);
            long jLongValue = lA02.longValue();
            num = C0RG.A0j;
            strValueOf = String.valueOf(jLongValue);
            zA0K = AnonymousClass001.A0K();
        } else {
            Long lA01 = c08310EqA00.A01();
            C24750yX.A0C(lA01);
            long jLongValue2 = lA01.longValue();
            num = C0RG.A0j;
            strValueOf = String.valueOf(jLongValue2);
            zA0K = false;
        }
        A00(this, null, zA0K, null, num, null, null, null, strValueOf, false);
    }

    public final void A06(FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C08310Eq c08310EqA00 = C08310Eq.A00();
        Long lA02 = z ? c08310EqA00.A02(false) : c08310EqA00.A01();
        C24750yX.A0F(lA02);
        A00(this, null, Boolean.valueOf(z), null, C0RG.A0j, null, null, null, String.valueOf(lA02.longValue()), true);
    }
}
