package p000X;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.facebook.audiofiltercore.interfaces.AudioInput;

/* renamed from: X.RcF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55193RcF extends Thread {
    public static final String __redex_internal_original_name = "AudioSamplesReaderImpl$AudioTrackThread";
    public final /* synthetic */ QKA A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public C55193RcF(QKA qka) {
        String strA00 = AbstractC165597oP.A00(288);
        this.A00 = qka;
        super(strA00);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        AbstractC13400bm.A00(-19, 1349873502);
        while (true) {
            QKA qka = this.A00;
            if (!qka.A05) {
                return;
            }
            try {
                AnonymousClass066.A00(qka.A02);
                AnonymousClass066.A00(qka.A00);
                AnonymousClass066.A00(qka.A04);
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                AudioInput audioInput = qka.A02;
                short[] sArr = qka.A04;
                if (audioInput.read(sArr, sArr.length) > 0) {
                    long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
                    C209519xh c209519xh = qka.A03;
                    c209519xh.A0F += jElapsedRealtimeNanos2;
                    c209519xh.A0E++;
                }
                AudioTrack audioTrack = qka.A00;
                short[] sArr2 = qka.A04;
                audioTrack.write(sArr2, 0, sArr2.length);
            } catch (Exception e) {
                C18960nH.A05(QKA.class, "Exception", e);
                return;
            }
        }
    }
}
