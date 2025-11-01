package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.http.interfaces.RequestPriority;
import java.net.URI;
import java.util.concurrent.Executor;
import org.apache.http.client.methods.HttpGet;

/* loaded from: classes9.dex */
public final class LBW implements CallerContextable {
    public static final String __redex_internal_original_name = "BloksPrepackagedCdnFetcher";
    public final C273418w A00 = C273518x.A00(16900);
    public final CallerContext A01 = CallerContext.A06(LBW.class);

    public void A00(C48004Mrv c48004Mrv, String str, Executor executor) {
        C24750yX.A0G(str, 0);
        HttpGet httpGet = new HttpGet(URI.create(C0C4.A04(str).toString()));
        C2q2 c2q2A00 = AbstractC85523yc.A00("bloks_prepackaged", new OJl(c48004Mrv, new C39365Inm(), str, executor), httpGet);
        c2q2A00.A05 = this.A01;
        c2q2A00.A01(C0RG.A01);
        c2q2A00.A07 = RequestPriority.A00;
        ((C60192oE) C273418w.A0D(this.A00)).A00(c2q2A00.A00());
    }
}
