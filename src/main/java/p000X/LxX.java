package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LxX extends LxZ {
    public final /* synthetic */ C45219La3 A00;

    public LxX(C45219La3 c45219La3, Throwable th) {
        this.A00 = c45219La3;
        C24750yX.A0G(th, 1);
        ((LxZ) this).A00 = th;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
