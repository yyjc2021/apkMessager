package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes9.dex */
public enum MHH {
    A02("DEBIT", "CREDIT_CARD_CATEGORY_DEBIT"),
    A01("CREDIT", "CREDIT_CARD_CATEGORY_CREDIT"),
    A03("PREPAID", "CREDIT_CARD_CATEGORY_PREPAID"),
    /* JADX INFO: Fake field, exist only in values array */
    EF57(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);

    public final List values;

    MHH(String... strArr) {
        this.values = Arrays.asList(strArr);
    }
}
