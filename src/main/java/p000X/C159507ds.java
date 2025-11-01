package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.sticker.favorite.events.RemoveFavoriteStickerLoggingEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.7ds */
/* loaded from: classes4.dex */
public final class C159507ds implements HOY {
    public FbUserSession A00;
    public C41710JmF A01;
    public EBH A02;
    public N1d A03;
    public CKJ A04;

    @Override // p000X.HOY
    public void CEo(Context context, View view, C0X0 c0x0, Sticker sticker, InterfaceC22548AnS interfaceC22548AnS) {
        AbstractC93764aE.A13(sticker, context, view);
        C24750yX.A0G(interfaceC22548AnS, 4);
        EBH ebh = this.A02;
        if (ebh != null) {
            CKJ ckj = this.A04;
            C24750yX.A0G(ckj, 1);
            RemoveFavoriteStickerLoggingEvent removeFavoriteStickerLoggingEvent = new RemoveFavoriteStickerLoggingEvent();
            removeFavoriteStickerLoggingEvent.A00 = sticker;
            removeFavoriteStickerLoggingEvent.A01 = ckj;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ebh.ARc(removeFavoriteStickerLoggingEvent);
        }
        Integer numA0V = AbstractC93764aE.A0V(sticker);
        this.A03.A00(this.A00, new C21399ALf(1, context, view, interfaceC22548AnS, this), numA0V, sticker.A0D);
    }
}
