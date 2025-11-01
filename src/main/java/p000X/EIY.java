package p000X;

import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageBucketKey;

/* loaded from: classes7.dex */
public final class EIY {
    public long A00;
    public long A01;
    public final C273418w A02 = AbstractC22354AkF.A0B();

    public static final boolean A00(EIY eiy, MontageBucket montageBucket) {
        MontageBucketKey montageBucketKey;
        return eiy.A01 != 0 && ((montageBucket == null || (montageBucketKey = montageBucket.A01) == null) ? 0L : montageBucketKey.A00) == eiy.A00;
    }

    public final synchronized void A01() {
        if (this.A01 != 0) {
            AbstractC93744aC.A0O(this.A02).flowEndSuccess(this.A01);
        }
        this.A01 = 0L;
    }

    public final synchronized void A02(String str) {
        if (this.A01 != 0) {
            AbstractC93744aC.A0O(this.A02).flowMarkError(this.A01, AbstractC33176FlD.A00(C0RG.A0C), str);
        }
    }
}
