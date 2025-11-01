package p000X;

/* renamed from: X.HaN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36612HaN implements InterfaceC44333Kut {
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ C36638Han A01;

    public C36612HaN(C2JG c2jg, C36638Han c36638Han) {
        this.A01 = c36638Han;
        this.A00 = c2jg;
    }

    @Override // p000X.InterfaceC44333Kut
    public /* bridge */ /* synthetic */ void ARg(InterfaceC44131Krb interfaceC44131Krb) {
        C36638Han c36638Han = this.A01;
        synchronized (c36638Han) {
            c36638Han.A00.add(interfaceC44131Krb);
        }
        this.A00.A06(C43851KmN.A00);
    }
}
