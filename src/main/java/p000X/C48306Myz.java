package p000X;

import android.text.TextUtils;
import com.facebook.http.interfaces.RequestPriority;
import java.io.IOException;
import org.apache.http.client.methods.HttpGet;

/* renamed from: X.Myz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48306Myz {
    public final C0M4 A00 = AbstractC93744aC.A0H();
    public final C0M4 A01 = C271818c.A00(16900);

    public void A00(C110805Hn c110805Hn, OWG owg) {
        StringBuilder sbA0o = AnonymousClass001.A0o("fb4a");
        sbA0o.append(".");
        sbA0o.append(c110805Hn.A02);
        sbA0o.append(".");
        sbA0o.append(C18P.A0D(this.A00));
        String string = sbA0o.toString();
        String str = c110805Hn.A03;
        String str2 = c110805Hn.A00;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        HttpGet httpGet = new HttpGet(str);
        httpGet.addHeader("X-API-KEY", str2);
        httpGet.addHeader("INFO", string);
        httpGet.addHeader("VERSION", "2");
        C2q2 c2q2A00 = C61402qR.A00("jioHeaderPingRequestMethod", new C50267OJe(owg), httpGet);
        c2q2A00.A07 = RequestPriority.INTERACTIVE;
        try {
            ((C60192oE) this.A01.get()).A01(c2q2A00.A00());
        } catch (IOException e) {
            owg.C4e(e, 0);
        }
    }
}
