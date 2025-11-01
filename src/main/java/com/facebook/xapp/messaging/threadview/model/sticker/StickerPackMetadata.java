package com.facebook.xapp.messaging.threadview.model.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C186168pY;
import p000X.C18P;
import p000X.C24750yX;
import p000X.InterfaceC118405he;

/* loaded from: classes4.dex */
public final class StickerPackMetadata extends C0JW implements Parcelable, InterfaceC118405he {
    public static final Parcelable.Creator CREATOR = new C186168pY(31);
    public final Boolean A00;
    public final Integer A01;
    public final Long A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final boolean A06;

    @NeverInline
    public StickerPackMetadata(Boolean bool, Integer num, Long l, String str, String str2, String str3, boolean z) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(str2, 2);
        this.A05 = str;
        this.A04 = str2;
        this.A00 = bool;
        this.A01 = num;
        this.A02 = l;
        this.A06 = z;
        this.A03 = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StickerPackMetadata) {
                StickerPackMetadata stickerPackMetadata = (StickerPackMetadata) obj;
                if (!C24750yX.areEqual(this.A05, stickerPackMetadata.A05) || !C24750yX.areEqual(this.A04, stickerPackMetadata.A04) || !C24750yX.areEqual(this.A00, stickerPackMetadata.A00) || this.A01 != stickerPackMetadata.A01 || !C24750yX.areEqual(this.A02, stickerPackMetadata.A02) || this.A06 != stickerPackMetadata.A06 || !C24750yX.areEqual(this.A03, stickerPackMetadata.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode;
        int iA04 = (AnonymousClass001.A04(this.A04, AbstractC93734aB.A03(this.A05)) + AnonymousClass001.A00(this.A00)) * 31;
        Integer num = this.A01;
        if (num == null) {
            iHashCode = 0;
        } else {
            int iIntValue = num.intValue();
            iHashCode = (1 != iIntValue ? "STYLE_1" : "STYLE_2").hashCode() + iIntValue;
        }
        return AbstractC56782gY.A01((((iA04 + iHashCode) * 31) + AnonymousClass001.A00(this.A02)) * 31, this.A06) + AbstractC93734aB.A04(this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        AbstractC93764aE.A0o(parcel, this.A00);
        Integer num = this.A01;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(1 - num.intValue() != 0 ? "STYLE_1" : "STYLE_2");
        }
        C18P.A0z(parcel, this.A02);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeString(this.A03);
    }
}
