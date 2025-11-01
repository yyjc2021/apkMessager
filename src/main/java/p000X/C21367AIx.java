package p000X;

import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.avatar.quickreactions.event.AvatarHotLikeButtonEvent;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.AIx, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21367AIx implements OV2 {
    public Emoji A00;
    public String A01;
    public WeakReference A02;

    @Override // p000X.OV2
    public void CWj(Sticker sticker) {
        C24750yX.A0G(sticker, 1);
        C137236bs c137236bs = (C137236bs) this.A02.get();
        if (c137236bs != null) {
            Emoji emoji = this.A00;
            String str = this.A01;
            C24750yX.A0G(emoji, 1);
            AvatarHotLikeButtonEvent avatarHotLikeButtonEvent = new AvatarHotLikeButtonEvent();
            avatarHotLikeButtonEvent.A01 = emoji;
            avatarHotLikeButtonEvent.A00 = sticker;
            avatarHotLikeButtonEvent.A02 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, avatarHotLikeButtonEvent);
        }
    }
}
