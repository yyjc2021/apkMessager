package com.meta.compose.material3.bottomsheet;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC42831uN;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C28994Dkk;
import p000X.C43296KcQ;
import p000X.C43336Kdd;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public abstract class AnchoredDraggableKt {
    /* JADX WARN: Removed duplicated region for block: B:36:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(InterfaceC09350Kg interfaceC09350Kg, Function0 function0, Function2 function2) {
        C28994Dkk c28994Dkk;
        if (C28994Dkk.A00(2, interfaceC09350Kg)) {
            c28994Dkk = (C28994Dkk) interfaceC09350Kg;
            int i = c28994Dkk.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28994Dkk.A00 = i - Integer.MIN_VALUE;
            } else {
                c28994Dkk = new C28994Dkk(2, interfaceC09350Kg);
            }
        }
        Object obj = c28994Dkk.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c28994Dkk.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                C43336Kdd c43336Kdd = new C43336Kdd(function0, function2, null, 5);
                c28994Dkk.A00 = 1;
                if (AbstractC42831uN.A00(c28994Dkk, c43336Kdd) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
        } catch (C43296KcQ unused) {
        }
        return C0Es.A00;
    }
}
