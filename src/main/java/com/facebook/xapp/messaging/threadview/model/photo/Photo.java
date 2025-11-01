package com.facebook.xapp.messaging.threadview.model.photo;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.xapp.messaging.threadview.model.attribution.AttributionApp;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C130776Dg;
import p000X.C186168pY;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;

/* loaded from: classes4.dex */
public final class Photo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186168pY(30);
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final long A05;
    public final MediaResource A06;
    public final AttributionApp A07;
    public final RefreshableMedia A08;
    public final Float A09;
    public final Integer A0A;
    public final Integer A0B;
    public final Integer A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;

    public Photo(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        if (parcel.readInt() == 0) {
            this.A09 = null;
        } else {
            this.A09 = Float.valueOf(parcel.readFloat());
        }
        if (parcel.readInt() == 0) {
            this.A07 = null;
        } else {
            this.A07 = (AttributionApp) AttributionApp.CREATOR.createFromParcel(parcel);
        }
        this.A05 = parcel.readLong();
        this.A0I = AnonymousClass001.A1P(parcel.readInt(), 1);
        if (parcel.readInt() == 0) {
            this.A0A = null;
        } else {
            this.A0A = AbstractC93744aC.A0W(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A0B = null;
        } else {
            this.A0B = AbstractC93744aC.A0W(parcel);
        }
        this.A0D = parcel.readString();
        this.A00 = parcel.readInt();
        this.A0J = C18P.A1T(parcel);
        this.A0K = C18P.A1T(parcel);
        this.A0L = C18P.A1T(parcel);
        this.A0M = parcel.readInt() == 1;
        if (parcel.readInt() == 0) {
            this.A0E = null;
        } else {
            this.A0E = parcel.readString();
        }
        this.A0F = parcel.readString();
        this.A01 = parcel.readInt();
        this.A0G = parcel.readString();
        this.A02 = parcel.readInt();
        if (parcel.readInt() == 0) {
            this.A08 = null;
        } else {
            this.A08 = (RefreshableMedia) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0C = null;
        } else {
            this.A0C = C0RG.A00(3)[parcel.readInt()];
        }
        this.A03 = parcel.readInt();
        this.A0H = parcel.readString();
        this.A04 = parcel.readInt();
        this.A06 = parcel.readInt() != 0 ? (MediaResource) MediaResource.CREATOR.createFromParcel(parcel) : null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Photo) {
                Photo photo = (Photo) obj;
                if (!C24750yX.areEqual(this.A09, photo.A09) || !C24750yX.areEqual(this.A07, photo.A07) || this.A05 != photo.A05 || this.A0I != photo.A0I || !C24750yX.areEqual(this.A0A, photo.A0A) || !C24750yX.areEqual(this.A0B, photo.A0B) || !C24750yX.areEqual(this.A0D, photo.A0D) || this.A00 != photo.A00 || this.A0J != photo.A0J || this.A0K != photo.A0K || this.A0L != photo.A0L || this.A0M != photo.A0M || !C24750yX.areEqual(this.A0E, photo.A0E) || !C24750yX.areEqual(this.A0F, photo.A0F) || this.A01 != photo.A01 || !C24750yX.areEqual(this.A0G, photo.A0G) || this.A02 != photo.A02 || !C24750yX.areEqual(this.A08, photo.A08) || this.A0C != photo.A0C || this.A03 != photo.A03 || !C24750yX.areEqual(this.A0H, photo.A0H) || this.A04 != photo.A04 || !C24750yX.areEqual(this.A06, photo.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A08, (C2N6.A04(this.A0G, (C2N6.A04(this.A0F, C2N6.A04(this.A0E, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A04(this.A0D, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A02(C2N6.A01(C2N6.A04(this.A07, C2N6.A04(this.A09, 1)), this.A05), this.A0I)))) * 31) + this.A00, this.A0J), this.A0K), this.A0L), this.A0M))) * 31) + this.A01) * 31) + this.A02);
        Integer num = this.A0C;
        return C2N6.A04(this.A06, (C2N6.A04(this.A0H, (((iA04 * 31) + (num == null ? -1 : num.intValue())) * 31) + this.A03) * 31) + this.A04);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Photo{aspectRatio=");
        sb.append(this.A09);
        sb.append(", attributionApp=");
        sb.append(this.A07);
        sb.append(", dateModifiedMs=");
        sb.append(this.A05);
        sb.append(", disableDownload=");
        sb.append(this.A0I);
        sb.append(", groupIndex=");
        sb.append(this.A0A);
        sb.append(", groupSize=");
        sb.append(this.A0B);
        sb.append(", id=");
        sb.append(this.A0D);
        sb.append(", interventionType=");
        sb.append(this.A00);
        sb.append(", isEditWithAiEligible=");
        sb.append(this.A0J);
        sb.append(", isGif=");
        sb.append(this.A0K);
        sb.append(", isHd=");
        sb.append(this.A0L);
        sb.append(", isTrustedExternalContentUri=");
        sb.append(this.A0M);
        sb.append(", localPlaintextHash=");
        sb.append(this.A0E);
        sb.append(", mimeType=");
        sb.append(this.A0F);
        sb.append(", photoHeightPx=");
        sb.append(this.A01);
        sb.append(", photoUri=");
        sb.append(this.A0G);
        sb.append(", photoWidthPx=");
        sb.append(this.A02);
        sb.append(", refreshableMedia=");
        sb.append(this.A08);
        sb.append(", stickerType=");
        Integer num = this.A0C;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "CUSTOM_STICKER";
                    break;
                case 2:
                    str = "FIRST_PARTY_STICKER";
                    break;
                default:
                    str = "AVATAR_STICKER";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sb.append(str);
        sb.append(", thumbnailHeightPx=");
        sb.append(this.A03);
        sb.append(", thumbnailUri=");
        sb.append(this.A0H);
        sb.append(", thumbnailWidthPx=");
        sb.append(this.A04);
        sb.append(", uploadedMediaResource=");
        sb.append(this.A06);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Float f = this.A09;
        if (f == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f.floatValue());
        }
        AttributionApp attributionApp = this.A07;
        if (attributionApp == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            attributionApp.writeToParcel(parcel, i);
        }
        parcel.writeLong(this.A05);
        parcel.writeInt(this.A0I ? 1 : 0);
        C18P.A0y(parcel, this.A0A);
        C18P.A0y(parcel, this.A0B);
        parcel.writeString(this.A0D);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        C18P.A10(parcel, this.A0E);
        parcel.writeString(this.A0F);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A0G);
        parcel.writeInt(this.A02);
        C18P.A0w(parcel, this.A08, i);
        C18P.A0y(parcel, this.A0C);
        parcel.writeInt(this.A03);
        parcel.writeString(this.A0H);
        parcel.writeInt(this.A04);
        MediaResource mediaResource = this.A06;
        if (mediaResource == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaResource.writeToParcel(parcel, i);
        }
    }

    public Photo(C130776Dg c130776Dg) {
        this.A09 = c130776Dg.A09;
        this.A07 = c130776Dg.A07;
        this.A05 = c130776Dg.A05;
        this.A0I = c130776Dg.A0I;
        this.A0A = c130776Dg.A0A;
        this.A0B = c130776Dg.A0B;
        String str = c130776Dg.A0D;
        String str2 = "id";
        if (str != null) {
            this.A0D = str;
            this.A00 = c130776Dg.A00;
            this.A0J = c130776Dg.A0J;
            this.A0K = c130776Dg.A0K;
            this.A0L = c130776Dg.A0L;
            this.A0M = c130776Dg.A0M;
            this.A0E = c130776Dg.A0E;
            str = c130776Dg.A0F;
            str2 = "mimeType";
            if (str != null) {
                this.A0F = str;
                this.A01 = c130776Dg.A01;
                str = c130776Dg.A0G;
                str2 = "photoUri";
                if (str != null) {
                    this.A0G = str;
                    this.A02 = c130776Dg.A02;
                    this.A08 = c130776Dg.A08;
                    this.A0C = c130776Dg.A0C;
                    this.A03 = c130776Dg.A03;
                    str = c130776Dg.A0H;
                    str2 = "thumbnailUri";
                    if (str != null) {
                        this.A0H = str;
                        this.A04 = c130776Dg.A04;
                        this.A06 = c130776Dg.A06;
                        return;
                    }
                }
            }
        }
        C2N6.A07(str, str2);
        throw C0RU.createAndThrow();
    }
}
