package p000X;

import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.sticker.event.RemoveRecentStickerEvent;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.AGk */
/* loaded from: classes5.dex */
public final class C21304AGk implements InterfaceC50482OUt {
    public final /* synthetic */ Sticker A00;
    public final /* synthetic */ C146456sb A01;

    public C21304AGk(Sticker sticker, C146456sb c146456sb) {
        this.A01 = c146456sb;
        this.A00 = sticker;
    }

    @Override // p000X.InterfaceC50482OUt
    public final void COL(ImmutableList immutableList) {
        EBH ebh = this.A01.A00;
        if (ebh != null) {
            Sticker sticker = this.A00;
            String str = sticker.A0F;
            C24750yX.A0G(str, 0);
            RemoveRecentStickerEvent removeRecentStickerEvent = new RemoveRecentStickerEvent();
            removeRecentStickerEvent.A02 = str;
            removeRecentStickerEvent.A00 = sticker;
            removeRecentStickerEvent.A01 = immutableList;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ebh.ARc(removeRecentStickerEvent);
        }
    }
}
