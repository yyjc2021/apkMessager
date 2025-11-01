package p000X;

import android.media.AudioManager;
import android.os.Handler;

/* loaded from: classes10.dex */
public final class Qpe implements AudioManager.OnAudioFocusChangeListener {
    public final Handler A00;
    public final /* synthetic */ C158287ba A01;

    public Qpe(Handler handler, C158287ba c158287ba) {
        this.A01 = c158287ba;
        this.A00 = handler;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(final int i) {
        this.A00.post(new Runnable() { // from class: X.RPN
            public static final String __redex_internal_original_name = "AudioFocusManager$AudioFocusListener$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                int i2;
                Qpe qpe = this.A01;
                int i3 = i;
                C158287ba c158287ba = qpe.A01;
                if (i3 == -3) {
                    i2 = 3;
                } else if (i3 == -2) {
                    C158287ba.A00(c158287ba, 0);
                    i2 = 2;
                } else {
                    if (i3 != -1) {
                        if (i3 != 1) {
                            AbstractC116545dq.A04("AudioFocusManager", AbstractC10760Rg.A0V("Unknown focus change type: ", i3));
                            return;
                        } else {
                            C158287ba.A01(c158287ba, 1);
                            C158287ba.A00(c158287ba, 1);
                            return;
                        }
                    }
                    C158287ba.A00(c158287ba, -1);
                    if (c158287ba.A01 == 0) {
                        return;
                    } else {
                        i2 = 0;
                    }
                }
                C158287ba.A01(c158287ba, i2);
            }
        });
    }
}
