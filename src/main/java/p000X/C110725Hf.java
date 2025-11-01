package p000X;

import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import java.util.Random;

/* renamed from: X.5Hf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110725Hf {
    public final C0M4 A00;
    public final C0M4 A05;
    public final boolean A06;
    public final C0M4 A03 = new C271818c(16518);
    public final C0M4 A02 = new C271818c(65663);
    public final C0M4 A04 = new C271818c(131173);
    public final C0M4 A01 = new C271818c(131140);

    public C110725Hf() {
        C273418w c273418wA00 = C273518x.A00(131090);
        this.A05 = new C271918d(FbInjector.A00(), 16826);
        this.A00 = new C271818c(131194);
        this.A06 = new Random().nextDouble() <= ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c273418wA00.A00.get())).AkJ(19142055059063092L);
    }

    private void A00(Integer num, String str, String str2, String str3, String str4) {
        String str5;
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) this.A03.get()), C1OD.A04, "fos_headers_client_logs");
        if (c62112rgA00.isSampled() && this.A06) {
            C0M4 c0m4 = this.A04;
            String strA03 = ((C30851Pw) ((C110705Hd) c0m4.get()).A07.get()).A03();
            int iA01 = ((C110765Hj) ((C110705Hd) c0m4.get()).A0A.get()).A01();
            this.A01.get();
            c62112rgA00.A7f("lid", strA03);
            c62112rgA00.A6X("carrier_id", Long.valueOf(iA01));
            c62112rgA00.A7f("flow_id", str);
            c62112rgA00.A7f("last_infra_flow_id", ((FbSharedPreferences) this.A02.get()).BGI(C5K7.A01, ""));
            c62112rgA00.A7f("flow_type", "client_infra");
            switch (num.intValue()) {
                case 0:
                    str5 = "config_fetch_entry_point";
                    break;
                case 1:
                    str5 = "config_fetch_skip";
                    break;
                case 2:
                    str5 = "config_fetch_start";
                    break;
                case 3:
                    str5 = "config_fetch_end_success";
                    break;
                case 4:
                    str5 = "config_fetch_end_failed";
                    break;
                case 5:
                    str5 = "ping_skip";
                    break;
                case 6:
                    str5 = "ping_start";
                    break;
                case 7:
                    str5 = "ping_end_success";
                    break;
                case 8:
                    str5 = "ping_end_failed";
                    break;
                case 9:
                    str5 = "headers_entry_storage_success";
                    break;
                case 10:
                    str5 = "headers_entry_storage_failed";
                    break;
                case 11:
                    str5 = "program_found";
                    break;
                case 12:
                    str5 = "program_failed_parsing";
                    break;
                case 13:
                    str5 = "program_skip";
                    break;
                case 14:
                    str5 = "program_start";
                    break;
                case 15:
                    str5 = "program_end_success";
                    break;
                case 16:
                    str5 = "program_end_failed";
                    break;
                case 17:
                    str5 = "operation_overridden";
                    break;
                case 18:
                    str5 = "entry_read_success";
                    break;
                case 19:
                    str5 = "entry_read_failed";
                    break;
                case 20:
                    str5 = "clear_headers_entries";
                    break;
                case 21:
                    str5 = "delete_expired_entries";
                    break;
                case 22:
                    str5 = "network_status_at_request_network";
                    break;
                default:
                    str5 = "network_status_failed";
                    break;
            }
            c62112rgA00.A7f("event", str5);
            c62112rgA00.A7f("reason", str2);
            c62112rgA00.A7f(TraceFieldType.ErrorCode, str4);
            c62112rgA00.A7f("error_message", str3);
            c62112rgA00.A7f("client_app", "256002347743983");
            c62112rgA00.A7f(TraceFieldType.NetworkType, ((C57422hk) this.A05.get()).A02());
            c62112rgA00.A6X("sim_state", Long.valueOf(((TelephonyManager) ((C57422hk) r3.get()).A01.get()).getSimState()));
            C0M4 c0m42 = this.A00;
            c62112rgA00.A5N("android_strongbox_available", Boolean.valueOf(((PackageManager) c0m42.get()).hasSystemFeature("android.hardware.strongbox_keystore")));
            c62112rgA00.A5N("android_tee_available", Boolean.valueOf(Build.VERSION.SDK_INT >= 31 ? ((PackageManager) c0m42.get()).hasSystemFeature("android.hardware.hardware_keystore") : false));
            c62112rgA00.A6X("client_timestamp", Long.valueOf(SystemClock.elapsedRealtime()));
            c62112rgA00.Beo();
        }
    }

    public void A01(Integer num, String str, String str2) {
        A00(num, str, str2, null, null);
    }

    public void A02(String str, String str2, Integer num, String str3) {
        A00(num, str, null, str2, str3);
    }
}
