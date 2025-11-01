package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.iabadscontext.IABAdsContext;
import java.util.Map;
import java.util.Vector;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.NNx */
/* loaded from: classes9.dex */
public abstract class AbstractC48728NNx {
    public static final Pattern A01 = Pattern.compile("(?:\\sChrome/)(\\d{2,3})(?:\\.)");
    public static final Vector A00 = new Vector();

    public static IabCommonTrait A00(Intent intent) {
        Object parcelableExtra;
        if (intent == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 33) {
            parcelableExtra = intent.getParcelableExtra("EXTRA_IAB_CONTEXT");
        } else {
            if (intent.getExtras() == null || !intent.getExtras().containsKey("EXTRA_IAB_CONTEXT")) {
                return null;
            }
            parcelableExtra = AbstractC069908w.A01(intent.getExtras(), IabCommonTrait.class, "EXTRA_IAB_CONTEXT");
        }
        return (IabCommonTrait) parcelableExtra;
    }

    public static String A01(Intent intent, String str) {
        String string;
        if (str != null) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectA18 = C18N.A18(jSONArray.getString(i));
                    if (jSONObjectA18.has("adid")) {
                        string = jSONObjectA18.getString("adid");
                        break;
                    }
                }
            } catch (JSONException unused) {
            }
            string = null;
        } else {
            string = null;
        }
        if (string != null) {
            return string;
        }
        if (intent == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra("adid");
        if (stringExtra != null) {
            return stringExtra;
        }
        IabCommonTrait iabCommonTraitA00 = A00(intent);
        if (iabCommonTraitA00 == null || !(iabCommonTraitA00 instanceof IABAdsContext)) {
            return null;
        }
        return ((IABAdsContext) iabCommonTraitA00).A0K;
    }

    public static String A02(String str) throws JSONException {
        String string = null;
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length() && string == null; i++) {
                JSONObject jSONObjectA18 = C18N.A18(jSONArray.getString(i));
                if (jSONObjectA18.has("ei")) {
                    string = jSONObjectA18.getString("ei");
                }
            }
        } catch (JSONException unused) {
        }
        return string;
    }

    public static void A03(Context context, Map map, boolean z) {
        N7R.A00(new RunnableC50140OEa(context, null, map, z));
    }
}
