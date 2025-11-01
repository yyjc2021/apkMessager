package com.facebook.messaging.audio.plugins.voiceclip.instructions.topsheet;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.audio.plugins.voiceclip.instructions.InstructionsVoiceClipParams;
import com.facebook.messaging.composer.model.ComposerTopSheetOpenParams;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import p000X.C18N;
import p000X.C2H9;
import p000X.C2HE;
import p000X.C41681s6;

/* loaded from: classes5.dex */
public final class InstructionsVoiceClipTopSheetContainerImplementation {
    public FbUserSession A00;
    public LithoView A01;
    public ThreadViewColorScheme A02;
    public int A03;

    public static final void A00(Context context, InstructionsVoiceClipTopSheetContainerImplementation instructionsVoiceClipTopSheetContainerImplementation, ComposerTopSheetOpenParams composerTopSheetOpenParams) {
        int i = composerTopSheetOpenParams instanceof InstructionsVoiceClipParams ? ((InstructionsVoiceClipParams) composerTopSheetOpenParams).A00 : 2132033402;
        if (instructionsVoiceClipTopSheetContainerImplementation.A03 != i) {
            instructionsVoiceClipTopSheetContainerImplementation.A03 = i;
            String strA0t = C18N.A0t(context, i);
            C2HE c2heA05 = C2H9.A05(new C41681s6(context), 0);
            ThreadViewColorScheme threadViewColorScheme = instructionsVoiceClipTopSheetContainerImplementation.A02;
            c2heA05.A2p(threadViewColorScheme != null ? threadViewColorScheme.A0E : null);
            c2heA05.A2v(false);
            c2heA05.A2q(strA0t);
            c2heA05.A2L(strA0t);
            c2heA05.A2Z();
            c2heA05.A2V();
            c2heA05.A10(10.0f);
            c2heA05.A11(10.0f);
            c2heA05.A0G();
            c2heA05.A2Q();
            C2H9 c2h9A2N = c2heA05.A2N();
            LithoView lithoView = instructionsVoiceClipTopSheetContainerImplementation.A01;
            if (lithoView != null) {
                lithoView.A10(c2h9A2N);
            }
        }
    }
}
