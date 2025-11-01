package com.facebook.common.util;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import p000X.C24750yX;
import p000X.C271217v;
import p000X.C48428N4q;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public final class Triplet extends ParcelablePair implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C271217v(2);
    public Object A00;

    @Override // com.facebook.common.util.ParcelablePair, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeValue(this.A00);
    }

    @Override // com.facebook.common.util.ParcelablePair
    public Object[] A01() {
        Object obj = ((Pair) this).first;
        C24750yX.A0F(obj);
        Object obj2 = ((Pair) this).second;
        C24750yX.A0F(obj2);
        Object obj3 = this.A00;
        C24750yX.A0F(obj3);
        return new Object[]{obj, obj2, obj3};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Triplet(Parcel parcel) {
        Object objA00 = C48428N4q.A00(parcel);
        Object objA002 = C48428N4q.A00(parcel);
        Object objA003 = C48428N4q.A00(parcel);
        super(objA00, objA002);
        this.A00 = objA003;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
