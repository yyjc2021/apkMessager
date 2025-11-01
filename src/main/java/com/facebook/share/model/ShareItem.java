package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C44839L7x;
import p000X.C51T;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ShareItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(70);
    public ComposerAppAttribution A00;
    public OpenGraphShareItemData A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;

    public ShareItem(Parcel parcel) {
        this.A08 = parcel.readString();
        this.A06 = parcel.readString();
        this.A07 = parcel.readString();
        this.A03 = parcel.readString();
        this.A02 = parcel.readString();
        this.A05 = parcel.readString();
        this.A04 = parcel.readString();
        this.A09 = C51T.A0L(parcel);
        this.A00 = (ComposerAppAttribution) C18O.A07(parcel, ComposerAppAttribution.class);
        this.A01 = (OpenGraphShareItemData) C18O.A07(parcel, OpenGraphShareItemData.class);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("");
        sb.append("ShareItem{");
        sb.append("title='");
        sb.append(this.A08);
        sb.append('\'');
        sb.append(", subTitle='");
        sb.append(this.A06);
        sb.append('\'');
        sb.append(", summary='");
        sb.append(this.A07);
        sb.append('\'');
        sb.append(", imageUrl='");
        sb.append(this.A03);
        sb.append('\'');
        sb.append(", clickTarget='");
        sb.append(this.A02);
        sb.append('\'');
        sb.append(", shareLegacyAPIStoryId='");
        sb.append(this.A05);
        return AnonymousClass001.A0g(sb, '\'');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A08);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
    }
}
