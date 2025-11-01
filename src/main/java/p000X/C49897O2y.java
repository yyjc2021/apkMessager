package p000X;

import android.content.Context;

/* renamed from: X.O2y, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49897O2y implements OVN {
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d A[PHI: r0
      0x001d: PHI (r0v2 int) = (r0v1 int), (r0v3 int) binds: [B:3:0x0014, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.OVN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C48067Mt1 Cui(Context context, OXE oxe, String str) {
        C48067Mt1 c48067Mt1 = new C48067Mt1();
        c48067Mt1.A00 = oxe.DNS(context, str);
        int i = 1;
        int iDNs = oxe.DNs(context, str);
        c48067Mt1.A01 = iDNs;
        int i2 = c48067Mt1.A00;
        if (i2 == 0) {
            i2 = 0;
            if (iDNs == 0) {
                i = 0;
            } else if (iDNs < i2) {
                i = -1;
            }
        }
        c48067Mt1.A02 = i;
        return c48067Mt1;
    }
}
