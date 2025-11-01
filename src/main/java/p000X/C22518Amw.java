package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Amw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22518Amw implements InterfaceC09210Jk {

    /* renamed from: $t */
    public final int f956$t;
    public final Object A00;

    public C22518Amw(Function1 function1, int i) {
        this.f956$t = i;
        C24750yX.A0G(function1, 1);
        this.A00 = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        int i;
        boolean z;
        boolean z2;
        Object functionDelegate;
        boolean z3;
        switch (this.f956$t) {
            case 0:
                i = 0;
                z3 = !(obj instanceof C22518Amw) && ((C22518Amw) obj).f956$t == i;
                z2 = false;
                if (z3 && (obj instanceof InterfaceC09210Jk)) {
                    functionDelegate = this.A00;
                    return AbstractC22358AkJ.A1b(obj, functionDelegate);
                }
                return z2;
            case 1:
                if (obj instanceof C22518Amw) {
                    z = true;
                    if (((C22518Amw) obj).f956$t != 1) {
                    }
                    z2 = false;
                    if (z && (obj instanceof InterfaceC09210Jk)) {
                        functionDelegate = getFunctionDelegate();
                        return AbstractC22358AkJ.A1b(obj, functionDelegate);
                    }
                    return z2;
                }
                z = false;
                z2 = false;
                if (z) {
                    functionDelegate = getFunctionDelegate();
                    return AbstractC22358AkJ.A1b(obj, functionDelegate);
                }
                return z2;
            case 2:
                i = 2;
                if (obj instanceof C22518Amw) {
                    break;
                }
                z2 = false;
                if (z3) {
                    functionDelegate = this.A00;
                    return AbstractC22358AkJ.A1b(obj, functionDelegate);
                }
                return z2;
            default:
                if (obj instanceof C22518Amw) {
                    z3 = true;
                    if (((C22518Amw) obj).f956$t != 3) {
                    }
                    z2 = false;
                    if (z3) {
                    }
                    return z2;
                }
                z2 = false;
                if (z3) {
                }
                return z2;
        }
    }

    @Override // p000X.InterfaceC09210Jk
    public final C0RO getFunctionDelegate() {
        return 1 - this.f956$t != 0 ? (C0RO) this.A00 : new C0L1(1, this.A00, B3Z.class, "pauseProgress", "pauseProgress(Z)V", 0);
    }

    public final int hashCode() {
        return (1 - this.f956$t != 0 ? this.A00 : getFunctionDelegate()).hashCode();
    }

    public C22518Amw(Object obj, int i) {
        this.f956$t = i;
        this.A00 = obj;
    }
}
