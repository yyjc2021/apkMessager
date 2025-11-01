package p000X;

/* loaded from: classes9.dex */
public final class N04 {
    public final /* synthetic */ C118825ig A00;
    public final /* synthetic */ HTZ A01;
    public final /* synthetic */ InterfaceC44543KyP A02;
    public final /* synthetic */ InterfaceC44543KyP A03;

    public N04(C118825ig c118825ig, HTZ htz, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2) {
        this.A02 = interfaceC44543KyP;
        this.A01 = htz;
        this.A00 = c118825ig;
        this.A03 = interfaceC44543KyP2;
    }

    public void A00(Integer num) {
        InterfaceC44543KyP interfaceC44543KyP = this.A02;
        if (interfaceC44543KyP != null) {
            HTZ htz = this.A01;
            C118825ig c118825ig = this.A00;
            String str = num == C0RG.A01 ? "forward" : "back";
            C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(c118825ig);
            c36443HSzA0k.A03(str);
            AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA0k, interfaceC44543KyP);
        }
    }
}
