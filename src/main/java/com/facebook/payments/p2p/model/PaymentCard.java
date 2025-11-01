package com.facebook.payments.p2p.model;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.locale.Country;
import com.facebook.payments.paymentmethods.model.FbPaymentCard;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.payments.paymentmethods.model.VerifyField;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Calendar;
import p000X.AbstractC10760Rg;
import p000X.AbstractC47324MgC;
import p000X.C0RG;
import p000X.C18O;
import p000X.C48759NRt;
import p000X.C51T;
import p000X.MHE;
import p000X.ML4;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class PaymentCard implements FbPaymentCard {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(51);
    public int A00;
    public int A01;
    public Address A02;
    public MHE A03;
    public ImmutableList A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public PaymentCard(Parcel parcel) {
        this.A07 = parcel.readString();
        this.A08 = parcel.readString();
        this.A00 = parcel.readInt();
        this.A01 = parcel.readInt();
        this.A02 = (Address) C18O.A07(parcel, Address.class);
        this.A05 = parcel.readString();
        String string = parcel.readString();
        this.A06 = string == null ? "NONE" : string;
        this.A0C = C51T.A0L(parcel);
        this.A03 = (MHE) parcel.readSerializable();
        this.A09 = C51T.A0L(parcel);
        this.A0D = C51T.A0L(parcel);
        this.A0A = C51T.A0L(parcel);
        this.A04 = C51T.A02(parcel, VerifyField.class);
        this.A0B = C51T.A0L(parcel);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PaymentCard(Address address, MHE mhe, ImmutableList immutableList, String str, String str2, String str3, String str4, int i, int i2, boolean z, boolean z2, boolean z3) {
        Preconditions.checkNotNull(str3);
        this.A07 = str3;
        this.A08 = str4;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = address;
        this.A05 = str;
        this.A06 = str2;
        this.A0C = z3;
        this.A03 = mhe == null ? MHE.A03 : mhe;
        this.A09 = false;
        this.A0D = false;
        this.A0A = z;
        this.A04 = immutableList == null ? ImmutableList.m410of() : immutableList;
        this.A0B = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public Country AbT() {
        return null;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public String AbU() {
        return this.A02.mPostalCode;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public String AeE() {
        return null;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public String AkG(Resources resources) {
        return AbstractC47324MgC.A00(this);
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public Drawable Aka(Context context) {
        return null;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public String AnM() {
        String strValueOf = String.valueOf(this.A00);
        return strValueOf.length() < 2 ? AbstractC10760Rg.A0Z(ConstantsKt.CAMERA_ID_FRONT, strValueOf) : strValueOf;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public String AnN() {
        return String.valueOf(this.A01);
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public Integer Ao1() {
        if ((this instanceof PartialPaymentCard) || !this.A06.equals("CARTE_BANACAIRE")) {
            return null;
        }
        return C0RG.A00;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public FbPaymentCardType Ao2() {
        return FbPaymentCardType.forValue(this.A05);
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public String AvQ() {
        return this.A08;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentMethod
    public ML4 BLQ() {
        return ML4.A03;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public ImmutableList BN0() {
        return this.A04;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public boolean BRL() throws NumberFormatException {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        int i3 = Integer.parseInt(AnM());
        int i4 = Integer.parseInt(String.valueOf(this.A01));
        return i > i4 || (i == i4 && i2 > i3);
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public boolean BbK() {
        return this.A0B;
    }

    @Override // com.facebook.payments.paymentmethods.model.FbPaymentCard
    public boolean Bck() {
        return this.A0C && !this.A04.contains(VerifyField.ZIP);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                PaymentCard paymentCard = (PaymentCard) obj;
                if (this.A07 == paymentCard.A07 && this.A08.equals(paymentCard.A08) && this.A00 == paymentCard.A00 && this.A01 == paymentCard.A01 && this.A02.equals(paymentCard.A02) && this.A05.equals(paymentCard.A05) && this.A0C == paymentCard.A0C && this.A03.equals(paymentCard.A03)) {
                    boolean z = this.A09;
                    if (paymentCard instanceof PartialPaymentCard) {
                        throw new IllegalAccessError("Cannot access CommercePaymentEligible for locally constructed PaymentCard");
                    }
                    if (z != paymentCard.A09 || this.A0D != paymentCard.A0D || this.A0A != paymentCard.A0A || this.A0B != paymentCard.A0B) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.facebook.payments.paymentmethods.model.PaymentOption
    public String getId() {
        return String.valueOf(this.A07);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A07, this.A08, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A02, this.A05, Boolean.valueOf(this.A0C), this.A03, Boolean.valueOf(this.A09), Boolean.valueOf(this.A0D), Boolean.valueOf(this.A0A), this.A04, Boolean.valueOf(this.A0B)});
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("credential_id", this.A07);
        stringHelper.add("number", this.A08);
        stringHelper.add("expire_month", this.A00);
        stringHelper.add("expire_year", this.A01);
        stringHelper.add("address", this.A02.toString());
        stringHelper.add("association", this.A05);
        stringHelper.add("zip_verified", this.A0C);
        stringHelper.add("method_category", this.A03);
        stringHelper.add("commerce_payment_eligible", this.A09);
        stringHelper.add("personal_transfer_eligible", this.A0D);
        stringHelper.add("is_default_receiving", this.A0A);
        stringHelper.add("verify_fields", this.A04.toString());
        stringHelper.add("is_soft_disabled", this.A0B);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeSerializable(this.A03);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        C51T.A09(parcel, this.A04);
        parcel.writeInt(this.A0B ? 1 : 0);
    }
}
