package p000X;

import android.os.Bundle;
import redex.C$StoreFenceHelper;

/* renamed from: X.Md4, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47144Md4 {
    public static C46754MOi A00(Bundle bundle) {
        String string;
        String string2 = bundle.getString("BUNDLE_KEY_PAYMENT_TYPE");
        if (string2 == null || string2.length() == 0 || (string = bundle.getString("BUNDLE_KEY_PRIMARY_FLOW_TYPE")) == null || string.length() == 0) {
            throw AnonymousClass001.A0L("The payment type and the primary flow type should not be null.");
        }
        C46754MOi c46754MOi = new C46754MOi();
        c46754MOi.A00 = bundle;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46754MOi;
    }
}
