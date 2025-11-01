package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.sticker.event.StickerClickEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.DbK */
/* loaded from: classes6.dex */
public final class C28469DbK implements HOY {
    public final /* synthetic */ C34631eO A00;
    public final /* synthetic */ EnumC25882CIc A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ COR A03;

    public C28469DbK(C34631eO c34631eO, EnumC25882CIc enumC25882CIc, C41681s6 c41681s6, COR cor) {
        this.A02 = c41681s6;
        this.A01 = enumC25882CIc;
        this.A03 = cor;
        this.A00 = c34631eO;
    }

    @Override // p000X.HOY
    public void CEo(Context context, View view, C0X0 c0x0, Sticker sticker, InterfaceC22548AnS interfaceC22548AnS) {
        C1GB c1gb;
        C89744Gn c89744Gn;
        C24750yX.A0G(sticker, 0);
        C41681s6 c41681s6 = this.A02;
        COR cor = this.A03;
        C34631eO c34631eO = this.A00;
        AbstractC22361AkM.A0y(1, sticker, cor, c34631eO);
        if (c34631eO.A00() || (c1gb = c41681s6.A02) == null || (c89744Gn = ((C25482BxK) c1gb).A08) == null) {
            return;
        }
        StickerClickEvent stickerClickEvent = new StickerClickEvent();
        stickerClickEvent.A00 = sticker;
        stickerClickEvent.A01 = cor;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C170877yM.A00(c89744Gn, stickerClickEvent);
    }
}
