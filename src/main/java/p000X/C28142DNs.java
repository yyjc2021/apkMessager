package p000X;

import com.facebook.user.model.User;

/* renamed from: X.DNs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28142DNs implements InterfaceC36290HMq {
    public final /* synthetic */ C118825ig A00;
    public final /* synthetic */ HTZ A01;
    public final /* synthetic */ InterfaceC44543KyP A02;

    public C28142DNs(C118825ig c118825ig, HTZ htz, InterfaceC44543KyP interfaceC44543KyP) {
        this.A01 = htz;
        this.A02 = interfaceC44543KyP;
        this.A00 = c118825ig;
    }

    @Override // p000X.InterfaceC36290HMq
    public void C3l(User user) {
        HTZ htz = this.A01;
        InterfaceC44543KyP interfaceC44543KyP = this.A02;
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A02(user.A17);
        AbstractC36766Hcw.A01(htz, this.A00, c36443HSz.A01(), interfaceC44543KyP);
    }
}
