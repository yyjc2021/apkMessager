package com.facebook.musicpicker.download;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.contextualmetadata.model.InspirationContextualFeatureInfo;
import com.google.common.collect.ImmutableList;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECK;
import p000X.L8J;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MusicPickerQueryParamsInput implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(16);
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08 = false;

    public MusicPickerQueryParamsInput(ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, String str3, String str4, String str5, String str6) {
        this.A02 = str;
        this.A00 = immutableList;
        this.A03 = str2;
        this.A04 = str3;
        this.A01 = immutableList2;
        this.A05 = str4;
        this.A06 = str5;
        this.A07 = str6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MusicPickerQueryParamsInput) {
                MusicPickerQueryParamsInput musicPickerQueryParamsInput = (MusicPickerQueryParamsInput) obj;
                if (!C24750yX.areEqual(this.A02, musicPickerQueryParamsInput.A02) || !C24750yX.areEqual(this.A00, musicPickerQueryParamsInput.A00) || this.A08 != musicPickerQueryParamsInput.A08 || !C24750yX.areEqual(this.A03, musicPickerQueryParamsInput.A03) || !C24750yX.areEqual(this.A04, musicPickerQueryParamsInput.A04) || !C24750yX.areEqual(this.A01, musicPickerQueryParamsInput.A01) || !C24750yX.areEqual(this.A05, musicPickerQueryParamsInput.A05) || !C24750yX.areEqual(this.A06, musicPickerQueryParamsInput.A06) || !C24750yX.areEqual(this.A07, musicPickerQueryParamsInput.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A01, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A00, C2N6.A03(this.A02)), this.A08)))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                ((InspirationContextualFeatureInfo) c4ggA16.next()).writeToParcel(parcel, i);
            }
        }
        parcel.writeInt(this.A08 ? 1 : 0);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        ImmutableList immutableList2 = this.A01;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                C18O.A0z(parcel, c4ggA162);
            }
        }
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        String str = this.A07;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
