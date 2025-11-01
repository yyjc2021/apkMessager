package p000X;

import android.content.Intent;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NxQ implements OUW {
    public MY2 A00;

    public static final NxQ A00() {
        NxQ nxQ = new NxQ();
        nxQ.A00 = ((N0I) C28231Dh.A01(ECH.A03(), 115295)).A01(MGg.A09);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return nxQ;
    }

    @Override // p000X.OUW
    public void Bo5(int i, int i2, Intent intent) {
        C4GG it = this.A00.A05.iterator();
        while (it.hasNext()) {
            ((N3y) it.next()).A0A(i, i2, intent);
        }
    }
}
