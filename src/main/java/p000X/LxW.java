package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LxW extends LxZ {
    public final /* synthetic */ Nw9 A00;

    public LxW(Nw9 nw9, Throwable th) {
        this.A00 = nw9;
        C24750yX.A0G(th, 1);
        ((LxZ) this).A00 = th;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
