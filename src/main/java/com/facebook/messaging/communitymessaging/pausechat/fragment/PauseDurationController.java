package com.facebook.messaging.communitymessaging.pausechat.fragment;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.functions.Function1;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class PauseDurationController implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(55);
    public Function1 A00 = null;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeSerializable((Serializable) this.A00);
    }
}
