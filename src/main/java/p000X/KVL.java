package p000X;

/* loaded from: classes8.dex */
public final class KVL implements Runnable {
    public static final String __redex_internal_original_name = "RichVideoPlayerEventBus$postEventInUiThread$1";
    public final /* synthetic */ C7c1 A00;
    public final /* synthetic */ C6IC A01;

    public KVL(C7c1 c7c1, C6IC c6ic) {
        this.A01 = c6ic;
        this.A00 = c7c1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A04(this.A00);
    }
}
