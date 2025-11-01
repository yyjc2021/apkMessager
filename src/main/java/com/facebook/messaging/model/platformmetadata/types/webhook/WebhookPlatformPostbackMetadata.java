package com.facebook.messaging.model.platformmetadata.types.webhook;

import android.os.Parcel;
import com.facebook.messaging.model.platformmetadata.common.PlatformMetadata;
import dalvik.annotation.optimization.NeverInline;
import p000X.C187718sP;
import p000X.InterfaceC165127nN;

/* loaded from: classes5.dex */
public final class WebhookPlatformPostbackMetadata extends PlatformMetadata {
    public static final InterfaceC165127nN CREATOR = new C187718sP(9);
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final boolean A06;
    public final boolean A07;

    @NeverInline
    public WebhookPlatformPostbackMetadata(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2) {
        this.A00 = str;
        this.A05 = str6;
        this.A01 = str2;
        this.A07 = z2;
        this.A02 = str3;
        this.A03 = str4;
        this.A04 = str5;
        this.A06 = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A05);
        parcel.writeString(this.A01);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A06 ? 1 : 0);
    }
}
