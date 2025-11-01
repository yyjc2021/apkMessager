package p000X;

import android.content.Intent;

/* loaded from: classes9.dex */
public final class N1Z {
    public final C49Y A00 = (C49Y) AbstractC44811L6q.A0S(65619);

    public void A00(EnumC56819SXd enumC56819SXd, long j) {
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("extra_transfer_status", enumC56819SXd);
        intentA03.putExtra("extra_transfer_id", j);
        intentA03.setAction("com.facebook.messaging.payment.ACTION_PAYMENT_TRANSACTION_CACHE_UPDATED");
        C1BN.A0B();
        this.A00.Cur(intentA03);
    }

    public void A01(String str) {
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("extra_payment_request_id", str);
        intentA03.setAction("com.facebook.messaging.payment.ACTION_PAYMENT_REQUEST_CACHE_UPDATED");
        C1BN.A0B();
        this.A00.Cur(intentA03);
    }
}
