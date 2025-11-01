package p000X;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.vstacked.VStackedCompactItemView;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;

/* renamed from: X.6hM */
/* loaded from: classes4.dex */
public final class C140286hM extends AEU {
    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ void A02(FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, JO0 jo0) {
        int i;
        Preconditions.checkNotNull(interfaceC22305AjS);
        I8V i8vBHs = interfaceC22305AjS.BHs();
        Preconditions.checkNotNull(i8vBHs);
        PlatformGenericAttachmentItem platformGenericAttachmentItemA00 = AbstractC41090Jbz.A00(i8vBHs);
        VStackedCompactItemView vStackedCompactItemView = (VStackedCompactItemView) jo0.A00;
        C41932Jry.A02(platformGenericAttachmentItemA00, vStackedCompactItemView.A03);
        C41932Jry.A01(platformGenericAttachmentItemA00, vStackedCompactItemView.A02);
        FbDraweeView fbDraweeView = vStackedCompactItemView.A00;
        CallerContext callerContext = VStackedCompactItemView.A05;
        Uri uri = platformGenericAttachmentItemA00.A03;
        if (uri != null) {
            fbDraweeView.A08(uri, callerContext);
            i = 0;
        } else {
            i = 8;
        }
        fbDraweeView.setVisibility(i);
        C41932Jry.A00(platformGenericAttachmentItemA00, vStackedCompactItemView.A01);
        vStackedCompactItemView.setOnClickListener(new ViewOnClickListenerC42233Jzq(platformGenericAttachmentItemA00, vStackedCompactItemView, 1));
    }

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        return new C7LF(LayoutInflater.from(viewGroup.getContext()).inflate(C01932._name_removed__res_0x7f1e07fe, viewGroup, false));
    }
}
