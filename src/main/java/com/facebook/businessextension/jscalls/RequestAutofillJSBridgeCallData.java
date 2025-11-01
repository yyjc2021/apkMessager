package com.facebook.businessextension.jscalls;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashSet;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.L85;

/* loaded from: classes9.dex */
public final class RequestAutofillJSBridgeCallData implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(76);
    public String A00;
    public String A01;
    public LinkedHashSet A02;
    public LinkedHashSet A03;
    public Map A04;
    public Map A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        LinkedHashSet linkedHashSet = this.A03;
        parcel.writeStringList(linkedHashSet != null ? AnonymousClass001.A0v(linkedHashSet) : AnonymousClass001.A0t());
        LinkedHashSet linkedHashSet2 = this.A02;
        parcel.writeStringList(linkedHashSet2 != null ? AnonymousClass001.A0v(linkedHashSet2) : AnonymousClass001.A0t());
        parcel.writeString(this.A00);
    }
}
