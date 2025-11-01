package p000X;

import java.io.IOException;

/* renamed from: X.18I, reason: invalid class name */
/* loaded from: classes.dex */
public final class C18I implements InterfaceC19730ob {

    /* renamed from: $t */
    public final int f84$t;
    public final Object A00;
    public final Object A01;

    public C18I(Object obj, Object obj2, int i) {
        this.f84$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC19730ob
    public void CI5(EnumC20320pd enumC20320pd, InterfaceC21340rU interfaceC21340rU) throws IOException {
        if (this.f84$t == 0) {
            C0F7.A00((C21070r1) this.A01, ((C21330rT) this.A00).A00);
            return;
        }
        InterfaceC20940qo interfaceC20940qo = (InterfaceC20940qo) this.A00;
        C21070r1 c21070r1 = (C21070r1) this.A01;
        InterfaceC13230bV interfaceC13230bV = (InterfaceC13230bV) interfaceC20940qo.AJC(c21070r1);
        if (interfaceC13230bV != null) {
            C22800u2.A03(interfaceC13230bV, AnonymousClass001.A0B(c21070r1), EnumC20320pd.CRITICAL_REPORT);
        }
    }
}
