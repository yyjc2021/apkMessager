package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.messaging.sharedalbum.nux.SharedAlbumNuxFragment;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation;

/* loaded from: classes6.dex */
public final class DQL implements InterfaceC30150EAk {
    public final /* synthetic */ AdvancedCryptoSharedMediaTabContentImplementation A00;

    public DQL(AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation) {
        this.A00 = advancedCryptoSharedMediaTabContentImplementation;
    }

    @Override // p000X.InterfaceC30150EAk
    public void Bv7(long j, String str, int i) {
        C24750yX.A0G(str, 1);
        AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = this.A00;
        View view = advancedCryptoSharedMediaTabContentImplementation.A00;
        if (view != null) {
            InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
            ThreadKey threadKey = advancedCryptoSharedMediaTabContentImplementation.A0D;
            SharedAlbumArgs sharedAlbumArgs = new SharedAlbumArgs(threadKey, C0RG.A00, str, j);
            AbstractC26507Ceg.A00(C41681s6.A00(advancedCryptoSharedMediaTabContentImplementation.A0A), advancedCryptoSharedMediaTabContentImplementation.A01, advancedCryptoSharedMediaTabContentImplementation.A03, interfaceC875145mA00, sharedAlbumArgs);
            C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(advancedCryptoSharedMediaTabContentImplementation.A07);
            C24750yX.A0G(threadKey, 1);
            C22470AmA.A07(threadKey, c22470AmAA0Y, "click", "album_row", i, j, false);
        }
    }

    @Override // p000X.InterfaceC30150EAk
    public void BvC() {
        AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = this.A00;
        AbstractC26508Ceh.A00(C41681s6.A00(advancedCryptoSharedMediaTabContentImplementation.A0A), advancedCryptoSharedMediaTabContentImplementation.A01, new SharedAlbumArgs(advancedCryptoSharedMediaTabContentImplementation.A0D, C0RG.A01, null, 0L), true, true);
    }

    @Override // p000X.InterfaceC30150EAk
    public void BvI() {
        AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = this.A00;
        C273318u.A05(C41681s6.A00(advancedCryptoSharedMediaTabContentImplementation.A0A), 66735);
        C0X0 c0x0 = advancedCryptoSharedMediaTabContentImplementation.A01;
        ThreadKey threadKey = advancedCryptoSharedMediaTabContentImplementation.A0D;
        C28051Cd c28051Cd = A28.A07;
        C24750yX.A0G(threadKey, 1);
        if (c0x0 != null) {
            SharedAlbumNuxFragment.A03.A00(c0x0, threadKey, false);
        }
    }

    @Override // p000X.InterfaceC30150EAk
    public void BvT() {
        AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = this.A00;
        View view = advancedCryptoSharedMediaTabContentImplementation.A00;
        if (view != null) {
            InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
            ThreadKey threadKey = advancedCryptoSharedMediaTabContentImplementation.A0D;
            C24750yX.A0I(interfaceC875145mA00, threadKey);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("SharedAlbumAllAlbumsListFragment.allAlbumsListArgs", threadKey);
            B5R b5r = new B5R();
            b5r.setArguments(bundleA0G);
            interfaceC875145mA00.DA5(b5r, B5R.__redex_internal_original_name);
            C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(advancedCryptoSharedMediaTabContentImplementation.A07);
            C24750yX.A0G(threadKey, 0);
            C22470AmA.A07(threadKey, c22470AmAA0Y, "click", "button_see_all", 0, 0L, false);
        }
    }

    @Override // p000X.InterfaceC30150EAk
    public void CeO() {
        AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = this.A00;
        C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(advancedCryptoSharedMediaTabContentImplementation.A07);
        ThreadKey threadKey = advancedCryptoSharedMediaTabContentImplementation.A0D;
        C24750yX.A0G(threadKey, 1);
        C22470AmA.A07(threadKey, c22470AmAA0Y, "impression", "none", 0, 0L, false);
    }
}
