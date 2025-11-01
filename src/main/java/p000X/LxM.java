package p000X;

/* loaded from: classes9.dex */
public final class LxM extends N3m implements InterfaceC50431OSk {
    public final EnumC46653MKf A00;
    public final /* synthetic */ NGU A01;
    public final /* synthetic */ String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LxM(InterfaceC50431OSk interfaceC50431OSk, OYR oyr, NGU ngu, String str) {
        super(oyr, ngu, interfaceC50431OSk);
        this.A01 = ngu;
        this.A02 = str;
        this.A00 = EnumC46653MKf.ACKNOWLEDGE_PURCHASE;
    }

    @Override // p000X.InterfaceC50431OSk
    public void BnP(NEj nEj) {
        A03(Nv2.A00(nEj), new C29977E3s(nEj, 18));
    }
}
