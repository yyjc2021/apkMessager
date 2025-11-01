package p000X;

import android.os.Build;
import android.text.TextUtils;
import redex.C$StoreFenceHelper;

/* renamed from: X.MZq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC46994MZq {
    public static C46883MUi A00(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, int i, boolean z) {
        if (TextUtils.isEmpty(charSequence4)) {
            throw AnonymousClass001.A0L("Title must be set and non-empty.");
        }
        if (!N46.A01(i)) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0F(Build.VERSION.SDK_INT, "Authenticator combination is unsupported on API ", ": ", i != 15 ? i != 255 ? i != 32768 ? i != 32783 ? i != 33023 ? String.valueOf(i) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL" : "BIOMETRIC_STRONG | DEVICE_CREDENTIAL" : "DEVICE_CREDENTIAL" : "BIOMETRIC_WEAK" : "BIOMETRIC_STRONG"));
        }
        boolean zA1N = i != 0 ? AnonymousClass001.A1N(32768 & i) : false;
        if (TextUtils.isEmpty(charSequence2) && !zA1N) {
            throw AnonymousClass001.A0L("Negative text must be set and non-empty.");
        }
        if (!TextUtils.isEmpty(charSequence2) && zA1N) {
            throw AnonymousClass001.A0L("Negative text must not be set if device credential authentication is allowed.");
        }
        C46883MUi c46883MUi = new C46883MUi();
        c46883MUi.A04 = charSequence4;
        c46883MUi.A03 = charSequence3;
        c46883MUi.A01 = charSequence;
        c46883MUi.A02 = charSequence2;
        c46883MUi.A05 = z;
        c46883MUi.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46883MUi;
    }
}
