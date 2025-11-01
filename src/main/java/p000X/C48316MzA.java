package p000X;

import com.facebook.payments.p2p.model.PaymentTransaction;
import java.util.Map;

/* renamed from: X.MzA, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48316MzA {
    public final Map A01 = AnonymousClass001.A0w();
    public final Map A00 = AnonymousClass001.A0w();

    public synchronized void A00(PaymentTransaction paymentTransaction) {
        this.A01.put(paymentTransaction.A0B, paymentTransaction);
    }
}
