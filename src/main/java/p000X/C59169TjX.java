package p000X;

import com.facebook.messaging.stickers.plugins.core.keyboardls.StickerLSKeyboardFactoryImplementation;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.TjX, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59169TjX implements InterfaceC44465Kx7 {
    public final /* synthetic */ StickerLSKeyboardFactoryImplementation A00;

    public C59169TjX(StickerLSKeyboardFactoryImplementation stickerLSKeyboardFactoryImplementation) {
        this.A00 = stickerLSKeyboardFactoryImplementation;
    }

    @Override // p000X.InterfaceC44465Kx7
    public void CWm(Sticker sticker, C5VY c5vy) {
        C24750yX.A0I(sticker, c5vy);
        this.A00.A04.A00.A0H.A00.A1w(sticker, c5vy);
    }

    @Override // p000X.InterfaceC44465Kx7
    public void D4n(int i) {
        this.A00.A05.D4n(i);
    }
}
