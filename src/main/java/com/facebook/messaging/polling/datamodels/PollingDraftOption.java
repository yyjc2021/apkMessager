package com.facebook.messaging.polling.datamodels;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.C0RG;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class PollingDraftOption implements Parcelable {
    public static volatile Integer A0A;
    public static final Parcelable.Creator CREATOR = new EGL(15);
    public int A00;
    public int A01;
    public long A02;
    public Integer A03;
    public String A04;
    public String A05;
    public Set A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public PollingDraftOption(Integer num, String str, String str2, Set set, int i, int i2, long j, boolean z, boolean z2, boolean z3) {
        this.A02 = j;
        this.A00 = i;
        C2N6.A07(str, "id");
        this.A04 = str;
        this.A07 = z;
        this.A08 = z2;
        this.A09 = z3;
        C2N6.A07(str2, "text");
        this.A05 = str2;
        this.A03 = num;
        this.A01 = i2;
        this.A06 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private Integer A00() {
        if (this.A06.contains("timeMode")) {
            return this.A03;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = C0RG.A00;
                }
            }
        }
        return A0A;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PollingDraftOption) {
                PollingDraftOption pollingDraftOption = (PollingDraftOption) obj;
                if (this.A02 != pollingDraftOption.A02 || this.A00 != pollingDraftOption.A00 || !C24750yX.areEqual(this.A04, pollingDraftOption.A04) || this.A07 != pollingDraftOption.A07 || this.A08 != pollingDraftOption.A08 || this.A09 != pollingDraftOption.A09 || !C24750yX.areEqual(this.A05, pollingDraftOption.A05) || A00() != pollingDraftOption.A00() || this.A01 != pollingDraftOption.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A05, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A04, ((C18O.A00(this.A02) + 31) * 31) + this.A00), this.A07), this.A08), this.A09));
        Integer numA00 = A00();
        return (((iA04 * 31) + (numA00 == null ? -1 : numA00.intValue())) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iIntValue;
        parcel.writeLong(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeString(this.A05);
        Integer num = this.A03;
        if (num == null) {
            iIntValue = 0;
        } else {
            parcel.writeInt(1);
            iIntValue = num.intValue();
        }
        parcel.writeInt(iIntValue);
        parcel.writeInt(this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A06);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
