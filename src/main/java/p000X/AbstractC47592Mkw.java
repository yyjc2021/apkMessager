package p000X;

import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Mkw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47592Mkw {
    public static final ImmutableList A00;
    public static final ImmutableList A01;

    static {
        FbPaymentCardType fbPaymentCardType = FbPaymentCardType.A07;
        FbPaymentCardType fbPaymentCardType2 = FbPaymentCardType.A04;
        A00 = ImmutableList.m414of((Object) fbPaymentCardType, (Object) fbPaymentCardType2, (Object) FbPaymentCardType.A01, (Object) FbPaymentCardType.A02);
        A01 = ImmutableList.m412of((Object) fbPaymentCardType, (Object) fbPaymentCardType2);
    }
}
