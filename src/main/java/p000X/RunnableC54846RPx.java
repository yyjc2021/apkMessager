package p000X;

import android.os.SystemClock;
import com.facebook.cameracore.audiograph.AudioPipelineImpl;

/* renamed from: X.RPx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54846RPx implements Runnable {
    public static final String __redex_internal_original_name = "AudioPipelineController$AudioFocusChangeListener$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C54119Qpg A01;

    public RunnableC54846RPx(C54119Qpg c54119Qpg, int i) {
        this.A01 = c54119Qpg;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        C54119Qpg c54119Qpg = this.A01;
        AudioPipelineImpl audioPipelineImpl = c54119Qpg.A02;
        if (audioPipelineImpl != null) {
            int i2 = this.A00;
            if (i2 == -3 || i2 == -2) {
                i = 5;
            } else {
                i = -1;
                if (i2 == -1) {
                    i = 4;
                } else if (i2 == 1) {
                    i = 6;
                }
            }
            A16 a16 = c54119Qpg.A01;
            if (a16 != null) {
                a16.A03 = Integer.valueOf(i);
                a16.A01 = SystemClock.elapsedRealtime();
            }
            audioPipelineImpl.onReceivedAudioMixingMode(i);
        }
    }
}
