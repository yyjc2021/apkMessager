package p000X;

import android.content.Context;
import android.view.KeyEvent;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.resources.p103ui.FbAutoCompleteTextView;

/* loaded from: classes9.dex */
public final class M0V extends FbAutoCompleteTextView {
    public final /* synthetic */ PaymentFormEditTextView A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M0V(Context context, PaymentFormEditTextView paymentFormEditTextView) {
        super(context);
        this.A00 = paymentFormEditTextView;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        return false;
    }
}
