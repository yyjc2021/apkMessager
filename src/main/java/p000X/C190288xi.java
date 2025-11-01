package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.8xi */
/* loaded from: classes5.dex */
public final class C190288xi implements InterfaceC90424Jx {
    public Function1 A00;
    public final C273418w A01 = C273518x.A00(67668);

    public final void A00() {
        if (this.A00 != null) {
            this.A00 = null;
            ((C476427v) C273418w.A0D(this.A01)).A02(this);
        }
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        C24750yX.A0G(c476527w, 0);
        c476527w.A00(39);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) {
        Function1 function1;
        C24750yX.A0G(c4gi, 0);
        if (c4gi.AVp() != 39 || (function1 = this.A00) == null) {
            return;
        }
        function1.invoke(c4gi);
    }
}
