package com.facebook.wearable.common.comms.rtc.hera.util;

import kotlin.jvm.functions.Function1;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C43307Kcp;
import p000X.InterfaceC09350Kg;

/* loaded from: classes8.dex */
public abstract class Log {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(String str, String str2, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        C43307Kcp c43307Kcp;
        if (C43307Kcp.A01(0, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(interfaceC09350Kg);
            }
        }
        Object obj = c43307Kcp.A03;
        Object obj2 = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        c43307Kcp.A01 = str;
        c43307Kcp.A02 = str2;
        c43307Kcp.A00 = 1;
        Object objInvoke = function1.invoke(c43307Kcp);
        return objInvoke == obj2 ? obj2 : objInvoke;
    }
}
