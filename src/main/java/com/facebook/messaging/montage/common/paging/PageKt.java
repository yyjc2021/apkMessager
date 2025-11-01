package com.facebook.messaging.montage.common.paging;

import kotlin.jvm.functions.Function2;
import p000X.AbstractC26039CPi;
import p000X.AnonymousClass001;
import p000X.BTS;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C29006Dkw;
import p000X.C4U;
import p000X.C4V;
import p000X.C4W;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public abstract class PageKt {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(BTS bts, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        C29006Dkw c29006Dkw;
        if (C29006Dkw.A02(32, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(32, interfaceC09350Kg);
            }
        }
        Object objInvoke = c29006Dkw.A02;
        Object obj = C0AY.A02;
        int i2 = c29006Dkw.A00;
        if (i2 == 0) {
            C0AX.A01(objInvoke);
            Object obj2 = bts.A00;
            c29006Dkw.A01 = bts;
            c29006Dkw.A00 = 1;
            objInvoke = function2.invoke(obj2, c29006Dkw);
            if (objInvoke == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            bts = (BTS) c29006Dkw.A01;
            C0AX.A01(objInvoke);
        }
        return new BTS(23, objInvoke, bts.A01);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(AbstractC26039CPi abstractC26039CPi, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        C29006Dkw c29006Dkw;
        Throwable th;
        if (C29006Dkw.A02(33, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(33, interfaceC09350Kg);
            }
        }
        Object objA00 = c29006Dkw.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006Dkw.A00;
        if (i2 != 0) {
            if (i2 == 1) {
                C0AX.A01(objA00);
                return new C4U(objA00);
            }
            if (i2 == 2) {
                th = (Throwable) c29006Dkw.A01;
                C0AX.A01(objA00);
                return new C4V(objA00, th);
            }
            if (i2 != 3) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
            return new C4W(objA00);
        }
        C0AX.A01(objA00);
        if (abstractC26039CPi instanceof C4U) {
            BTS bts = (BTS) ((C4U) abstractC26039CPi).A00;
            c29006Dkw.A00 = 1;
            objA00 = A00(bts, c29006Dkw, function2);
            if (objA00 == c0ay) {
                return c0ay;
            }
            return new C4U(objA00);
        }
        objA00 = null;
        if (!(abstractC26039CPi instanceof C4V)) {
            if (!(abstractC26039CPi instanceof C4W)) {
                throw C18N.A16();
            }
            BTS bts2 = (BTS) ((C4W) abstractC26039CPi).A00;
            if (bts2 != null) {
                c29006Dkw.A00 = 3;
                objA00 = A00(bts2, c29006Dkw, function2);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            return new C4W(objA00);
        }
        C4V c4v = (C4V) abstractC26039CPi;
        th = c4v.A01;
        BTS bts3 = (BTS) c4v.A00;
        if (bts3 != null) {
            c29006Dkw.A01 = th;
            c29006Dkw.A00 = 2;
            objA00 = A00(bts3, c29006Dkw, function2);
            if (objA00 == c0ay) {
                return c0ay;
            }
        }
        return new C4V(objA00, th);
    }
}
