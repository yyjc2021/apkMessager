package com.facebook.payments.p2p.service.model.request;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableMap;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C48759NRt;
import p000X.C4GG;
import p000X.ECJ;
import p000X.ECL;

/* loaded from: classes9.dex */
public final class CreateGroupRequestParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(74);
    public MediaResource A00;
    public ImmutableMap A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    @Deprecated
    public String A07;
    public String A08;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CreateGroupRequestParams) {
                CreateGroupRequestParams createGroupRequestParams = (CreateGroupRequestParams) obj;
                if (!C24750yX.areEqual(this.A01, createGroupRequestParams.A01) || !C24750yX.areEqual(this.A02, createGroupRequestParams.A02) || !C24750yX.areEqual(this.A03, createGroupRequestParams.A03) || !C24750yX.areEqual(this.A00, createGroupRequestParams.A00) || !C24750yX.areEqual(this.A04, createGroupRequestParams.A04) || !C24750yX.areEqual(this.A05, createGroupRequestParams.A05) || !C24750yX.areEqual(this.A06, createGroupRequestParams.A06) || !C24750yX.areEqual(this.A07, createGroupRequestParams.A07) || !C24750yX.areEqual(this.A08, createGroupRequestParams.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01)))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0Y = ECJ.A0Y(parcel, this.A01);
        while (c4ggA0Y.hasNext()) {
            parcel.writeString((String) ECL.A0B(parcel, c4ggA0Y));
        }
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        MediaResource mediaResource = this.A00;
        if (mediaResource == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaResource.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A04);
        parcel.writeString(this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        String str = this.A08;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
