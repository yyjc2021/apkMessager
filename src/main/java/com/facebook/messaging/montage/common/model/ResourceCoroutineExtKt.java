package com.facebook.messaging.montage.common.model;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC26039CPi;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C29006Dkw;
import p000X.C4U;
import p000X.C4V;
import p000X.C4W;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public abstract class ResourceCoroutineExtKt {
    public static final AbstractC26039CPi A00(AbstractC26039CPi abstractC26039CPi, Function1 function1) {
        C24750yX.A0G(abstractC26039CPi, 0);
        if (abstractC26039CPi instanceof C4U) {
            return new C4U(function1.invoke(((C4U) abstractC26039CPi).A00));
        }
        if (abstractC26039CPi instanceof C4V) {
            C4V c4v = (C4V) abstractC26039CPi;
            Throwable th = c4v.A01;
            Object obj = c4v.A00;
            return new C4V(obj != null ? function1.invoke(obj) : null, th);
        }
        if (!(abstractC26039CPi instanceof C4W)) {
            throw C18N.A16();
        }
        Object obj2 = ((C4W) abstractC26039CPi).A00;
        return new C4W(obj2 != null ? function1.invoke(obj2) : null);
    }

    @NeverInline
    public static final Object A01(AbstractC26039CPi abstractC26039CPi) {
        C24750yX.A0G(abstractC26039CPi, 0);
        if (abstractC26039CPi instanceof C4U) {
            return ((C4U) abstractC26039CPi).A00;
        }
        if (abstractC26039CPi instanceof C4V) {
            return ((C4V) abstractC26039CPi).A00;
        }
        if (abstractC26039CPi instanceof C4W) {
            return ((C4W) abstractC26039CPi).A00;
        }
        throw C18N.A16();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(AbstractC26039CPi abstractC26039CPi, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        C29006Dkw c29006Dkw;
        Throwable th;
        if (C29006Dkw.A02(30, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(30, interfaceC09350Kg);
            }
        }
        Object objInvoke = c29006Dkw.A02;
        Object obj = C0AY.A02;
        int i2 = c29006Dkw.A00;
        if (i2 != 0) {
            if (i2 == 1) {
                C0AX.A01(objInvoke);
                return new C4U(objInvoke);
            }
            if (i2 == 2) {
                th = (Throwable) c29006Dkw.A01;
                C0AX.A01(objInvoke);
                return new C4V(objInvoke, th);
            }
            if (i2 != 3) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objInvoke);
            return new C4W(objInvoke);
        }
        C0AX.A01(objInvoke);
        if (abstractC26039CPi instanceof C4U) {
            Object obj2 = ((C4U) abstractC26039CPi).A00;
            c29006Dkw.A00 = 1;
            objInvoke = function2.invoke(obj2, c29006Dkw);
            if (objInvoke == obj) {
                return obj;
            }
            return new C4U(objInvoke);
        }
        objInvoke = null;
        if (!(abstractC26039CPi instanceof C4V)) {
            if (!(abstractC26039CPi instanceof C4W)) {
                throw C18N.A16();
            }
            Object obj3 = ((C4W) abstractC26039CPi).A00;
            if (obj3 != null) {
                c29006Dkw.A00 = 3;
                objInvoke = function2.invoke(obj3, c29006Dkw);
                if (objInvoke == obj) {
                    return obj;
                }
            }
            return new C4W(objInvoke);
        }
        C4V c4v = (C4V) abstractC26039CPi;
        th = c4v.A01;
        Object obj4 = c4v.A00;
        if (obj4 != null) {
            c29006Dkw.A01 = th;
            c29006Dkw.A00 = 2;
            objInvoke = function2.invoke(obj4, c29006Dkw);
            if (objInvoke == obj) {
                return obj;
            }
        }
        return new C4V(objInvoke, th);
    }
}
