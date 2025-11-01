package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import java.util.List;
import p000X.AbstractC44811L6q;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.C48761NRv;

/* loaded from: classes9.dex */
public class TokenData extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(66);
    public int A00;
    public Long A01;
    public String A02;
    public String A03;
    public List A04;
    public boolean A05;
    public boolean A06;

    public final boolean equals(Object obj) {
        if (!(obj instanceof TokenData)) {
            return false;
        }
        TokenData tokenData = (TokenData) obj;
        return TextUtils.equals(this.A02, tokenData.A02) && AbstractC94814cG.A01(this.A01, tokenData.A01) && this.A05 == tokenData.A05 && this.A06 == tokenData.A06 && AbstractC94814cG.A01(this.A04, tokenData.A04) && AbstractC94814cG.A01(this.A03, tokenData.A03);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A01, Boolean.valueOf(this.A05), Boolean.valueOf(this.A06), this.A04, this.A03});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A06(parcel, 1, this.A00);
        AbstractC48712Cu.A0A(parcel, this.A02, 2);
        Long l = this.A01;
        if (l != null) {
            parcel.writeInt(524291);
            parcel.writeLong(l.longValue());
        }
        AbstractC48712Cu.A08(parcel, 4, this.A05);
        AbstractC48712Cu.A08(parcel, 5, this.A06);
        AbstractC48712Cu.A0B(parcel, this.A04, 6);
        AbstractC48712Cu.A0A(parcel, this.A03, 7);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
