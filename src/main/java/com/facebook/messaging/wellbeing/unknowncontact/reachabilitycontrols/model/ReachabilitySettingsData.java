package com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C18N;
import p000X.C24750yX;
import p000X.L8J;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ReachabilitySettingsData implements Parcelable {
    public static ReachabilitySettingsData A03;
    public static final Parcelable.Creator CREATOR;
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;

    static {
        ImmutableList immutableListA0c = C18N.A0c();
        ImmutableList immutableListA0c2 = C18N.A0c();
        ReachabilitySettingsData reachabilitySettingsData = new ReachabilitySettingsData();
        reachabilitySettingsData.A00 = immutableListA0c;
        reachabilitySettingsData.A01 = immutableListA0c2;
        reachabilitySettingsData.A02 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = reachabilitySettingsData;
        CREATOR = new L8J(6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeList(this.A00);
        parcel.writeList(this.A01);
        parcel.writeString(this.A02);
    }
}
