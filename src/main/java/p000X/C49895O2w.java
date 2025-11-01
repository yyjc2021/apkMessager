package p000X;

import android.content.Context;

/* renamed from: X.O2w, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49895O2w implements OVN {
    @Override // p000X.OVN
    public final C48067Mt1 Cui(Context context, OXE oxe, String str) {
        C48067Mt1 c48067Mt1 = new C48067Mt1();
        int i = 1;
        int iDNs = oxe.DNs(context, str);
        c48067Mt1.A01 = iDNs;
        if (iDNs == 0) {
            int iDNS = oxe.DNS(context, str);
            c48067Mt1.A00 = iDNS;
            if (iDNS != 0) {
                i = -1;
                c48067Mt1.A02 = i;
            }
        } else {
            c48067Mt1.A02 = i;
        }
        return c48067Mt1;
    }
}
