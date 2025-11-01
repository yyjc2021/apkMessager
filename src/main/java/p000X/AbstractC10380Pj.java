package p000X;

import kotlin.jvm.functions.Function3;

/* renamed from: X.0Pj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC10380Pj {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Throwable th, InterfaceC09350Kg interfaceC09350Kg, Function3 function3, InterfaceC17470kT interfaceC17470kT) {
        C10390Pk c10390Pk;
        if (interfaceC09350Kg instanceof C10390Pk) {
            c10390Pk = (C10390Pk) interfaceC09350Kg;
            int i = c10390Pk.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c10390Pk.label = i - Integer.MIN_VALUE;
            } else {
                c10390Pk = new C10390Pk(interfaceC09350Kg);
            }
        }
        Object obj = c10390Pk.result;
        Object obj2 = C0AY.A02;
        int i2 = c10390Pk.label;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                c10390Pk.L$0 = th;
                c10390Pk.label = 1;
                if (function3.invoke(interfaceC17470kT, th, c10390Pk) == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                th = (Throwable) c10390Pk.L$0;
                C0AX.A01(obj);
            }
            return C0Es.A00;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                AbstractC22810u3.A01(th2, th);
            }
            throw th2;
        }
    }
}
