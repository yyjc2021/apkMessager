package p000X;

import com.facebook.video.heroplayer.ipc.AudioFocusLossSettings;

/* renamed from: X.RMf */
/* loaded from: classes10.dex */
public final class RunnableC54761RMf implements Runnable {
    public static final String __redex_internal_original_name = "MsgrGrootPlayerImpl$prepare$1";
    public final /* synthetic */ R96 A00;

    public RunnableC54761RMf(R96 r96) {
        this.A00 = r96;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R96 r96 = this.A00;
        C131986Jb c131986Jb = r96.A01;
        if (c131986Jb != null) {
            EnumC115975cr enumC115975cr = EnumC115975cr.IN_PLAY;
            C6J3 c6j3 = C6J3.AUDIO_ONLY;
            C103414sZ c103414sZ = new C103414sZ();
            Integer num = C0RG.A00;
            C132016Je c132016JeA00 = AbstractC132006Jd.A00(null, null, new AudioFocusLossSettings(), enumC115975cr, c103414sZ, c131986Jb, null, null, null, num, null, "audio_message_player", null, "", null, AnonymousClass001.A0t(), AnonymousClass001.A0t(), AnonymousClass001.A0t(), 1.0f, 1.0f, 1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, c6j3.mValue, 0, 0, -1, 0L, true, false, true, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
            try {
                C50905Ogl c50905Ogl = r96.A02;
                C24750yX.A0F(c132016JeA00);
                c50905Ogl.D6P(c132016JeA00);
                C118835ih c118835ih = c50905Ogl.A0B;
                C118835ih.A0A(c118835ih, "enableVideoTrack %b", false);
                AbstractC50863Ofy.A1I(c118835ih.A0F, c118835ih, false, 29);
                r96.A03.set(true);
            } catch (Exception e) {
                C18960nH.A0H("MsgrGrootPlayerImpl", "Error preparing player", e);
            }
        }
    }
}
