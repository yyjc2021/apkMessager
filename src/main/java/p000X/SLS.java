package p000X;

import android.view.View;
import android.view.animation.Animation;
import com.facebook.messaging.audio.composer.AudioComposerContentView;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.text.SimpleVariableTextLayoutView;

/* loaded from: classes11.dex */
public final class SLS extends HU3 {
    public final /* synthetic */ AudioComposerContentView A00;

    public SLS(AudioComposerContentView audioComposerContentView) {
        this.A00 = audioComposerContentView;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        float f = (float) c113475Ty.A09.A00;
        AudioComposerContentView audioComposerContentView = this.A00;
        C865641e c865641e = AudioComposerContentView.A0h;
        View view = audioComposerContentView.A0C;
        String str = "whiteRecordButton";
        if (view != null) {
            view.setScaleX(f);
            View view2 = audioComposerContentView.A0C;
            if (view2 != null) {
                view2.setScaleY(f);
                if (f <= audioComposerContentView.A00 || !audioComposerContentView.A0a) {
                    return;
                }
                audioComposerContentView.A0a = false;
                SimpleVariableTextLayoutView simpleVariableTextLayoutView = audioComposerContentView.A0T;
                if (simpleVariableTextLayoutView == null) {
                    str = "redRecordButton";
                } else {
                    simpleVariableTextLayoutView.setVisibility(0);
                    FbTextView fbTextView = audioComposerContentView.A0J;
                    if (fbTextView == null) {
                        str = "hintView";
                    } else {
                        Animation animation = audioComposerContentView.A0D;
                        if (animation == null) {
                            str = "alphaAnimation";
                        } else {
                            fbTextView.startAnimation(animation);
                            C113475Ty c113475Ty2 = audioComposerContentView.A0L;
                            if (c113475Ty2 != null) {
                                AbstractC56224RyX.A1E(c113475Ty2);
                                c113475Ty2.A04();
                                audioComposerContentView.A0c = true;
                                return;
                            }
                            str = "recordButtonSpring";
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
