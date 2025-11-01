package com.facebook.messaging.model.messages;

import android.os.Parcel;
import p000X.C34471GUa;
import p000X.InterfaceC36415HRq;

/* loaded from: classes7.dex */
public final class LinkCTAAdminTextProperties extends GenericAdminMessageExtensibleData {
    public static final InterfaceC36415HRq CREATOR = new C34471GUa(3);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public static LinkCTAAdminTextProperties A00(String str, String str2, String str3, String str4, String str5) {
        if (str == null || str2 == null || str3 == null) {
            return null;
        }
        LinkCTAAdminTextProperties linkCTAAdminTextProperties = new LinkCTAAdminTextProperties();
        linkCTAAdminTextProperties.A04 = str;
        linkCTAAdminTextProperties.A01 = str2;
        linkCTAAdminTextProperties.A02 = str3;
        linkCTAAdminTextProperties.A00 = str4;
        linkCTAAdminTextProperties.A03 = str5;
        return linkCTAAdminTextProperties;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
        parcel.writeString(this.A03);
    }
}
