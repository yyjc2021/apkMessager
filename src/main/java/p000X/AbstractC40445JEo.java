package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.JEo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40445JEo {
    public static void A00(JU1 ju1, JO7 jo7) {
        Set set;
        String string;
        String string2;
        if (C18N.A1X((InterfaceC88924Cq) C273418w.A0D(AbstractC93734aB.A0b()), 36318355132856115L) || jo7 == null || (set = ju1.A06) == null) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (strA0h != null) {
                C2CD c2cdA01 = C2CD.A01(strA0h);
                String str = ju1.A03;
                String str2 = "";
                if (str != null) {
                    try {
                        JSONObject jSONObjectA18 = C18N.A18(C18N.A18(str).getString("callsite"));
                        string = jSONObjectA18.getString("product");
                        try {
                            string2 = jSONObjectA18.getString(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE);
                            str2 = string;
                        } catch (JSONException unused) {
                        }
                    } catch (JSONException unused2) {
                        string = "";
                    }
                } else {
                    string2 = "";
                }
                string = str2;
                str2 = string2;
                String strA0k = AbstractC10760Rg.A0k(string, ":", str2);
                CallerContext.A0F("NativeTemplatesPrefetchingUtils");
                jo7.A00.A0B(c2cdA01, new CallerContext((ContextChain) null, "NativeTemplatesPrefetchingUtils", "native_templates", "preload", strA0k));
            }
        }
    }
}
