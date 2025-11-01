package p000X;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.ECGenParameterSpec;
import java.util.Calendar;
import java.util.Date;
import javax.security.auth.x500.X500Principal;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NEt {
    public final Context A00;
    public final KeyStore A01;

    public NEt(Context context) {
        try {
            context.getMainExecutor().execute(new O6n());
        } catch (Exception unused) {
        }
        this.A00 = context;
        this.A01 = AbstractC44812L6r.A18();
    }

    public static void A00(KeyGenParameterSpec.Builder builder, MVT mvt) {
        if (mvt.A06) {
            builder.setUserAuthenticationParameters(mvt.A00, 2);
        }
    }

    public KeyPair A01(Integer num, String str, boolean z) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        C48115Mu0 c48115Mu0 = new C48115Mu0();
        c48115Mu0.A00 = str;
        c48115Mu0.A03 = z;
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(1, 20);
        if (c48115Mu0.A01 == null) {
            c48115Mu0.A01 = BigInteger.ONE;
        }
        if (c48115Mu0.A02 == null) {
            c48115Mu0.A02 = new X500Principal(AbstractC10760Rg.A0k("CN=", c48115Mu0.A00, " CA Certificate"));
        }
        String str2 = c48115Mu0.A00;
        C06D.A02(str2);
        BigInteger bigInteger = c48115Mu0.A01;
        X500Principal x500Principal = c48115Mu0.A02;
        Date time = calendar.getTime();
        Date time2 = calendar2.getTime();
        boolean z2 = c48115Mu0.A03;
        MVT mvt = new MVT();
        mvt.A01 = str2;
        mvt.A02 = bigInteger;
        mvt.A05 = x500Principal;
        mvt.A04 = time;
        mvt.A03 = time2;
        mvt.A06 = z2;
        mvt.A00 = MapboxConstants.ANIMATION_DURATION;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C06D.A02(this.A01);
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(mvt.A01, 12);
        Integer num2 = C0RG.A00;
        int i = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        if (num == num2) {
            i = 256;
        }
        KeyGenParameterSpec.Builder digests = builder.setKeySize(i).setCertificateSerialNumber(mvt.A02).setCertificateSubject(mvt.A05).setCertificateNotBefore(mvt.A04).setCertificateNotAfter(mvt.A03).setUserAuthenticationRequired(mvt.A06).setDigests("SHA-256");
        if (num == num2) {
            digests.setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1"));
        } else {
            digests.setSignaturePaddings("PKCS1");
        }
        if (Build.VERSION.SDK_INT >= 30) {
            A00(digests, mvt);
        }
        KeyGenParameterSpec keyGenParameterSpecBuild = digests.build();
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(num == C0RG.A0C ? "RSA" : "EC", "AndroidKeyStore");
        keyPairGenerator.initialize(keyGenParameterSpecBuild);
        return keyPairGenerator.generateKeyPair();
    }
}
