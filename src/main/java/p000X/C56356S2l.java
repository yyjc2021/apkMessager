package p000X;

import android.hardware.fingerprint.FingerprintManager;
import androidx.lifecycle.MutableLiveData;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import redex.C$StoreFenceHelper;

/* renamed from: X.S2l, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56356S2l extends FingerprintManager.AuthenticationCallback {
    public final /* synthetic */ C58516TKm A00;

    public C56356S2l(C58516TKm c58516TKm) {
        this.A00 = c58516TKm;
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.A00.A00.A02.A01(i, charSequence);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public void onAuthenticationFailed() {
        this.A00.A00.A02.A00();
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((C56370S3p) this.A00.A00.A02).A00;
        if (weakReference.get() != null) {
            S8P s8p = (S8P) weakReference.get();
            MutableLiveData mutableLiveDataA0A = s8p.A09;
            if (mutableLiveDataA0A == null) {
                mutableLiveDataA0A = AbstractC22352AkD.A0A();
                s8p.A09 = mutableLiveDataA0A;
            }
            S8P.A00(mutableLiveDataA0A, charSequence);
        }
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        C58516TKm c58516TKm = this.A00;
        FingerprintManager.CryptoObject cryptoObject = authenticationResult.getCryptoObject();
        Sg4 sg4 = null;
        if (cryptoObject != null) {
            if (cryptoObject.getCipher() != null) {
                Cipher cipher = cryptoObject.getCipher();
                sg4 = new Sg4();
                sg4.A01 = cipher;
                sg4.A00 = null;
                sg4.A02 = null;
            } else if (cryptoObject.getSignature() != null) {
                Signature signature = cryptoObject.getSignature();
                sg4 = new Sg4();
                sg4.A00 = signature;
                sg4.A01 = null;
                sg4.A02 = null;
            } else if (cryptoObject.getMac() != null) {
                Mac mac = cryptoObject.getMac();
                sg4 = new Sg4();
                sg4.A02 = mac;
                sg4.A01 = null;
                sg4.A00 = null;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        C58563TSr c58563TSr = null;
        if (sg4 != null) {
            Cipher cipher2 = sg4.A01;
            if (cipher2 != null) {
                c58563TSr = new C58563TSr(cipher2);
            } else {
                Signature signature2 = sg4.A00;
                if (signature2 != null) {
                    c58563TSr = new C58563TSr(signature2);
                } else {
                    Mac mac2 = sg4.A02;
                    if (mac2 != null) {
                        c58563TSr = new C58563TSr(mac2);
                    }
                }
            }
        }
        C57118Sel c57118Sel = new C57118Sel();
        c57118Sel.A01 = c58563TSr;
        c57118Sel.A00 = 2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c58516TKm.A00.A02.A02(c57118Sel);
    }
}
