package p000X;

import android.os.Bundle;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.LEi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44959LEi extends LEV {
    public final String A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public C44959LEi(String str, Set set) {
        Bundle bundleA0C = AbstractC22356AkH.A0C(set, 3);
        bundleA0C.putString("androidx.credentials.BUNDLE_KEY_SUBTYPE", "androidx.credentials.BUNDLE_VALUE_SUBTYPE_GET_PUBLIC_KEY_CREDENTIAL_OPTION");
        bundleA0C.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", str);
        bundleA0C.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", null);
        Bundle bundleA04 = ECH.A04("androidx.credentials.BUNDLE_KEY_SUBTYPE", "androidx.credentials.BUNDLE_VALUE_SUBTYPE_GET_PUBLIC_KEY_CREDENTIAL_OPTION");
        bundleA04.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", str);
        bundleA04.putByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH", null);
        super(bundleA0C, bundleA04, "androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", set, 100, false, true);
        this.A00 = str;
        if (AbstractC44810L6p.A02(str, 0) != 0) {
            try {
                new JSONObject(str);
                return;
            } catch (Exception unused) {
            }
        }
        throw AnonymousClass001.A0L("requestJson must not be empty, and must be a valid JSON");
    }
}
