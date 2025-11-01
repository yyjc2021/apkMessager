package com.facebook.messaging.communitymessaging.channeljoining.bottomsheet;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.model.ChannelJoiningBottomSheetSubtitleModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165647oU;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;

/* loaded from: classes6.dex */
public final class ChannelJoiningBottomSheetModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(9);
    public MigColorScheme A00;
    public ImmutableList A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ChannelJoiningBottomSheetModel) {
                ChannelJoiningBottomSheetModel channelJoiningBottomSheetModel = (ChannelJoiningBottomSheetModel) obj;
                if (this.A09 != channelJoiningBottomSheetModel.A09 || !C24750yX.areEqual(this.A03, channelJoiningBottomSheetModel.A03) || !C24750yX.areEqual(this.A00, channelJoiningBottomSheetModel.A00) || !C24750yX.areEqual(this.A04, channelJoiningBottomSheetModel.A04) || !C24750yX.areEqual(this.A05, channelJoiningBottomSheetModel.A05) || this.A0A != channelJoiningBottomSheetModel.A0A || !C24750yX.areEqual(this.A06, channelJoiningBottomSheetModel.A06) || !C24750yX.areEqual(this.A07, channelJoiningBottomSheetModel.A07) || this.A02 != channelJoiningBottomSheetModel.A02 || !C24750yX.areEqual(this.A01, channelJoiningBottomSheetModel.A01) || !C24750yX.areEqual(this.A08, channelJoiningBottomSheetModel.A08) || this.A0B != channelJoiningBottomSheetModel.A0B) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A08, C2N6.A04(this.A01, (C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A02(C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A05(this.A09))))), this.A0A))) * 31) + AbstractC165647oU.A09(this.A02))), this.A0B);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeString(this.A03);
        parcel.writeParcelable(this.A00, i);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        parcel.writeInt(this.A0A ? 1 : 0);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        C18P.A0y(parcel, this.A02);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            ((ChannelJoiningBottomSheetSubtitleModel) c4ggA0a.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.A08);
        parcel.writeInt(this.A0B ? 1 : 0);
    }
}
