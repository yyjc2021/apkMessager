package p000X;

import android.content.Context;
import android.view.View;
import android.widget.Toast;
import com.facebook.messaging.audio.composer.AudioComposerContentView;
import com.facebook.messaging.audio.composer.VoiceClipKeyboardView;
import com.facebook.messaging.audio.plugins.voiceclip.keyboard.VoiceClipComposerKeyboardFactoryImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.text.SimpleVariableTextLayoutView;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* renamed from: X.TlC, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59268TlC implements InterfaceC55960RtG {
    public final /* synthetic */ VoiceClipKeyboardView A00;

    public C59268TlC(VoiceClipKeyboardView voiceClipKeyboardView) {
        this.A00 = voiceClipKeyboardView;
    }

    @Override // p000X.InterfaceC55960RtG
    public void COO(Throwable th) {
        C24750yX.A0G(th, 0);
        C133736Py c133736Py = this.A00.A04;
        if (c133736Py == null) {
            C24750yX.A0O("audioClipLogger");
            throw C0RU.createAndThrow();
        }
        c133736Py.Bgn(th);
    }

    @Override // p000X.InterfaceC55960RtG
    public void COS() {
    }

    @Override // p000X.InterfaceC55960RtG
    public void COT() {
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c4  */
    @Override // p000X.InterfaceC55960RtG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void COU() {
        String str;
        C93814aK c93814aK;
        VoiceClipKeyboardView voiceClipKeyboardView = this.A00;
        AudioComposerContentView audioComposerContentView = voiceClipKeyboardView.A05;
        if (audioComposerContentView == null) {
            str = "audioComposerContentView";
        } else {
            Integer num = audioComposerContentView.A0U;
            Integer num2 = C0RG.A01;
            if (num == num2 || num == C0RG.A0C) {
                FbSharedPreferences fbSharedPreferences = audioComposerContentView.A0I;
                str = "fbSharedPreferences";
                if (fbSharedPreferences != null) {
                    C28051Cd c28051Cd = C1DM.A0K;
                    boolean zAc7 = fbSharedPreferences.Ac7(c28051Cd, true);
                    if (zAc7) {
                        FbSharedPreferences fbSharedPreferences2 = audioComposerContentView.A0I;
                        if (fbSharedPreferences2 != null) {
                            C18N.A1I(fbSharedPreferences2.edit(), c28051Cd, false);
                            audioComposerContentView.A0Y = zAc7;
                            audioComposerContentView.A0Z = true;
                            audioComposerContentView.A0U = num2;
                            if (audioComposerContentView.A0T == null) {
                            }
                        }
                    } else {
                        audioComposerContentView.A0Y = zAc7;
                        audioComposerContentView.A0Z = true;
                        audioComposerContentView.A0U = num2;
                        if (audioComposerContentView.A0T == null) {
                            audioComposerContentView.A03 = AbstractC56226RyZ.A00(audioComposerContentView, r0.getMeasuredWidth());
                            UAL ual = audioComposerContentView.A0R;
                            if (ual == null) {
                                str = "choreographer";
                            } else {
                                AbstractC56277RzT abstractC56277RzT = audioComposerContentView.A0S;
                                if (abstractC56277RzT == null) {
                                    str = "frameCallback";
                                } else {
                                    ual.Chy(abstractC56277RzT);
                                    View view = audioComposerContentView.A09;
                                    if (view == null) {
                                        str = "audioVolumeIndicatorView";
                                    } else {
                                        view.setVisibility(0);
                                        AudioComposerContentView.A05(audioComposerContentView);
                                        FbTextView fbTextView = audioComposerContentView.A0K;
                                        if (fbTextView == null) {
                                            str = "timerView";
                                        } else {
                                            fbTextView.setTextColor(audioComposerContentView.A05);
                                            C113475Ty c113475Ty = audioComposerContentView.A0O;
                                            if (c113475Ty == null) {
                                                str = "timerSpring";
                                            } else {
                                                SimpleVariableTextLayoutView simpleVariableTextLayoutView = audioComposerContentView.A0T;
                                                if (simpleVariableTextLayoutView != null) {
                                                    int top = simpleVariableTextLayoutView.getTop();
                                                    if (audioComposerContentView.A0B == null) {
                                                        str = "timerViewContainer";
                                                    } else {
                                                        c113475Ty.A06((top - r0.getHeight()) / 2.0f);
                                                        c113475Ty.A02();
                                                        C113475Ty c113475Ty2 = audioComposerContentView.A0N;
                                                        if (c113475Ty2 == null) {
                                                            str = "timerSizeSpring";
                                                        } else {
                                                            AbstractC56224RyX.A1E(c113475Ty2);
                                                            C113475Ty c113475Ty3 = audioComposerContentView.A0L;
                                                            str = "recordButtonSpring";
                                                            if (c113475Ty3 != null) {
                                                                c113475Ty3.A02();
                                                                c113475Ty3.A07(0.8d);
                                                                c93814aK = voiceClipKeyboardView.A03;
                                                                if (c93814aK != null) {
                                                                    str = "viewOrientationLockHelper";
                                                                } else {
                                                                    c93814aK.A02();
                                                                    voiceClipKeyboardView.setKeepScreenOn(true);
                                                                    C82503sC c82503sC = voiceClipKeyboardView.A06;
                                                                    if (c82503sC == null) {
                                                                        str = "audioClipPlayerQueue";
                                                                    } else {
                                                                        c82503sC.A05();
                                                                        voiceClipKeyboardView.A09 = voiceClipKeyboardView.A08;
                                                                        C133736Py c133736Py = voiceClipKeyboardView.A04;
                                                                        if (c133736Py == null) {
                                                                            str = "audioClipLogger";
                                                                        } else {
                                                                            if (voiceClipKeyboardView.A01 != null) {
                                                                                c133736Py.A08(C0RG.A00, null);
                                                                                return;
                                                                            }
                                                                            str = "fbUserSession";
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    str = "redRecordButton";
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                c93814aK = voiceClipKeyboardView.A03;
                if (c93814aK != null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018c  */
    @Override // p000X.InterfaceC55960RtG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void COW(MediaResource mediaResource, long j) {
        String str;
        C93814aK c93814aK;
        if (mediaResource == null) {
            VoiceClipKeyboardView voiceClipKeyboardView = this.A00;
            C133736Py c133736Py = voiceClipKeyboardView.A04;
            if (c133736Py == null) {
                str = "audioClipLogger";
            } else {
                c133736Py.Bgk(TimeUnit.MILLISECONDS.toSeconds(j));
                AudioComposerContentView audioComposerContentView = voiceClipKeyboardView.A05;
                if (audioComposerContentView == null) {
                    str = "audioComposerContentView";
                } else if (voiceClipKeyboardView.A01 == null) {
                    str = "fbUserSession";
                } else {
                    AudioComposerContentView.A09(audioComposerContentView);
                    AudioComposerContentView.A0B(audioComposerContentView);
                    FbTextView fbTextView = audioComposerContentView.A0J;
                    String str2 = "hintView";
                    if (fbTextView != null) {
                        AudioComposerContentView.A03(fbTextView, audioComposerContentView, 0);
                        FbTextView fbTextView2 = audioComposerContentView.A0K;
                        String str3 = "timerView";
                        if (fbTextView2 != null) {
                            AudioComposerContentView.A03(fbTextView2, audioComposerContentView, 0);
                            FbTextView fbTextView3 = audioComposerContentView.A0J;
                            if (fbTextView3 != null) {
                                fbTextView3.setTextColor(audioComposerContentView.A04);
                                FbTextView fbTextView4 = audioComposerContentView.A0K;
                                if (fbTextView4 != null) {
                                    fbTextView4.setTextColor(audioComposerContentView.A04);
                                    audioComposerContentView.A0E(0.0d);
                                    View view = audioComposerContentView.A09;
                                    if (view == null) {
                                        str3 = "audioVolumeIndicatorView";
                                    } else {
                                        view.setVisibility(8);
                                        if (audioComposerContentView.A0U != C0RG.A0j) {
                                            str2 = "recordButtonSpring";
                                            switch (audioComposerContentView.A0U.intValue()) {
                                                case 0:
                                                case 2:
                                                case 4:
                                                case 6:
                                                    C114775aW c114775aW = audioComposerContentView.A0H;
                                                    if (c114775aW == null) {
                                                        str3 = "messengerSoundUtil";
                                                        break;
                                                    } else {
                                                        c114775aW.A0C(AbstractC165597oP.A00(153));
                                                        C113475Ty c113475Ty = audioComposerContentView.A0L;
                                                        if (c113475Ty != null) {
                                                            c113475Ty.A06(1.2d);
                                                            c113475Ty.A02();
                                                            C113475Ty c113475Ty2 = audioComposerContentView.A0L;
                                                            if (c113475Ty2 != null) {
                                                                c113475Ty2.A07(1.0d);
                                                                audioComposerContentView.A0U = C0RG.A00;
                                                                voiceClipKeyboardView.setKeepScreenOn(false);
                                                                c93814aK = voiceClipKeyboardView.A03;
                                                                if (c93814aK == null) {
                                                                    c93814aK.A04();
                                                                    return;
                                                                } else {
                                                                    str = "viewOrientationLockHelper";
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    break;
                                                case 1:
                                                case 3:
                                                case 5:
                                                    C113475Ty c113475Ty3 = audioComposerContentView.A0L;
                                                    if (c113475Ty3 != null) {
                                                        c113475Ty3.A06(1.0d);
                                                        c113475Ty3.A02();
                                                        audioComposerContentView.A0U = C0RG.A00;
                                                        voiceClipKeyboardView.setKeepScreenOn(false);
                                                        c93814aK = voiceClipKeyboardView.A03;
                                                        if (c93814aK == null) {
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    throw C18N.A16();
                                            }
                                        } else {
                                            FbTextView fbTextView5 = audioComposerContentView.A0J;
                                            if (fbTextView5 != null) {
                                                String str4 = audioComposerContentView.A0W;
                                                if (str4 == null) {
                                                    str2 = "nuxString";
                                                } else {
                                                    fbTextView5.setText(str4);
                                                    View view2 = audioComposerContentView.A0B;
                                                    if (view2 == null) {
                                                        str2 = "timerViewContainer";
                                                    } else {
                                                        view2.setVisibility(4);
                                                        FbTextView fbTextView6 = audioComposerContentView.A0J;
                                                        if (fbTextView6 != null) {
                                                            fbTextView6.setVisibility(0);
                                                            str2 = "recordButtonSpring";
                                                            switch (audioComposerContentView.A0U.intValue()) {
                                                            }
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
                        C24750yX.A0O(str3);
                    } else {
                        C24750yX.A0O(str2);
                    }
                }
            }
            C24750yX.A0O(str);
        } else {
            Comparator comparator = MediaResource.A1H;
            C5VS c5vs = new C5VS();
            c5vs.A08(mediaResource);
            c5vs.A0Z = new MediaResourceSendSource(C5VY.A0e, C5VZ.A07);
            c5vs.A06(C5VT.A0W);
            MediaResource mediaResource2 = new MediaResource(c5vs);
            VoiceClipKeyboardView voiceClipKeyboardView2 = this.A00;
            voiceClipKeyboardView2.setKeepScreenOn(false);
            if (voiceClipKeyboardView2.A0C == null) {
                str = "mediaResourceUtil";
            } else {
                str = "audioClipLogger";
                if (C183888l0.A00(mediaResource2)) {
                    C133736Py c133736Py2 = voiceClipKeyboardView2.A04;
                    if (c133736Py2 != null) {
                        c133736Py2.Bgx(TimeUnit.MILLISECONDS.toSeconds(mediaResource2.A08));
                        C40371pX c40371pX = voiceClipKeyboardView2.A02;
                        if (c40371pX == null) {
                            str = "bugReportOperationLogger";
                        } else {
                            c40371pX.A00("Send audio clip", C0RG.A08);
                            TAR tar = voiceClipKeyboardView2.A07;
                            if (tar == null) {
                                throw AnonymousClass001.A0L("Required value was null.");
                            }
                            ThreadKey threadKey = voiceClipKeyboardView2.A09;
                            if (threadKey == null) {
                                throw AnonymousClass001.A0L("Required value was null.");
                            }
                            VoiceClipComposerKeyboardFactoryImplementation voiceClipComposerKeyboardFactoryImplementation = tar.A00;
                            C180208df c180208df = ((C136696ax) voiceClipComposerKeyboardFactoryImplementation.A02).A00.A0I;
                            if (Objects.equal(threadKey, c180208df != null ? c180208df.A01 : null)) {
                                voiceClipComposerKeyboardFactoryImplementation.A03.Cv7(C5QV.A0A, ImmutableList.m411of((Object) mediaResource2), "audio");
                            }
                            c93814aK = voiceClipKeyboardView2.A03;
                            if (c93814aK == null) {
                            }
                        }
                    }
                } else {
                    Context context = voiceClipKeyboardView2.getContext();
                    Toast.makeText(context, context.getString(2132018792), 0).show();
                    C133736Py c133736Py3 = voiceClipKeyboardView2.A04;
                    if (c133736Py3 != null) {
                        c133736Py3.Bgn(AnonymousClass001.A0L(AbstractC93724aA.A00(232)));
                        c93814aK = voiceClipKeyboardView2.A03;
                        if (c93814aK == null) {
                        }
                    }
                }
            }
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC55960RtG
    public void COX() {
        String str;
        AudioComposerContentView audioComposerContentView = this.A00.A05;
        if (audioComposerContentView == null) {
            str = "audioComposerContentView";
        } else {
            Integer num = audioComposerContentView.A0U;
            if (num == C0RG.A0C) {
                audioComposerContentView.A0U = C0RG.A0Y;
                AbstractC165637oT.A12(audioComposerContentView.getContext());
                AudioComposerContentView.A07(audioComposerContentView);
                return;
            } else {
                if (num != C0RG.A01) {
                    return;
                }
                audioComposerContentView.A0U = C0RG.A0N;
                SimpleVariableTextLayoutView simpleVariableTextLayoutView = audioComposerContentView.A0T;
                if (simpleVariableTextLayoutView == null) {
                    str = "redRecordButton";
                } else {
                    simpleVariableTextLayoutView.A09("");
                    AudioComposerContentView.A08(audioComposerContentView);
                    String str2 = audioComposerContentView.A0V;
                    if (str2 != null) {
                        AbstractC49542Gf.A07(audioComposerContentView, str2);
                        return;
                    }
                    str = "maxLengthString";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
