package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.stickers.model.Sticker;

/* loaded from: classes9.dex */
public final class N0N {
    public C475727j A00;
    public final C0M4 A03 = C271818c.A00(16434);
    public final C0M4 A01 = ECK.A0P();
    public final C0M4 A02 = AbstractC93744aC.A0G();

    public void A00(FbUserSession fbUserSession, Sticker sticker, InterfaceC50482OUt interfaceC50482OUt) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("sticker", sticker);
        C1EZ c1ezA0E = AbstractC44810L6p.A0E(((BlueServiceOperationFactory) this.A01.get()).newInstance(AbstractC93724aA.A00(17), bundleA0G, fbUserSession));
        C45184LWe c45184LWe = new C45184LWe(interfaceC50482OUt, this, 14);
        this.A00 = new C475727j(c45184LWe, c1ezA0E);
        C1E6.A0C(this.A03, c45184LWe, c1ezA0E);
    }
}
