package p000X;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes10.dex */
public final class RUM implements Runnable {
    public static final String __redex_internal_original_name = "AudioRecorder$FocusChangeListener$onAudioFocusChange$1";
    public final /* synthetic */ C54118Qpf A00;
    public final /* synthetic */ C50900Oge A01;
    public final /* synthetic */ CountDownLatch A02;

    public RUM(C54118Qpf c54118Qpf, C50900Oge c50900Oge, CountDownLatch countDownLatch) {
        this.A01 = c50900Oge;
        this.A00 = c54118Qpf;
        this.A02 = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A06();
        this.A02.countDown();
    }
}
