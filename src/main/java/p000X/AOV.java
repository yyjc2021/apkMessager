package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.sticker.maker.event.StickerMakerMaybeConvertAndSendEvent;

/* loaded from: classes5.dex */
public final class AOV implements C4LW {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ C137236bs A03;
    public final /* synthetic */ C137236bs A04;
    public final /* synthetic */ StickerMakerMaybeConvertAndSendEvent A05;
    public final /* synthetic */ StickerMakerMaybeConvertAndSendEvent A06;
    public final /* synthetic */ InterfaceC90084Ig A07;
    public final /* synthetic */ boolean A08;

    public AOV(FbUserSession fbUserSession, FbUserSession fbUserSession2, ThreadKey threadKey, C137236bs c137236bs, C137236bs c137236bs2, StickerMakerMaybeConvertAndSendEvent stickerMakerMaybeConvertAndSendEvent, StickerMakerMaybeConvertAndSendEvent stickerMakerMaybeConvertAndSendEvent2, InterfaceC90084Ig interfaceC90084Ig, boolean z) {
        this.A00 = fbUserSession;
        this.A03 = c137236bs;
        this.A07 = interfaceC90084Ig;
        this.A02 = threadKey;
        this.A08 = z;
        this.A05 = stickerMakerMaybeConvertAndSendEvent;
        this.A01 = fbUserSession2;
        this.A04 = c137236bs2;
        this.A06 = stickerMakerMaybeConvertAndSendEvent2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        A2h.A02(this.A04, this.A06);
    }

    @Override // p000X.C4LW
    public void onSuccess(Object obj) {
        Sticker sticker = (Sticker) obj;
        if (sticker == null) {
            A2h.A02(this.A03, this.A05);
            return;
        }
        A2h.A01(this.A00, this.A02, sticker, this.A03, this.A07, this.A08);
    }
}
