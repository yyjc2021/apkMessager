package com.facebook.platform.server.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import org.apache.http.message.BasicNameValuePair;
import p000X.C24750yX;
import p000X.C44888LAh;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class ProxiedAppMethodParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44888LAh(91);
    public String A00;
    public String A01;
    public String A02;

    public ProxiedAppMethodParams(Parcel parcel) {
        this.A01 = parcel.readString();
        this.A02 = parcel.readString();
        this.A00 = parcel.readString();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public void A00(List list) {
        list.add(new BasicNameValuePair("proxied_app_id", this.A01));
        String str = this.A02;
        if (str != null) {
            list.add(new BasicNameValuePair("proxied_app_name", str));
        }
        list.add(new BasicNameValuePair("android_key_hash", this.A00));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
    }
}
