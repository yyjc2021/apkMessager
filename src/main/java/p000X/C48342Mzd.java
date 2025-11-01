package p000X;

import com.facebook.litho.LithoView;
import com.facebook.messaging.business.informationidentify.activity.PIIActivity;

/* renamed from: X.Mzd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48342Mzd {
    public final /* synthetic */ LithoView A00;
    public final /* synthetic */ PIIActivity A01;
    public final /* synthetic */ LSs A02;

    public C48342Mzd(LithoView lithoView, PIIActivity pIIActivity, LSs lSs) {
        this.A01 = pIIActivity;
        this.A02 = lSs;
        this.A00 = lithoView;
    }

    public void A00() {
        boolean zA1Y = this.A02.A1Y();
        PIIActivity pIIActivity = this.A01;
        if (zA1Y) {
            pIIActivity.A0R = true;
        } else {
            pIIActivity.A0R = false;
        }
        this.A00.A10(pIIActivity.A3F(pIIActivity.A0A.A0A, pIIActivity.A01 >= pIIActivity.A02 - 1));
    }
}
