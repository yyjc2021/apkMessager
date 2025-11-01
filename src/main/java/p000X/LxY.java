package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LxY extends LxZ {
    public final /* synthetic */ NwA A00;

    public LxY(NwA nwA, Throwable th) {
        this.A00 = nwA;
        C24750yX.A0G(th, 1);
        ((LxZ) this).A00 = th;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
