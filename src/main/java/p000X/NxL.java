package p000X;

import android.content.Intent;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;

/* loaded from: classes9.dex */
public final class NxL implements OUU {
    public int A00;
    public Intent A01;
    public PaymentsLoggingSessionData A02;
    public PaymentItemType A03;
    public String A04;

    @Override // p000X.OUU
    public MJW BBP() {
        return MJW.ADD_PAYPAL;
    }
}
