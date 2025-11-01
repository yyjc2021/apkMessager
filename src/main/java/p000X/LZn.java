package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LZn extends AbstractC46044LoX {
    public final /* synthetic */ C49500NpT A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LZn(C49500NpT c49500NpT, long[] jArr) {
        super("application/gzip");
        this.A00 = c49500NpT;
        this.A01 = jArr;
        ((AbstractC46044LoX) this).A00 = "classids";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
