package p000X;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.attachments.generic.model.LogoImage;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachment;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.attachments.generic.views.PlatformGenericAttachmentItemView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* renamed from: X.Iar, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38833Iar extends AEU {
    public Context A00;

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        return new C38827Ial(new C39234Ik4(this.A00));
    }

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) {
        Preconditions.checkNotNull(interfaceC22304AjR);
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        Preconditions.checkNotNull(c118265hNBG0);
        I8V i8vBHs = c118265hNBG0.BHs();
        Preconditions.checkNotNull(i8vBHs);
        C24750yX.A0G(i8vBHs, 1);
        PlatformGenericAttachmentItem platformGenericAttachmentItemA00 = null;
        String strA0m = i8vBHs.A0m();
        String strA0l = i8vBHs.A0l();
        LogoImage logoImageA00 = C41959JsU.A00(i8vBHs);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0m = ECI.A0m(i8vBHs.AdN());
        while (c4ggA0m.hasNext()) {
            AbstractC36441HSw.A0l(arrayListA0t, c4ggA0m);
        }
        C58462jc c58462jcA0K = C18N.A0K(i8vBHs, 341967140, -1717597979);
        if (c58462jcA0K != null) {
            ImmutableList immutableListA1H = c58462jcA0K.A1H();
            C24750yX.A0C(immutableListA1H);
            if (!immutableListA1H.isEmpty()) {
                platformGenericAttachmentItemA00 = AbstractC41090Jbz.A00((L0U) C18N.A0p(immutableListA1H));
            }
        }
        PlatformGenericAttachment platformGenericAttachment = new PlatformGenericAttachment(logoImageA00, platformGenericAttachmentItemA00, strA0m, null, strA0l, arrayListA0t);
        C39234Ik4 c39234Ik4 = (C39234Ik4) jo0.A00;
        c39234Ik4.A0E(platformGenericAttachment);
        C43961wV c43961wV = c39234Ik4.A04;
        if (c43961wV.A06()) {
            ((PlatformGenericAttachmentItemView) c43961wV.A01()).A0C.setVisibility(8);
        }
    }
}
