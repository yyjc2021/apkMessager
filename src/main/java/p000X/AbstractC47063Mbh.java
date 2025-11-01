package p000X;

import com.fbpay.w3c.CardDetails;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mbh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47063Mbh {
    public static final void A00(CardDetails cardDetails) {
        C24750yX.A0G(cardDetails, 0);
        String strA03 = cardDetails.A0D;
        if (strA03 == null) {
            String str = cardDetails.A0A;
            strA03 = str != null ? C0CQ.A03(str, 4) : null;
        }
        if (cardDetails.A0B == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (strA03 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (cardDetails.A0A == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
