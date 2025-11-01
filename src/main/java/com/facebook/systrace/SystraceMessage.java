package com.facebook.systrace;

import p000X.AbstractC24680yQ;
import p000X.C0zE;
import p000X.C24650yN;
import p000X.C24660yO;
import p000X.C24670yP;
import p000X.C24780ya;
import p000X.InterfaceC24810yd;

/* loaded from: classes.dex */
public abstract class SystraceMessage {
    public static final AbstractC24680yQ A02 = new C24660yO();
    public static final ThreadLocal A03 = new ThreadLocal() { // from class: X.0za
        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ Object initialValue() {
            return new C24650yN();
        }
    };
    public static final InterfaceC24810yd A00 = new C24780ya();
    public static final InterfaceC24810yd A01 = new C24670yP();

    public static AbstractC24680yQ A00(InterfaceC24810yd interfaceC24810yd, String str, long j) {
        if (!Systrace.A0F(j)) {
            return A02;
        }
        C24650yN c24650yN = (C24650yN) A03.get();
        c24650yN.A00 = j;
        c24650yN.A02 = interfaceC24810yd;
        c24650yN.A03 = str;
        C0zE c0zE = c24650yN.A01;
        for (int i = 0; i < c0zE.A00; i++) {
            c0zE.A01[i] = null;
        }
        c0zE.A00 = 0;
        return c24650yN;
    }
}
