package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.sticker.event.StickerClickEvent;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DOT implements InterfaceC44588Kz8 {
    public final /* synthetic */ C23071Awc A00;

    public DOT(C23071Awc c23071Awc) {
        this.A00 = c23071Awc;
    }

    @Override // p000X.InterfaceC44588Kz8
    public void C1A() {
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CFp(Bundle bundle, Message message, NavigationTrigger navigationTrigger) {
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CGI(List list) {
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CGJ(List list) {
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CR9(Bundle bundle, Message message, MediaResource mediaResource) {
    }

    @Override // p000X.InterfaceC44588Kz8
    public void CWl(Sticker sticker) {
        C24750yX.A0G(sticker, 0);
        COR cor = COR.A05;
        StickerClickEvent stickerClickEvent = new StickerClickEvent();
        stickerClickEvent.A00 = sticker;
        stickerClickEvent.A01 = cor;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C23071Awc c23071Awc = this.A00;
        C4H5 c4h5 = c23071Awc.A03;
        if (c4h5 != null) {
            c4h5.ARf(stickerClickEvent);
        } else {
            AbstractC167517se.A02(c23071Awc.A02, stickerClickEvent);
        }
        c23071Awc.A00.getChildFragmentManager().A1H(c23071Awc);
    }
}
