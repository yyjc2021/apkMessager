package p000X;

import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedLatencyLogger;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gio, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34996Gio implements HRB {
    public Map A00;
    public final /* synthetic */ CreateGroupAggregatedLatencyLogger A01;

    public C34996Gio(CreateGroupAggregatedLatencyLogger createGroupAggregatedLatencyLogger) {
        this.A01 = createGroupAggregatedLatencyLogger;
    }

    @Override // p000X.HRB
    public void A6W(Serializable serializable, String str, StringBuilder sb) {
        C24750yX.A0I(str, serializable);
        CreateGroupAggregatedLatencyLogger.LatencyInfo latencyInfo = (CreateGroupAggregatedLatencyLogger.LatencyInfo) serializable;
        if (sb.length() > 0) {
            sb.append(',');
        }
        sb.append(str);
        sb.append('=');
        sb.append(latencyInfo.creationType);
        sb.append(':');
        sb.append(latencyInfo.sameMqttConnection ? 1 : 0);
        sb.append(':');
        long j = latencyInfo.appStartMs;
        long j2 = latencyInfo.startMs;
        sb.append((j == -1 || j2 == -1) ? -1L : j - j2);
        sb.append(':');
        long j3 = latencyInfo.preRequestMs;
        sb.append((j3 == -1 || j2 == -1) ? -1L : j3 - j2);
        sb.append(':');
        long j4 = latencyInfo.requestPublishedMs;
        sb.append((j4 == -1 || j3 == -1) ? -1L : j4 - j3);
        sb.append(':');
        long j5 = latencyInfo.requestPubAckMs;
        sb.append((j5 == -1 || j3 == -1) ? -1L : j5 - j3);
        sb.append(':');
        long j6 = latencyInfo.requestResponseMs;
        sb.append((j6 == -1 || j3 == -1) ? -1L : j6 - j3);
        sb.append(':');
        long j7 = latencyInfo.webSuccessMs;
        sb.append((j7 == -1 || j2 == -1) ? -1L : j7 - j2);
        sb.append(':');
        long j8 = latencyInfo.appSuccessMs;
        sb.append((j8 == -1 || j2 == -1) ? -1L : j8 - j2);
        sb.append(':');
        long j9 = latencyInfo.uiSuccessMs;
        sb.append((j9 == -1 || j2 == -1) ? -1L : j9 - j2);
    }

    @Override // p000X.HRB
    public String Amv() {
        return "create_group_latency";
    }

    @Override // p000X.HRB
    public Map AxH() {
        return this.A00;
    }

    @Override // p000X.HRB
    public int Ay0() {
        return 20;
    }

    @Override // p000X.HRB
    public C28051Cd B6p() {
        return C18O.A0K(C1DM.A2X, "create_group_latency_serialized");
    }

    @Override // p000X.HRB
    public long BJn(Serializable serializable) {
        C24750yX.A0G(serializable, 0);
        return ((CreateGroupAggregatedLatencyLogger.LatencyInfo) serializable).startMqttConnectionMs;
    }

    @Override // p000X.HRB
    public boolean BXb(Serializable serializable) {
        C24750yX.A0G(serializable, 0);
        return ((CreateGroupAggregatedLatencyLogger.LatencyInfo) serializable).appSuccessMs != -1;
    }

    @Override // p000X.HRB
    public void BzJ() {
        C273418w.A06(this.A01.A01).DBI("create_group_latency_data_changed_failed", "Failed to updated aggregated reliability data");
    }

    @Override // p000X.HRB
    public void C00(Exception exc) {
        C273418w.A06(this.A01.A01).softReport("create_group_latency_deserialization_failed", exc);
    }

    @Override // p000X.HRB
    public void CJi() {
        C273418w.A06(this.A01.A01).DBI("create_group_latency_periodic_check_failed", "Failed to check for stale data");
    }

    @Override // p000X.HRB
    public void CTX(IOException iOException) {
        C273418w.A06(this.A01.A01).softReport("create_group_latency_serialization_failed", iOException);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:106:0x020f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.HRB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Cqf(Object obj, Object obj2) {
        boolean z;
        C0NH c0nhA06;
        String strA0Z;
        String str;
        CreateGroupAggregatedLatencyLogger.LatencyInfo latencyInfo;
        String str2;
        FX5 fx5 = (FX5) obj2;
        switch (((FL8) obj).ordinal()) {
            case 0:
                String str3 = fx5.A01;
                Map map = this.A00;
                if (map == null || !map.containsKey(str3)) {
                    CreateGroupAggregatedLatencyLogger createGroupAggregatedLatencyLogger = this.A01;
                    long jNow = createGroupAggregatedLatencyLogger.A00.now();
                    long jA00 = C273418w.A00(createGroupAggregatedLatencyLogger.A02);
                    CreateGroupAggregatedLatencyLogger.LatencyInfo latencyInfo2 = new CreateGroupAggregatedLatencyLogger.LatencyInfo();
                    latencyInfo2.startMs = jNow;
                    latencyInfo2.startMqttConnectionMs = jA00;
                    latencyInfo2.sameMqttConnection = true;
                    latencyInfo2.creationType = "u";
                    latencyInfo2.appStartMs = -1L;
                    latencyInfo2.preRequestMs = -1L;
                    latencyInfo2.requestPublishedMs = -1L;
                    latencyInfo2.requestPubAckMs = -1L;
                    latencyInfo2.requestResponseMs = -1L;
                    latencyInfo2.webSuccessMs = -1L;
                    latencyInfo2.appSuccessMs = -1L;
                    latencyInfo2.uiSuccessMs = -1L;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Map map2 = this.A00;
                    if (map2 == null) {
                        return true;
                    }
                    map2.put(str3, latencyInfo2);
                    return true;
                }
                return false;
            case 1:
                String str4 = fx5.A01;
                boolean z2 = fx5.A02;
                Serializable serializableA18 = ECK.A18(str4, this.A00);
                CreateGroupAggregatedLatencyLogger.LatencyInfo latencyInfo3 = serializableA18 instanceof CreateGroupAggregatedLatencyLogger.LatencyInfo ? (CreateGroupAggregatedLatencyLogger.LatencyInfo) serializableA18 : null;
                z = false;
                if (latencyInfo3 == null) {
                    c0nhA06 = C273418w.A06(this.A01.A01);
                    strA0Z = AbstractC10760Rg.A0Z("No log for group creation with offline threading id ", str4);
                    str = "create_group_no_log_on_app_start";
                    c0nhA06.DBI(str, strA0Z);
                    return z;
                }
                if (latencyInfo3.appStartMs != -1) {
                    return false;
                }
                latencyInfo3.appStartMs = this.A01.A00.now();
                latencyInfo3.creationType = z2 ? MDq.__redex_internal_original_name : "n";
                return true;
            case 2:
                String str5 = fx5.A01;
                Serializable serializableA182 = ECK.A18(str5, this.A00);
                latencyInfo = serializableA182 instanceof CreateGroupAggregatedLatencyLogger.LatencyInfo ? (CreateGroupAggregatedLatencyLogger.LatencyInfo) serializableA182 : null;
                z = false;
                if (latencyInfo == null) {
                    c0nhA06 = C273418w.A06(this.A01.A01);
                    strA0Z = AbstractC10760Rg.A0Z("No log for group creation with offline threading id ", str5);
                    str = "create_group_no_log_on_request";
                    c0nhA06.DBI(str, strA0Z);
                    return z;
                }
                if (latencyInfo.preRequestMs != -1) {
                    return false;
                }
                latencyInfo.preRequestMs = this.A01.A00.now();
                synchronized (this) {
                    C27U c27u = this.A01.A04;
                    if (!c27u.A03() || c27u.A00() > latencyInfo.startMqttConnectionMs) {
                        latencyInfo.sameMqttConnection = z;
                    }
                }
                return true;
            case 3:
                String str6 = fx5.A01;
                long j = fx5.A00;
                Serializable serializableA183 = ECK.A18(str6, this.A00);
                latencyInfo = serializableA183 instanceof CreateGroupAggregatedLatencyLogger.LatencyInfo ? (CreateGroupAggregatedLatencyLogger.LatencyInfo) serializableA183 : null;
                z = false;
                if (latencyInfo == null) {
                    c0nhA06 = C273418w.A06(this.A01.A01);
                    strA0Z = AbstractC10760Rg.A0Z("No log for group creation with offline threading id ", str6);
                    str = "create_group_no_log_on_publish";
                    c0nhA06.DBI(str, strA0Z);
                    return z;
                }
                if (latencyInfo.requestPublishedMs != -1) {
                    return false;
                }
                latencyInfo.requestPublishedMs = j;
                synchronized (this) {
                }
                break;
            case 4:
                String str7 = fx5.A01;
                Serializable serializableA184 = ECK.A18(str7, this.A00);
                latencyInfo = serializableA184 instanceof CreateGroupAggregatedLatencyLogger.LatencyInfo ? (CreateGroupAggregatedLatencyLogger.LatencyInfo) serializableA184 : null;
                z = false;
                if (latencyInfo == null) {
                    c0nhA06 = C273418w.A06(this.A01.A01);
                    strA0Z = AbstractC10760Rg.A0Z("No log for group creation with offline threading id ", str7);
                    str = "create_group_no_log_on_pub_ack";
                    c0nhA06.DBI(str, strA0Z);
                    return z;
                }
                if (latencyInfo.requestPubAckMs != -1) {
                    return false;
                }
                latencyInfo.requestPubAckMs = this.A01.A00.now();
                synchronized (this) {
                }
                break;
            case 5:
                String str8 = fx5.A01;
                Serializable serializableA185 = ECK.A18(str8, this.A00);
                latencyInfo = serializableA185 instanceof CreateGroupAggregatedLatencyLogger.LatencyInfo ? (CreateGroupAggregatedLatencyLogger.LatencyInfo) serializableA185 : null;
                z = false;
                if (latencyInfo == null) {
                    c0nhA06 = C273418w.A06(this.A01.A01);
                    strA0Z = AbstractC10760Rg.A0Z("No log for group creation with offline threading id ", str8);
                    str = "create_group_no_log_on_response";
                    c0nhA06.DBI(str, strA0Z);
                    return z;
                }
                if (latencyInfo.requestResponseMs != -1) {
                    return false;
                }
                latencyInfo.requestResponseMs = this.A01.A00.now();
                synchronized (this) {
                }
                break;
            case 6:
                String str9 = fx5.A01;
                Serializable serializableA186 = ECK.A18(str9, this.A00);
                latencyInfo = serializableA186 instanceof CreateGroupAggregatedLatencyLogger.LatencyInfo ? (CreateGroupAggregatedLatencyLogger.LatencyInfo) serializableA186 : null;
                z = false;
                if (latencyInfo == null) {
                    c0nhA06 = C273418w.A06(this.A01.A01);
                    strA0Z = AbstractC10760Rg.A0Z("No log for group creation with offline threading id ", str9);
                    str = "create_group_no_log_on_web_success";
                    c0nhA06.DBI(str, strA0Z);
                    return z;
                }
                if (latencyInfo.webSuccessMs != -1) {
                    return false;
                }
                latencyInfo.webSuccessMs = this.A01.A00.now();
                synchronized (this) {
                }
                break;
            case 7:
                str2 = fx5.A01;
                Serializable serializableA187 = ECK.A18(str2, this.A00);
                latencyInfo = serializableA187 instanceof CreateGroupAggregatedLatencyLogger.LatencyInfo ? (CreateGroupAggregatedLatencyLogger.LatencyInfo) serializableA187 : null;
                z = false;
                if (latencyInfo != null) {
                    if (latencyInfo.appSuccessMs != -1) {
                        return false;
                    }
                    latencyInfo.appSuccessMs = this.A01.A00.now();
                    synchronized (this) {
                    }
                }
                c0nhA06 = C273418w.A06(this.A01.A01);
                strA0Z = AbstractC10760Rg.A0Z("No log for group creation with offline threading id ", str2);
                str = "create_group_no_log_on_app_success";
                c0nhA06.DBI(str, strA0Z);
                return z;
            case 8:
                str2 = fx5.A01;
                Serializable serializableA188 = ECK.A18(str2, this.A00);
                latencyInfo = serializableA188 instanceof CreateGroupAggregatedLatencyLogger.LatencyInfo ? (CreateGroupAggregatedLatencyLogger.LatencyInfo) serializableA188 : null;
                z = false;
                if (latencyInfo != null) {
                    if (latencyInfo.uiSuccessMs != -1) {
                        return false;
                    }
                    latencyInfo.uiSuccessMs = this.A01.A00.now();
                    synchronized (this) {
                    }
                }
                c0nhA06 = C273418w.A06(this.A01.A01);
                strA0Z = AbstractC10760Rg.A0Z("No log for group creation with offline threading id ", str2);
                str = "create_group_no_log_on_app_success";
                c0nhA06.DBI(str, strA0Z);
                return z;
            default:
                return false;
        }
    }

    @Override // p000X.HRB
    public void D14(Map map) {
        this.A00 = map;
    }
}
