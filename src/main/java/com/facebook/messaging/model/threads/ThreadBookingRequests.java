package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C4GG;
import p000X.ECF;
import p000X.EDQ;
import p000X.EnumC40011Iya;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ThreadBookingRequests implements Parcelable {
    public static final ImmutableList A04;
    public static final Parcelable.Creator CREATOR = EDQ.A00(50);
    public ImmutableMap A00;
    public ImmutableMap A01;
    public String A02;
    public String A03;

    static {
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) EnumC40011Iya.REQUESTED, (Object) EnumC40011Iya.PENDING, (Object) EnumC40011Iya.CONFIRMED);
        C24750yX.A0C(immutableListM413of);
        A04 = immutableListM413of;
    }

    public ThreadBookingRequests(String str, String str2, HashMap map, HashMap map2) {
        ImmutableMap.Builder builderA15 = ECF.A15();
        ImmutableMap.Builder builderA152 = ECF.A15();
        builderA15.putAll(map2.entrySet());
        this.A01 = builderA15.build();
        builderA152.putAll(map.entrySet());
        this.A00 = builderA152.build();
        this.A03 = str2;
        this.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                ThreadBookingRequests threadBookingRequests = (ThreadBookingRequests) obj;
                ImmutableMap immutableMap = this.A00;
                ImmutableMap immutableMap2 = threadBookingRequests.A00;
                if (immutableMap != null) {
                    if (immutableMap.equals(immutableMap2)) {
                    }
                } else if (immutableMap2 != null) {
                    return false;
                }
                ImmutableMap immutableMap3 = this.A01;
                ImmutableMap immutableMap4 = threadBookingRequests.A01;
                if (immutableMap3 != null) {
                    if (!immutableMap3.equals(immutableMap4)) {
                        return false;
                    }
                } else if (immutableMap4 != null) {
                    return false;
                }
                String str = this.A03;
                String str2 = threadBookingRequests.A03;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                String str3 = this.A02;
                String str4 = threadBookingRequests.A02;
                if (str3 != null) {
                    return str3.equals(str4);
                }
                if (str4 == null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (AnonymousClass002.A03(this.A01, C18N.A06(this.A00)) + C18P.A06(this.A03)) * 31;
        String str = this.A02;
        return iA03 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C4GG c4ggA0e = C18N.A0e(A04);
        while (c4ggA0e.hasNext()) {
            Object next = c4ggA0e.next();
            parcel.writeInt(C18P.A03((Number) this.A00.get(next)));
            parcel.writeParcelable((Parcelable) this.A01.get(next), i);
        }
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
    }
}
