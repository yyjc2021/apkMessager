package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.DjK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C28944DjK implements InterfaceC09210Jk, E7M {
    public final /* synthetic */ Function2 A00;

    public C28944DjK(Function2 function2) {
        this.A00 = function2;
    }

    @Override // p000X.E7M
    public final /* synthetic */ boolean AEm(CJL cjl, InterfaceC78183kB interfaceC78183kB) {
        return AnonymousClass001.A1U(this.A00.invoke(cjl, interfaceC78183kB));
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof E7M) && (obj instanceof InterfaceC09210Jk)) {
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
