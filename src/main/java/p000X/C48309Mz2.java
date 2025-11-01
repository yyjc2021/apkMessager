package p000X;

import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import com.mapbox.mapboxsdk.BuildConfig;
import java.util.HashMap;

/* renamed from: X.Mz2 */
/* loaded from: classes9.dex */
public final class C48309Mz2 {
    public final C273418w A01 = AbstractC93734aB.A0X();
    public final C273418w A00 = C273518x.A00(65933);

    public final void A00(String str, String str2, HashMap map) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), C18M.A00(1486));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("app_name", "mn4a");
            c62112rgA0A.A7f("client_or_server", "client");
            c62112rgA0A.A7f("device_id_or_datr", AbstractC44810L6p.A0j((C30851Pw) C272118f.A01(114698)));
            AbstractC22352AkD.A1D(c62112rgA0A, str);
            c62112rgA0A.A7f(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, str2);
            c62112rgA0A.A7f("hostname", "");
            c62112rgA0A.A5q(MKF.INTERNAL_DEVICE_FLAG, "security_level");
            c62112rgA0A.A6Z("additional_info", map);
            C273418w.A0G(this.A00);
            c62112rgA0A.A7f("app_version", BuildConfig.VERSION_NAME);
            c62112rgA0A.A7f("employee_uid", null);
            c62112rgA0A.Beo();
        }
    }
}
