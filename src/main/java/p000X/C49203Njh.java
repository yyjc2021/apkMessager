package p000X;

import com.facebook.stickers.store.StickerStoreActivity;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Njh */
/* loaded from: classes9.dex */
public final class C49203Njh implements C4G2 {
    public final /* synthetic */ StickerStoreActivity A00;
    public final /* synthetic */ boolean A01;

    public C49203Njh(StickerStoreActivity stickerStoreActivity, boolean z) {
        this.A00 = stickerStoreActivity;
        this.A01 = z;
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        StickerStoreActivity stickerStoreActivity = this.A00;
        C18N.A0I(stickerStoreActivity.A07).softReport("StickerStoreActivity_StickerPackFromIdLoadFailed", "Failed to load sticker pack from sticker id", (Throwable) obj2);
        StickerStoreActivity.A1B(stickerStoreActivity);
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        AbstractC46714MMu abstractC46714MMu = (AbstractC46714MMu) obj2;
        if (abstractC46714MMu instanceof M1U) {
            StickerStoreActivity.A1A(((M1U) abstractC46714MMu).A00, this.A00, false, this.A01, false);
        }
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
    }
}
