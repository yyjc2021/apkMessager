package com.facebook.stickers.service.models;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C51248OoS;
import p000X.EnumC142416lP;
import p000X.EnumC28211Dd;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class FetchStickerPacksParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(20);
    public EnumC28211Dd A00;
    public EnumC142416lP A01;
    public Integer A02;
    public String A03;
    public boolean A04 = false;
    public boolean A07 = false;
    public boolean A05 = false;
    public boolean A06 = false;

    public FetchStickerPacksParams(EnumC28211Dd enumC28211Dd, EnumC142416lP enumC142416lP, Integer num, String str) {
        this.A01 = enumC142416lP;
        this.A00 = enumC28211Dd;
        this.A03 = str;
        this.A02 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FetchStickerPacksParams)) {
            return false;
        }
        FetchStickerPacksParams fetchStickerPacksParams = (FetchStickerPacksParams) obj;
        return this.A01 == fetchStickerPacksParams.A01 && this.A00 == fetchStickerPacksParams.A00 && this.A03 == fetchStickerPacksParams.A03 && this.A04 == fetchStickerPacksParams.A04 && this.A07 == fetchStickerPacksParams.A07 && this.A05 == fetchStickerPacksParams.A05 && this.A06 == fetchStickerPacksParams.A06 && this.A02 == fetchStickerPacksParams.A02;
    }

    public int hashCode() {
        String str;
        int iA03 = (((((((((AnonymousClass002.A03(this.A00, C18N.A06(this.A01)) + C18P.A06(this.A03)) * 31) + (this.A04 ? 1 : 0)) * 31) + (this.A07 ? 1 : 0)) * 31) + (this.A05 ? 1 : 0)) * 31) + (this.A06 ? 1 : 0)) * 31;
        int iIntValue = this.A02.intValue();
        switch (iIntValue) {
            case 1:
                str = "REPLACE_FROM_NETWORK";
                break;
            case 2:
                str = "DO_NOT_UPDATE";
                break;
            default:
                str = "APPEND_TO_DB";
                break;
        }
        return iA03 + str.hashCode() + iIntValue;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String str;
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01.toString());
        parcel.writeString(this.A00.toString());
        parcel.writeString(this.A03);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        switch (this.A02.intValue()) {
            case 1:
                str = "REPLACE_FROM_NETWORK";
                break;
            case 2:
                str = "DO_NOT_UPDATE";
                break;
            default:
                str = "APPEND_TO_DB";
                break;
        }
        parcel.writeString(str);
    }
}
