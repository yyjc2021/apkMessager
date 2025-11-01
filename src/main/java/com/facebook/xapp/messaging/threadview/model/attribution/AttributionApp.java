package com.facebook.xapp.messaging.threadview.model.attribution;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class AttributionApp implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(62);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public AttributionApp(String str, String str2, String str3) {
        C2N6.A07(str, "appId");
        this.A00 = str;
        this.A01 = str2;
        this.A02 = "";
        this.A03 = str3;
        if (str.length() <= 0 && str3.length() <= 0) {
            throw AnonymousClass001.A0L(AnonymousClass000.A00(4));
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AttributionApp) {
                AttributionApp attributionApp = (AttributionApp) obj;
                if (!C24750yX.areEqual(this.A00, attributionApp.A00) || !C24750yX.areEqual(this.A01, attributionApp.A01) || !C24750yX.areEqual(this.A02, attributionApp.A02) || !C24750yX.areEqual(this.A03, attributionApp.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
