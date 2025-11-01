package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.audio.playback.event.OnAudioMessagePlaybackCompleted;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AKN implements InterfaceC30531Og {
    public final C273418w A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final Context A03;
    public final FbUserSession A04;

    @NeverInline
    public AKN(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(threadKey, context, fbUserSession);
        this.A02 = threadKey;
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 66927);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 65700);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.audio.playback.event.OnAudioMessagePlaybackCompleted")) {
            throw C18P.A0c(str);
        }
        OnAudioMessagePlaybackCompleted onAudioMessagePlaybackCompleted = (OnAudioMessagePlaybackCompleted) interfaceC872644c;
        C24750yX.A0G(onAudioMessagePlaybackCompleted, 0);
        String str2 = onAudioMessagePlaybackCompleted.A00.A08;
        if (str2.length() != 0) {
            ThreadKey threadKey = this.A02;
            if (threadKey.A15()) {
                ((C37781kC) C273418w.A0D(this.A01)).A0D(Long.parseLong(str2));
            } else {
                ((C140186hC) C273418w.A0D(this.A00)).A01(str2, threadKey.A0x());
            }
        }
    }
}
