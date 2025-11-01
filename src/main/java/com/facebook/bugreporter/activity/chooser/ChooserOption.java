package com.facebook.bugreporter.activity.chooser;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.C33651cP;
import p000X.EnumC46610MHs;
import p000X.L85;

/* loaded from: classes9.dex */
public final class ChooserOption implements Parcelable {
    public static final String A06;
    public static final String A07;
    public static final String A08;
    public static final Parcelable.Creator CREATOR;
    public int A00;
    public int A01;
    public int A02;
    public EnumC46610MHs A03;
    public String A04;
    public boolean A05;

    static {
        String str = C33651cP.A1C;
        A08 = AbstractC10760Rg.A0Z(str, "m4a_learn_to_report_chat");
        A06 = AbstractC10760Rg.A0Z(str, "bugreport");
        A07 = AbstractC10760Rg.A0Z(str, "internsettings");
        CREATOR = L85.A00(70);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A04);
        parcel.writeSerializable(this.A03);
        parcel.writeByte(this.A05 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.A00);
    }
}
