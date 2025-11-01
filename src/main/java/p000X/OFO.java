package p000X;

/* loaded from: classes9.dex */
public final class OFO implements Runnable {
    public static final String __redex_internal_original_name = "CaaAppAttestationHelper$maybeGenerateKeyPair$1$1";
    public final /* synthetic */ NF7 A00;
    public final /* synthetic */ C36624HaZ A01;
    public final /* synthetic */ InterfaceC44543KyP A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ C03G A04;

    public OFO(NF7 nf7, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, String str, C03G c03g) {
        this.A02 = interfaceC44543KyP;
        this.A00 = nf7;
        this.A04 = c03g;
        this.A03 = str;
        this.A01 = c36624HaZ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC44543KyP interfaceC44543KyP = this.A02;
        AbstractC36680HbT.A00(this.A01, AbstractC44812L6r.A0x(AbstractC93754aD.A0y("encodedCertificateChain", this.A03, C18N.A17("keyHash", this.A04.element))), interfaceC44543KyP);
    }
}
