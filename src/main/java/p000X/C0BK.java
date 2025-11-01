package p000X;

import java.util.concurrent.CancellationException;

/* renamed from: X.0BK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0BK implements InterfaceC17470kT {
    public final /* synthetic */ C03G A00;
    public final /* synthetic */ C4D0 A01;
    public final /* synthetic */ InterfaceC17470kT A02;
    public final /* synthetic */ C07310Af A03;

    public C0BK(C03G c03g, C4D0 c4d0, InterfaceC17470kT interfaceC17470kT, C07310Af c07310Af) {
        this.A00 = c03g;
        this.A01 = c4d0;
        this.A03 = c07310Af;
        this.A02 = interfaceC17470kT;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C0BW c0bw;
        C0BK c0bk;
        if (interfaceC09350Kg instanceof C0BW) {
            c0bw = (C0BW) interfaceC09350Kg;
            int i = c0bw.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0bw.label = i - Integer.MIN_VALUE;
            } else {
                c0bw = new C0BW(interfaceC09350Kg, this);
            }
        }
        Object obj2 = c0bw.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c0bw.label;
        if (i2 == 0) {
            if (obj2 instanceof C0AK) {
                C0AX.A01(obj2);
            }
            InterfaceC880948m interfaceC880948m = (InterfaceC880948m) this.A00.element;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(new CancellationException() { // from class: X.0PN
                    @Override // java.lang.Throwable
                    public Throwable fillInStackTrace() {
                        setStackTrace(new StackTraceElement[0]);
                        return this;
                    }
                });
                c0bw.L$0 = this;
                c0bw.L$1 = obj;
                c0bw.L$2 = interfaceC880948m;
                c0bw.label = 1;
                if (interfaceC880948m.Bcs(c0bw) == c0ay) {
                    return c0ay;
                }
            }
            c0bk = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            obj = c0bw.L$1;
            c0bk = (C0BK) c0bw.L$0;
            if (obj2 instanceof C0AK) {
                C0AX.A01(obj2);
            }
        }
        C03G c03g = c0bk.A00;
        C4D0 c4d0 = c0bk.A01;
        c03g.element = AbstractC42681u7.A02(C0RG.A0N, null, new C0BX(obj, null, c0bk.A02, c0bk.A03), c4d0, 1);
        return C0Es.A00;
    }
}
