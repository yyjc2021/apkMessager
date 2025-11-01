package com.facebook.payments.checkout.model;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.payments.checkout.configuration.model.CheckoutConfigPrice;
import com.facebook.payments.checkout.configuration.model.CheckoutEntity;
import com.facebook.payments.checkout.configuration.model.CheckoutInfoCheckoutPurchaseInfoExtension;
import com.facebook.payments.checkout.configuration.model.CheckoutInformation;
import com.facebook.payments.checkout.configuration.model.CheckoutItem;
import com.facebook.payments.checkout.configuration.model.CheckoutOptionsPurchaseInfoExtension;
import com.facebook.payments.checkout.configuration.model.MemoCheckoutPurchaseInfoExtension;
import com.facebook.payments.checkout.configuration.model.NotesCheckoutPurchaseInfoExtension;
import com.facebook.payments.checkout.configuration.model.PriceAmountInputCheckoutPurchaseInfoExtension;
import com.facebook.payments.contactinfo.model.EmailInfoCheckoutParams;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.countdowntimer.model.PaymentsCountdownTimerParams;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECJ;
import p000X.ECK;
import p000X.L8J;
import p000X.ML5;

/* loaded from: classes9.dex */
public final class CheckoutCommonParamsCore implements Parcelable {
    public static volatile ML5 A0f;
    public static volatile PaymentsDecoratorParams A0g;
    public static volatile ImmutableList A0h;
    public static volatile Integer A0i;
    public static final Parcelable.Creator CREATOR = L8J.A00(85);
    public Intent A00;
    public Intent A01;
    public Intent A02;
    public CheckoutConfigPrice A03;
    public CheckoutEntity A04;
    public CheckoutInfoCheckoutPurchaseInfoExtension A05;
    public CheckoutInformation A06;
    public MemoCheckoutPurchaseInfoExtension A07;
    public NotesCheckoutPurchaseInfoExtension A08;
    public ML5 A09;
    public PriceAmountInputCheckoutPurchaseInfoExtension A0A;
    public CheckoutAnalyticsParams A0B;
    public EmailInfoCheckoutParams A0C;
    public PaymentsDecoratorParams A0D;
    public PaymentItemType A0E;
    public PaymentsCountdownTimerParams A0F;
    public ImmutableList A0G;

    @Deprecated
    public ImmutableList A0H;
    public ImmutableList A0I;
    public Integer A0J;
    public Integer A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public Set A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;

    private int A00() {
        Integer num;
        if (this.A0R.contains("title")) {
            num = this.A0K;
        } else {
            if (A0i == null) {
                synchronized (this) {
                    if (A0i == null) {
                        A0i = 2132030266;
                    }
                }
            }
            num = A0i;
        }
        return num.intValue();
    }

    private ML5 A01() {
        if (this.A0R.contains("orderStatusModel")) {
            return this.A09;
        }
        if (A0f == null) {
            synchronized (this) {
                if (A0f == null) {
                    A0f = ML5.FIXED_AMOUNT;
                }
            }
        }
        return A0f;
    }

    private PaymentsDecoratorParams A02() {
        if (this.A0R.contains("paymentsDecoratorParams")) {
            return this.A0D;
        }
        if (A0g == null) {
            synchronized (this) {
                if (A0g == null) {
                    A0g = PaymentsDecoratorParams.A00();
                }
            }
        }
        return A0g;
    }

