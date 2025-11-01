package p000X;

import android.content.DialogInterface;
import com.facebook.messaging.business.common.calltoaction.model.CTAUserConfirmation;

/* renamed from: X.HDb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36059HDb implements Runnable {
    public static final String __redex_internal_original_name = "CallToActionInvoker$showDialogAndHandleAction$1";
    public final /* synthetic */ DialogInterface.OnClickListener A00;
    public final /* synthetic */ C34411GQb A01;
    public final /* synthetic */ CTAUserConfirmation A02;

    public RunnableC36059HDb(DialogInterface.OnClickListener onClickListener, C34411GQb c34411GQb, CTAUserConfirmation cTAUserConfirmation) {
        this.A01 = c34411GQb;
        this.A02 = cTAUserConfirmation;
        this.A00 = onClickListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C34411GQb c34411GQb = this.A01;
        C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(c34411GQb.A07)).A04(c34411GQb.A00);
        CTAUserConfirmation cTAUserConfirmation = this.A02;
        c23061AwOA04.A0J(cTAUserConfirmation.A01);
        String str = cTAUserConfirmation.A02;
        if (str != null && str.length() != 0) {
            c23061AwOA04.A0P(str);
        }
        String str2 = cTAUserConfirmation.A03;
        if (str2 != null && str2.length() != 0) {
            c23061AwOA04.A0G(this.A00, str2);
        }
        String str3 = cTAUserConfirmation.A00;
        if (str3 != null && str3.length() != 0) {
            c23061AwOA04.A0E(DialogInterfaceOnClickListenerC34461GTq.A00, str3);
        }
        c23061AwOA04.A03();
    }
}
