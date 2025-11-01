package p000X;

/* loaded from: classes9.dex */
public final class MMF extends Exception {
    public final long actualPresentationTimeUs;
    public final long expectedPresentationTimeUs;

    public MMF(long j, long j2) {
        super(AbstractC10760Rg.A0j("Unexpected audio track timestamp discontinuity: expected ", ", got ", j2, j));
        this.actualPresentationTimeUs = j;
        this.expectedPresentationTimeUs = j2;
    }
}
