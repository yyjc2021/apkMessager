package p000X;

import android.view.View;
import com.facebook.messaging.audio.composer.AudioComposerContentView;
import com.facebook.resources.p103ui.FbTextView;

/* loaded from: classes11.dex */
public final class SLb extends HU3 {
    public final /* synthetic */ AudioComposerContentView A00;

    public SLb(AudioComposerContentView audioComposerContentView) {
        this.A00 = audioComposerContentView;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        String str;
        AudioComposerContentView audioComposerContentView = this.A00;
        C865641e c865641e = AudioComposerContentView.A0h;
        if (audioComposerContentView.A0U == C0RG.A00) {
            FbTextView fbTextView = audioComposerContentView.A0J;
            if (fbTextView == null) {
                str = "hintView";
            } else {
                fbTextView.setVisibility(0);
                View view = audioComposerContentView.A0B;
                if (view != null) {
                    view.setVisibility(4);
                    return;
                }
                str = "timerViewContainer";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0069  */
    @Override // p000X.HU3, p000X.InterfaceC164477mF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CVa(C113475Ty c113475Ty) {
        String str;
        FbTextView fbTextView;
        int i;
        Integer num;
        Integer num2;
        float fA01 = (float) AbstractC36438HSt.A01(c113475Ty);
        AudioComposerContentView audioComposerContentView = this.A00;
        C865641e c865641e = AudioComposerContentView.A0h;
        View view = audioComposerContentView.A0B;
        if (view != null) {
            view.setY(fA01);
            str = "timerView";
            if (AudioComposerContentView.A0C(audioComposerContentView)) {
                if (audioComposerContentView.A0T != null) {
                    if (fA01 > r0.getTop() && (num2 = audioComposerContentView.A0U) != C0RG.A0C && num2 != C0RG.A0Y) {
                        fbTextView = audioComposerContentView.A0K;
                        if (fbTextView != null) {
                            i = audioComposerContentView.A06;
                            fbTextView.setTextColor(i);
                            return;
                        }
                    }
                }
                C24750yX.A0O("redRecordButton");
            } else if (AudioComposerContentView.A0C(audioComposerContentView)) {
                if (audioComposerContentView.A0T != null) {
                    if (fA01 < r0.getTop() && (num = audioComposerContentView.A0U) != C0RG.A0C && num != C0RG.A0Y) {
                        fbTextView = audioComposerContentView.A0K;
                        if (fbTextView != null) {
                            i = audioComposerContentView.A05;
                            fbTextView.setTextColor(i);
                            return;
                        }
                    }
                }
                C24750yX.A0O("redRecordButton");
            } else {
                if (!AudioComposerContentView.A0C(audioComposerContentView)) {
                    return;
                }
                if (audioComposerContentView.A0T != null) {
                    if (fA01 >= r0.getTop()) {
                        return;
                    }
                    Integer num3 = audioComposerContentView.A0U;
                    if (num3 != C0RG.A0C && num3 != C0RG.A0Y) {
                        return;
                    }
                    fbTextView = audioComposerContentView.A0K;
                    if (fbTextView != null) {
                        i = audioComposerContentView.A04;
                        fbTextView.setTextColor(i);
                        return;
                    }
                }
                C24750yX.A0O("redRecordButton");
            }
            throw C0RU.createAndThrow();
        }
        str = "timerViewContainer";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
