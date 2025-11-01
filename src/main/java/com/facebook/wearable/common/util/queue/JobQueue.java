package com.facebook.wearable.common.util.queue;

import kotlin.jvm.functions.Function1;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C28997Dkn;
import p000X.C42911uX;
import p000X.C48M;
import p000X.InterfaceC09350Kg;

/* loaded from: classes10.dex */
public final class JobQueue {
    public final C48M A00 = new C42911uX();

    /* JADX WARN: Removed duplicated region for block: B:46:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        C28997Dkn c28997Dkn;
        C48M c48m;
        if (C28997Dkn.A00(14, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 14);
            }
        }
        Object objInvoke = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objInvoke);
                c48m = this.A00;
                c28997Dkn.A01 = function1;
                c28997Dkn.A02 = c48m;
                c28997Dkn.A00 = 1;
                if (c48m.Bej(c28997Dkn) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    c48m = (C48M) c28997Dkn.A01;
                    try {
                        C0AX.A01(objInvoke);
                        c48m.DGa(null);
                        return objInvoke;
                    } catch (Throwable th) {
                        th = th;
                        c48m.DGa(null);
                        throw th;
                    }
                }
                c48m = (C48M) c28997Dkn.A02;
                function1 = (Function1) c28997Dkn.A01;
                C0AX.A01(objInvoke);
            }
            c28997Dkn.A01 = c48m;
            c28997Dkn.A02 = null;
            c28997Dkn.A00 = 2;
            objInvoke = function1.invoke(c28997Dkn);
            if (objInvoke == c0ay) {
                return c0ay;
            }
            c48m.DGa(null);
            return objInvoke;
        } catch (Throwable th2) {
            th = th2;
            c48m.DGa(null);
            throw th;
        }
    }
}
