package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TCJ {
    public Object A00;
    public Object A01;

    public TCJ() {
        TKJ tkj = TKJ.A00;
        this.A01 = tkj;
        this.A00 = tkj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
