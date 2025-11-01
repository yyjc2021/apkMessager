package p000X;

/* renamed from: X.ASa, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21576ASa implements Runnable {
    public static final String __redex_internal_original_name = "RecordingThreadController$6";
    public final /* synthetic */ InterfaceC22248AiS A00;
    public final /* synthetic */ C8E4 A01;

    public RunnableC21576ASa(InterfaceC22248AiS interfaceC22248AiS, C8E4 c8e4) {
        this.A01 = c8e4;
        this.A00 = interfaceC22248AiS;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.release();
    }
}
