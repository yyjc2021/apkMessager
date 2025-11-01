package p000X;

import android.os.Bundle;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.Tcx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58804Tcx implements U9O {
    public final /* synthetic */ TVm A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public C58804Tcx(TVm tVm, String str, String str2) {
        this.A00 = tVm;
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // p000X.U9O
    public /* bridge */ /* synthetic */ void CYH(Bundle bundle, Object obj) {
        TAG tag = (TAG) obj;
        AbstractC201969iB.A00(tag);
        String strA00 = AbstractC201969iB.A00(tag);
        String str = this.A02;
        if ("remote_setting_migration".equalsIgnoreCase(str)) {
            TVm tVm = this.A00;
            Sl5 sl5 = tVm.A0D;
            String strA002 = InterfaceC12750aj.A00(sl5.A01);
            if (strA002 != null) {
                C06F c06fAQD = sl5.A00.AQD();
                c06fAQD.A0C(AbstractC10760Rg.A0Z(strA002, "user_remote_setting_migration_completed"), true);
                c06fAQD.A0D();
            }
            tVm.A08();
        }
        String str2 = this.A01;
        if (str2.equals("on") && !str.equals("ccu_background_ping") && !str.equals("remote_setting_migration")) {
            this.A00.A0B.A06(str, str2, strA00);
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("client_ccu_enabled", str2);
        bundleA0G.putString("server_ccu_enabled", strA00);
        bundleA0G.putString(Property.SYMBOL_Z_ORDER_SOURCE, str);
        this.A00.A0A.A01(bundleA0G);
    }

    @Override // p000X.U9O
    public void onFailure(Throwable th) {
        String str = this.A01;
        if (str.equals("on")) {
            String str2 = this.A02;
            if (!str2.equals("ccu_background_ping") && !str2.equals("remote_setting_migration")) {
                this.A00.A0B.A06(str2, str, "off");
            }
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("client_ccu_enabled", str);
        AbstractC56225RyY.A1A(bundleA0G, Property.SYMBOL_Z_ORDER_SOURCE, this.A02, th);
        this.A00.A0A.A00(bundleA0G);
    }
}
