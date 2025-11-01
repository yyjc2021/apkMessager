package com.facebook.stickers.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C186178pZ;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class AvatarStickerMetadata extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(89);
    public final int A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final boolean A04;

    public AvatarStickerMetadata(String str, int i, String str2, String str3, boolean z) {
        this.A03 = str;
        this.A02 = str2;
        this.A00 = i;
        this.A04 = z;
        this.A01 = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AvatarStickerMetadata) {
                AvatarStickerMetadata avatarStickerMetadata = (AvatarStickerMetadata) obj;
                if (!C24750yX.areEqual(this.A03, avatarStickerMetadata.A03) || !C24750yX.areEqual(this.A02, avatarStickerMetadata.A02) || this.A00 != avatarStickerMetadata.A00 || this.A04 != avatarStickerMetadata.A04 || !C24750yX.areEqual(this.A01, avatarStickerMetadata.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(((((C18P.A05(this.A03) * 31) + C18P.A05(this.A02)) * 31) + this.A00) * 31, this.A04) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AvatarStickerMetadata(templateName=");
        sbA0k.append(this.A03);
        sbA0k.append(", templateId=");
        sbA0k.append(this.A02);
        sbA0k.append(", numberOfAvatars=");
        sbA0k.append(this.A00);
        sbA0k.append(", isUnlockableSticker=");
        sbA0k.append(this.A04);
        sbA0k.append(", mediaTemplateKeyId=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeString(this.A01);
    }
}
