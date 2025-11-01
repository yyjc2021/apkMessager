package p000X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.audio.composer.AudioComposerContentView;
import com.facebook.messaging.audio.composer.VoiceClipKeyboardView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.text.SimpleVariableTextLayoutView;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* loaded from: classes11.dex */
public final class SIV extends AbstractC42536KBi {
    public LayoutInflater A00;

    @Override // p000X.AbstractC42536KBi
    public /* bridge */ /* synthetic */ View A01(ViewGroup viewGroup) {
        C24750yX.A0G(viewGroup, 0);
        View viewInflate = this.A00.inflate(C01932._name_removed__res_0x7f1e0570, viewGroup, false);
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.messaging.audio.composer.VoiceClipKeyboardView");
        return viewInflate;
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CAw() {
        View view = super.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        view.setClickable(false);
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CB1() {
        String str;
        View view = super.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        VoiceClipKeyboardView voiceClipKeyboardView = (VoiceClipKeyboardView) view;
        AudioComposerContentView audioComposerContentView = voiceClipKeyboardView.A05;
        if (audioComposerContentView == null) {
            str = "audioComposerContentView";
        } else if (voiceClipKeyboardView.A01 == null) {
            str = "fbUserSession";
        } else {
            AudioComposerContentView.A06(audioComposerContentView);
            C93814aK c93814aK = voiceClipKeyboardView.A03;
            if (c93814aK != null) {
                c93814aK.A04();
                return;
            }
            str = "viewOrientationLockHelper";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CB2(ParcelableSecondaryData parcelableSecondaryData) {
        View view = super.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        view.setClickable(true);
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CB7() {
        String str;
        View view = super.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        VoiceClipKeyboardView voiceClipKeyboardView = (VoiceClipKeyboardView) view;
        C133736Py c133736Py = voiceClipKeyboardView.A04;
        if (c133736Py == null) {
            str = "audioClipLogger";
        } else {
            C62112rg c62112rgA0A = C18O.A0A(c133736Py.A03(), C18M.A00(959));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.Beo();
            }
            voiceClipKeyboardView.requestFocus();
            AudioComposerContentView audioComposerContentView = voiceClipKeyboardView.A05;
            if (audioComposerContentView == null) {
                str = "audioComposerContentView";
            } else {
                FbTextView fbTextView = audioComposerContentView.A0K;
                if (fbTextView == null) {
                    str = "timerView";
                } else {
                    AudioComposerContentView.A03(fbTextView, audioComposerContentView, 0);
                    FbTextView fbTextView2 = audioComposerContentView.A0J;
                    if (fbTextView2 != null) {
                        AudioComposerContentView.A03(fbTextView2, audioComposerContentView, 0);
                        SimpleVariableTextLayoutView simpleVariableTextLayoutView = audioComposerContentView.A0T;
                        str = "redRecordButton";
                        if (simpleVariableTextLayoutView != null) {
                            simpleVariableTextLayoutView.setScaleX(1.0f);
                            SimpleVariableTextLayoutView simpleVariableTextLayoutView2 = audioComposerContentView.A0T;
                            if (simpleVariableTextLayoutView2 != null) {
                                simpleVariableTextLayoutView2.setScaleY(1.0f);
                                str = "audioComposerContentView";
                                String str2 = "audioPermissionRequestViewStubHolder";
                                L77 l77 = voiceClipKeyboardView.A0B;
                                if (l77 == null) {
                                    str2 = "runtimePermissionsUtil";
                                } else {
                                    boolean zA08 = l77.A08(AnonymousClass000.A00(17));
                                    AudioComposerContentView audioComposerContentView2 = voiceClipKeyboardView.A05;
                                    if (zA08) {
                                        if (audioComposerContentView2 != null) {
                                            audioComposerContentView2.setImportantForAccessibility(0);
                                            C43961wV c43961wV = voiceClipKeyboardView.A0D;
                                            if (c43961wV != null) {
                                                c43961wV.A03();
                                                return;
                                            }
                                        }
                                    } else if (audioComposerContentView2 != null) {
                                        audioComposerContentView2.setImportantForAccessibility(4);
                                        C43961wV c43961wV2 = voiceClipKeyboardView.A0D;
                                        if (c43961wV2 != null) {
                                            c43961wV2.A04();
                                            return;
                                        }
                                    }
                                }
                                C24750yX.A0O(str2);
                            }
                        }
                        throw C0RU.createAndThrow();
                    }
                    str = "hintView";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public boolean D8K() {
        View view = super.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        AudioComposerContentView audioComposerContentView = ((VoiceClipKeyboardView) view).A05;
        if (audioComposerContentView == null) {
            return false;
        }
        Integer num = audioComposerContentView.A0U;
        return num == C0RG.A01 || num == C0RG.A0C;
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void DJT(C180208df c180208df) {
        ThreadKey threadKey;
        if (c180208df == null || (threadKey = c180208df.A01) == null) {
            return;
        }
        View view = super.A00;
        if (view == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        ((VoiceClipKeyboardView) view).A08 = threadKey;
    }
}
