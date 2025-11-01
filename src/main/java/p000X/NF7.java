package p000X;

import android.os.Handler;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableEntryException;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NF7 {
    public final C273418w A02 = AbstractC165607oQ.A0O();
    public final C273418w A03 = C273518x.A00(98644);
    public final C273418w A01 = ECF.A0Z();
    public final Handler A00 = AnonymousClass001.A09();

    public static final void A00(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, String str) {
        C18960nH.A0E("CaaAppAttestationHelper", str);
        AbstractC44813L6s.A17(c36624HaZ, interfaceC44543KyP, C18O.A0x("errorMessage", str));
    }

    public final Map A01(String str) throws C267316i, NoSuchAlgorithmException, SignatureException, InvalidKeyException, KeyStoreException, UnrecoverableEntryException {
        StringBuilder sbA0k;
        String str2;
        C24750yX.A0G(str, 0);
        try {
            C0M4 c0m4 = this.A03.A00;
            if (!((AbstractC267216h) c0m4.get()).A01()) {
                C18960nH.A0E("CaaAppAttestationHelper", "KeyAttestationException: No key found!");
                return C18O.A0x("errorMessage", "KeyAttestationException: No key found!");
            }
            AbstractC267216h abstractC267216h = (AbstractC267216h) c0m4.get();
            byte[] bArrA1Z = AbstractC44813L6s.A1Z("UTF-8", str);
            EnumC267516k enumC267516k = EnumC267516k.EC;
            try {
                KeyStore.Entry entry = abstractC267216h.A00.A00.getEntry("w6CmevIyM/PL6Q5uUDw=", null);
                try {
                    if (!(entry instanceof KeyStore.PrivateKeyEntry)) {
                        throw AnonymousClass001.A0P("Attestation key is not PrivateKeyEntry in keystore");
                    }
                    Signature signature = Signature.getInstance(enumC267516k.mJCASignatureName);
                    signature.initSign(((KeyStore.PrivateKeyEntry) entry).getPrivateKey());
                    signature.update(bArrA1Z);
                    return C05A.A0D(C18N.A17("keyHash", ((AbstractC267216h) c0m4.get()).A00()), C18N.A17("signature", AbstractC44811L6q.A0n(signature.sign(), 2)), C18N.A17("data", AbstractC44811L6q.A0n(AbstractC44813L6s.A1Z("UTF-8", str), 2)));
                } catch (IllegalArgumentException | IllegalStateException | GeneralSecurityException e) {
                    throw new C267316i("Unable to sign data", e);
                }
            } catch (NullPointerException | UnsupportedOperationException | GeneralSecurityException | ProviderException e2) {
                throw new C267316i("Unable to get entry", e2);
            }
        } catch (C267316i e3) {
            e = e3;
            sbA0k = AnonymousClass001.A0k();
            str2 = "KeyAttestationException: ";
            AbstractC36438HSt.A1W(str2, sbA0k, e);
            String string = sbA0k.toString();
            C18960nH.A0E("CaaAppAttestationHelper", string);
            return C18O.A0x("errorMessage", string);
        } catch (Exception e4) {
            e = e4;
            C273418w.A06(this.A02).softReport("CaaAppAttestationHelper", e);
            sbA0k = AnonymousClass001.A0k();
            str2 = "Exception: ";
            AbstractC36438HSt.A1W(str2, sbA0k, e);
            String string2 = sbA0k.toString();
            C18960nH.A0E("CaaAppAttestationHelper", string2);
            return C18O.A0x("errorMessage", string2);
        }
    }
}
