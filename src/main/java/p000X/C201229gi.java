package p000X;

import android.content.Context;
import android.media.AudioManager;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9gi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201229gi {
    public Context A00;
    public AudioManager A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C174328Bz A06;
    public String A07;
    public Function0 A08;
    public Function0 A09;
    public boolean A0A;

    public final void A00() {
        try {
            ((C176398Lm) C273418w.A0D(this.A03)).A07();
            if (this.A0A) {
                this.A06.A02(false);
            }
        } catch (Exception e) {
            A5t.A03((short) 3);
            A5t.A02("VoicemailPromptHandler", e, "stopVoicePrompt(): Failed to stop voice prompt");
        }
    }
}
