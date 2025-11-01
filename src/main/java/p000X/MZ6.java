package p000X;

import com.facebook.smartcapture.logging.SmartCaptureLogger;
import java.util.Map;

/* loaded from: classes9.dex */
public final class MZ6 {
    public int A00;
    public NMx A01;
    public SmartCaptureLogger A02;
    public InterfaceC50481OUs A03;
    public C118825ig A04;
    public C36624HaZ A05;
    public InterfaceC44543KyP A06;
    public InterfaceC44543KyP A07;
    public String A08;
    public String A09;
    public Map A0A;
    public Map A0B;

    public void A00() {
        SmartCaptureLogger smartCaptureLogger = this.A02;
        String strA00 = AbstractC50862Ofx.A00(21);
        String str = this.A09;
        smartCaptureLogger.logEvent(strA00, str == null ? null : C05A.A07(AbstractC93754aD.A1b("upload_infra", str)));
        synchronized (this.A01) {
            if (!NMx.A00) {
                NMx.A00 = true;
                AbstractC36680HbT.A00(this.A05, AbstractC44812L6r.A0x(this.A04), this.A06);
            }
        }
    }

    public void A01(String str) {
        SmartCaptureLogger smartCaptureLogger = this.A02;
        String strA00 = AbstractC50862Ofx.A00(48);
        String str2 = this.A09;
        smartCaptureLogger.logEvent(strA00, str2 == null ? null : C05A.A07(AbstractC93754aD.A1b("upload_infra", str2)));
        synchronized (this.A01) {
            if (!NMx.A00) {
                Map map = this.A0B;
                String str3 = this.A08;
                map.put(str3, Float.valueOf(1.0f));
                Map map2 = this.A0A;
                map2.put(str3, str);
                if (map2.size() >= this.A00) {
                    NMx.A00 = true;
                    AbstractC36680HbT.A00(this.A05, new C44871L9k(AbstractC16250gj.A1H(this.A04, map2)), this.A07);
                    this.A03.BuQ();
                }
            }
        }
    }
}
