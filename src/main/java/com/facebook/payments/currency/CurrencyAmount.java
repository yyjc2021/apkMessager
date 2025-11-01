package com.facebook.payments.currency;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C48759NRt;
import p000X.TKS;

/* loaded from: classes9.dex */
public final class CurrencyAmount implements Comparable, Parcelable {
    public static final BigDecimal A02 = new BigDecimal(100);
    public static final ImmutableSet A03 = ImmutableSet.A03(new Locale("ar", "AR"), new Locale("he", "IL"));
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(4);
    public final String A00;
    public final BigDecimal A01;

    @NeverInline
    @Deprecated
    public CurrencyAmount(String str, long j) {
        this(str, new BigDecimal(j).divide(A02));
    }

    public static CurrencyAmount A00(String str, Currency currency, Locale locale) {
        return new CurrencyAmount(currency.getCurrencyCode(), new BigDecimal(NumberFormat.getNumberInstance(locale).parse(str.replaceAll("[^0-9.,-]", "")).toString()));
    }

    public static void A01(String str) {
        Preconditions.checkNotNull(str);
        int length = str.length();
        if (!AnonymousClass001.A1P(length, 3)) {
            throw AnonymousClass001.A0L(Strings.lenientFormat("Invalid currency length: %d for currencyCode: %s", Integer.valueOf(length), str));
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: A02 */
    public int compareTo(CurrencyAmount currencyAmount) {
        Preconditions.checkNotNull(currencyAmount);
        String str = this.A00;
        String str2 = currencyAmount.A00;
        Preconditions.checkArgument(str.equals(str2), "%s != $s", str, str2);
        return this.A01.compareTo(currencyAmount.A01);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A03(Integer num, Locale locale) {
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
        currencyInstance.setCurrency(Currency.getInstance(this.A00));
        DecimalFormat decimalFormat = (DecimalFormat) currencyInstance;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 0:
            case 2:
                break;
            case 1:
            default:
                DecimalFormatSymbols decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
                decimalFormatSymbols.setCurrencySymbol("");
                decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
                break;
        }
        switch (iIntValue) {
            case 0:
            case 1:
                break;
            default:
                BigDecimal bigDecimal = this.A01;
                if (bigDecimal.signum() == 0 || bigDecimal.scale() <= 0) {
                    currencyInstance.setMaximumFractionDigits(0);
                    currencyInstance.setMinimumFractionDigits(0);
                    break;
                } else {
                    if ((bigDecimal.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimal.stripTrailingZeros()).scale() <= 0) {
                    }
                }
                break;
        }
        char minusSign = decimalFormat.getDecimalFormatSymbols().getMinusSign();
        String strTrim = currencyInstance.format(this.A01).trim();
        return (strTrim.startsWith("(") && strTrim.endsWith(")")) ? AbstractC10760Rg.A0N(strTrim.replace("(", "").replace(")", ""), minusSign) : strTrim;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                CurrencyAmount currencyAmount = (CurrencyAmount) obj;
                if (!Objects.equal(this.A00, currencyAmount.A00) || !Objects.equal(this.A01, currencyAmount.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    public String toString() {
        String str = this.A00;
        return StringFormatUtil.formatStrLocaleSafe(AbstractC10760Rg.A0i("%s%.", "f", Currency.getInstance(str).getDefaultFractionDigits()), TKS.A00(str), Double.valueOf(this.A01.doubleValue()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeSerializable(this.A01);
    }

    public CurrencyAmount(String str, BigDecimal bigDecimal) {
        A01(str);
        this.A00 = str;
        Preconditions.checkNotNull(bigDecimal);
        this.A01 = bigDecimal;
    }
}
