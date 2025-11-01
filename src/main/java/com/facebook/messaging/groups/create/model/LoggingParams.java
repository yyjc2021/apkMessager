package com.facebook.messaging.groups.create.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.util.TriState;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ELt;

/* loaded from: classes7.dex */
public final class LoggingParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(35);
    public TriState A00;
    public String A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LoggingParams) {
                LoggingParams loggingParams = (LoggingParams) obj;
                if (this.A00 != loggingParams.A00 || !C24750yX.areEqual(this.A01, loggingParams.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, AbstractC165647oU.A08(this.A00) + 31);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC93734aB.A1J(parcel, this.A00);
        String str = this.A01;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
