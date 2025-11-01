package com.facebook.xapp.messaging.map;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import p000X.AnonymousClass289;
import p000X.C24750yX;
import p000X.C35811gf;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class HeterogeneousMap implements Parcelable {
    public static final C35811gf A01 = new C35811gf();
    public static final HeterogeneousMap A02 = C35811gf.A00().A00();
    public static final Parcelable.Creator CREATOR = new C61592qo(83);
    public final Map A00;

    public HeterogeneousMap(Map map) {
        this.A00 = map;
    }

    public final Object A00(AnonymousClass289 anonymousClass289) {
        C24750yX.A0G(anonymousClass289, 0);
        return anonymousClass289.A00.cast(this.A00.get(anonymousClass289.A01));
    }

    public final Object A01(AnonymousClass289 anonymousClass289, Object obj) {
        C24750yX.A0G(anonymousClass289, 0);
        Object objA00 = A00(anonymousClass289);
        return objA00 == null ? obj : objA00;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof HeterogeneousMap) {
            return C24750yX.areEqual(this.A00, ((HeterogeneousMap) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return this.A00.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeMap(this.A00);
    }
}
