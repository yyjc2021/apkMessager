package p000X;

import com.facebook.orca.R$dimen.C01882;
import java.util.List;

/* renamed from: X.7u1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7u1 implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final InterfaceC44631Kzp A01;

    public C7u1(InterfaceC44631Kzp interfaceC44631Kzp) {
        this.A01 = interfaceC44631Kzp;
        this.A00 = EnumC149266xR.A0X;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        AbstractC93764aE.A0j(0, c44101wk, c1gb, interfaceC21908AcS);
        InterfaceC44631Kzp interfaceC44631Kzp = this.A01;
        if (interfaceC44631Kzp != null && !interfaceC44631Kzp.BZY(interfaceC21908AcS, i)) {
            return c1gb;
        }
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c44101wk);
        anonymousClass273A00.A2V();
        anonymousClass273A00.A0K();
        anonymousClass273A00.A2A("MessageCenterDecorator");
        AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c44101wk);
        anonymousClass273A002.A1E(C01882._name_removed__res_0x7f1900ed);
        anonymousClass273A002.A2P(c1gb);
        anonymousClass273A00.A2P(anonymousClass273A002.A00);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }

    public C7u1() {
        this(null);
    }
}
