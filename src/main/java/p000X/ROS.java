package p000X;

/* loaded from: classes10.dex */
public final class ROS implements Runnable {
    public static final String __redex_internal_original_name = "TransferProgressAsyncListener$onStart$1";
    public final /* synthetic */ R4W A00;

    public ROS(R4W r4w) {
        this.A00 = r4w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A00.onStart();
    }
}
