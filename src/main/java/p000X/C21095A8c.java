package p000X;

import android.os.Bundle;
import com.facebook.xapp.messaging.composer.sticker.event.OpenToStickerPackEvent;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;

/* renamed from: X.A8c */
/* loaded from: classes5.dex */
public final class C21095A8c implements InterfaceC11980Wo {
    public final /* synthetic */ InterfaceC21908AcS A00;
    public final /* synthetic */ C168257tv A01;

    public C21095A8c(InterfaceC21908AcS interfaceC21908AcS, C168257tv c168257tv) {
        this.A00 = interfaceC21908AcS;
        this.A01 = c168257tv;
    }

    @Override // p000X.InterfaceC11980Wo
    public final void C6n(String str, Bundle bundle) {
        C24750yX.A0G(bundle, 1);
        if (bundle.getInt("open_sticker_search_tab_result") == 1) {
            StickerPackMetadata stickerPackMetadataA0r = AbstractC165637oT.A0r(this.A00);
            this.A01.A00.ARf(new OpenToStickerPackEvent(null, null, null, stickerPackMetadataA0r != null ? stickerPackMetadataA0r.A05 : null));
        }
    }
}
