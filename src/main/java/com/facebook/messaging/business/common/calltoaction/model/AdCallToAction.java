package com.facebook.messaging.business.common.calltoaction.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C121935oc;
import p000X.C186178pZ;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class AdCallToAction extends CallToAction {
    public static final Parcelable.Creator CREATOR = new C186178pZ(14);
    public final String A00;
    public final String A01;

    public AdCallToAction(Parcel parcel) {
        super(parcel);
        this.A00 = parcel.readString();
        this.A01 = parcel.readString();
    }

    @Override // com.facebook.messaging.business.common.calltoaction.model.CallToAction, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }

    public AdCallToAction(C121935oc c121935oc) {
        super(c121935oc);
        this.A00 = c121935oc.A00;
        this.A01 = c121935oc.A01;
    }
}
