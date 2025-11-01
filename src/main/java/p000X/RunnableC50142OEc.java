package p000X;

/* renamed from: X.OEc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50142OEc implements Runnable {
    public static final String __redex_internal_original_name = "CaaAppAttestationHelper$maybeGenerateKeyPair$1$2";
    public final /* synthetic */ NF7 A00;
    public final /* synthetic */ C267316i A01;
    public final /* synthetic */ C36624HaZ A02;
    public final /* synthetic */ InterfaceC44543KyP A03;

    public RunnableC50142OEc(NF7 nf7, C267316i c267316i, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP) {
        this.A00 = nf7;
        this.A02 = c36624HaZ;
        this.A03 = interfaceC44543KyP;
        this.A01 = c267316i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NF7.A00(this.A02, this.A03, AbstractC10760Rg.A1C("KeyAttestationException: ", this.A01));
    }
}
