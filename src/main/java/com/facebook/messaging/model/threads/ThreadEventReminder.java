package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.ECH;
import p000X.EDQ;
import p000X.EnumC32494FMm;

/* loaded from: classes7.dex */
public final class ThreadEventReminder implements Comparable, Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(52);
    public long A00;
    public long A01;
    public EnumC32494FMm A02;
    public ThreadKey A03;
    public UserKey A04;
    public ImmutableMap A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        ThreadEventReminder threadEventReminder = (ThreadEventReminder) obj;
        C24750yX.A0G(threadEventReminder, 0);
        long j = this.A01;
        long j2 = threadEventReminder.A01;
        if (j < j2) {
            return -1;
        }
        return j > j2 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ThreadEventReminder) && C24750yX.areEqual(this.A06, ((ThreadEventReminder) obj).A06);
        }
        return true;
    }

    public int hashCode() {
        String str = this.A06;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String strA03;
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A06);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A00);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeString(this.A09);
        ImmutableMap immutableMap = this.A05;
        if (immutableMap == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(immutableMap.size());
            Iterator itA15 = ECH.A15(immutableMap);
            while (itA15.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA15);
                UserKey userKey = (UserKey) entryA13.getKey();
                String strA0i = AnonymousClass001.A0i(entryA13);
                parcel.writeParcelable(userKey, i);
                if (strA0i == null) {
                    strA0i = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                }
                parcel.writeString(strA0i);
            }
        }
        parcel.writeInt(this.A0A ? 1 : 0);
        EnumC32494FMm enumC32494FMm = this.A02;
        if (enumC32494FMm == null || (strA03 = enumC32494FMm.toString()) == null) {
            strA03 = C24750yX.A03(EnumC32494FMm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        }
        parcel.writeString(strA03);
        parcel.writeString(this.A07);
        parcel.writeParcelable(this.A04, i);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A08);
    }
}
