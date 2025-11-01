package p000X;

import android.view.View;
import com.facebook.messaging.audio.composer.AudioComposerContentView;

/* loaded from: classes11.dex */
public final class SLP extends HU3 {
    public final /* synthetic */ AudioComposerContentView A00;

    public SLP(AudioComposerContentView audioComposerContentView) {
        this.A00 = audioComposerContentView;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        float f = (float) c113475Ty.A09.A00;
        AudioComposerContentView audioComposerContentView = this.A00;
        C865641e c865641e = AudioComposerContentView.A0h;
        View view = audioComposerContentView.A0A;
        String str = "redBackgroundAnimation";
        if (view != null) {
            view.setScaleX(f);
            View view2 = audioComposerContentView.A0A;
            if (view2 != null) {
                view2.setScaleY(f);
                if (f <= audioComposerContentView.A00 || !audioComposerContentView.A0b) {
                    return;
                }
                audioComposerContentView.A0b = false;
                View view3 = audioComposerContentView.A0C;
                if (view3 == null) {
                    str = "whiteRecordButton";
                } else {
                    view3.setVisibility(0);
                    C113475Ty c113475Ty2 = audioComposerContentView.A0Q;
                    if (c113475Ty2 != null) {
                        c113475Ty2.A07(audioComposerContentView.A00);
                        audioComposerContentView.A0a = true;
                        return;
                    }
                    str = "whiteSpring";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
