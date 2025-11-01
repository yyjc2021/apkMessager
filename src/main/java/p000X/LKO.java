package p000X;

import android.os.Bundle;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LKO extends AbstractC46779MPl {
    public final String A00;

    public LKO(String str, Bundle bundle) {
        this.A01 = "androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL";
        super.A00 = bundle;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = str;
        if (AbstractC44810L6p.A02(str, 0) != 0) {
            try {
                new JSONObject(str);
                return;
            } catch (Exception unused) {
            }
        }
        throw AnonymousClass001.A0L("authenticationResponseJson must not be empty, and must be a valid JSON");
    }
}
