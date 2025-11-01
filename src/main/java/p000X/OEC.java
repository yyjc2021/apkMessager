package p000X;

import android.util.Pair;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class OEC implements Runnable {
    public static final String __redex_internal_original_name = "DefaultVersionPluginController$onPathRequested$1";
    public final /* synthetic */ O0O A00;
    public final /* synthetic */ C1S8 A01;
    public final /* synthetic */ File A02;

    public OEC(O0O o0o, C1S8 c1s8, File file) {
        this.A00 = o0o;
        this.A01 = c1s8;
        this.A02 = file;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String strOptString;
        O0O o0o = this.A00;
        C1S8 c1s8 = this.A01;
        File file = this.A02;
        try {
            String str = c1s8.A00;
            String strA00 = O0O.A00(o0o, file, str);
            if (strA00 != null) {
                JSONObject jSONObjectA01 = o0o.A00.A01(strA00);
                Object objOpt = jSONObjectA01.opt(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY);
                if (((objOpt instanceof String) || (objOpt instanceof Number)) && (strOptString = jSONObjectA01.optString("path", "")) != null && strOptString.length() != 0) {
                    Pair pairA0e = AbstractC36435HSq.A0e(objOpt.toString(), AnonymousClass001.A0G(strOptString));
                    if (!C24750yX.areEqual(str, pairA0e.first)) {
                        C32411Zu c32411Zu = o0o.A01;
                        Object obj = pairA0e.second;
                        C24750yX.A0B(obj);
                        c32411Zu.A05((File) obj);
                    }
                }
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.put("path", C1SX.A00(file));
                jSONObjectA15.put(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, str);
                o0o.A00.A02(strA00, jSONObjectA15);
            }
        } catch (JSONException unused) {
        }
    }
}
