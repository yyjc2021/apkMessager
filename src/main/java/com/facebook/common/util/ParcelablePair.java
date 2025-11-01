package com.facebook.common.util;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import java.util.Arrays;
import java.util.Iterator;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C0SI;
import p000X.C101614od;
import p000X.C24750yX;
import p000X.C271217v;
import p000X.C48428N4q;
import p000X.C7MU;

/* loaded from: classes.dex */
public class ParcelablePair extends Pair implements Iterable, Parcelable, C0SI {
    public static final Parcelable.Creator CREATOR = new C271217v(1);

    public static C7MU A00(Object... array) {
        return array.length == 0 ? C101614od.A01 : new C101614od(array);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeValue(((Pair) this).first);
        parcel.writeValue(((Pair) this).second);
    }

    public Object[] A01() {
        Object obj = ((Pair) this).first;
        C24750yX.A0F(obj);
        Object obj2 = ((Pair) this).second;
        C24750yX.A0F(obj2);
        return new Object[]{obj, obj2};
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.util.Pair
    public boolean equals(Object obj) {
        if (obj instanceof ParcelablePair) {
            return Arrays.equals(A01(), ((ParcelablePair) obj).A01());
        }
        return false;
    }

    public ParcelablePair(Parcel parcel) {
        super(C48428N4q.A00(parcel), C48428N4q.A00(parcel));
    }

    @Override // android.util.Pair
    public int hashCode() {
        return Arrays.hashCode(A01());
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Object[] objArrA01 = A01();
        return A00(Arrays.copyOf(objArrA01, objArrA01.length));
    }

    @Override // android.util.Pair
    public String toString() {
        String strA0X = AnonymousClass001.A0X(this);
        String string = Arrays.toString(A01());
        C24750yX.A0C(string);
        return AbstractC10760Rg.A0Z(strA0X, string);
    }
}
