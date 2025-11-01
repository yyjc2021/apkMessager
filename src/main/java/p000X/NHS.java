package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebookpay.logging.FBPayLoggerData;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class NHS {
    public static FBPayLoggerData A00(Bundle bundle) {
        Parcelable parcelable = bundle.getParcelable("logger_data");
        C06D.A02(parcelable);
        return (FBPayLoggerData) parcelable;
    }

    public static HashMap A01(Bundle bundle) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("logger_data", A00(bundle));
        String string = bundle != null ? bundle.getString("CREDENTIAL_ID") : null;
        if (!TextUtils.isEmpty(string)) {
            mapA0w.put("FBPAY_AUTH_CREDENTIAL_ID", string);
        }
        Parcelable parcelable = bundle.getParcelable("logging_context");
        if (parcelable != null) {
            mapA0w.put("logging_context", parcelable);
        }
        Bundle bundle2 = bundle.getBundle("AUTH_LOGGING_EXTRA_KEY");
        if (bundle2 != null) {
            HashMap mapA0w2 = AnonymousClass001.A0w();
            Iterator itA0z = AnonymousClass001.A0z(bundle2);
            while (itA0z.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0z);
                mapA0w2.put(strA0h, bundle2.getString(strA0h));
            }
            mapA0w.put("AUTH_LOGGING_EXTRA_KEY", mapA0w2);
        }
        return mapA0w;
    }

    public static Map A02(Bundle bundle) {
        return Collections.unmodifiableMap(A01(bundle));
    }
}
