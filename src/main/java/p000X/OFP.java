package p000X;

import android.security.keystore.StrongBoxUnavailableException;
import android.util.Base64;
import java.security.GeneralSecurityException;
import java.security.ProviderException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes9.dex */
public final class OFP implements Runnable {
    public static final String __redex_internal_original_name = "CaaAppAttestationHelper$maybeGenerateKeyPair$1";
    public final /* synthetic */ NF7 A00;
    public final /* synthetic */ C36624HaZ A01;
    public final /* synthetic */ InterfaceC44543KyP A02;
    public final /* synthetic */ C03G A03;
    public final /* synthetic */ byte[] A04;

    public OFP(NF7 nf7, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, C03G c03g, byte[] bArr) {
        this.A00 = nf7;
        this.A04 = bArr;
        this.A03 = c03g;
        this.A01 = c36624HaZ;
        this.A02 = interfaceC44543KyP;
    }

    @Override // java.lang.Runnable
    public final void run() throws C267316i {
        try {
            NF7 nf7 = this.A00;
            C0M4 c0m4 = nf7.A03.A00;
            AbstractC267216h abstractC267216h = (AbstractC267216h) c0m4.get();
            byte[] bArr = this.A04;
            EnumC267516k enumC267516k = EnumC267516k.EC;
            boolean z = abstractC267216h.A01;
            try {
                C267016f.A01(enumC267516k, bArr, true, z);
            } catch (ProviderException e) {
                if (!(e instanceof StrongBoxUnavailableException)) {
                    throw new C267316i("Unable to generate attested key", e);
                }
                try {
                    C267016f.A01(enumC267516k, bArr, false, z);
                } catch (ProviderException e2) {
                    throw new C267316i("Unable to generate attested key", e2);
                }
            }
            C03G c03g = this.A03;
            c03g.element = ((AbstractC267216h) c0m4.get()).A00();
            try {
                List<Certificate> listAsList = Arrays.asList(((AbstractC267216h) c0m4.get()).A00.A00.getCertificateChain("w6CmevIyM/PL6Q5uUDw="));
                StringBuilder sbA0k = AnonymousClass001.A0k();
                try {
                    for (Certificate certificate : listAsList) {
                        sbA0k.append("-----BEGIN CERTIFICATE-----\n");
                        sbA0k.append(Base64.encodeToString(certificate.getEncoded(), 0));
                        sbA0k.append("-----END CERTIFICATE-----\n");
                    }
                    String strTrim = sbA0k.toString().trim();
                    nf7.A00.post(new OFO(nf7, this.A01, this.A02, strTrim, c03g));
                } catch (CertificateEncodingException e3) {
                    throw new C267316i("Unable to encode attestation certificates", e3);
                }
            } catch (NullPointerException | GeneralSecurityException e4) {
            }
        } catch (C267316i e5) {
            NF7 nf72 = this.A00;
            nf72.A00.post(new RunnableC50142OEc(nf72, e5, this.A01, this.A02));
        } catch (Exception e6) {
            NF7.A00(this.A01, this.A02, AbstractC10760Rg.A1C("Exception: ", e6));
        }
    }
}
