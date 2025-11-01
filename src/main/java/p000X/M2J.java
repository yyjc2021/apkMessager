package p000X;

import com.facebook.payments.p093ui.PaymentsFormFooterView;
import com.facebook.widget.CustomLinearLayout;

/* loaded from: classes9.dex */
public abstract class M2J extends CustomLinearLayout implements OS4 {
    public AbstractC48678NGv A00;

    public void A0F(AbstractC48678NGv abstractC48678NGv) {
        if (!(this instanceof PaymentsFormFooterView)) {
            this.A00 = abstractC48678NGv;
            return;
        }
        PaymentsFormFooterView paymentsFormFooterView = (PaymentsFormFooterView) this;
        ((M2J) paymentsFormFooterView).A00 = abstractC48678NGv;
        paymentsFormFooterView.A02.A0F(abstractC48678NGv);
    }
}
