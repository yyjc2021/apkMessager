package com.facebook.messaging.data.communitymessaging;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class DirectInvitePresetModel extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(77);
    public int A00;
    public long A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DirectInvitePresetModel) {
                DirectInvitePresetModel directInvitePresetModel = (DirectInvitePresetModel) obj;
                if (this.A01 != directInvitePresetModel.A01 || !C24750yX.areEqual(this.A05, directInvitePresetModel.A05) || !C24750yX.areEqual(this.A03, directInvitePresetModel.A03) || !C24750yX.areEqual(this.A07, directInvitePresetModel.A07) || !C24750yX.areEqual(this.A02, directInvitePresetModel.A02) || !C24750yX.areEqual(this.A04, directInvitePresetModel.A04) || !C24750yX.areEqual(this.A08, directInvitePresetModel.A08) || this.A00 != directInvitePresetModel.A00 || !C24750yX.areEqual(this.A06, directInvitePresetModel.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A06, (AnonymousClass001.A04(this.A08, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A07, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A05, AbstractC22358AkJ.A03(this.A01))))))) + this.A00) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DirectInvitePresetModel(community_id=");
        sbA0k.append(this.A01);
        sbA0k.append(", presetType=");
        sbA0k.append(this.A05);
        sbA0k.append(", firstProfilePictureUrl=");
        sbA0k.append(this.A03);
        sbA0k.append(", secondProfilePictureUrl=");
        sbA0k.append(this.A07);
        sbA0k.append(", descriptionSubtitle=");
        sbA0k.append(this.A02);
        sbA0k.append(", memberCountSubtitle=");
        sbA0k.append(this.A04);
        sbA0k.append(", title=");
        sbA0k.append(this.A08);
        sbA0k.append(", source=");
        sbA0k.append(this.A00);
        sbA0k.append(", presetTypeV2=");
        return AbstractC22360AkL.A0t(this.A06, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A05);
        parcel.writeString(this.A03);
        parcel.writeString(this.A07);
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
        parcel.writeString(this.A08);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A06);
    }
}
