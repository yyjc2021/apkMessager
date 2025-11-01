package p000X;

import android.content.Context;

/* renamed from: X.O2x, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49896O2x implements OVN {
    /* JADX WARN: Removed duplicated region for block: B:6:0x0017 A[PHI: r1
      0x0017: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:3:0x000c, B:5:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.OVN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C48067Mt1 Cui(Context context, OXE oxe, String str) {
        C48067Mt1 c48067Mt1 = new C48067Mt1();
        int iDNS = oxe.DNS(context, str);
        c48067Mt1.A00 = iDNS;
        int i = -1;
        if (iDNS == 0) {
            i = 1;
            int iDNs = oxe.DNs(context, str);
            c48067Mt1.A01 = iDNs;
            if (iDNs != 0) {
                c48067Mt1.A02 = i;
            }
        }
        return c48067Mt1;
    }
}