    private ImmutableList A03() {
        if (this.A0R.contains("checkoutOptionsPurchaseInfoExtensions")) {
            return this.A0I;
        }
        if (A0h == null) {
            synchronized (this) {
                if (A0h == null) {
                    A0h = ImmutableList.m410of();
                }
            }
        }
        return A0h;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CheckoutCommonParamsCore) {
                CheckoutCommonParamsCore checkoutCommonParamsCore = (CheckoutCommonParamsCore) obj;
                if (this.A0S != checkoutCommonParamsCore.A0S || !C24750yX.areEqual(this.A00, checkoutCommonParamsCore.A00) || !C24750yX.areEqual(this.A0B, checkoutCommonParamsCore.A0B) || !C24750yX.areEqual(this.A0G, checkoutCommonParamsCore.A0G) || !C24750yX.areEqual(this.A04, checkoutCommonParamsCore.A04) || !C24750yX.areEqual(this.A05, checkoutCommonParamsCore.A05) || !C24750yX.areEqual(this.A06, checkoutCommonParamsCore.A06) || !C24750yX.areEqual(this.A0H, checkoutCommonParamsCore.A0H) || !C24750yX.areEqual(A03(), checkoutCommonParamsCore.A03()) || this.A0J != checkoutCommonParamsCore.A0J || !C24750yX.areEqual(this.A03, checkoutCommonParamsCore.A03) || !C24750yX.areEqual(this.A01, checkoutCommonParamsCore.A01) || !C24750yX.areEqual(this.A0L, checkoutCommonParamsCore.A0L) || !C24750yX.areEqual(this.A0C, checkoutCommonParamsCore.A0C) || this.A0T != checkoutCommonParamsCore.A0T || this.A0U != checkoutCommonParamsCore.A0U || !C24750yX.areEqual(this.A07, checkoutCommonParamsCore.A07) || !C24750yX.areEqual(this.A0M, checkoutCommonParamsCore.A0M) || !C24750yX.areEqual(this.A08, checkoutCommonParamsCore.A08) || !C24750yX.areEqual(this.A0N, checkoutCommonParamsCore.A0N) || A01() != checkoutCommonParamsCore.A01() || !C24750yX.areEqual(this.A0O, checkoutCommonParamsCore.A0O) || this.A0E != checkoutCommonParamsCore.A0E || !C24750yX.areEqual(this.A0P, checkoutCommonParamsCore.A0P) || !C24750yX.areEqual(this.A0F, checkoutCommonParamsCore.A0F) || !C24750yX.areEqual(A02(), checkoutCommonParamsCore.A02()) || !C24750yX.areEqual(this.A0A, checkoutCommonParamsCore.A0A) || !C24750yX.areEqual(this.A0Q, checkoutCommonParamsCore.A0Q) || this.A0V != checkoutCommonParamsCore.A0V || this.A0W != checkoutCommonParamsCore.A0W || this.A0X != checkoutCommonParamsCore.A0X || this.A0Y != checkoutCommonParamsCore.A0Y || this.A0Z != checkoutCommonParamsCore.A0Z || this.A0a != checkoutCommonParamsCore.A0a || this.A0b != checkoutCommonParamsCore.A0b || this.A0c != checkoutCommonParamsCore.A0c || !C24750yX.areEqual(this.A02, checkoutCommonParamsCore.A02) || A00() != checkoutCommonParamsCore.A00() || this.A0d != checkoutCommonParamsCore.A0d || this.A0e != checkoutCommonParamsCore.A0e) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02((C2N6.A04(this.A02, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0Q, C2N6.A04(this.A0A, C2N6.A04(A02(), C2N6.A04(this.A0F, C2N6.A04(this.A0P, (C2N6.A04(this.A0O, (C2N6.A04(this.A0N, C2N6.A04(this.A08, C2N6.A04(this.A0M, C2N6.A04(this.A07, C2N6.A02(C2N6.A02(C2N6.A04(this.A0C, C2N6.A04(this.A0L, C2N6.A04(this.A01, C2N6.A04(this.A03, (C2N6.A04(A03(), C2N6.A04(this.A0H, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A0G, C2N6.A04(this.A0B, C2N6.A04(this.A00, C2N6.A05(this.A0S))))))))) * 31) + AbstractC165647oU.A09(this.A0J))))), this.A0T), this.A0U))))) * 31) + AbstractC165647oU.A08(A01())) * 31) + ECJ.A01(this.A0E)))))), this.A0V), this.A0W), this.A0X), this.A0Y), this.A0Z), this.A0a), this.A0b), this.A0c)) * 31) + A00(), this.A0d), this.A0e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A0S ? 1 : 0);
        C18P.A0w(parcel, this.A00, i);
        parcel.writeParcelable(this.A0B, i);
        ImmutableList immutableList = this.A0G;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                ((CheckoutConfigPrice) c4ggA16.next()).writeToParcel(parcel, i);
            }
        }
        C18P.A0w(parcel, this.A04, i);
        C18P.A0w(parcel, this.A05, i);
        CheckoutInformation checkoutInformation = this.A06;
        if (checkoutInformation == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            checkoutInformation.writeToParcel(parcel, i);
        }
        ImmutableList immutableList2 = this.A0H;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                ((CheckoutItem) c4ggA162.next()).writeToParcel(parcel, i);
            }
        }
        ImmutableList immutableList3 = this.A0I;
        if (immutableList3 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA163 = ECK.A16(parcel, immutableList3);
            while (c4ggA163.hasNext()) {
                ((CheckoutOptionsPurchaseInfoExtension) c4ggA163.next()).writeToParcel(parcel, i);
            }
        }
        AbstractC44814L6t.A16(parcel, this.A0J);
        CheckoutConfigPrice checkoutConfigPrice = this.A03;
        if (checkoutConfigPrice == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            checkoutConfigPrice.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A01, i);
        C18P.A10(parcel, this.A0L);
        EmailInfoCheckoutParams emailInfoCheckoutParams = this.A0C;
        if (emailInfoCheckoutParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            emailInfoCheckoutParams.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0T ? 1 : 0);
        parcel.writeInt(this.A0U ? 1 : 0);
        C18P.A0w(parcel, this.A07, i);
        C18P.A10(parcel, this.A0M);
        C18P.A0w(parcel, this.A08, i);
        C18P.A10(parcel, this.A0N);
        C18P.A0x(parcel, this.A09);
        C18P.A10(parcel, this.A0O);
        AbstractC93734aB.A1J(parcel, this.A0E);
        C18P.A10(parcel, this.A0P);
        PaymentsCountdownTimerParams paymentsCountdownTimerParams = this.A0F;
        if (paymentsCountdownTimerParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            paymentsCountdownTimerParams.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A0D, i);
        C18P.A0w(parcel, this.A0A, i);
        C18P.A10(parcel, this.A0Q);
        parcel.writeInt(this.A0V ? 1 : 0);
        parcel.writeInt(this.A0W ? 1 : 0);
        parcel.writeInt(this.A0X ? 1 : 0);
        parcel.writeInt(this.A0Y ? 1 : 0);
        parcel.writeInt(this.A0Z ? 1 : 0);
        parcel.writeInt(this.A0a ? 1 : 0);
        parcel.writeInt(this.A0b ? 1 : 0);
        parcel.writeInt(this.A0c ? 1 : 0);
        C18P.A0w(parcel, this.A02, i);
        C18P.A0y(parcel, this.A0K);
        parcel.writeInt(this.A0d ? 1 : 0);
        parcel.writeInt(this.A0e ? 1 : 0);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0R);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
