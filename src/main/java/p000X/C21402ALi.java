package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.p111ui.StickerDraweeView;

/* renamed from: X.ALi */
/* loaded from: classes5.dex */
public final class C21402ALi implements InterfaceC22145AgV {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C82W A01;
    public final /* synthetic */ StickerDraweeView A02;

    public C21402ALi(FbUserSession fbUserSession, C82W c82w, StickerDraweeView stickerDraweeView) {
        this.A02 = stickerDraweeView;
        this.A00 = fbUserSession;
        this.A01 = c82w;
    }

    @Override // p000X.InterfaceC22145AgV
    public void C5M(Sticker sticker) {
        StickerDraweeView stickerDraweeView = this.A02;
        C143076mW c143076mW = stickerDraweeView.A06;
        FbUserSession fbUserSession = this.A00;
        C82W c82w = this.A01;
        stickerDraweeView.A05(fbUserSession, c82w, c143076mW.A07(fbUserSession, sticker, c82w));
    }

    @Override // p000X.InterfaceC22145AgV
    public void C5N() {
        C18960nH.A0N("StickerDrawable", "Error loading sticker %s", this.A01.A06);
    }
}
