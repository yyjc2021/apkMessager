package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.fbpay.gating.BlueFBPayGatingProvider;
import com.facebookpay.logging.FBPayLoggerData;
import com.fbpay.ptt.impl.javacpp.ServerCertsVerifierImpl;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateFactory;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.O1m, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49860O1m implements OXC {
    public final /* synthetic */ C46983MZd A00;

    public C49860O1m(C46983MZd c46983MZd) {
        this.A00 = c46983MZd;
    }

    @Override // p000X.OXC
    public void AVM(N3G n3g) {
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0092  */
    @Override // p000X.OXC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LiveData BDB(NGW ngw) {
        String strVerifyCerts;
        String str;
        NPO npoA02;
        C46983MZd c46983MZd = this.A00;
        List list = c46983MZd.A0A;
        if (list == null) {
            list = C17700kr.A00;
        }
        boolean zA1X = C18N.A1X(AbstractC93744aC.A0L(BlueFBPayGatingProvider.A00(c46983MZd.A00).A00), 36324728856008535L);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("session_id", c46983MZd.A08);
        mapA0w.put("flow_name", c46983MZd.A07);
        mapA0w.put("sec_type", "validate_encryption_key");
        mapA0w.put("logger_data", new FBPayLoggerData(null, null, null, null, AnonymousClass001.A0x()));
        AbstractC44810L6p.A1O("ptt_encryption_key_validation_in_skipped", mapA0w, zA1X);
        InterfaceC50570OZf interfaceC50570OZf = c46983MZd.A02.A00;
        interfaceC50570OZf.Beu("client_load_paysec_init", mapA0w);
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        long jNow = awakeTimeSinceBootClock.now();
        if (!zA1X) {
            strVerifyCerts = new ServerCertsVerifierImpl().verifyCerts(list);
            if (strVerifyCerts != null && strVerifyCerts.length() != 0) {
                mapA0w.put("error_message", strVerifyCerts);
                str = "client_load_paysec_fail";
            }
            interfaceC50570OZf.Beu(str, mapA0w);
            if (strVerifyCerts != null || strVerifyCerts.length() == 0) {
                List listUnmodifiableList = Collections.unmodifiableList(list);
                C24750yX.A0C(listUnmodifiableList);
                try {
                    CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(AbstractC44812L6r.A1Z(AbstractC18280lx.A0m(AbstractC10760Rg.A0k("\n            -----BEGIN CERTIFICATE-----\n            ", (String) C18N.A0p(list), "\n            -----END CERTIFICATE-----\n            ")))));
                } catch (Throwable unused) {
                }
                npoA02 = NPO.A02(C18N.A0p(listUnmodifiableList));
            } else {
                npoA02 = NPO.A03(null, OKM.A00(strVerifyCerts));
            }
            C24750yX.A0F(npoA02);
            return AbstractC22352AkD.A0B(npoA02);
        }
        strVerifyCerts = null;
        mapA0w.put("ptt_encryption_key_validation_in_ms", String.valueOf(awakeTimeSinceBootClock.now() - jNow));
        str = "client_load_paysec_success";
        interfaceC50570OZf.Beu(str, mapA0w);
        if (strVerifyCerts != null) {
            List listUnmodifiableList2 = Collections.unmodifiableList(list);
            C24750yX.A0C(listUnmodifiableList2);
            CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(AbstractC44812L6r.A1Z(AbstractC18280lx.A0m(AbstractC10760Rg.A0k("\n            -----BEGIN CERTIFICATE-----\n            ", (String) C18N.A0p(list), "\n            -----END CERTIFICATE-----\n            ")))));
            npoA02 = NPO.A02(C18N.A0p(listUnmodifiableList2));
        }
        C24750yX.A0F(npoA02);
        return AbstractC22352AkD.A0B(npoA02);
    }
}
