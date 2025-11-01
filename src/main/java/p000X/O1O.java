package p000X;

import java.util.Map;

/* loaded from: classes9.dex */
public final class O1O implements OX8 {
    public final /* synthetic */ C36624HaZ A00;
    public final /* synthetic */ InterfaceC44543KyP A01;
    public final /* synthetic */ InterfaceC44543KyP A02;

    public O1O(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2) {
        this.A02 = interfaceC44543KyP;
        this.A00 = c36624HaZ;
        this.A01 = interfaceC44543KyP2;
    }

    @Override // p000X.OX8
    public void CN8(Throwable th) {
        C24750yX.A0G(th, 0);
        Map mapA0z = AbstractC165637oT.A0z("auth_factor_expired", null, C18N.A17("exception", th.toString()), C18N.A17("remaining_attempts", null));
        InterfaceC44543KyP interfaceC44543KyP = this.A01;
        AbstractC36680HbT.A00(this.A00, AbstractC44812L6r.A0w(mapA0z), interfaceC44543KyP);
    }

    @Override // p000X.OX8
    public void CN9(String str) {
        InterfaceC44543KyP interfaceC44543KyP = this.A02;
        AbstractC36680HbT.A00(this.A00, AbstractC44812L6r.A0x(str), interfaceC44543KyP);
    }
}
