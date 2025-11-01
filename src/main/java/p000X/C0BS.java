package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.0BS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0BS implements InterfaceC17470kT {
    public final Function2 A00;
    public final InterfaceC17470kT A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        C0OU c0ou;
        C0M7 c0m7;
        C0BS c0bs;
        if (interfaceC09350Kg instanceof C0OU) {
            c0ou = (C0OU) interfaceC09350Kg;
            int i = c0ou.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                int i2 = i - Integer.MIN_VALUE;
                c0ou.label = i2;
                c0m7 = i2;
            } else {
                c0ou = new C0OU(interfaceC09350Kg, this);
                c0m7 = i;
            }
        }
        Object obj = c0ou.result;
        C0AY c0ay = C0AY.A02;
        int i3 = c0ou.label;
        try {
            if (i3 == 0) {
                C0AX.A01(obj);
                C09030Hz c09030Hz = new C09030Hz(c0ou.getContext(), this.A01);
                Function2 function2 = this.A00;
                c0ou.L$0 = this;
                c0ou.L$1 = c09030Hz;
                c0ou.label = 1;
                if (function2.invoke(c09030Hz, c0ou) == c0ay) {
                    return c0ay;
                }
                c0bs = this;
                c0m7 = c09030Hz;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0M7 c0m72 = (C0M7) c0ou.L$1;
                c0bs = (C0BS) c0ou.L$0;
                C0AX.A01(obj);
                c0m7 = c0m72;
            }
            c0m7.releaseIntercepted();
            InterfaceC17470kT interfaceC17470kT = c0bs.A01;
            if (interfaceC17470kT instanceof C0BS) {
                c0ou.L$0 = null;
                c0ou.L$1 = null;
                c0ou.label = 2;
                if (((C0BS) interfaceC17470kT).A00(c0ou) == c0ay) {
                    return c0ay;
                }
            }
            return C0Es.A00;
        } catch (Throwable th) {
            c0m7.releaseIntercepted();
            throw th;
        }
    }

    @Override // p000X.InterfaceC17470kT
    public Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return this.A01.emit(obj, interfaceC09350Kg);
    }

    public C0BS(Function2 function2, InterfaceC17470kT interfaceC17470kT) {
        this.A01 = interfaceC17470kT;
        this.A00 = function2;
    }
}
