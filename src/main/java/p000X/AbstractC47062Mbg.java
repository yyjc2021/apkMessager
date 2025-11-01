package p000X;

import com.fbpay.w3c.CardDetails;

/* renamed from: X.Mbg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47062Mbg {
    public static final Integer A00(NG9 ng9, CardDetails cardDetails) {
        MHL mhl = ng9.A07.A05.A04;
        boolean zA07 = NQ7.A07(cardDetails);
        int iOrdinal = mhl.ordinal();
        if (iOrdinal == 1) {
            return zA07 ? C0RG.A00 : C0RG.A0N;
        }
        if (iOrdinal == 0) {
            return zA07 ? C0RG.A01 : C0RG.A0Y;
        }
        if (iOrdinal == 2) {
            return C0RG.A0C;
        }
        throw C18N.A16();
    }
}
