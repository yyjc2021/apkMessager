package p000X;

import java.io.File;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class OF9 implements Runnable {
    public static final String __redex_internal_original_name = "DefaultTempFilePluginController$onPathRequested$1";
    public final /* synthetic */ C1S5 A00;
    public final /* synthetic */ C53B A01;
    public final /* synthetic */ O0R A02;
    public final /* synthetic */ File A03;

    public OF9(C1S5 c1s5, C53B c53b, O0R o0r, File file) {
        this.A01 = c53b;
        this.A00 = c1s5;
        this.A02 = o0r;
        this.A03 = file;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, IOException {
        C53B c53b = this.A01;
        C1S5 c1s5 = this.A00;
        O0R o0r = this.A02;
        try {
            String strA00 = C1SX.A00(this.A03);
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("feature_name", c1s5.A03);
            jSONObjectA15.put("retention_d", o0r.A00);
            c53b.A00.A02(strA00, jSONObjectA15);
        } catch (JSONException unused) {
            AbstractC17300kB.A06("TempFileProvider", AbstractC10760Rg.A0Z("Failed to store data for config ", c1s5.A03));
        }
    }
}
