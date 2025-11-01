package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.DjI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C28942DjI implements InterfaceC09210Jk, InterfaceC36278HMe {
    public final /* synthetic */ Function0 A00;

    public C28942DjI(Function0 function0) {
        C24750yX.A0G(function0, 1);
        this.A00 = function0;
    }

    @Override // p000X.InterfaceC36278HMe
    public final /* synthetic */ void Buc() {
        this.A00.invoke();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC36278HMe) && (obj instanceof InterfaceC09210Jk)) {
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
