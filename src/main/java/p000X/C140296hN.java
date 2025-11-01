package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;

/* renamed from: X.6hN */
/* loaded from: classes4.dex */
public final class C140296hN extends AEU {
    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ void A02(FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, JO0 jo0) {
        Preconditions.checkNotNull(interfaceC22305AjS);
        I8V i8vBHs = interfaceC22305AjS.BHs();
        Preconditions.checkNotNull(i8vBHs);
        PlatformGenericAttachmentItem platformGenericAttachmentItemA00 = AbstractC41090Jbz.A00(i8vBHs);
        if (platformGenericAttachmentItemA00 != null) {
            C38843Ib1 c38843Ib1 = (C38843Ib1) jo0.A00;
            C41932Jry.A02(platformGenericAttachmentItemA00, c38843Ib1.A04);
            C41932Jry.A01(platformGenericAttachmentItemA00, c38843Ib1.A03);
            C41932Jry.A00(platformGenericAttachmentItemA00, c38843Ib1.A02);
            Uri uri = platformGenericAttachmentItemA00.A03;
            CallerContext callerContext = C38843Ib1.A05;
            ImageView imageView = c38843Ib1.A00;
            C24750yX.A0G(imageView, 2);
            AbstractC1286864n.A06(imageView, C5LL.A01(uri, null), callerContext);
            c38843Ib1.setOnClickListener(new ViewOnClickListenerC42236Jzt(2, fbUserSession, platformGenericAttachmentItemA00, c38843Ib1));
        }
    }

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        CallerContext callerContext = C38843Ib1.A05;
        Context context = viewGroup.getContext();
        C38843Ib1 c38843Ib1 = new C38843Ib1(context, null, AbstractC93744aC.A1W(context) ? 1 : 0);
        AbstractC39202Ij8.A02(c38843Ib1);
        c38843Ib1.A01 = (C41932Jry) AbstractC272018e.A05(114987);
        c38843Ib1.A0T(C01932._name_removed__res_0x7f1e0801);
        c38843Ib1.A00 = (ImageView) AbstractC07540Bh.A02(c38843Ib1, R.id._name_removed__res_0x7f0b05dd);
        c38843Ib1.A04 = AbstractC93764aE.A0P(c38843Ib1, R.id._name_removed__res_0x7f0b05df);
        c38843Ib1.A03 = AbstractC93764aE.A0P(c38843Ib1, R.id._name_removed__res_0x7f0b05de);
        c38843Ib1.A02 = AbstractC93754aD.A0e(c38843Ib1, R.id._name_removed__res_0x7f0b060c);
        return new C7LG(c38843Ib1);
    }
}
