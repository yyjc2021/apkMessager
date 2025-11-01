package p000X;

/* loaded from: classes5.dex */
public final class AU8 implements Runnable {
    public static final String __redex_internal_original_name = "AvRecordingTrackMuxer$4";
    public final /* synthetic */ InterfaceC55800Rpu A00;
    public final /* synthetic */ C9TU A01;
    public final /* synthetic */ C8EC A02;

    public AU8(InterfaceC55800Rpu interfaceC55800Rpu, C9TU c9tu, C8EC c8ec) {
        this.A02 = c8ec;
        this.A00 = interfaceC55800Rpu;
        this.A01 = c9tu;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.C3H(this.A01);
    }
}
