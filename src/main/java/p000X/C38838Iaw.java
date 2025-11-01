package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachment;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.common.calltoaction.CallToActionContainerView;
import com.facebook.messaging.xma.p073ui.XMALinearLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Iaw */
/* loaded from: classes8.dex */
public final class C38838Iaw extends AEU {
    public Context A00;
    public C1Ae A01;

    public static final void A00(TextView textView, String str) {
        int i;
        if (str == null || str.length() == 0) {
            i = 8;
        } else {
            textView.setText(str);
            i = 0;
        }
        textView.setVisibility(i);
    }

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        Context context = this.A00;
        C24750yX.A0G(context, 1);
        C38845Ib4 c38845Ib4 = new C38845Ib4(context, null, 0);
        c38845Ib4.A0E(C01932._name_removed__res_0x7f1e0363);
        c38845Ib4.setOrientation(1);
        C38832Iaq c38832Iaq = new C38832Iaq(c38845Ib4);
        c38845Ib4.A01 = c38832Iaq;
        c38845Ib4.A00 = AbstractC36436HSr.A0S(c38845Ib4, R.id._name_removed__res_0x7f0b17fd);
        c38832Iaq.A01.setVisibility(8);
        c38845Ib4.A02 = AbstractC36439HSu.A0d(c38845Ib4, R.id._name_removed__res_0x7f0b119a);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C38828Iam(c38845Ib4);
    }

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) {
        I8V i8vBHs;
        FbDraweeView fbDraweeView;
        int i;
        String string;
        String string2;
        AbstractC93764aE.A13(fbUserSession, jo0, interfaceC22304AjR);
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        if (c118265hNBG0 == null || (i8vBHs = c118265hNBG0.BHs()) == null) {
            return;
        }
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
        PlatformGenericAttachment platformGenericAttachment = new PlatformGenericAttachment(null, platformGenericAttachmentItemA00, strA0m, null, null, arrayListA0t);
        PlatformGenericAttachmentItem platformGenericAttachmentItem = platformGenericAttachment.A01;
        if (platformGenericAttachmentItem != null) {
            View view = jo0.A00;
            C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.messaging.games.attachments.gameshare.GameShareView");
            C38845Ib4 c38845Ib4 = (C38845Ib4) view;
            ImmutableList immutableList = platformGenericAttachment.A02;
            String str = platformGenericAttachmentItem.A0G;
            if (str == null || str.length() == 0) {
                throw C18N.A0k();
            }
            Uri uri = platformGenericAttachmentItem.A03;
            if (uri == null || (string2 = uri.toString()) == null || string2.length() == 0) {
                c38845Ib4.A01.A04.setVisibility(8);
            } else {
                c38845Ib4.A01.A04.A08(uri, AbstractC93744aC.A0C(c38845Ib4));
            }
            Uri uri2 = platformGenericAttachmentItem.A02;
            if (uri2 == null || (string = uri2.toString()) == null || string.length() == 0) {
                fbDraweeView = c38845Ib4.A00;
                i = 8;
            } else {
                fbDraweeView = c38845Ib4.A00;
                fbDraweeView.A08(uri2, AbstractC93744aC.A0C(c38845Ib4));
                XMALinearLayout xMALinearLayout = c38845Ib4.A01.A05;
                ViewGroup.LayoutParams layoutParams = xMALinearLayout.getLayoutParams();
                C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.addRule(3, R.id._name_removed__res_0x7f0b17fd);
                xMALinearLayout.setLayoutParams(layoutParams2);
                i = 0;
            }
            fbDraweeView.setVisibility(i);
            C38832Iaq c38832Iaq = c38845Ib4.A01;
            TextView textView = c38832Iaq.A02;
            C24750yX.A0B(textView);
            A00(textView, str);
            TextView textView2 = c38832Iaq.A03;
            C24750yX.A0B(textView2);
            A00(textView2, platformGenericAttachmentItem.A0B);
            TextView textView3 = c38832Iaq.A00;
            C24750yX.A0B(textView3);
            A00(textView3, platformGenericAttachmentItem.A0C);
            if (immutableList == null || immutableList.isEmpty()) {
                c38845Ib4.A02.A03();
            } else {
                C43961wV c43961wV = c38845Ib4.A02;
                ((CallToActionContainerView) c43961wV.A01()).A0H(EnumC32459FLb.A0B, platformGenericAttachmentItem.A0A, immutableList);
                c43961wV.A04();
            }
            c38845Ib4.setOnClickListener(new K0A(c38845Ib4, platformGenericAttachmentItem, 29));
        }
    }
}
