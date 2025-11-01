package p000X;

import java.io.File;

/* loaded from: classes10.dex */
public final class RVT implements Runnable {
    public static final String __redex_internal_original_name = "SegmentedTranscodeAsyncListenerImpl$onSegmentStart$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ PfG A02;
    public final /* synthetic */ RCB A03;
    public final /* synthetic */ File A04;

    public RVT(PfG pfG, RCB rcb, File file, int i, long j) {
        this.A03 = rcb;
        this.A04 = file;
        this.A02 = pfG;
        this.A00 = i;
        this.A01 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A03.A00.CSp(this.A02, this.A04, this.A00, this.A01);
    }
}
