package p000X;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.inputmethod.InputMethodManager;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.common.calltoaction.model.CTACustomerFeedback;
import com.facebook.messaging.business.customerfeedback.view.CustomerFeedbackActivity;

/* loaded from: classes6.dex */
public final class DDH implements DialogInterface.OnDismissListener {
    public final /* synthetic */ LithoView A00;
    public final /* synthetic */ CTACustomerFeedback A01;
    public final /* synthetic */ CustomerFeedbackActivity A02;
    public final /* synthetic */ boolean A03;

    public DDH(LithoView lithoView, CTACustomerFeedback cTACustomerFeedback, CustomerFeedbackActivity customerFeedbackActivity, boolean z) {
        this.A02 = customerFeedbackActivity;
        this.A03 = z;
        this.A01 = cTACustomerFeedback;
        this.A00 = lithoView;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        CustomerFeedbackActivity customerFeedbackActivity = this.A02;
        if (!customerFeedbackActivity.A01 && this.A03) {
            C273418w.A0G(customerFeedbackActivity.A02);
            customerFeedbackActivity.A2g();
            CTACustomerFeedback cTACustomerFeedback = this.A01;
            C27689Czy.A00(cTACustomerFeedback.A06, cTACustomerFeedback.A05, false);
        }
        LithoView lithoView = this.A00;
        InputMethodManager inputMethodManager = (InputMethodManager) customerFeedbackActivity.getSystemService("input_method");
        IBinder windowToken = lithoView.getWindowToken();
        if (inputMethodManager != null && windowToken != null) {
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
        customerFeedbackActivity.finish();
    }
}
