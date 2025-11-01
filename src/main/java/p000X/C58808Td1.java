package p000X;

import android.os.Bundle;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.Td1, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58808Td1 implements U9O {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ TVm A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public C58808Td1(TVm tVm, String str, String str2, int i, long j) {
        this.A02 = tVm;
        this.A03 = str;
        this.A04 = str2;
        this.A01 = j;
        this.A00 = i;
    }

    @Override // p000X.U9O
    public /* bridge */ /* synthetic */ void CYH(Bundle bundle, Object obj) {
        TAG tag = (TAG) obj;
        AbstractC201969iB.A00(tag);
        String strA00 = AbstractC201969iB.A00(tag);
        boolean zEqualsIgnoreCase = strA00.equalsIgnoreCase("on");
        TVm tVm = this.A02;
        Sl5 sl5 = tVm.A0D;
        String strA002 = InterfaceC12750aj.A00(sl5.A01);
        if (strA002 != null) {
            C06F c06fAQD = sl5.A00.AQD();
            c06fAQD.A0C(AbstractC10760Rg.A0Z(strA002, "ccu_turned_on"), zEqualsIgnoreCase);
            c06fAQD.A0D();
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("client_ccu_enabled", this.A03);
        bundleA0G.putString("server_ccu_enabled", strA00);
        String str = this.A04;
        bundleA0G.putString(Property.SYMBOL_Z_ORDER_SOURCE, str);
        tVm.A0A.A01(bundleA0G);
        if ("remote_setting_migration".equalsIgnoreCase(str)) {
            Sl5 sl52 = tVm.A0D;
            String strA003 = InterfaceC12750aj.A00(sl52.A01);
            if (strA003 != null) {
                C06F c06fAQD2 = sl52.A00.AQD();
                c06fAQD2.A0C(AbstractC10760Rg.A0Z(strA003, "user_remote_setting_migration_completed"), true);
                c06fAQD2.A0D();
            }
            long j = this.A01;
            String strA004 = tVm.A07.A00();
            Sl4 sl4 = tVm.A0C;
            sl4.A00("check_remote_setting");
            sl4.A01("upload_source", "CCU_BACKGROUND_PING");
            tVm.A0B.A07("get_remote_settng", null, strA004);
            tVm.A0J.A02(new C58803Tcw(tVm, strA004, j), strA004);
        }
        if ("ccu_background_ping".equalsIgnoreCase(str)) {
            Sl5 sl53 = tVm.A0D;
            String strA005 = InterfaceC12750aj.A00(sl53.A01);
            if (strA005 != null) {
                C06F c06fAQD3 = sl53.A00.AQD();
                c06fAQD3.A0C(AbstractC10760Rg.A0Z(strA005, "ccu_setting_synced_with_server"), true);
                c06fAQD3.A0D();
            }
        }
    }

    @Override // p000X.U9O
    public void onFailure(Throwable th) {
        int i;
        String str = this.A03;
        if ("off".equalsIgnoreCase(str) && AbstractC44809L6o.A00(573).equalsIgnoreCase(this.A04)) {
            Sl5 sl5 = this.A02.A0D;
            String strA00 = InterfaceC12750aj.A00(sl5.A01);
            if (strA00 != null) {
                C06F c06fAQD = sl5.A00.AQD();
                c06fAQD.A0C(AbstractC10760Rg.A0Z(strA00, "ccu_turned_on"), true);
                c06fAQD.A0D();
            }
        }
        String str2 = this.A04;
        if ("remote_setting_migration".equalsIgnoreCase(str2) && (i = this.A00) > 0) {
            this.A02.A09(this.A01, str2, i - 1, str);
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("client_ccu_enabled", str);
        AbstractC56225RyY.A1A(bundleA0G, Property.SYMBOL_Z_ORDER_SOURCE, str2, th);
        TVm tVm = this.A02;
        C58809Td2 c58809Td2 = tVm.A0B;
        String message = th.getMessage();
        String strValueOf = String.valueOf(tVm.A0D.A02());
        String strA002 = tVm.A07.A00();
        if (str2.equals("remote_setting_migration")) {
            TS3 ts3A00 = c58809Td2.A00.A00("ccu_setting_migration_failure_event");
            if (TS3.A02(ts3A00)) {
                if (message != null) {
                    ts3A00.A00.A0D("error_message", message);
                }
                ts3A00.A00.A0D("client_setting_status", str);
                ts3A00.A00.A0D(AbstractC22351AkC.A00(638), strValueOf);
                if (strA002 != null) {
                    ts3A00.A00.A0D("family_device_id", strA002);
                }
                ts3A00.A03();
            }
        }
        tVm.A0A.A00(bundleA0G);
    }
}
