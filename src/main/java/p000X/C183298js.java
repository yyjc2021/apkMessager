package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.8js, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C183298js {
    public final C183548kP A00;
    public final InterfaceC17960lN A01;

    public C183298js(C62Z c62z, InterfaceC17960lN interfaceC17960lN) {
        C24750yX.A0G(c62z, 1);
        C24750yX.A0G(interfaceC17960lN, 2);
        this.A01 = interfaceC17960lN;
        C183548kP c183548kP = new C183548kP(c62z.A00.A00("Pages"), 128, Integer.MAX_VALUE);
        c62z.A01.CmS(c183548kP);
        this.A00 = c183548kP;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.8js) */
    public static final synchronized void A00(C183298js c183298js, Object obj, Object obj2, long j) {
        synchronized (c183298js) {
            C183548kP c183548kP = c183298js.A00;
            C183308jt c183308jt = new C183308jt();
            c183308jt.A01 = obj2;
            c183308jt.A00 = j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c183548kP.A06(obj, c183308jt);
        }
    }

    public final synchronized Object A01(Object obj, long j) {
        C183548kP c183548kP = this.A00;
        C183308jt c183308jt = (C183308jt) c183548kP.A05(obj);
        if (c183308jt != null) {
            if (c183308jt.A00 > j) {
                return c183308jt.A01;
            }
            synchronized (c183548kP) {
                Object objRemove = c183548kP.A07.remove(obj);
                if (objRemove != null) {
                    int iA00 = c183548kP.A01 - C183548kP.A00(c183548kP, obj, objRemove);
                    c183548kP.A01 = iA00;
                    C183548kP.A02(c183548kP, iA00);
                }
            }
        }
        return null;
    }
}
