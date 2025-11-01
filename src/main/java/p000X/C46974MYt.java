package p000X;

import android.app.KeyguardManager;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.google.common.base.Preconditions;
import java.security.GeneralSecurityException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.Signature;

/* renamed from: X.MYt */
/* loaded from: classes9.dex */
public final class C46974MYt {
    public C0M4 A00;
    public C0M4 A01;
    public C47791MoK A02;
    public N2O A03;

    public Integer A00(FbUserSession fbUserSession, N2O n2o) {
        Integer numA01;
        Preconditions.checkState(AbstractC93754aD.A1U(this.A02.A00.A04(255), 12), "Please check isFingerprintSupported() before calling this method");
        if (!((KeyguardManager) this.A01.get()).isKeyguardSecure()) {
            return C0RG.A00;
        }
        if (!AnonymousClass001.A1O(this.A02.A00.A04(255))) {
            return C0RG.A01;
        }
        if (n2o != null) {
            try {
                if (((NOr) n2o.A01.get()).A05()) {
                    C48685NKi c48685NKi = (C48685NKi) n2o.A00.get();
                    try {
                        KeyStore keyStore = c48685NKi.A01;
                        String str = ((FbUserSessionImpl) fbUserSession).A00;
                        PrivateKey privateKey = (PrivateKey) keyStore.getKey(AbstractC10760Rg.A0Z(str, "_fbpay_client_auth_keystore_alias"), null);
                        numA01 = C0RG.A00;
                        if (privateKey != null) {
                            try {
                                Signature.getInstance("SHA256withRSA").initSign(privateKey);
                                numA01 = C0RG.A01;
                            } catch (KeyPermanentlyInvalidatedException unused) {
                                numA01 = C0RG.A0C;
                            }
                        } else {
                            KeyPairGenerator keyPairGenerator = c48685NKi.A00;
                            keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(AbstractC10760Rg.A0Z(str, "_fbpay_client_auth_keystore_alias"), 12).setDigests("SHA-256").setUserAuthenticationRequired(true).setSignaturePaddings("PKCS1").build());
                            keyPairGenerator.generateKeyPair();
                        }
                    } catch (GeneralSecurityException e) {
                        throw AnonymousClass001.A0U(e);
                    }
                } else {
                    numA01 = ((C48376N0u) n2o.A02.get()).A01();
                }
            } catch (Exception e2) {
                numA01 = C0RG.A0C;
                C18960nH.A0H("FingerprintAvailabilityManager", "Failed to prepare key store", e2);
            }
            Integer num = C0RG.A0C;
            if (numA01 == num) {
                ((N2D) this.A00.get()).A00(fbUserSession, false);
                return num;
            }
        }
        return C0RG.A0N;
    }

    public boolean A01() {
        return this.A02.A00.A04(255) != 12;
    }
}
