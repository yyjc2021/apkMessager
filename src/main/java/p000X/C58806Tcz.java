package p000X;

import android.os.Bundle;
import java.util.Iterator;

/* renamed from: X.Tcz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58806Tcz implements U9O {

    /* renamed from: $t */
    public final int f3355$t;
    public final Object A00;
    public final String A01;

    public C58806Tcz(TVm tVm, String str, int i) {
        this.f3355$t = i;
        this.A00 = tVm;
        this.A01 = str;
    }

    @Override // p000X.U9O
    public /* bridge */ /* synthetic */ void CYH(Bundle bundle, Object obj) throws IllegalArgumentException {
        if (this.f3355$t != 0) {
            C208519vY c208519vY = (C208519vY) obj;
            TVm tVm = (TVm) this.A00;
            tVm.A0B.A07("get_remote_settng_success", null, this.A01);
            if (c208519vY == null) {
                Sl4 sl4 = tVm.A0C;
                sl4.A01("failure_reason", "settings_response_invalid");
                sl4.A02(false, "get_remote_setting_failed");
                return;
            }
            c208519vY.A00();
            String strA00 = c208519vY.A00();
            Sl4 sl42 = tVm.A0C;
            sl42.A01("ccu_setting", strA00);
            if (strA00.equalsIgnoreCase("on")) {
                tVm.A0B("CCU_BACKGROUND_PING", false);
                return;
            } else {
                sl42.A02(true, "setting_not_on");
                return;
            }
        }
        TAI tai = (TAI) obj;
        TVm tVm2 = (TVm) this.A00;
        if (tai != null) {
            Sl5 sl5 = tVm2.A0D;
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strA002 = InterfaceC12750aj.A00(sl5.A01);
            if (strA002 != null) {
                C06F c06fAQD = sl5.A00.AQD();
                c06fAQD.A09(AbstractC10760Rg.A0Z(strA002, "last_upload_success_ts"), jCurrentTimeMillis);
                c06fAQD.A0D();
            }
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("full_upload", tVm2.A0O);
            bundleA0G.putLong("last_upload_success_time", sl5.A00());
            AbstractC56226RyZ.A18(bundleA0G, tVm2);
            bundleA0G.putInt("num_of_retries", tVm2.A06.A03);
            bundleA0G.putString("ccu_session_id", tVm2.A0K);
            bundleA0G.putBoolean("in_sync", tai.A00.getBooleanValue(1939092853));
            bundleA0G.putString("family_device_id", this.A01);
            Iterator it = tVm2.A0A.A01.iterator();
            while (it.hasNext()) {
                ((UB2) it.next()).Bw0(bundleA0G);
            }
            tVm2.A0C.A02(true, "");
        } else {
            tVm2.A0C.A02(false, "close_session_response_is_null");
        }
        tVm2.A0P = false;
    }

    @Override // p000X.U9O
    public void onFailure(Throwable th) {
        int i = this.f3355$t;
        TVm tVm = (TVm) this.A00;
        if (i != 0) {
            tVm.A0B.A07("exit_background_job", "get_remote_settng_fail", this.A01);
            Sl4 sl4 = tVm.A0C;
            sl4.A01("failure_reason", th.getMessage());
            sl4.A02(false, "ccu_setting_fetch_failed");
            return;
        }
        tVm.A0P = false;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("failure_reason", "close_session_fail");
        AbstractC56225RyY.A1A(bundleA0G, "family_device_id", this.A01, th);
        TGX tgx = tVm.A0A;
        TVm.A01(bundleA0G, tVm);
        Iterator it = tgx.A01.iterator();
        while (it.hasNext()) {
            ((UB2) it.next()).Bvz(bundleA0G);
        }
        Sl4 sl42 = tVm.A0C;
        sl42.A01("failure_reason", th.getMessage());
        sl42.A02(false, "session_close_failure");
    }
}
