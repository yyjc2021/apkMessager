package p000X;

import com.facebook.messaging.avatar.avatartab.plugins.keyboard.AvatarStickerLSKeyboardFactoryImplementation;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.TjW, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59168TjW implements InterfaceC44465Kx7 {
    public final /* synthetic */ AvatarStickerLSKeyboardFactoryImplementation A00;

    public C59168TjW(AvatarStickerLSKeyboardFactoryImplementation avatarStickerLSKeyboardFactoryImplementation) {
        this.A00 = avatarStickerLSKeyboardFactoryImplementation;
    }

    @Override // p000X.InterfaceC44465Kx7
    public void CWm(Sticker sticker, C5VY c5vy) {
        C24750yX.A0I(sticker, c5vy);
        this.A00.A03.A00.A0H.A00.A1w(sticker, c5vy);
    }

    @Override // p000X.InterfaceC44465Kx7
    public void D4n(int i) {
        this.A00.A04.D4n(i);
    }
}
