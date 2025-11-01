package p000X;

import java.util.Iterator;

/* loaded from: classes9.dex */
public final class O7S implements Runnable {
    public static final String __redex_internal_original_name = "MoreInfoStore$MoreInfoCallbackHandler$onCallComplete$3";
    public final /* synthetic */ N14 A00;

    public O7S(N14 n14) {
        this.A00 = n14;
    }

    @Override // java.lang.Runnable
    public final void run() {
        N14 n14 = this.A00;
        Iterator itA0z = C18N.A0z(n14.A08);
        while (itA0z.hasNext()) {
            C47664MmA c47664MmA = (C47664MmA) C18N.A0o(itA0z);
            boolean zA00 = n14.A00();
            Iterator itA0z2 = C18N.A0z(c47664MmA.A00.A09);
            while (itA0z2.hasNext()) {
                ((OTC) C18N.A0o(itA0z2)).D1U(zA00);
            }
        }
    }
}
