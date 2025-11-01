package p000X;

import android.content.SharedPreferences;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NM4 {
    public SharedPreferences A00;
    public NEt A01;
    public M7G A02;
    public String A03;
    public List A04;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.NM4) */
    public static synchronized PublicKey A00(NM4 nm4, String str) {
        PublicKey publicKey;
        synchronized (nm4) {
            NEt nEt = nm4.A01;
            C06D.A02(nEt);
            Certificate certificate = nEt.A01.getCertificate(AbstractC10760Rg.A0Z(nm4.A03, str));
            publicKey = certificate == null ? null : certificate.getPublicKey();
        }
        return publicKey;
    }

    public static Signature A01(NM4 nm4, String str) throws GeneralSecurityException {
        PrivateKey privateKey;
        Signature signature;
        if (str.equalsIgnoreCase("MFT_TRUSTED_DEVICE")) {
            M7X m7x = new M7X("autofill_key");
            signature = Signature.getInstance("SHA256withRSA");
            privateKey = m7x.A01.getPrivate();
        } else {
            NEt nEt = nm4.A01;
            if (nEt == null) {
                throw AbstractC44810L6p.A0w("Key Store is null!");
            }
            String strA0Z = AbstractC10760Rg.A0Z(nm4.A03, str);
            KeyStore keyStore = nEt.A01;
            C06D.A02(keyStore);
            privateKey = (PrivateKey) keyStore.getKey(strA0Z, null);
            signature = Signature.getInstance("RSA".equalsIgnoreCase(privateKey.getAlgorithm()) ? "SHA256withRSA" : "SHA256withECDSA");
        }
        signature.initSign(privateKey);
        return signature;
    }

    public static HashMap A02(NM4 nm4) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(nm4.A00.getAll());
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if ((entryA13.getValue() instanceof String) && AnonymousClass001.A0j(entryA13).startsWith(nm4.A03)) {
                mapA0w.put(AnonymousClass001.A0j(entryA13).substring(nm4.A03.length()), entryA13.getValue());
            }
        }
        return mapA0w;
    }

    public C48643NDz A03() throws NoSuchAlgorithmException {
        PublicKey publicKeyA00 = A00(this, "MFT_TRUSTED_DEVICE");
        if (publicKeyA00 == null) {
            return null;
        }
        String strA0l = AbstractC44811L6q.A0l(publicKeyA00.getEncoded());
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(publicKeyA00.getEncoded());
        return C48643NDz.A01(C0RG.A00, "MFT_TRUSTED_DEVICE", AbstractC44812L6r.A16(messageDigest.digest()), strA0l, AbstractC44811L6q.A0m(publicKeyA00.getEncoded()), "MFT_TRUSTED_DEVICE", AnonymousClass001.A0t());
    }

    public C48643NDz A04(C46981MZb c46981MZb, C48643NDz c48643NDz) {
        C06D.A05(c48643NDz.A06.equalsIgnoreCase(c46981MZb.A04), "Local Auth Ticket and Server At fingerprint does not match");
        String str = c48643NDz.A04;
        String str2 = c46981MZb.A02;
        C06D.A02(str2);
        C06D.A05(str.equalsIgnoreCase(str2), "Auth Ticket and Server AT Type is differ!");
        C48643NDz c48643NDzA00 = C48643NDz.A00(c46981MZb, c48643NDz.A02, c48643NDz.A03, c48643NDz.A08, c48643NDz.A09, System.currentTimeMillis());
        String str3 = c48643NDzA00.A03;
        this.A00.edit().putString(AbstractC10760Rg.A0Z(this.A03, str3), c48643NDzA00.A07).apply();
        this.A04.add(c48643NDzA00);
        return c48643NDzA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C48643NDz A05(String str, List list) throws NoSuchAlgorithmException {
        Integer num;
        String strA16;
        String strA0l;
        String strA0m;
        String strA0e = "MFT_TRUSTED_DEVICE";
        if ("MFT_TRUSTED_DEVICE".equalsIgnoreCase(str)) {
            M7X m7x = new M7X("autofill_key");
            num = C0RG.A0C;
            KeyPair keyPair = m7x.A01;
            PublicKey publicKey = keyPair.getPublic();
            C24750yX.A0C(publicKey);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(publicKey.getEncoded());
            strA16 = AbstractC44812L6r.A16(messageDigest.digest());
            PublicKey publicKey2 = keyPair.getPublic();
            C24750yX.A0C(publicKey2);
            strA0l = AbstractC44811L6q.A0l(publicKey2.getEncoded());
            PublicKey publicKey3 = keyPair.getPublic();
            C24750yX.A0C(publicKey3);
            strA0m = AbstractC44811L6q.A0m(publicKey3.getEncoded());
        } else {
            strA0e = C18O.A0e();
            num = C0RG.A00;
            boolean zEqualsIgnoreCase = "BIO".equalsIgnoreCase(str);
            synchronized (this) {
                NEt nEt = this.A01;
                C06D.A02(nEt);
                PublicKey publicKey4 = nEt.A01(num, AbstractC10760Rg.A0Z(this.A03, strA0e), zEqualsIgnoreCase).getPublic();
                MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                messageDigest2.update(publicKey4.getEncoded());
                strA16 = AbstractC44812L6r.A16(messageDigest2.digest());
            }
            synchronized (this) {
                synchronized (this) {
                    PublicKey publicKeyA00 = A00(this, strA0e);
                    if (publicKeyA00 == null) {
                        throw AbstractC44815L6u.A0m(strA0e, new Object[]{strA0e});
                    }
                    strA0l = AbstractC44811L6q.A0l(publicKeyA00.getEncoded());
                }
                synchronized (this) {
                    PublicKey publicKeyA002 = A00(this, strA0e);
                    if (publicKeyA002 == null) {
                        throw AbstractC44815L6u.A0m(strA0e, new Object[]{strA0e});
                    }
                    strA0m = AbstractC44811L6q.A0m(publicKeyA002.getEncoded());
                }
            }
            synchronized (this) {
            }
        }
        return C48643NDz.A01(num, str, strA16, strA0l, strA0m, strA0e, list);
    }

    public synchronized Exception A06(String str) {
        try {
            this.A00.edit().remove(AbstractC10760Rg.A0Z(this.A03, str)).apply();
            NEt nEt = this.A01;
            if (nEt != null) {
                nEt.A01.deleteEntry(AbstractC10760Rg.A0Z(this.A03, str));
            }
            List<C48643NDz> list = this.A04;
            for (C48643NDz c48643NDz : list) {
                if (str.equalsIgnoreCase(AbstractC10760Rg.A0Z(this.A03, c48643NDz.A03))) {
                    list.remove(c48643NDz);
                }
            }
            e = null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
                e = e;
                C18960nH.A0H("DefaultAuthTicketManager", "Delete AT", e);
            }
        }
        return e;
    }
}
