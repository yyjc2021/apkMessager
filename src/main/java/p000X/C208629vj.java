package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;

/* renamed from: X.9vj */
/* loaded from: classes5.dex */
public final class C208629vj {
    public final /* synthetic */ C208079uG A00;

    public C208629vj(C208079uG c208079uG) {
        this.A00 = c208079uG;
    }

    public void A00(String str, boolean z) {
        C24750yX.A0G(str, 0);
        C208079uG c208079uG = this.A00;
        C181048fV c181048fV = c208079uG.A02;
        AbstractC93744aC.A0O(c181048fV.A0D).flowEndFail(c181048fV.A01, "UnsendMessageUIController::unsendMessage::onFailure", str);
        C34820Gfu c34820Gfu = c181048fV.A03;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
            c181048fV.A03 = null;
        }
        C32138Eze c32138Eze = c208079uG.A04;
        c32138Eze.A0Y((short) 3, AbstractC63092tJ.A04(c32138Eze).currentMonotonicTimestamp());
        Context context = c208079uG.A00;
        Activity activityA00 = C181048fV.A00(context, c181048fV);
        if (activityA00 != null && !activityA00.isFinishing() && c181048fV.A05 && (!(context instanceof ContextWrapper) || ((ContextWrapper) context).getBaseContext() != null)) {
            C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(c181048fV.A0A)).A04(context);
            c23061AwOA04.A0M(2132034946);
            c23061AwOA04.A05(z ? 2132034945 : 2132034944);
            c23061AwOA04.A0A(null);
            c23061AwOA04.A0L().show();
        }
        if (z) {
            C18960nH.A0G("UnsendMessageHelper", str);
        }
    }
}
