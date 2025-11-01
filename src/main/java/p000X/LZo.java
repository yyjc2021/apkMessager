package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LZo extends AbstractC46044LoX {
    public final /* synthetic */ NpX A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LZo(NpX npX, long[] jArr) {
        super("application/gzip");
        this.A00 = npX;
        this.A01 = jArr;
        ((AbstractC46044LoX) this).A00 = "functionids";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
