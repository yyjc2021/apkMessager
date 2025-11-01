package p000X;

import java.io.IOException;
import org.apache.http.client.methods.HttpGet;

/* renamed from: X.3sn */
/* loaded from: classes3.dex */
public final class C82833sn {
    public static final C0K4 A01 = AnonymousClass016.A00(C0RG.A01, C82843so.A00);
    public final C273418w A00 = C273518x.A00(16900);

    public final EnumC82853sp A00() {
        try {
            HttpGet httpGet = new HttpGet("http://portal.fb.com/mobile/status.php");
            httpGet.setHeader("User-Agent", C18M.A00(63));
            httpGet.setHeader(C18M.A00(130), "no-cache");
            Object objA01 = ((C60192oE) C273418w.A0D(this.A00)).A01(AbstractC85523yc.A00("CaptivePortalDetector", C4TD.A00(), httpGet).A00());
            if (objA01 != null) {
                return (EnumC82853sp) objA01;
            }
            throw AnonymousClass001.A0O();
        } catch (IOException unused) {
            return EnumC82853sp.A03;
        }
    }
}
