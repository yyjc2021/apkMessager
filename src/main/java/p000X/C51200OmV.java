package p000X;

import com.facebook.wearable.common.comms.hera.shared.logging.HeraHostEventLoggerBase;

/* renamed from: X.OmV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51200OmV extends HeraHostEventLoggerBase {
    public final C273418w A00 = AbstractC93734aB.A0X();
    public final C273418w A01 = C273318u.A01(C18N.A0D(), 67062);

    @Override // com.facebook.wearable.common.comms.hera.shared.logging.HeraHostEventLoggerBase
    public /* bridge */ /* synthetic */ Object buildLogEvent(String str, long j, String str2, String str3, String str4, long j2, boolean z, long j3, String str5, long j4, String str6, long j5, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21) {
        AbstractC93764aE.A0j(0, str, str2, str3);
        AbstractC165617oR.A1U(str4, 4, str5);
        AbstractC165617oR.A1W(str6, 10, str7);
        AbstractC22360AkL.A1R(str8, str9);
        AbstractC93764aE.A0l(15, str10, str11, str12);
        C24750yX.A0G(str13, 18);
        C24750yX.A0G(str14, 19);
        C24750yX.A0G(str15, 20);
        C24750yX.A0G(str16, 21);
        C24750yX.A0G(str17, 22);
        C24750yX.A0G(str18, 23);
        C24750yX.A0G(str19, 24);
        C24750yX.A0G(str20, 25);
        C24750yX.A0G(str21, 26);
        C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(this.A00), "ar_calling_infra_call_session"), 8);
        if (str3.equals("CALL_EVENT_CAMERA_ACTIVATED")) {
            C20800qY.A00.A02(AbstractC19630oQ.AAh, EnumC20320pd.CRITICAL_REPORT, str17);
        } else if (str3.equals("CALL_EVENT_MEDIA_STREAM_SESSION_ENDED")) {
            C20800qY.A00.A01(AbstractC19630oQ.AAh, EnumC20320pd.CRITICAL_REPORT);
        }
        if (!C0JZ.A00(c56332fO)) {
            return null;
        }
        c56332fO.A0C("call_client_session_id", str2);
        c56332fO.A0B("arce_version", Long.valueOf(j));
        c56332fO.A0C("call_event", str3);
        c56332fO.A0C("call_type", str4);
        c56332fO.A0B("client_time_ms", Long.valueOf(j2));
        c56332fO.A0A("is_e2e_test", Boolean.valueOf(z));
        c56332fO.A0B("log_count", Long.valueOf(j3));
        c56332fO.A0C("role", str5);
        c56332fO.A0B("wearable_app_build_number", Long.valueOf(j4));
        c56332fO.A0C("wearable_app_version", str6);
        c56332fO.A0B("wearable_battery_percentage", Long.valueOf(j5));
        c56332fO.A0C("wearable_call_trigger", str7);
        c56332fO.A0C("wearable_connection_type", str8);
        c56332fO.A0C("wearable_device_id", str9);
        c56332fO.A0C("wearable_device_serial", str10);
        c56332fO.A0C("wearable_device_type", str11);
        c56332fO.A0C("wearable_os_build_number", str12);
        c56332fO.A0C("wearable_os_build_flavor", str13);
        c56332fO.A0C("wearable_soc_version", str14);
        c56332fO.A0C("wearable_thermal_state", str15);
        c56332fO.A0C("wearable_time_sync", str16);
        c56332fO.A0C("ar_calling_infra_session_id", str);
        c56332fO.A0C("ar_calling_media_stream_session_id", str17);
        c56332fO.A0C("event_reason", str18);
        c56332fO.A0C("event_subreason", str19);
        c56332fO.A0C("server_info_data", str20);
        c56332fO.A0C("wearable_device_state", str21);
        c56332fO.A0A("is_account_linked_c50", Boolean.valueOf(((AnonymousClass466) C273418w.A0D(this.A01)).A01()));
        return c56332fO;
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.logging.HeraHostEventLoggerBase
    public String getKTAG() {
        return "HeraMSGHostEventLogger";
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.logging.HeraHostEventLoggerBase
    public /* bridge */ /* synthetic */ void postLogEvent(Object obj) {
        C0Ma c0Ma = (C0Ma) obj;
        C24750yX.A0G(c0Ma, 0);
        c0Ma.Beo();
    }
}
