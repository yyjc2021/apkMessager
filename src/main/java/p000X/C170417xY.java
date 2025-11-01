package p000X;

import java.util.List;

/* renamed from: X.7xY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170417xY implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final C7p1 A01;
    public final InterfaceC22133AgJ A02;

    public C170417xY(InterfaceC44631Kzp interfaceC44631Kzp, InterfaceC22133AgJ interfaceC22133AgJ) {
        this.A02 = interfaceC22133AgJ;
        this.A00 = EnumC149266xR.A0w;
        this.A01 = new C7p1(new C7xZ(), interfaceC44631Kzp);
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        if (!this.A01.BZY(interfaceC21908AcS, i)) {
            return c1gb;
        }
        C2GO c2goA00 = C2GL.A00(c44101wk);
        c2goA00.A2P(c1gb);
        c2goA00.A27(new C186278pj(interfaceC21908AcS));
        c2goA00.A2F(this.A02.BWl(((C131016Ek) interfaceC21908AcS).A00));
        return c2goA00.A2N();
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }

    public C170417xY() {
        this(null, C147256tw.A00);
    }
}
