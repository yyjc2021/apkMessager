package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.model.PresenceItem;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.3u4 */
/* loaded from: classes3.dex */
public final class C83423u4 {
    public final C273418w A01 = C273518x.A00(67398);
    public final C273418w A00 = C273518x.A00(67399);

    /* JADX WARN: Removed duplicated region for block: B:65:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(FbUserSession fbUserSession, ImmutableList immutableList, Integer num, String str, Map map) {
        String str2;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(immutableList, 2);
        C4GG it = immutableList.iterator();
        C24750yX.A0C(it);
        long j = 0;
        long j2 = 0;
        boolean z = false;
        while (it.hasNext()) {
            PresenceItem presenceItem = (PresenceItem) it.next();
            if (!z) {
                Long l = presenceItem.A03;
                if (l != null) {
                    z = true;
                    if ((l.longValue() & 2147483648L) != 2147483648L) {
                        z = false;
                    }
                }
            }
            if (presenceItem.A07) {
                j++;
            } else if (presenceItem.A01 != -1) {
                j2++;
            }
        }
        map.put("activeUserInReceivedData", String.valueOf(j));
        map.put("inActiveUsersInReceivedData", String.valueOf(j2));
        C58162j1 c58162j1 = (C58162j1) this.A01.A00.get();
        String strA00 = AbstractC83433u5.A00(num);
        C1NF c1nf = (C1NF) AbstractC187008qz.A00();
        C1OD c1od = C1OD.A02;
        C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "msgr_presence_update");
        if (c62112rgA00.isSampled()) {
            c58162j1.A00.A00.get();
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313068019456559L)) {
                switch ((z ? C0RG.A15 : C0RG.A0u).intValue()) {
                    case 6:
                        str2 = "batch_received";
                        break;
                    case 7:
                        str2 = "realtime_update_received";
                        break;
                    default:
                        str2 = "add_cont_req";
                        break;
                }
                c62112rgA00.A7f("event_type", str2);
                c62112rgA00.A7f("client_request_id", str);
                c62112rgA00.A6Z("presence_data", map);
                c62112rgA00.A7f("gateway", AbstractC76803hP.A0I(strA00));
                c62112rgA00.Beo();
            }
        }
        if (num == C0RG.A01 || num == C0RG.A0C) {
            C273418w.A0G(this.A00);
            C62112rg c62112rgA002 = C1NF.A00((C1NF) AbstractC187008qz.A00(), c1od, "presence_bladerunner_migration_client");
            if (c62112rgA002.isSampled() && str != null && ((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36314996459775296L, false)) {
                c62112rgA002.A7f("event_id", str);
                c62112rgA002.A7f("experiment_cohort", strA00);
                c62112rgA002.A6X("active_counts", Long.valueOf(j));
                c62112rgA002.A6X("recently_active_counts", Long.valueOf(j2));
                c62112rgA002.A7f(TraceFieldType.AdhocEventName, "PRESENCE_UPDATE_RECEIVED");
                c62112rgA002.Beo();
            }
        }
    }
}
