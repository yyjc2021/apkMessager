package p000X;

import android.app.Activity;
import android.content.DialogInterface;
import android.net.Uri;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.payments.auth.model.NuxFollowUpAction;

/* loaded from: classes9.dex */
public final class NQU implements DialogInterface.OnCancelListener {

    /* renamed from: $t */
    public final int f2794$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public NQU(int i, Object obj, Object obj2, Object obj3) {
        this.f2794$t = i;
        this.A00 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        String str;
        String str2;
        String str3;
        switch (this.f2794$t) {
            case 0:
                AbstractC44813L6s.A17((C36624HaZ) this.A02, (InterfaceC44543KyP) this.A00, this.A01);
                break;
            case 1:
                AbstractC44813L6s.A17((C36624HaZ) this.A02, (InterfaceC44543KyP) this.A00, this.A01);
                break;
            case 2:
                ((Activity) this.A01).runOnUiThread(new O7J(this));
                break;
            case 3:
                CallToAction callToAction = (CallToAction) this.A00;
                String str4 = callToAction.A0G;
                if (str4 != null && (str = callToAction.A0E) != null) {
                    ((GLN) C273418w.A0D(((C34411GQb) this.A02).A01)).A01((Uri) this.A01, str4, str, 1);
                    break;
                }
                break;
            case 4:
                CallToAction callToAction2 = (CallToAction) this.A00;
                if (callToAction2 != null && (str2 = callToAction2.A0G) != null && (str3 = callToAction2.A0E) != null) {
                    ((C32156Ezz) this.A02).A06.A01((Uri) this.A01, str2, str3, 0);
                    break;
                }
                break;
            default:
                dialogInterface.dismiss();
                ((C48108Mts) this.A00).A02.A00((NuxFollowUpAction) this.A02);
                break;
        }
    }
}
