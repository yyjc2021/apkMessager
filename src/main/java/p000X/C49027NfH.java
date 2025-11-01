package p000X;

import android.content.Intent;
import com.facebook.base.fragment.NavigableFragment;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.store.StickerStoreActivity;
import com.facebook.stickers.store.StickerStoreFragment;

/* renamed from: X.NfH */
/* loaded from: classes9.dex */
public final class C49027NfH implements InterfaceC50504OVv {
    public final /* synthetic */ StickerStoreActivity A00;

    public C49027NfH(StickerStoreActivity stickerStoreActivity) {
        this.A00 = stickerStoreActivity;
    }

    @Override // p000X.InterfaceC50504OVv
    public void C5p(Intent intent, NavigableFragment navigableFragment) {
        StickerStoreActivity stickerStoreActivity = this.A00;
        if (intent == null) {
            stickerStoreActivity.finish();
        } else if (navigableFragment instanceof StickerStoreFragment) {
            StickerStoreActivity.A1A((StickerPack) intent.getParcelableExtra("stickerPack"), stickerStoreActivity, intent.getBooleanExtra(AbstractC56223RyW.A00(10), false), false, true);
        }
    }

    @Override // p000X.InterfaceC50504OVv
    public boolean COa() {
        this.A00.onBackPressed();
        return true;
    }
}
