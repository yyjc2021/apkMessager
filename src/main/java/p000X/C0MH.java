package p000X;

/* renamed from: X.0MH, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0MH implements InterfaceC17500kW {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0M7] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0M7] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // p000X.InterfaceC17500kW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        C09020Hy c09020Hy;
        ?? r1;
        if (interfaceC09350Kg instanceof C09020Hy) {
            c09020Hy = (C09020Hy) interfaceC09350Kg;
            int i = c09020Hy.label;
            r1 = -2147483648;
            if ((i & Integer.MIN_VALUE) != 0) {
                c09020Hy.label = i - Integer.MIN_VALUE;
            } else {
                c09020Hy = new C09020Hy(interfaceC09350Kg, this);
            }
        }
        Object obj = c09020Hy.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c09020Hy.label;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                C09030Hz c09030Hz = new C09030Hz(c09020Hy.getContext(), interfaceC17470kT);
                c09020Hy.L$0 = c09030Hz;
                c09020Hy.label = 1;
                Object objInvoke = ((C07400Ar) this).A00.invoke(c09030Hz, c09020Hy);
                r1 = c09030Hz;
                if (objInvoke == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0M7 c0m7 = (C0M7) c09020Hy.L$0;
                C0AX.A01(obj);
                r1 = c0m7;
            }
            r1.releaseIntercepted();
            return C0Es.A00;
        } catch (Throwable th) {
            r1.releaseIntercepted();
            throw th;
        }
    }
}
