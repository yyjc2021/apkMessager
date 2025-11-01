package p000X;

import com.facebook.messaging.audio.composer.AudioComposerContentView;
import com.facebook.resources.p103ui.FbTextView;

/* loaded from: classes11.dex */
public final class SLQ extends HU3 {
    public final /* synthetic */ AudioComposerContentView A00;

    public SLQ(AudioComposerContentView audioComposerContentView) {
        this.A00 = audioComposerContentView;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        float f = (float) c113475Ty.A09.A00;
        AudioComposerContentView audioComposerContentView = this.A00;
        C865641e c865641e = AudioComposerContentView.A0h;
        float f2 = audioComposerContentView.A02;
        float f3 = f2 + (f * (audioComposerContentView.A01 - f2));
        FbTextView fbTextView = audioComposerContentView.A0K;
        if (fbTextView == null) {
            C24750yX.A0O("timerView");
            throw C0RU.createAndThrow();
        }
        fbTextView.setTextSize(0, f3);
    }
}
