package p000X;

import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import redex.C$StoreFenceHelper;

/* renamed from: X.S2k, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56355S2k extends BiometricPrompt.AuthenticationCallback {
    public final /* synthetic */ AbstractC57293Skg A00;

    public C56355S2k(AbstractC57293Skg abstractC57293Skg) {
        this.A00 = abstractC57293Skg;
    }

    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.A00.A01(i, charSequence);
    }

    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationFailed() {
        this.A00.A00();
    }

    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }

    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        C58563TSr c58563TSr;
        IdentityCredential identityCredentialA01;
        if (authenticationResult != null) {
            BiometricPrompt.CryptoObject cryptoObject = authenticationResult.getCryptoObject();
            c58563TSr = null;
            if (cryptoObject != null) {
                Cipher cipher = cryptoObject.getCipher();
                if (cipher != null) {
                    c58563TSr = new C58563TSr(cipher);
                } else {
                    Signature signature = cryptoObject.getSignature();
                    if (signature != null) {
                        c58563TSr = new C58563TSr(signature);
                    } else {
                        Mac mac = cryptoObject.getMac();
                        if (mac != null) {
                            c58563TSr = new C58563TSr(mac);
                        } else if (Build.VERSION.SDK_INT >= 30 && (identityCredentialA01 = THW.A01(cryptoObject)) != null) {
                            c58563TSr = new C58563TSr(identityCredentialA01);
                        }
                    }
                }
            }
        } else {
            c58563TSr = null;
        }
        int i = Build.VERSION.SDK_INT;
        int iA00 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                iA00 = AbstractC57342Sli.A00(authenticationResult);
            }
        } else if (i != 29) {
            iA00 = 2;
        }
        C57118Sel c57118Sel = new C57118Sel();
        c57118Sel.A01 = c58563TSr;
        c57118Sel.A00 = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00.A02(c57118Sel);
    }
}
