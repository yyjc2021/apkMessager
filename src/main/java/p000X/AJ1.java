package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.xapp.messaging.composer.avatar.quickreactions.event.AvatarHotLikeRetryEvent;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AJ1 implements InterfaceC22129AgF {
    public final FbUserSession A00;
    public final C146096ru A01;
    public final Emoji A02;
    public final WeakReference A03;

    @NeverInline
    public AJ1(FbUserSession fbUserSession, C146096ru c146096ru, Emoji emoji, C137236bs c137236bs) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = emoji;
        this.A01 = c146096ru;
        this.A03 = AbstractC93734aB.A1C(c137236bs);
    }

    @Override // p000X.InterfaceC22129AgF
    public void CWZ() {
        C137236bs c137236bs = (C137236bs) this.A03.get();
        if (c137236bs != null) {
            AbstractC167517se.A02(c137236bs, new AvatarHotLikeRetryEvent());
        }
    }

    @Override // p000X.InterfaceC22129AgF
    public void CWa(C141146iw c141146iw, String str, String str2) {
        C24750yX.A0G(str2, 2);
        Object obj = this.A03.get();
        if (obj != null) {
            Emoji emoji = this.A02;
            C21367AIx c21367AIx = new C21367AIx();
            c21367AIx.A00 = emoji;
            c21367AIx.A01 = str2;
            c21367AIx.A02 = AbstractC93734aB.A1C(obj);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A01.A02(c21367AIx, str);
        }
    }
}
