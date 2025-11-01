package p000X;

/* renamed from: X.3JN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3JN {
    public String A00 = "mobile_power_stats";
    public final InterfaceC14920eO A01;
    public final InterfaceC14870eJ A02;

    public C3JN(InterfaceC14920eO interfaceC14920eO, InterfaceC14870eJ interfaceC14870eJ) {
        this.A02 = interfaceC14870eJ;
        this.A01 = interfaceC14920eO;
    }

    public final InterfaceC14920eO A00(AbstractC14600ds abstractC14600ds, String str) {
        if (abstractC14600ds == null) {
            return null;
        }
        InterfaceC14920eO interfaceC14920eO = this.A01;
        C70853Nt c70853Nt = (C70853Nt) interfaceC14920eO;
        C63082tI c63082tIA02 = C1MV.A02(c70853Nt.A00, C0RG.A00, null, this.A00, false);
        c70853Nt.A01 = c63082tIA02;
        if (c63082tIA02 == null) {
            throw AnonymousClass001.A0O();
        }
        if (!c63082tIA02.A0F()) {
            return null;
        }
        this.A02.Cr1(abstractC14600ds, interfaceC14920eO);
        interfaceC14920eO.A55("dimension", str);
        return interfaceC14920eO;
    }
}
