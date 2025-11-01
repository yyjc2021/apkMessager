package p000X;

import android.os.Bundle;

/* renamed from: X.Tcw, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58803Tcw implements U9O {
    public final /* synthetic */ long A00;
    public final /* synthetic */ TVm A01;
    public final /* synthetic */ String A02;

    public C58803Tcw(TVm tVm, String str, long j) {
        this.A01 = tVm;
        this.A02 = str;
        this.A00 = j;
    }

    @Override // p000X.U9O
    public /* bridge */ /* synthetic */ void CYH(Bundle bundle, Object obj) throws IllegalArgumentException {
        String str;
        String strA00;
        C208519vY c208519vY = (C208519vY) obj;
        TVm tVm = this.A01;
        tVm.A0B.A07("get_remote_settng_success", null, this.A02);
        if (c208519vY == null) {
            Sl4 sl4 = tVm.A0C;
            sl4.A01("failure_reason", "settings_response_invalid");
            sl4.A02(false, "get_remote_setting_failed");
            return;
        }
        c208519vY.A00();
        String strA002 = c208519vY.A00();
        long j = this.A00;
        Sl4 sl42 = tVm.A0C;
        sl42.A00("local_permission_checks");
        String strA003 = tVm.A07.A00();
        boolean zA1O = AnonymousClass001.A1O(tVm.A04.checkCallingOrSelfPermission(AnonymousClass000.A00(0)));
        sl42.A01("device_permission", String.valueOf(zA1O));
        long jA00 = tVm.A0D.A00();
        boolean zEqualsIgnoreCase = strA002.equalsIgnoreCase("on");
        sl42.A01("ccu_setting", strA002);
        sl42.A01("upload_source", "CCU_BACKGROUND_PING");
        C58809Td2 c58809Td2 = tVm.A0B;
        c58809Td2.A07("start_ccu_with_remote_setting", null, strA003);
        String str2 = zEqualsIgnoreCase ? "on" : "off";
        TS3 ts3A00 = c58809Td2.A00.A00(C18M.A00(384));
        if (TS3.A02(ts3A00)) {
            ts3A00.A00.A0D("ccu_setting", str2);
            ts3A00.A00.A0B(AbstractC93724aA.A00(1185), Boolean.valueOf(zA1O));
            ts3A00.A00.A0C("upload_interval_in_ms", Long.valueOf(j));
            ts3A00.A00.A0C("last_upload_success_time", Long.valueOf(jA00));
            ts3A00.A00.A0C("now_in_ms", Long.valueOf(System.currentTimeMillis()));
            if (strA003 != null) {
                ts3A00.A00.A0D("family_device_id", strA003);
            }
            ts3A00.A03();
        }
        if (zEqualsIgnoreCase) {
            if (tVm.A0P) {
                c58809Td2.A07("exit_background_job", "ccu_is_running", strA003);
                str = "ccu_already_running";
                sl42.A01("ccu_already_running", String.valueOf(true));
            } else if (!zA1O) {
                strA00 = AbstractC93724aA.A00(1424);
                c58809Td2.A07("exit_background_job", strA00, strA003);
            } else if (System.currentTimeMillis() - jA00 >= j) {
                c58809Td2.A07("start_contact_upload", null, strA003);
                tVm.A0B("CCU_BACKGROUND_PING", false);
                return;
            } else {
                c58809Td2.A07("exit_background_job", "time_interval", strA003);
                str = "time_interval_check_failed";
            }
            sl42.A02(false, str);
            return;
        }
        c58809Td2.A07("exit_background_job", "no_app_permission", strA003);
        strA00 = "setting_not_on";
        sl42.A02(true, strA00);
    }

    @Override // p000X.U9O
    public void onFailure(Throwable th) {
        TVm tVm = this.A01;
        tVm.A0B.A07("exit_background_job", "get_remote_settng_fail", this.A02);
        Sl4 sl4 = tVm.A0C;
        sl4.A01("failure_reason", th.getMessage());
        sl4.A02(false, "get_remote_setting_failed");
    }
}
