package p000X;

import android.content.Context;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.inject.FbInjector;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.IOException;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.apache.http.client.methods.HttpGet;

/* loaded from: classes9.dex */
public final class NFE {
    public static final Pattern A05 = Pattern.compile("ni=[A-Za-z1-9_-]*");
    public final C0M4 A04 = C271818c.A00(16900);
    public final Context A00 = FbInjector.A00();
    public final C0M4 A01 = C271918d.A00(132406);
    public final C0M4 A03 = AbstractC44811L6q.A0C();
    public final C0M4 A02 = AbstractC93744aC.A0F();

    public void A00(OWG owg, String str, String str2, boolean z) {
        Context context = this.A00;
        AbstractC44812L6r.A1F(context);
        if (!z) {
            HttpGet httpGet = new HttpGet(str);
            httpGet.addHeader("User-Agent", "");
            CallerContext callerContext = new CallerContext(null, "HeadersHPingRequestMethod", XplatRemoteAsset.UNKNOWN, XplatRemoteAsset.UNKNOWN, XplatRemoteAsset.UNKNOWN, AbstractC44811L6q.A0q("sendAsPlaintext", Boolean.toString(true)));
            C2q2 c2q2A00 = C61402qR.A00("headersHPingRequestMethod", new C50266OJd(owg), httpGet);
            c2q2A00.A07 = RequestPriority.INTERACTIVE;
            c2q2A00.A05 = callerContext;
            try {
                ((C60192oE) this.A04.get()).A01(c2q2A00.A00());
                return;
            } catch (IOException e) {
                owg.C4e(e, 0);
                return;
            }
        }
        String strReplaceFirst = A05.matcher(str).replaceFirst("ni=mobile");
        HashMap mapA0w = AnonymousClass001.A0w();
        if (context.getSystemService("connectivity") == null) {
            owg.C4e(AnonymousClass001.A0H("Could not request cellular network"), 0);
            return;
        }
        mapA0w.put(AbstractC93724aA.A00(1734), ConstantsKt.CAMERA_ID_BACK);
        String strBGH = C18N.A0Q(this.A02).BGH(C18N.A0T(C28991He.A13));
        if (strBGH != null) {
            mapA0w.put(AbstractC93724aA.A00(1733), strBGH);
        }
        C4H6 c4h6A00 = ((Nj9) this.A01.get()).A00(C0RG.A01, strReplaceFirst, null, str2, mapA0w);
        C1E6.A0C(this.A03, L9u.A00(owg, this, 11), c4h6A00);
    }
}
