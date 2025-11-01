package com.facebook.stickers.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.C24750yX;
import p000X.EnumC143496nE;
import p000X.EnumC39979Iy0;

/* loaded from: classes4.dex */
public final class Sticker implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(90);
    public final Uri A00;
    public final Uri A01;
    public final Uri A02;
    public final Uri A03;
    public final Uri A04;
    public final Uri A05;
    public final Uri A06;
    public final Uri A07;
    public final Uri A08;
    public final EnumC39979Iy0 A09;
    public final EnumC143496nE A0A;
    public final AvatarStickerMetadata A0B;
    public final StickerCapabilities A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final boolean A0H;
    public final boolean A0I;

    public Sticker(Parcel parcel) {
        String string = parcel.readString();
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0D = string;
        String string2 = parcel.readString();
        if (string2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0F = string2;
        this.A0E = parcel.readString();
        this.A0B = (AvatarStickerMetadata) C18O.A07(parcel, AvatarStickerMetadata.class);
        this.A09 = (EnumC39979Iy0) parcel.readSerializable();
        this.A0A = (EnumC143496nE) parcel.readSerializable();
        Parcelable parcelableA07 = C18O.A07(parcel, Uri.class);
        if (parcelableA07 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A08 = (Uri) parcelableA07;
        this.A07 = (Uri) C18O.A07(parcel, Uri.class);
        this.A01 = (Uri) C18O.A07(parcel, Uri.class);
        this.A00 = (Uri) C18O.A07(parcel, Uri.class);
        this.A06 = (Uri) C18O.A07(parcel, Uri.class);
        this.A05 = (Uri) C18O.A07(parcel, Uri.class);
        this.A03 = (Uri) C18O.A07(parcel, Uri.class);
        this.A02 = (Uri) C18O.A07(parcel, Uri.class);
        this.A04 = (Uri) C18O.A07(parcel, Uri.class);
        Parcelable parcelableA072 = C18O.A07(parcel, StickerCapabilities.class);
        if (parcelableA072 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0C = (StickerCapabilities) parcelableA072;
        this.A0H = AnonymousClass001.A1P(parcel.readInt(), 1);
        this.A0I = parcel.readInt() == 1;
        this.A0G = parcel.readString();
    }

    public final String A00() {
        AvatarStickerMetadata avatarStickerMetadata = this.A0B;
        if (avatarStickerMetadata != null) {
            return avatarStickerMetadata.A02;
        }
        return null;
    }

    @NeverInline
    public final boolean A01() {
        int iOrdinal;
        EnumC143496nE enumC143496nE = this.A0A;
        return enumC143496nE != null && ((iOrdinal = enumC143496nE.ordinal()) == 1 || iOrdinal == 2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof Sticker)) {
                Sticker sticker = (Sticker) obj;
                if (!C24750yX.areEqual(this.A0D, sticker.A0D) || !C24750yX.areEqual(this.A0F, sticker.A0F) || !C24750yX.areEqual(this.A0E, sticker.A0E) || !C24750yX.areEqual(this.A0B, sticker.A0B) || this.A09 != sticker.A09 || this.A0A != sticker.A0A || !C24750yX.areEqual(this.A08, sticker.A08) || !C24750yX.areEqual(this.A07, sticker.A07) || !C24750yX.areEqual(this.A00, sticker.A00) || !C24750yX.areEqual(this.A06, sticker.A06) || !C24750yX.areEqual(this.A05, sticker.A05) || !C24750yX.areEqual(this.A03, sticker.A03) || !C24750yX.areEqual(this.A02, sticker.A02) || !C24750yX.areEqual(this.A04, sticker.A04) || !C24750yX.areEqual(this.A0C, sticker.A0C) || this.A0H != sticker.A0H || this.A0I != sticker.A0I || !C24750yX.areEqual(this.A0G, sticker.A0G)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A0D, this.A0F, this.A0E, this.A0B, this.A09, this.A0A, this.A08, this.A07, this.A01, this.A00, this.A06, this.A05, this.A03, this.A02, this.A04, this.A0C, Boolean.valueOf(this.A0H), Boolean.valueOf(this.A0I), this.A0G});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Sticker{id='");
        sbA0k.append(this.A0D);
        sbA0k.append("', packId='");
        sbA0k.append(this.A0F);
        sbA0k.append("', label='");
        sbA0k.append(this.A0E);
        sbA0k.append("', avatarStickerMetadata='");
        sbA0k.append(this.A0B);
        sbA0k.append("', stickerState=");
        sbA0k.append(this.A09);
        sbA0k.append("', stickerType=");
        sbA0k.append(this.A0A);
        sbA0k.append("', staticWebUri=");
        sbA0k.append(this.A08);
        sbA0k.append(", staticDiskUri=");
        sbA0k.append(this.A07);
        sbA0k.append(", animatedWebUri=");
        sbA0k.append(this.A01);
        sbA0k.append(", animatedDiskUri=");
        sbA0k.append(this.A00);
        sbA0k.append(", previewWebUri=");
        sbA0k.append(this.A06);
        sbA0k.append(", previewDiskUri=");
        sbA0k.append(this.A05);
        sbA0k.append(", lockedImageUri=");
        sbA0k.append(this.A03);
        sbA0k.append(", keyframe2WebUri=");
        sbA0k.append(this.A02);
        sbA0k.append(", lottieUri=");
        sbA0k.append(this.A04);
        sbA0k.append(", stickerCapabilities=");
        sbA0k.append(this.A0C);
        sbA0k.append(", isAvatarStudioSticker=");
        sbA0k.append(this.A0H);
        sbA0k.append(", isTypeaheadRecommendation=");
        sbA0k.append(this.A0I);
        sbA0k.append(", stickerSubsectionHeaderText=");
        sbA0k.append(this.A0G);
        return AnonymousClass001.A0f(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0E);
        parcel.writeParcelable(this.A0B, i);
        parcel.writeSerializable(this.A09);
        parcel.writeSerializable(this.A0A);
        parcel.writeParcelable(this.A08, i);
        parcel.writeParcelable(this.A07, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A06, i);
        parcel.writeParcelable(this.A05, i);
        parcel.writeParcelable(this.A03, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A04, i);
        parcel.writeParcelable(this.A0C, i);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(AbstractC93754aD.A1R(this.A0I ? 1 : 0) ? 1 : 0);
        parcel.writeString(this.A0G);
    }

    public Sticker(Uri uri, Uri uri2, Uri uri3, Uri uri4, Uri uri5, Uri uri6, Uri uri7, Uri uri8, Uri uri9, EnumC39979Iy0 enumC39979Iy0, EnumC143496nE enumC143496nE, AvatarStickerMetadata avatarStickerMetadata, StickerCapabilities stickerCapabilities, String str, String str2, String str3, String str4, boolean z, boolean z2) {
        this.A0D = str;
        this.A0F = str2;
        this.A0E = str3;
        this.A0B = avatarStickerMetadata;
        this.A09 = enumC39979Iy0;
        this.A0A = enumC143496nE;
        this.A08 = uri;
        this.A07 = uri2;
        this.A01 = uri3;
        this.A00 = uri4;
        this.A06 = uri5;
        this.A05 = uri6;
        this.A03 = uri7;
        this.A02 = uri8;
        this.A04 = uri9;
        this.A0C = stickerCapabilities;
        this.A0H = z;
        this.A0I = z2;
        this.A0G = str4;
    }
}
