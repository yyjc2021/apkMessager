package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final /* synthetic */ class AWC implements InterfaceC09210Jk, InterfaceC44305KuQ {
    public final /* synthetic */ Function0 A00;

    public AWC(Function0 function0) {
        C24750yX.A0G(function0, 1);
        this.A00 = function0;
    }

    @Override // p000X.InterfaceC44305KuQ
    public final /* synthetic */ void BuN() {
        this.A00.invoke();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC44305KuQ) && (obj instanceof InterfaceC09210Jk)) {
            return C24750yX.areEqual(this.A00, ((InterfaceC09210Jk) obj).getFunctionDelegate());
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
