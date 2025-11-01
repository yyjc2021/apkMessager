package com.facebook.messaging.polling.datamodels;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECK;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class PollingPublishedOption implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EGL(16);
    public int A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;

    public PollingPublishedOption(ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, String str3, int i, boolean z, boolean z2) {
        this.A03 = str;
        this.A06 = z;
        this.A07 = z2;
        C2N6.A07(str2, "optionId");
        this.A04 = str2;
        C2N6.A07(str3, "optionText");
        this.A05 = str3;
        C2N6.A07(immutableList, "voterIds");
        this.A01 = immutableList;
        this.A00 = i;
        C2N6.A07(immutableList2, "voterUri");
        this.A02 = immutableList2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PollingPublishedOption) {
                PollingPublishedOption pollingPublishedOption = (PollingPublishedOption) obj;
                if (!C24750yX.areEqual(this.A03, pollingPublishedOption.A03) || this.A06 != pollingPublishedOption.A06 || this.A07 != pollingPublishedOption.A07 || !C24750yX.areEqual(this.A04, pollingPublishedOption.A04) || !C24750yX.areEqual(this.A05, pollingPublishedOption.A05) || !C24750yX.areEqual(this.A01, pollingPublishedOption.A01) || this.A00 != pollingPublishedOption.A00 || !C24750yX.areEqual(this.A02, pollingPublishedOption.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, (C2N6.A04(this.A01, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A02(C2N6.A02(C2N6.A03(this.A03), this.A06), this.A07)))) * 31) + this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ECK.A1N(parcel, this.A03);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        parcel.writeInt(this.A00);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A02);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((Uri) c4ggA0a2.next(), i);
        }
    }
}
