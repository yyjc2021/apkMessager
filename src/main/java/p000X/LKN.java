package p000X;

import android.os.Bundle;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LKN extends MO8 {
    public final String A00;

    public LKN(String str, Bundle bundle) {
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
        throw AnonymousClass001.A0L("registrationResponseJson must not be empty, and must be a valid JSON");
    }
}
