package p000X;

import com.facebook.user.model.User;

/* renamed from: X.DNr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28141DNr implements InterfaceC36290HMq {
    public final /* synthetic */ C36624HaZ A00;
    public final /* synthetic */ InterfaceC44543KyP A01;

    public C28141DNr(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP) {
        this.A01 = interfaceC44543KyP;
        this.A00 = c36624HaZ;
    }

    @Override // p000X.InterfaceC36290HMq
    public void C3l(User user) {
        InterfaceC44543KyP interfaceC44543KyP = this.A01;
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A02(user.A17);
        AbstractC36680HbT.A00(this.A00, c36443HSz.A01(), interfaceC44543KyP);
    }
}
