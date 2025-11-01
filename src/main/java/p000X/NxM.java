package p000X;

import android.content.Intent;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.paymentmethods.model.PaymentMethod;

/* loaded from: classes9.dex */
public final class NxM implements OUU {
    public int A00;
    public Intent A01;
    public PaymentsLoggingSessionData A02;
    public PaymentMethod A03;
    public String A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.OUU
    public MJW BBP() {
        return MJW.EXISTING_PAYMENT_METHOD;
    }
}
