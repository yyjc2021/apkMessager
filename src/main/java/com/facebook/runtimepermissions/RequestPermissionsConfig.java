package com.facebook.runtimepermissions;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Preconditions;
import java.util.List;
import p000X.C0RU;
import p000X.C186178pZ;
import p000X.C51T;
import p000X.C6F3;

/* loaded from: classes4.dex */
public final class RequestPermissionsConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(88);
    public final int A00;
    public final int A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final String[] A0A;

    public RequestPermissionsConfig(Parcel parcel) {
        this.A04 = parcel.readString();
        int i = parcel.readInt();
        if (i > 0) {
            String[] strArr = new String[i];
            this.A0A = strArr;
            parcel.readStringArray(strArr);
        } else {
            this.A0A = null;
        }
        this.A02 = parcel.readString();
        this.A03 = parcel.readString();
        this.A00 = parcel.readInt();
        this.A01 = parcel.readInt();
        this.A09 = C51T.A0L(parcel);
        this.A08 = C51T.A0L(parcel);
        this.A07 = C51T.A0L(parcel);
        this.A05 = C51T.A0L(parcel);
        this.A06 = C51T.A0L(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int length;
        parcel.writeString(this.A04);
        String[] strArr = this.A0A;
        if (strArr == null || (length = strArr.length) <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(length);
            parcel.writeStringArray(strArr);
        }
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
    }

    public RequestPermissionsConfig(C6F3 c6f3) {
        String[] strArr;
        this.A04 = c6f3.A03;
        List list = c6f3.A06;
        if (list.isEmpty()) {
            strArr = null;
        } else {
            strArr = (String[]) list.toArray(new String[0]);
        }
        this.A0A = strArr;
        this.A02 = null;
        this.A03 = c6f3.A02;
        Integer num = c6f3.A00;
        if (num != null) {
            this.A00 = num.intValue();
            this.A01 = c6f3.A01.intValue();
            this.A09 = c6f3.A05;
            this.A08 = false;
            this.A07 = true;
            this.A05 = c6f3.A04;
            this.A06 = true;
            return;
        }
        Preconditions.checkNotNull(num);
        throw C0RU.createAndThrow();
    }
}
