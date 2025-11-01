package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.DjR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C28951DjR implements InterfaceC09210Jk, E8T {
    public final /* synthetic */ Function1 A00;

    public C28951DjR(Function1 function1) {
        C24750yX.A0G(function1, 1);
        this.A00 = function1;
    }

    @Override // p000X.E8T
    public final /* synthetic */ void CZ9(int i) {
        AbstractC22353AkE.A1V(this.A00, i);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof E8T) && (obj instanceof InterfaceC09210Jk)) {
            return AbstractC22358AkJ.A1b(obj, this.A00);
        }
        return false;
    }

    @Override // p000X.InterfaceC09210Jk
    public final C0RO getFunctionDelegate() {
        return this.A00;
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }
}
