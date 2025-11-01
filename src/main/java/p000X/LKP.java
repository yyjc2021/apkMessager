package p000X;

import android.os.Bundle;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LKP extends AbstractC46779MPl {
    public final String A00;
    public final String A01;

    public LKP(Bundle bundle, String str, String str2) {
        super.A01 = "android.credentials.TYPE_PASSWORD_CREDENTIAL";
        super.A00 = bundle;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = str;
        this.A01 = str2;
        if (str2.length() <= 0) {
            throw AnonymousClass001.A0L("password should not be empty");
        }
    }
}
