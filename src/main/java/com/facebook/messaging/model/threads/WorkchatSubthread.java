package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class WorkchatSubthread implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(60);
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;
    public boolean A08;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof WorkchatSubthread) {
                WorkchatSubthread workchatSubthread = (WorkchatSubthread) obj;
                if (this.A07 != workchatSubthread.A07 || this.A08 != workchatSubthread.A08 || this.A01 != workchatSubthread.A01 || this.A02 != workchatSubthread.A02 || !C24750yX.areEqual(this.A04, workchatSubthread.A04) || !C24750yX.areEqual(this.A05, workchatSubthread.A05) || !C24750yX.areEqual(this.A06, workchatSubthread.A06) || this.A03 != workchatSubthread.A03 || this.A00 != workchatSubthread.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A01(C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A01(C2N6.A01(C2N6.A02(C2N6.A05(this.A07), this.A08), this.A01), this.A02)))), this.A03) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A02);
        C18P.A10(parcel, this.A04);
        parcel.writeString(this.A05);
        C18P.A10(parcel, this.A06);
        parcel.writeLong(this.A03);
        parcel.writeInt(this.A00);
    }
}
