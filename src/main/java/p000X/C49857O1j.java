package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.O1j, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49857O1j implements OXB {

    /* renamed from: $t */
    public final int f2977$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C49857O1j(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, int i) {
        this.f2977$t = i;
        this.A02 = interfaceC44543KyP;
        this.A00 = c36624HaZ;
        this.A01 = interfaceC44543KyP2;
    }

    @Override // p000X.OXB
    public void CN7(Boolean bool, Integer num, Throwable th) {
        C24750yX.A0G(th, 0);
        Map mapA0z = AbstractC165637oT.A0z("auth_factor_expired", bool, C18N.A17("exception", th.toString()), C18N.A17("remaining_attempts", AbstractC93754aD.A0s(num)));
        AbstractC44810L6p.A1H(AbstractC44812L6r.A0w(mapA0z), (InterfaceC44543KyP) this.A01, this.A00);
    }

    @Override // p000X.OXB
    public void CN9(String str) {
        C24750yX.A0G(str, 0);
        AbstractC44810L6p.A1H(AbstractC44812L6r.A0w(str), (InterfaceC44543KyP) this.A02, this.A00);
    }
}
