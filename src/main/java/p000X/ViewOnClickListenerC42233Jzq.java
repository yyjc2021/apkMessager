package p000X;

import android.view.View;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.xma.p073ui.XMALinearLayout;

/* renamed from: X.Jzq */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42233Jzq implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2306$t;
    public final Object A00;
    public final Object A01;

    public ViewOnClickListenerC42233Jzq(Object obj, Object obj2, int i) {
        this.f2306$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05;
        int i;
        switch (this.f2306$t) {
            case 0:
                iA05 = C0DX.A05(1879459475);
                PlatformGenericAttachmentItem platformGenericAttachmentItem = (PlatformGenericAttachmentItem) this.A01;
                CallToAction callToAction = platformGenericAttachmentItem.A05;
                if (callToAction != null) {
                    ((XMALinearLayout) this.A00).A0G(AbstractC36441HSw.A09(platformGenericAttachmentItem, callToAction));
                }
                i = -322571914;
                break;
            case 1:
                iA05 = C0DX.A05(1021958699);
                PlatformGenericAttachmentItem platformGenericAttachmentItem2 = (PlatformGenericAttachmentItem) this.A01;
                CallToAction callToAction2 = platformGenericAttachmentItem2.A05;
                if (callToAction2 != null) {
                    ((XMALinearLayout) this.A00).A0G(AbstractC36441HSw.A09(platformGenericAttachmentItem2, callToAction2));
                }
                i = 536449009;
                break;
            default:
                iA05 = C0DX.A05(733981364);
                ((C40986JaG) this.A01).A02.A07(3);
                i = 1069597528;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
