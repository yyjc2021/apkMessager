package com.facebook.common.concurrent.kotlin;

import com.google.common.util.concurrent.SettableFuture;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C22I;
import p000X.C24750yX;
import p000X.C5L5;
import p000X.C5L6;
import p000X.C5L7;
import p000X.InterfaceC09350Kg;

/* loaded from: classes4.dex */
public abstract class CompletableFutureExtensionsKt {
    public static final Object A00(C22I c22i, InterfaceC09350Kg interfaceC09350Kg) {
        C24750yX.A0G(c22i, 0);
        SettableFuture settableFutureA0f = C18N.A0f();
        c22i.A04(new C5L6(settableFutureA0f));
        return C5L7.A00(settableFutureA0f, interfaceC09350Kg);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(C22I c22i, InterfaceC09350Kg interfaceC09350Kg) {
        C5L5 c5l5;
        if (interfaceC09350Kg instanceof C5L5) {
            c5l5 = (C5L5) interfaceC09350Kg;
            int i = c5l5.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5l5.label = i - Integer.MIN_VALUE;
            } else {
                c5l5 = new C5L5(interfaceC09350Kg);
            }
        }
        Object objA00 = c5l5.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c5l5.label;
        if (i2 == 0) {
            if (objA00 instanceof C0AK) {
                C0AX.A01(objA00);
            }
            C24750yX.A0G(c22i, 0);
            SettableFuture settableFuture = new SettableFuture();
            c22i.A04(new C5L6(settableFuture));
            c5l5.label = 1;
            objA00 = C5L7.A00(settableFuture, c5l5);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            if (objA00 instanceof C0AK) {
                C0AX.A01(objA00);
            }
        }
        if (objA00 != null) {
            return objA00;
        }
        throw AnonymousClass001.A0P("Non-nullable CompletableFuture returned a null result");
    }
}
