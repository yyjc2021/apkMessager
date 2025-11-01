package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import java.util.List;

/* renamed from: X.99K */
/* loaded from: classes5.dex */
public final class C99K extends AnimatorListenerAdapter {

    /* renamed from: $t */
    public final int f654$t;
    public final Object A00;
    public final Object A01;

    public C99K(Object obj, Object obj2, int i) {
        this.f654$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        VoiceVisualizer voiceVisualizer;
        float f;
        if (this.f654$t != 0) {
            C8tQ c8tQ = (C8tQ) this.A01;
            VoiceVisualizer voiceVisualizer2 = c8tQ.A06;
            voiceVisualizer2.A05 = true;
            voiceVisualizer2.A0C.clear();
            f = 1.0f;
            voiceVisualizer2.A04((List) this.A00, 1.0f);
            voiceVisualizer = c8tQ.A06;
        } else {
            voiceVisualizer = ((A5f) this.A01).A0A;
            voiceVisualizer.A05 = true;
            voiceVisualizer.A0C.clear();
            f = 1.0f;
            voiceVisualizer.A04((List) this.A00, 1.0f);
        }
        voiceVisualizer.animate().alpha(f).setDuration(150L).setListener(null).start();
    }
}
