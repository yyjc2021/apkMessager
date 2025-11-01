package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2BB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2BB extends C4E1 {
    public C4EC A00;
    public final InterfaceC90384Js A01;

    public C2BB(InterfaceC90384Js interfaceC90384Js, C2B4 c2b4) {
        super(c2b4);
        this.A01 = interfaceC90384Js;
    }

    @Override // p000X.C4E1
    public InterfaceC88494Ak A00() {
        final InterfaceC88494Ak interfaceC88494AkA00 = super.A00();
        return new InterfaceC88494Ak(interfaceC88494AkA00, this) { // from class: X.2Dt
            public final InterfaceC88494Ak A00;
            public final /* synthetic */ C2BB A01;

            {
                C24750yX.A0G(interfaceC88494AkA00, 2);
                this.A01 = this;
                this.A00 = interfaceC88494AkA00;
            }

            @Override // p000X.C4F3, p000X.C4AP
            public /* bridge */ /* synthetic */ void Cml(Object obj) {
                C24750yX.A0G(obj, 0);
                this.A00.Cml(obj);
            }

            @Override // p000X.C4EC
            @NeverInline
            public void DG0(C4K0 c4k0) {
                C24750yX.A0G(c4k0, 0);
                this.A00.DG0(c4k0);
            }

            @Override // p000X.C4F3
            public /* bridge */ /* synthetic */ Object get(int i) {
                try {
                    return this.A00.get(i);
                } catch (OutOfMemoryError e) {
                    C2BB c2bb = this.A01;
                    C4EC c4ec = c2bb.A00;
                    if (c4ec == null || !C18P.A1U(c2bb.A01)) {
                        throw e;
                    }
                    C4K0 c4k0 = C4K0.A08;
                    c4ec.DG0(c4k0);
                    DG0(c4k0);
                    return this.A00.get(i);
                }
            }
        };
    }
}
