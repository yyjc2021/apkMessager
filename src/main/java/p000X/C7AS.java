package p000X;

import androidx.media3.common.Timeline;

/* renamed from: X.7AS, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7AS extends Timeline {
    public final Timeline A00;

    public C7AS(Timeline timeline) {
        this.A00 = timeline;
    }

    @Override // androidx.media3.common.Timeline
    public C6LS A0E(C6LS c6ls, int i, boolean z) {
        return this.A00.A0E(c6ls, i, z);
    }

    @Override // androidx.media3.common.Timeline
    public C6LW A0F(C6LW c6lw, int i, long j) {
        return this.A00.A0F(c6lw, i, j);
    }
}
