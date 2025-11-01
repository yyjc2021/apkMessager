package com.facebook.messaging.threadview.initparams.metadataprovider.navigationtrigger.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C186178pZ;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class NavigationTriggerMetadata extends C0JW implements ThreadInitParamsMetadata {
    public static final AnonymousClass289 A01;
    public static final Parcelable.Creator CREATOR = new C186178pZ(66);
    public final NavigationTrigger A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(NavigationTriggerMetadata.class, null);
    }

    public NavigationTriggerMetadata(NavigationTrigger navigationTrigger) {
        C24750yX.A0G(navigationTrigger, 1);
        this.A00 = navigationTrigger;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof NavigationTriggerMetadata) && C24750yX.areEqual(this.A00, ((NavigationTriggerMetadata) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
    }
}
