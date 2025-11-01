package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.DVm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28343DVm implements InterfaceC22333Aju, InterfaceC21885Ac4 {

    /* renamed from: $t */
    public final int f1365$t;
    public final Object A00;

    public C28343DVm(Function2 function2, int i) {
        this.f1365$t = i;
        this.A00 = function2;
    }

    @Override // p000X.InterfaceC22333Aju
    public final void BUi(C80023nd c80023nd, Object obj) {
        C24750yX.A0G(c80023nd, 0);
        ((Function2) this.A00).invoke(c80023nd, obj);
    }
}
