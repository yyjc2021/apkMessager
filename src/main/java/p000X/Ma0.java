package p000X;

import android.security.keystore.KeyGenParameterSpec;
import java.security.GeneralSecurityException;
import java.security.ProviderException;
import java.util.Arrays;
import javax.crypto.KeyGenerator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class Ma0 {
    public static C46921MWk A00(C48387N1z c48387N1z) throws GeneralSecurityException {
        Integer num = c48387N1z.A01;
        if (num == null && c48387N1z.A00 == null) {
            throw AnonymousClass001.A0L("build() called before setKeyGenParameterSpec or setKeyScheme.");
        }
        if (num == C0RG.A00) {
            c48387N1z.A00 = AbstractC44813L6s.A09();
        }
        KeyGenParameterSpec keyGenParameterSpec = c48387N1z.A00;
        if (keyGenParameterSpec == null) {
            throw AnonymousClass001.A0R("KeyGenParameterSpec was null after build() check");
        }
        KeyGenParameterSpec keyGenParameterSpec2 = AbstractC47465Mia.A00;
        if (keyGenParameterSpec.getKeySize() != 256) {
            throw AbstractC10760Rg.A05("invalid key size, want 256 bits got ", " bits", keyGenParameterSpec.getKeySize());
        }
        if (!Arrays.equals(keyGenParameterSpec.getBlockModes(), new String[]{"GCM"})) {
            throw AbstractC10760Rg.A04("invalid block mode, want GCM got ", Arrays.toString(keyGenParameterSpec.getBlockModes()));
        }
        if (keyGenParameterSpec.getPurposes() != 3) {
            throw AbstractC10760Rg.A03("invalid purposes mode, want PURPOSE_ENCRYPT | PURPOSE_DECRYPT got ", keyGenParameterSpec.getPurposes());
        }
        if (!Arrays.equals(keyGenParameterSpec.getEncryptionPaddings(), new String[]{"NoPadding"})) {
            throw AbstractC10760Rg.A04("invalid padding mode, want NoPadding got ", Arrays.toString(keyGenParameterSpec.getEncryptionPaddings()));
        }
        if (keyGenParameterSpec.isUserAuthenticationRequired() && keyGenParameterSpec.getUserAuthenticationValidityDurationSeconds() < 1) {
            throw AnonymousClass001.A0L("per-operation authentication is not supported (UserAuthenticationValidityDurationSeconds must be >0)");
        }
        if (!AbstractC44812L6r.A18().containsAlias(keyGenParameterSpec.getKeystoreAlias())) {
            try {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                keyGenerator.init(keyGenParameterSpec);
                keyGenerator.generateKey();
            } catch (ProviderException e) {
                throw new GeneralSecurityException(e.getMessage(), e);
            }
        }
        String keystoreAlias = keyGenParameterSpec.getKeystoreAlias();
        KeyGenParameterSpec keyGenParameterSpec3 = c48387N1z.A00;
        C46921MWk c46921MWk = new C46921MWk();
        c46921MWk.A01 = keystoreAlias;
        c46921MWk.A00 = keyGenParameterSpec3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46921MWk;
    }
}
