package p000X;

import android.util.Base64;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Throwables;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes9.dex */
public final class NFK {
    public static final String A06;
    public C273418w A00;
    public C273418w A01;
    public C273418w A02;
    public SecureRandom A03;
    public volatile SecretKey A04;
    public volatile IvParameterSpec A05;

    static {
        String name = NFK.class.getName();
        C24750yX.A0C(name);
        A06 = name;
    }

    public static final Cipher A00(NFK nfk, int i) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKey secretKeyGenerateKey;
        byte[] bArrDecode;
        try {
            Cipher cipher = Cipher.getInstance(C18M.A00(268));
            int blockSize = cipher.getBlockSize();
            C273418w.A07(nfk.A00).A01();
            if (nfk.A05 == null) {
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(nfk.A02);
                C28051Cd c28051Cd = C1DM.A4B;
                String strA0q = AbstractC93754aD.A0q(fbSharedPreferencesA0B, c28051Cd);
                if (strA0q.length() == 0) {
                    bArrDecode = new byte[blockSize];
                    nfk.A03.nextBytes(bArrDecode);
                    C48c c48cA0A = C273418w.A0A(nfk.A02);
                    c48cA0A.CkF(c28051Cd, Base64.encodeToString(bArrDecode, 0));
                    c48cA0A.commit();
                } else {
                    bArrDecode = Base64.decode(strA0q, 0);
                }
                nfk.A05 = new IvParameterSpec(bArrDecode);
            }
            C273418w.A07(nfk.A00).A01();
            if (nfk.A04 == null) {
                FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(nfk.A02);
                C28051Cd c28051Cd2 = C1DM.A4A;
                String strA0q2 = AbstractC93754aD.A0q(fbSharedPreferencesA0B2, c28051Cd2);
                if (strA0q2.length() == 0) {
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
                    keyGenerator.init(256, nfk.A03);
                    secretKeyGenerateKey = keyGenerator.generateKey();
                    String strEncodeToString = Base64.encodeToString(secretKeyGenerateKey.getEncoded(), 0);
                    C48c c48cA0A2 = C273418w.A0A(nfk.A02);
                    c48cA0A2.CkF(c28051Cd2, strEncodeToString);
                    c48cA0A2.commit();
                } else {
                    byte[] bArrDecode2 = Base64.decode(strA0q2, 0);
                    secretKeyGenerateKey = new SecretKeySpec(bArrDecode2, 0, bArrDecode2.length, "AES");
                }
                nfk.A04 = secretKeyGenerateKey;
            }
            SecretKey secretKey = nfk.A04;
            if (secretKey == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            IvParameterSpec ivParameterSpec = nfk.A05;
            if (ivParameterSpec == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            cipher.init(i, secretKey, ivParameterSpec);
            return cipher;
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e) {
            Throwables.propagate(e);
            throw C0RU.createAndThrow();
        }
    }

    public final String A01(ThreadKey threadKey, String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipherA00 = A00(this, 1);
        StringBuilder sbA0o = AbstractC44811L6q.A0o(threadKey);
        sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        AnonymousClass001.A1F(str, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, str2, sbA0o);
        sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sbA0o.append(C273418w.A00(this.A01));
        sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        sbA0o.append(1);
        try {
            return Base64.encodeToString(cipherA00.doFinal(AbstractC44813L6s.A1Z("UTF-8", C24750yX.A03(sbA0o))), 0);
        } catch (BadPaddingException | IllegalBlockSizeException e) {
            Throwables.propagate(e);
            throw C0RU.createAndThrow();
        }
    }
}
