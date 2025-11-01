package com.facebook.messaging.typingattribution;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class TypingAttributionData implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(89);
    public long A00;
    public long A01;
    public String A02;
    public String A03;

    public TypingAttributionData(long j, String str, long j2, String str2) {
        this.A00 = j;
        this.A01 = j2;
        this.A02 = str;
        this.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !C24750yX.A0T(obj, this)) {
            return false;
        }
        TypingAttributionData typingAttributionData = (TypingAttributionData) obj;
        String str = this.A02;
        String str2 = typingAttributionData.A02;
        boolean zA1T = str == null ? AnonymousClass001.A1T(str2) : str.equals(str2);
        String str3 = this.A03;
        String str4 = typingAttributionData.A03;
        return zA1T && (str3 == null ? AnonymousClass001.A1T(str4) : str3.equals(str4)) && AnonymousClass001.A1O((this.A01 > typingAttributionData.A01 ? 1 : (this.A01 == typingAttributionData.A01 ? 0 : -1)));
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.A00), this.A02, this.A03, Long.valueOf(this.A01)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A00);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
