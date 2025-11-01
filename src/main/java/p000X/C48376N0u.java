package p000X;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.auth.AuthenticationParams;
import com.facebook.payments.auth.BioPromptContent;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.google.common.base.Preconditions;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import javax.crypto.Cipher;

/* renamed from: X.N0u, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48376N0u {
    public Context A00;
    public FbUserSession A01;
    public MR5 A02;
    public C48685NKi A03;
    public String A04;
    public KeyFactory A05;
    public KeyPairGenerator A06;
    public KeyStore A07;

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(MWA mwa, C48376N0u c48376N0u, String str, int i) {
        String str2;
        String string;
        C48701NLn c48701NLn;
        try {
            c48376N0u.A01();
            Cipher cipher = (Cipher) AbstractC272018e.A05(132328);
            C48685NKi c48685NKi = c48376N0u.A03;
            C48685NKi.A00(c48685NKi);
            cipher.init(2, c48685NKi.A01.getKey("fingerprint_nonce_keystore_alias", null));
            C58563TSr c58563TSr = new C58563TSr(cipher);
            C48105Mto c48105Mto = new C48105Mto(mwa, c48376N0u, str, i);
            FbUserSession fbUserSessionA0F = ECI.A0F(mwa.A06);
            AuthenticationParams authenticationParams = mwa.A08;
            if (authenticationParams != null) {
                mwa.A07.A07(PaymentsFlowStep.A2a, authenticationParams.A03, authenticationParams.A04, "fingerprint_verify_page");
            }
            Preconditions.checkNotNull(mwa.A01);
            Context context = mwa.A00;
            AuthenticationParams authenticationParams2 = mwa.A08;
            String string2 = context.getString(2132022663);
            String string3 = context.getString(NOr.A02() ? 2132022662 : 2132019188);
            BioPromptContent bioPromptContent = authenticationParams2.A02;
            if (bioPromptContent != null) {
                String str3 = bioPromptContent.A03;
                if (!TextUtils.isEmpty(str3)) {
                    string2 = str3;
                }
                String str4 = bioPromptContent.A01;
                if (!TextUtils.isEmpty(str4)) {
                    string3 = str4;
                }
                str2 = bioPromptContent.A02;
            } else {
                str2 = null;
            }
            boolean z = mwa.A0E;
            BioPromptContent bioPromptContent2 = mwa.A08.A02;
            if (bioPromptContent2 != null) {
                string = bioPromptContent2.A00;
                if (TextUtils.isEmpty(string)) {
                    string = context.getString(z ? 2132022649 : 2132022648);
                }
            }
            LK5 lk5 = new LK5(fbUserSessionA0F, mwa, c48105Mto);
            Fragment fragment = mwa.A03;
            if (fragment != null) {
                c48701NLn = new C48701NLn(lk5, fragment, context.getMainExecutor());
            } else {
                FragmentActivity fragmentActivity = mwa.A04;
                Preconditions.checkNotNull(fragmentActivity);
                c48701NLn = new C48701NLn(lk5, fragmentActivity, context.getMainExecutor());
            }
            mwa.A02 = c48701NLn;
            c48701NLn.A02(c58563TSr, AbstractC46994MZq.A00(string3, string, str2, string2, 0, true));
        } catch (GeneralSecurityException e) {
            throw C18N.A0r("Failed to create the crypto object", e);
        }
    }

    public Integer A01() throws NoSuchAlgorithmException, UnrecoverableKeyException, InvalidKeyException, KeyStoreException, InvalidAlgorithmParameterException {
        Integer num;
        try {
            KeyStore keyStore = this.A07;
            String str = this.A04;
            Key key = keyStore.getKey(str, null);
            Certificate certificate = keyStore.getCertificate(str);
            if (key == null || certificate == null) {
                num = C0RG.A00;
            } else {
                try {
                    ((Cipher) AbstractC272018e.A05(132328)).init(2, key);
                    return C0RG.A01;
                } catch (InvalidKeyException unused) {
                    num = C0RG.A0C;
                }
            }
            MR5 mr5 = this.A02;
            C48c c48cEdit = mr5.A00.edit();
            c48cEdit.Cph(mr5.A01);
            c48cEdit.commit();
            KeyPairGenerator keyPairGenerator = this.A06;
            keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("ECB").setUserAuthenticationRequired(true).setEncryptionPaddings("PKCS1Padding").build());
            keyPairGenerator.generateKeyPair();
            return num;
        } catch (GeneralSecurityException e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
