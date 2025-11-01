package p000X;

import android.net.Uri;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;

/* renamed from: X.6hL */
/* loaded from: classes4.dex */
public final class C140276hL extends AEU {
    @Override // p000X.AEU
    public void A02(FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, JO0 jo0) {
        Preconditions.checkNotNull(interfaceC22305AjS);
        I8V i8vBHs = interfaceC22305AjS.BHs();
        Preconditions.checkNotNull(i8vBHs);
        PlatformGenericAttachmentItem platformGenericAttachmentItemA00 = AbstractC41090Jbz.A00(i8vBHs);
        C38846Ib5 c38846Ib5 = (C38846Ib5) jo0.A00;
        if (platformGenericAttachmentItemA00 == null) {
            c38846Ib5.setVisibility(8);
            return;
        }
        c38846Ib5.setVisibility(0);
        C41932Jry.A02(platformGenericAttachmentItemA00, c38846Ib5.A04);
        C41932Jry.A01(platformGenericAttachmentItemA00, c38846Ib5.A03);
        C41932Jry.A00(platformGenericAttachmentItemA00, c38846Ib5.A02);
        Uri uri = platformGenericAttachmentItemA00.A03;
        CallerContext callerContext = C38846Ib5.A05;
        ImageView imageView = c38846Ib5.A00;
        C24750yX.A0G(imageView, 2);
        AbstractC1286864n.A06(imageView, C5LL.A01(uri, null), callerContext);
        c38846Ib5.setOnClickListener(new ViewOnClickListenerC42233Jzq(platformGenericAttachmentItemA00, c38846Ib5, 0));
    }

    @Override // p000X.AEU
    public JO0 A03(ViewGroup viewGroup) {
        CallerContext callerContext = C38846Ib5.A05;
        C38846Ib5 c38846Ib5 = new C38846Ib5(viewGroup.getContext(), null, 0);
        c38846Ib5.A01 = (C41932Jry) AbstractC272018e.A05(114987);
        c38846Ib5.A0E(C01932._name_removed__res_0x7f1e07fb);
        c38846Ib5.setOrientation(1);
        c38846Ib5.A00 = (ImageView) AbstractC07540Bh.A02(c38846Ib5, R.id._name_removed__res_0x7f0b05dd);
        c38846Ib5.A04 = AbstractC93764aE.A0P(c38846Ib5, R.id._name_removed__res_0x7f0b051f);
        c38846Ib5.A03 = AbstractC93764aE.A0P(c38846Ib5, R.id._name_removed__res_0x7f0b051e);
        c38846Ib5.A02 = AbstractC93754aD.A0e(c38846Ib5, R.id._name_removed__res_0x7f0b060c);
        return new JO0(c38846Ib5);
    }
}
