package p000X;

import android.view.View;
import com.facebook.messaging.audio.composer.AudioComposerContentView;

/* loaded from: classes11.dex */
public final class SLR extends HU3 {
    public final /* synthetic */ AudioComposerContentView A00;

    public SLR(AudioComposerContentView audioComposerContentView) {
        this.A00 = audioComposerContentView;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        float fA01 = (float) AbstractC36438HSt.A01(c113475Ty);
        float f = fA01 == 0.0f ? 1.0f : (fA01 * this.A00.A03) + 1.0f;
        AudioComposerContentView audioComposerContentView = this.A00;
        C865641e c865641e = AudioComposerContentView.A0h;
        View view = audioComposerContentView.A09;
        if (view != null) {
            view.setScaleX(f);
            View view2 = audioComposerContentView.A09;
            if (view2 != null) {
                view2.setScaleY(f);
                return;
            }
        }
        C24750yX.A0O("audioVolumeIndicatorView");
        throw C0RU.createAndThrow();
    }
}
