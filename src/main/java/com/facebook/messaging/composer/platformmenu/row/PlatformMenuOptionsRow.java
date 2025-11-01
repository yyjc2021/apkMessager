package com.facebook.messaging.composer.platformmenu.row;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class PlatformMenuOptionsRow implements PlatformMenuRow {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(67);
    public final CallToAction A00;

    public PlatformMenuOptionsRow(CallToAction callToAction) {
        C24750yX.A0G(callToAction, 1);
        this.A00 = callToAction;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
    }
}
