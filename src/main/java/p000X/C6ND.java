package p000X;

import androidx.media3.common.Timeline;

/* renamed from: X.6ND, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6ND extends C7AS {
    public static final Object A02 = new Object();
    public final Object A00;
    public final Object A01;

    public C6ND(Timeline timeline, Object obj, Object obj2) {
        super(timeline);
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.C7AS, androidx.media3.common.Timeline
    public C6LS A0E(C6LS c6ls, int i, boolean z) {
        super.A00.A0E(c6ls, i, z);
        if (AbstractC57752iI.A00(c6ls.A05, this.A00) && z) {
            c6ls.A05 = A02;
        }
        return c6ls;
    }

    @Override // p000X.C7AS, androidx.media3.common.Timeline
    public C6LW A0F(C6LW c6lw, int i, long j) {
        super.A00.A0F(c6lw, i, j);
        if (AbstractC57752iI.A00(c6lw.A0C, this.A01)) {
            c6lw.A0C = C6LW.A0G;
        }
        return c6lw;
    }
}
