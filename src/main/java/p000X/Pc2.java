package p000X;

import androidx.media3.common.Timeline;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Pc2 extends C6NF {
    public final /* synthetic */ C52124Pby A00;

    public Pc2(Timeline timeline, C52124Pby c52124Pby) {
        this.A00 = c52124Pby;
        super.A00 = timeline;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C6NF, androidx.media3.common.Timeline
    public C6LS A0E(C6LS c6ls, int i, boolean z) {
        super.A0E(c6ls, i, z);
        c6ls.A06 = true;
        return c6ls;
    }

    @Override // p000X.C6NF, androidx.media3.common.Timeline
    public C6LW A0F(C6LW c6lw, int i, long j) {
        super.A0F(c6lw, i, j);
        c6lw.A0E = true;
        return c6lw;
    }
}
