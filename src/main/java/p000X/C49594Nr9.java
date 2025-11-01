package p000X;

/* renamed from: X.Nr9, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49594Nr9 implements HP6 {
    public final /* synthetic */ C36624HaZ A00;
    public final /* synthetic */ InterfaceC44543KyP A01;
    public final /* synthetic */ InterfaceC44543KyP A02;

    public C49594Nr9(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2) {
        this.A02 = interfaceC44543KyP;
        this.A00 = c36624HaZ;
        this.A01 = interfaceC44543KyP2;
    }

    @Override // p000X.HP6
    public void C4R() {
        InterfaceC44543KyP interfaceC44543KyP = this.A01;
        MjL.A00.post(new RunnableC50075OBn(this.A00, interfaceC44543KyP));
    }

    @Override // p000X.HP6
    public void onSuccess() {
        InterfaceC44543KyP interfaceC44543KyP = this.A02;
        MjL.A00.post(new RunnableC50075OBn(this.A00, interfaceC44543KyP));
    }
}
