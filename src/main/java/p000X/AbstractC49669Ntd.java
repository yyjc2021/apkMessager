package p000X;

import android.os.Bundle;

/* renamed from: X.Ntd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC49669Ntd implements InterfaceC75903e2 {
    public C59992nu A00;

    public static Object A01(Bundle bundle, Class cls, String str) {
        if (!bundle.containsKey(str)) {
            throw AbstractC44815L6u.A0e("key %s is missing but required", new Object[]{str});
        }
        Object objCast = cls.cast(bundle.get(str));
        if (objCast != null) {
            return objCast;
        }
        throw AbstractC44815L6u.A0e("value for required key %s is null", new Object[]{str});
    }

    public abstract void A02(long j, Throwable th);

    public abstract void A03(NGZ ngz);

    /*  JADX ERROR: Types fix failed
        java.lang.NullPointerException
        */
    /* JADX WARN: Failed to calculate best type for var: r17v0 ??
    java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v0 ??
    java.lang.NullPointerException
     */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x011b: MOVE (r0 I:??[long, double]) = (r17 I:??[long, double]), block:B:41:0x011b */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x011d: INVOKE (r3 I:X.Ntd), (r0 I:long), (r2 I:java.lang.Throwable) VIRTUAL call: X.Ntd.A02(long, java.lang.Throwable):void A[MD:(long, java.lang.Throwable):void (m)], block:B:41:0x011b */
    @Override // p000X.InterfaceC75903e2
    public final void CTg(long r20) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.AbstractC49669Ntd.CTg(long):void");
    }
}
