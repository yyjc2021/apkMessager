package p000X;

import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebookpay.logging.FBPayLoggerData;
import com.fbpay.ptt.impl.javacpp.ServerCertsVerifierImpl;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes9.dex */
public final class M7J extends NKp implements OXC {
    public C158677cM A00;
    public InterfaceC50570OZf A01;
    public N3G A02;
    public ServerCertsVerifierImpl A03;
    public boolean A04;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r8v0 X.M7J) */
    public static synchronized String A00(M7J m7j, String str, List list) {
        String strVerifyCerts;
        String str2;
        InterfaceC50570OZf interfaceC50570OZf;
        synchronized (m7j) {
            HashMap mapA01 = A01(str);
            mapA01.put("sec_type", "validate_encryption_key");
            try {
                InterfaceC50570OZf interfaceC50570OZf2 = m7j.A01;
                if (interfaceC50570OZf2 != null) {
                    interfaceC50570OZf2.Beu("client_load_paysec_init", mapA01);
                }
            } catch (Exception unused) {
            }
            AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
            long jNow = awakeTimeSinceBootClock.now();
            boolean z = m7j.A04;
            strVerifyCerts = z ? "" : m7j.A03.verifyCerts(list);
            try {
                mapA01.put("ptt_encryption_key_validation_in_skipped", z ? "true" : "false");
            } catch (Exception unused2) {
            }
            if (strVerifyCerts == null || strVerifyCerts.isEmpty()) {
                AbstractC44810L6p.A1N("ptt_encryption_key_validation_in_ms", mapA01, awakeTimeSinceBootClock.now() - jNow);
                str2 = "client_load_paysec_success";
                interfaceC50570OZf = m7j.A01;
                if (interfaceC50570OZf != null) {
                    interfaceC50570OZf.Beu(str2, mapA01);
                }
            } else {
                mapA01.put("error_message", strVerifyCerts);
                str2 = "client_load_paysec_fail";
                interfaceC50570OZf = m7j.A01;
                if (interfaceC50570OZf != null) {
                    interfaceC50570OZf.Beu(str2, mapA01);
                }
            }
        }
        return strVerifyCerts;
    }

    public static HashMap A01(Object obj) {
        HashMap map = new HashMap();
        map.put("session_id", obj);
        map.put("flow_name", EnumC56835SXy.A0N.toString());
        map.put("logger_data", new FBPayLoggerData(null, null, null, null, new HashSet()));
        return map;
    }

    @Override // p000X.OXC
    public void AVM(N3G n3g) {
        this.A02 = n3g;
        NKp.A02(super.A03.A00, this);
    }

    @Override // p000X.OXC
    public LiveData BDB(NGW ngw) {
        HashMap mapA01;
        NKp.A03(this);
        C45036LLe c45036LLe = super.A03;
        NPO npo = (NPO) c45036LLe.getValue();
        String strA01 = AbstractC104534v3.A01();
        InterfaceC50570OZf interfaceC50570OZf = this.A01;
        if (interfaceC50570OZf != null) {
            mapA01 = A01(strA01);
            interfaceC50570OZf.Beu("client_load_paysec_init", mapA01);
        } else {
            mapA01 = null;
        }
        if (NPO.A07(npo)) {
            C06D.A02(npo);
            Object obj = npo.A01;
            C06D.A02(obj);
            C46810MRa c46810MRa = (C46810MRa) obj;
            X509Certificate x509Certificate = c46810MRa.A00;
            if (x509Certificate == null) {
                String strA00 = A00(this, strA01, c46810MRa.A01);
                if (!TextUtils.isEmpty(strA00)) {
                    if (interfaceC50570OZf != null && mapA01 != null) {
                        mapA01.put("error_message", "FBPay Certificate Error: ".concat(strA00));
                        mapA01.put(TraceFieldType.ErrorCode, ConstantsKt.CAMERA_ID_BACK);
                        mapA01.put("error_stacktrace", Log.getStackTraceString(AnonymousClass001.A0T("certificate error")));
                        interfaceC50570OZf.Beu("client_load_paysec_fail", mapA01);
                    }
                    AVM(this.A02);
                }
            } else if (new Date(System.currentTimeMillis() + 3600000).after(x509Certificate.getNotAfter())) {
                AVM(this.A02);
            }
            if (interfaceC50570OZf != null && mapA01 != null) {
                interfaceC50570OZf.Beu("client_load_paysec_success", mapA01);
            }
        } else if (interfaceC50570OZf != null) {
            interfaceC50570OZf.Beu("client_load_paysec_success", mapA01);
        }
        NKp.A03(this);
        return Transformations.map(c45036LLe, new C50239OHz(ngw, this, 11));
    }
}
