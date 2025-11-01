package p000X;

/* loaded from: classes5.dex */
public final class AUH implements Runnable {
    public static final String __redex_internal_original_name = "RtcExpressionCircularEffectsAdapter$remoteEffectSharedStateListener$1$onPeerEffectChanged$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C8JB A01;
    public final /* synthetic */ C9AM A02;

    public AUH(C8JB c8jb, C9AM c9am, long j) {
        this.A01 = c8jb;
        this.A00 = j;
        this.A02 = c9am;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A02.A08(this.A01.A0B(Long.valueOf(this.A00)));
    }
}
