package p000X;

import android.content.Intent;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.shipping.model.MailingAddress;
import com.facebook.payments.shipping.model.ShippingSource;

/* loaded from: classes9.dex */
public final class NxN implements OUU {
    public int A00;
    public Intent A01;
    public PaymentsLoggingSessionData A02;
    public MailingAddress A03;
    public ShippingSource A04;
    public String A05;
    public String A06;
    public boolean A07;

    @Override // p000X.OUU
    public MJW BBP() {
        return MJW.SHIPPING_ADDRESS;
    }
}
