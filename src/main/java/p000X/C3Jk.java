package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3Jk, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Jk {
    public final InterfaceC90214Iw A00;
    public final InterfaceC90214Iw A01;

    @NeverInline
    public C3Jk(InterfaceC90214Iw interfaceC90214Iw, InterfaceC90214Iw interfaceC90214Iw2) {
        this.A01 = interfaceC90214Iw;
        this.A00 = interfaceC90214Iw2;
    }

    @NeverInline
    public final C2YN A00() {
        return new C2YN((InterfaceC88934Cs) this.A00.ACT(), (InterfaceC90404Ju) this.A01.ACT());
    }

    public final void A01(Function1 function1) {
        function1.invoke(this.A01);
    }
}
