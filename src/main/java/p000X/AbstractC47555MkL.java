package p000X;

import android.provider.Settings;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.meta.common.appcontext.AppContext;

/* renamed from: X.MkL, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47555MkL {
    public static final PrivacyContext A00;
    public static final String A01;

    static {
        PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "AdvancedCrypto");
        C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
        A00 = privacyContextNewPrivacyContextWithTransportKeyNative;
        A01 = Settings.Secure.getString(AppContext.A01().getContentResolver(), "android_id");
    }
}
