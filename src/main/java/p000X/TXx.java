package p000X;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.audio.composer.AudioComposerContentView;
import com.facebook.messaging.audio.composer.VoiceClipKeyboardView;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.text.SimpleVariableTextLayoutView;

/* loaded from: classes11.dex */
public final class TXx implements View.OnTouchListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ AudioComposerContentView A01;

    public TXx(FbUserSession fbUserSession, AudioComposerContentView audioComposerContentView) {
        this.A01 = audioComposerContentView;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x019e  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        String str;
        Integer num;
        Integer num2;
        int action = motionEvent.getAction();
        if (action == 0) {
            AudioComposerContentView audioComposerContentView = this.A01;
            C865641e c865641e = AudioComposerContentView.A0h;
            SimpleVariableTextLayoutView simpleVariableTextLayoutView = audioComposerContentView.A0T;
            if (simpleVariableTextLayoutView != null) {
                if (!AbstractC57457Snn.A00(simpleVariableTextLayoutView, motionEvent)) {
                    return true;
                }
                InterfaceC17960lN interfaceC17960lN = audioComposerContentView.A0F;
                if (interfaceC17960lN != null) {
                    audioComposerContentView.A08 = interfaceC17960lN.now();
                    InterfaceC17960lN interfaceC17960lN2 = audioComposerContentView.A0F;
                    str = "clock";
                    if (interfaceC17960lN2 != null) {
                        boolean zA1S = AbstractC93754aD.A1S(((interfaceC17960lN2.now() - audioComposerContentView.A07) > 500L ? 1 : ((interfaceC17960lN2.now() - audioComposerContentView.A07) == 500L ? 0 : -1)));
                        InterfaceC17960lN interfaceC17960lN3 = audioComposerContentView.A0F;
                        if (interfaceC17960lN3 != null) {
                            audioComposerContentView.A07 = interfaceC17960lN3.now();
                            if (zA1S) {
                                return true;
                            }
                            audioComposerContentView.A0U = C0RG.A01;
                            TEW tew = audioComposerContentView.A0G;
                            if (tew == null) {
                                throw AnonymousClass001.A0O();
                            }
                            VoiceClipKeyboardView voiceClipKeyboardView = tew.A00;
                            C139016fC c139016fC = voiceClipKeyboardView.A0E;
                            if (c139016fC == null) {
                                str = "audioRecorderAsync";
                            } else {
                                FbUserSession fbUserSession = voiceClipKeyboardView.A01;
                                if (fbUserSession == null) {
                                    str = "fbUserSession";
                                } else {
                                    C139016fC.A03(fbUserSession, SUP.A06, c139016fC);
                                    Handler handler = voiceClipKeyboardView.A00;
                                    if (handler != null) {
                                        handler.post(voiceClipKeyboardView.A0F);
                                        return true;
                                    }
                                    str = "handler";
                                }
                            }
                        }
                    }
                }
            }
        } else if (action == 1) {
            AudioComposerContentView audioComposerContentView2 = this.A01;
            AudioComposerContentView.A09(audioComposerContentView2);
            SimpleVariableTextLayoutView simpleVariableTextLayoutView2 = audioComposerContentView2.A0T;
            if (simpleVariableTextLayoutView2 != null) {
                boolean zA00 = AbstractC57457Snn.A00(simpleVariableTextLayoutView2, motionEvent);
                InterfaceC17960lN interfaceC17960lN4 = audioComposerContentView2.A0F;
                if (interfaceC17960lN4 != null) {
                    boolean zA1T = C18O.A1T(((interfaceC17960lN4.now() - audioComposerContentView2.A08) > 500L ? 1 : ((interfaceC17960lN4.now() - audioComposerContentView2.A08) == 500L ? 0 : -1)));
                    if (zA00) {
                        if (zA1T) {
                            Integer num3 = audioComposerContentView2.A0U;
                            if (num3 == C0RG.A01 || num3 == C0RG.A0C || num3 == C0RG.A0N) {
                                audioComposerContentView2.A0U = C0RG.A00;
                                if (audioComposerContentView2.A0E != null) {
                                    if (!AbstractC57782Sv4.A00) {
                                        AudioComposerContentView.A04(audioComposerContentView2);
                                        FbTextView fbTextView = audioComposerContentView2.A0J;
                                        if (fbTextView == null) {
                                            str = "hintView";
                                        } else {
                                            fbTextView.setVisibility(8);
                                            SimpleVariableTextLayoutView simpleVariableTextLayoutView3 = audioComposerContentView2.A0T;
                                            if (simpleVariableTextLayoutView3 != null) {
                                                simpleVariableTextLayoutView3.setVisibility(4);
                                                audioComposerContentView2.A0b = true;
                                                View view2 = audioComposerContentView2.A0A;
                                                if (view2 == null) {
                                                    str = "redBackgroundAnimation";
                                                } else {
                                                    view2.setVisibility(0);
                                                    C113475Ty c113475Ty = audioComposerContentView2.A0M;
                                                    str = "redSpring";
                                                    if (c113475Ty != null) {
                                                        c113475Ty.A05 = false;
                                                        c113475Ty.A07(audioComposerContentView2.A00);
                                                        View view3 = audioComposerContentView2.A09;
                                                        if (view3 == null) {
                                                            str = "audioVolumeIndicatorView";
                                                        } else {
                                                            view3.setVisibility(8);
                                                            audioComposerContentView2.A0E(0.0d);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    audioComposerContentView2.postDelayed(new TtE(audioComposerContentView2), 500L);
                                    return true;
                                }
                                str = "correctnessTestConfig";
                            }
                            num = C0RG.A00;
                        }
                        AudioComposerContentView.A09(audioComposerContentView2);
                        num = !zA00 ? C0RG.A0j : C0RG.A0u;
                    } else if (zA1T) {
                        num = C0RG.A00;
                    } else {
                        AudioComposerContentView.A09(audioComposerContentView2);
                        if (!zA00) {
                        }
                    }
                    audioComposerContentView2.A0U = num;
                    TEW tew2 = audioComposerContentView2.A0G;
                    if (tew2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    tew2.A00();
                    return true;
                }
                str = "clock";
            }
        } else {
            if (action != 2) {
                if (action != 3) {
                    return false;
                }
                AudioComposerContentView.A06(this.A01);
                return true;
            }
            AudioComposerContentView audioComposerContentView3 = this.A01;
            C865641e c865641e2 = AudioComposerContentView.A0h;
            SimpleVariableTextLayoutView simpleVariableTextLayoutView4 = audioComposerContentView3.A0T;
            if (simpleVariableTextLayoutView4 != null) {
                boolean zA002 = AbstractC57457Snn.A00(simpleVariableTextLayoutView4, motionEvent);
                if (audioComposerContentView3.A0U == C0RG.A00) {
                    return true;
                }
                str = "timerView";
                boolean z = audioComposerContentView3.A0Z;
                if (zA002) {
                    if (z) {
                        return true;
                    }
                    if (AudioComposerContentView.A0C(audioComposerContentView3)) {
                        audioComposerContentView3.A0U = C0RG.A0N;
                        FbTextView fbTextView2 = audioComposerContentView3.A0K;
                        if (fbTextView2 != null) {
                            fbTextView2.setTextColor(audioComposerContentView3.A06);
                            AudioComposerContentView.A08(audioComposerContentView3);
                        }
                    } else {
                        Integer num4 = C0RG.A01;
                        audioComposerContentView3.A0U = num4;
                        audioComposerContentView3.A0U = num4;
                        AudioComposerContentView.A0B(audioComposerContentView3);
                        C113475Ty c113475Ty2 = audioComposerContentView3.A0L;
                        if (c113475Ty2 != null) {
                            c113475Ty2.A07(0.8d);
                        }
                        str = "recordButtonSpring";
                    }
                    audioComposerContentView3.A0Z = true;
                    return true;
                }
                if (!z) {
                    return true;
                }
                audioComposerContentView3.A0Z = false;
                FbTextView fbTextView3 = audioComposerContentView3.A0K;
                if (fbTextView3 != null) {
                    fbTextView3.setTextColor(audioComposerContentView3.A05);
                    if (AudioComposerContentView.A0C(audioComposerContentView3)) {
                        AudioComposerContentView.A07(audioComposerContentView3);
                        num2 = C0RG.A0Y;
                    } else {
                        num2 = C0RG.A0C;
                        audioComposerContentView3.A0U = num2;
                        AudioComposerContentView.A0A(audioComposerContentView3);
                        C113475Ty c113475Ty3 = audioComposerContentView3.A0L;
                        if (c113475Ty3 != null) {
                            c113475Ty3.A04();
                        }
                        str = "recordButtonSpring";
                    }
                    audioComposerContentView3.A0U = num2;
                    return true;
                }
            } else {
                str = "redRecordButton";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
