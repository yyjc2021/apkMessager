package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.audio.composer.AudioComposerContentView;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.text.SimpleVariableTextLayoutView;

/* loaded from: classes11.dex */
public final class SLX extends HU3 {
    public final FbUserSession A00;
    public final /* synthetic */ AudioComposerContentView A01;

    public SLX(FbUserSession fbUserSession, AudioComposerContentView audioComposerContentView) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = audioComposerContentView;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0039 A[PHI: r5
      0x0039: PHI (r5v1 java.lang.String) = 
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v2 java.lang.String)
      (r5v2 java.lang.String)
      (r5v2 java.lang.String)
      (r5v3 java.lang.String)
      (r5v4 java.lang.String)
      (r5v5 java.lang.String)
      (r5v6 java.lang.String)
      (r5v7 java.lang.String)
      (r5v8 java.lang.String)
     binds: [B:52:0x0011, B:54:0x0018, B:74:0x0067, B:79:0x0078, B:81:0x007f, B:93:0x00aa, B:90:0x009b, B:77:0x0070, B:70:0x0054, B:67:0x004a, B:61:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.HU3, p000X.InterfaceC164477mF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CVa(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        float f = (float) c113475Ty.A09.A00;
        AudioComposerContentView audioComposerContentView = this.A01;
        C865641e c865641e = AudioComposerContentView.A0h;
        SimpleVariableTextLayoutView simpleVariableTextLayoutView = audioComposerContentView.A0T;
        String str = "redRecordButton";
        if (simpleVariableTextLayoutView != null) {
            simpleVariableTextLayoutView.setScaleX(f);
            SimpleVariableTextLayoutView simpleVariableTextLayoutView2 = audioComposerContentView.A0T;
            if (simpleVariableTextLayoutView2 != null) {
                simpleVariableTextLayoutView2.setScaleY(f);
                if (f < 1.0f || !audioComposerContentView.A0c) {
                    return;
                }
                audioComposerContentView.A0c = false;
                AudioComposerContentView.A09(audioComposerContentView);
                audioComposerContentView.A0U = C0RG.A00;
                AudioComposerContentView.A0B(audioComposerContentView);
                View view = audioComposerContentView.A0A;
                if (view == null) {
                    str = "redBackgroundAnimation";
                } else {
                    view.setVisibility(8);
                    View view2 = audioComposerContentView.A0C;
                    if (view2 == null) {
                        str = "whiteRecordButton";
                    } else {
                        view2.setVisibility(8);
                        View view3 = audioComposerContentView.A0B;
                        if (view3 == null) {
                            str = "timerViewContainer";
                        } else {
                            view3.setVisibility(4);
                            SimpleVariableTextLayoutView simpleVariableTextLayoutView3 = audioComposerContentView.A0T;
                            String str2 = "redRecordButton";
                            if (simpleVariableTextLayoutView3 != null) {
                                simpleVariableTextLayoutView3.setVisibility(0);
                                FbTextView fbTextView = audioComposerContentView.A0J;
                                str = "hintView";
                                if (fbTextView != null) {
                                    fbTextView.setVisibility(0);
                                    FbTextView fbTextView2 = audioComposerContentView.A0K;
                                    if (fbTextView2 == null) {
                                        str = "timerView";
                                    } else {
                                        AudioComposerContentView.A03(fbTextView2, audioComposerContentView, 0);
                                        FbTextView fbTextView3 = audioComposerContentView.A0J;
                                        if (fbTextView3 != null) {
                                            AudioComposerContentView.A03(fbTextView3, audioComposerContentView, 0);
                                            FbTextView fbTextView4 = audioComposerContentView.A0J;
                                            if (fbTextView4 != null) {
                                                fbTextView4.setTextColor(audioComposerContentView.A04);
                                                SimpleVariableTextLayoutView simpleVariableTextLayoutView4 = audioComposerContentView.A0T;
                                                if (simpleVariableTextLayoutView4 != null) {
                                                    String str3 = audioComposerContentView.A0X;
                                                    if (str3 == null) {
                                                        str2 = "recordButtonString";
                                                    } else {
                                                        simpleVariableTextLayoutView4.A09(str3);
                                                        C113475Ty c113475Ty2 = audioComposerContentView.A0M;
                                                        if (c113475Ty2 == null) {
                                                            str = "redSpring";
                                                        } else {
                                                            c113475Ty2.A06(0.0d);
                                                            c113475Ty2.A02();
                                                            C113475Ty c113475Ty3 = audioComposerContentView.A0Q;
                                                            if (c113475Ty3 != null) {
                                                                c113475Ty3.A06(0.0d);
                                                                c113475Ty3.A02();
                                                                audioComposerContentView.A0E(0.0d);
                                                                return;
                                                            }
                                                            str = "whiteSpring";
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            C24750yX.A0O(str2);
                        }
                    }
                }
                C24750yX.A0O(str);
            } else {
                C24750yX.A0O(str);
            }
        }
        throw C0RU.createAndThrow();
    }
}
