package com.facebook.messaging.business.attachments.generic.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class PlatformGenericAttachment implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(58);
    public LogoImage A00;
    public PlatformGenericAttachmentItem A01;
    public ImmutableList A02;
    public String A03;
    public String A04;
    public String A05;

    public PlatformGenericAttachment(LogoImage logoImage, PlatformGenericAttachmentItem platformGenericAttachmentItem, String str, String str2, String str3, List list) {
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        this.A04 = str;
        this.A05 = str3;
        this.A00 = logoImage;
        this.A02 = ImmutableList.copyOf((Collection) list);
        C24750yX.A0F(platformGenericAttachmentItem);
        this.A01 = platformGenericAttachmentItem;
        this.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeParcelable(this.A00, i);
        parcel.writeList(this.A02);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A03);
    }
}
