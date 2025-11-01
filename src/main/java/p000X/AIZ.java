package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.composer.aibot.event.ImagineUpsellComposerEvent;

/* loaded from: classes5.dex */
public final class AIZ implements InterfaceC22036AeY {
    public FbUserSession A00;
    public C4H5 A01;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        C24750yX.A0G(interfaceC1519178w, 1);
        if (interfaceC1519178w instanceof C9IF) {
            this.A01.ARf(C18N.A1X(C1CO.A08(), 36321052382938301L) ? new ImagineUpsellComposerEvent() : AbstractC26581Cg6.A00(CKZ.A0F, null));
        }
    }
}
