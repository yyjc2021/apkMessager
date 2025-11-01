package p000X;

/* loaded from: classes5.dex */
public final class AU4 implements Runnable {
    public static final String __redex_internal_original_name = "RecordingThreadController$15";
    public final /* synthetic */ long A00;
    public final /* synthetic */ InterfaceC22228Ai6 A01;
    public final /* synthetic */ C8E4 A02;

    public AU4(InterfaceC22228Ai6 interfaceC22228Ai6, C8E4 c8e4, long j) {
        this.A02 = c8e4;
        this.A01 = interfaceC22228Ai6;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.Btg(this.A00);
    }
}
