package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public final class NNP {
    public static final G72 A07 = new G72();
    public static final AtomicBoolean A08 = AbstractC93744aC.A10();
    public String A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public final BTH A04;
    public final QuickPerformanceLogger A05;
    public final InterfaceC12540aG A06;

    public NNP(InterfaceC12540aG interfaceC12540aG, BTH bth, QuickPerformanceLogger quickPerformanceLogger) {
        C24750yX.A0G(interfaceC12540aG, 1);
        this.A06 = interfaceC12540aG;
        this.A04 = bth;
        this.A05 = quickPerformanceLogger;
    }

    public static final void A00(EnumC46654MKg enumC46654MKg, NNP nnp, Long l, String str, String str2, Map map) {
        C62112rg c62112rgA0A = C18O.A0A(nnp.A06, "application_direct_install_event");
        if (c62112rgA0A.isSampled()) {
            BTH bth = nnp.A04;
            c62112rgA0A.A7f("oxygen_app_manager_id", bth.A02);
            c62112rgA0A.A6X("oxygen_update_id", null);
            AbstractC22352AkD.A1D(c62112rgA0A, str);
            c62112rgA0A.A7f("uri_intent", bth.A04);
            c62112rgA0A.A6X("mai_app_id", (Long) bth.A00);
            c62112rgA0A.A5q(enumC46654MKg, ECE.A00(11));
            c62112rgA0A.A7f("error_code_oem", str2);
            c62112rgA0A.A7f("download_url", null);
            c62112rgA0A.A6X("download_progress", l);
            c62112rgA0A.A6X("dso_id", (Long) bth.A01);
            c62112rgA0A.A7f("tracking_token", bth.A03);
            c62112rgA0A.A7f("fbrpc_url", null);
            c62112rgA0A.A7f("oem_response_id", nnp.A01);
            c62112rgA0A.A7f("oem_request_id", nnp.A00);
            c62112rgA0A.A6Z("oxygen_eligibility_data", map);
            c62112rgA0A.Beo();
        }
        if (str.equals(AbstractC56223RyW.A00(87))) {
            if (nnp.A03) {
                return;
            } else {
                nnp.A03 = true;
            }
        }
        if (str.equals("PAUSED_DOWNLOAD")) {
            if (nnp.A02) {
                return;
            } else {
                nnp.A02 = true;
            }
        }
        if (str.equals("DOWNLOAD_BUTTON_CLICKED")) {
            nnp.A03 = false;
            nnp.A02 = false;
        }
        QuickPerformanceLogger quickPerformanceLogger = nnp.A05;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(279584123, 0, str);
            BTH bth2 = nnp.A04;
            Number number = (Number) bth2.A00;
            if (number != null) {
                quickPerformanceLogger.markerAnnotate(279584123, 0, "mai_app_id", number.longValue());
            }
            String str3 = bth2.A04;
            if (str3 != null) {
                quickPerformanceLogger.markerAnnotate(279584123, 0, "uri_intent", str3);
            }
            String str4 = enumC46654MKg != null ? enumC46654MKg.mValue : null;
            String strA00 = ECE.A00(11);
            if (str4 != null) {
                quickPerformanceLogger.markerAnnotate(279584123, 0, strA00, str4);
            }
            if (str2 != null) {
                quickPerformanceLogger.markerAnnotate(279584123, 0, "error_reason_extra", str2);
            }
            if (l != null) {
                quickPerformanceLogger.markerAnnotate(279584123, 0, "download_progress", l.longValue());
            }
            Number number2 = (Number) bth2.A01;
            if (number2 != null) {
                quickPerformanceLogger.markerAnnotate(279584123, 0, "dso_id", number2.longValue());
            }
        }
    }

    public static final void A01(NNP nnp, String str) {
        A00(null, nnp, null, str, null, null);
    }

    public final void A02(EnumC46654MKg enumC46654MKg) {
        A00(enumC46654MKg, this, null, AbstractC56223RyW.A00(63), null, null);
    }

    public final void A03(String str) {
        A00(null, this, null, AbstractC56223RyW.A00(62), str, null);
    }
}
