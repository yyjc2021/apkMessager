package com.facebook.payments.receipt.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC29281Ij;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44888LAh;
import p000X.C58462jc;
import p000X.ECJ;
import p000X.EnumC28211Dd;
import p000X.MG5;
import p000X.SY0;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ReceiptComponentControllerParams implements Parcelable {
    public static volatile EnumC28211Dd A07;
    public static volatile MG5 A08;
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(34);
    public C58462jc A02;
    public SY0 A03;
    public MG5 A04;
    public String A05;
    public Set A06;
    public EnumC28211Dd A01 = null;
    public long A00 = 0;

    public ReceiptComponentControllerParams(SY0 sy0, MG5 mg5, String str, Set set) {
        C2N6.A07(sy0, "paymentModulesClient");
        this.A03 = sy0;
        C2N6.A07(str, "productId");
        this.A05 = str;
        this.A04 = mg5;
        this.A02 = null;
        this.A06 = Collections.unmodifiableSet(set);
        Preconditions.checkArgument(!AbstractC29281Ij.A09(this.A05));
        Preconditions.checkArgument(this.A00 >= 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public EnumC28211Dd A00() {
        if (this.A06.contains("dataFreshnessParam")) {
            return this.A01;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = EnumC28211Dd.A02;
                }
            }
        }
        return A07;
    }

    public MG5 A01() {
        if (this.A06.contains("receiptStyle")) {
            return this.A04;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = MG5.SIMPLE;
                }
            }
        }
        return A08;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ReceiptComponentControllerParams) {
                ReceiptComponentControllerParams receiptComponentControllerParams = (ReceiptComponentControllerParams) obj;
                if (A00() != receiptComponentControllerParams.A00() || this.A00 != receiptComponentControllerParams.A00 || this.A03 != receiptComponentControllerParams.A03 || !C24750yX.areEqual(this.A05, receiptComponentControllerParams.A05) || A01() != receiptComponentControllerParams.A01() || !C24750yX.areEqual(this.A02, receiptComponentControllerParams.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, (C2N6.A04(this.A05, (C2N6.A01(AbstractC165647oU.A08(A00()) + 31, this.A00) * 31) + AbstractC165647oU.A08(this.A03)) * 31) + ECJ.A01(A01()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A01);
        parcel.writeLong(this.A00);
        AbstractC93734aB.A1J(parcel, this.A03);
        parcel.writeString(this.A05);
        C18P.A0x(parcel, this.A04);
        AbstractC44815L6u.A0x(parcel, this.A02);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A06);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
