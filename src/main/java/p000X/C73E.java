package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.73E, reason: invalid class name */
/* loaded from: classes4.dex */
public final /* synthetic */ class C73E implements InterfaceC09210Jk, InterfaceC164357m1 {
    public final /* synthetic */ Function1 A00;

    public C73E(Function1 function1) {
        this.A00 = function1;
    }

    @Override // p000X.InterfaceC164357m1
    public /* synthetic */ boolean ApN() {
        return false;
    }

    @Override // p000X.InterfaceC164357m1
    public /* synthetic */ boolean B9X() {
        return false;
    }

    @Override // p000X.InterfaceC164357m1
    public final /* synthetic */ Object DFZ(Object obj) {
        return this.A00.invoke(obj);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC164357m1) && (obj instanceof InterfaceC09210Jk)) {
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
