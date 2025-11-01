package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachment;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* renamed from: X.Iav */
/* loaded from: classes8.dex */
public final class C38837Iav extends AEU {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        return new C38825Iaj(new C39234Ik4(this.A00));
    }

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) {
        AbstractC93764aE.A13(fbUserSession, jo0, interfaceC22304AjR);
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        if (c118265hNBG0 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        I8V i8vBHs = c118265hNBG0.BHs();
        if (i8vBHs == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strA0s = AbstractC22361AkM.A0s(this.A02);
        PlatformGenericAttachmentItem platformGenericAttachmentItemA00 = null;
        String strA0m = i8vBHs.A0m();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0m = ECI.A0m(i8vBHs.AdN());
        while (c4ggA0m.hasNext()) {
            AbstractC36441HSw.A0l(arrayListA0t, c4ggA0m);
        }
        C58462jc c58462jcA0K = C18N.A0K(i8vBHs, -1952433535, -149289062);
        if (c58462jcA0K != null) {
            ImmutableList immutableListA1H = c58462jcA0K.A1H();
            C24750yX.A0C(immutableListA1H);
            if (!immutableListA1H.isEmpty()) {
                platformGenericAttachmentItemA00 = AbstractC41090Jbz.A00((L0U) C18N.A0p(immutableListA1H));
            }
        }
        PlatformGenericAttachment platformGenericAttachment = new PlatformGenericAttachment(null, platformGenericAttachmentItemA00, strA0m, strA0s, null, arrayListA0t);
        View view = jo0.A00;
        C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.messaging.business.attachments.generic.views.PlatformGenericAttachmentView");
        ((C39234Ik4) view).A0E(platformGenericAttachment);
    }
}
