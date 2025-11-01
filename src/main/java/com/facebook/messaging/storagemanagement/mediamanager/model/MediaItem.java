package com.facebook.messaging.storagemanagement.mediamanager.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.GUZ;

/* loaded from: classes6.dex */
public final class MediaItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = new GUZ(73);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public ImmutableList A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public ImmutableList A0B;
    public Long A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public boolean A0J;
    public boolean A0K;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaItem) {
                MediaItem mediaItem = (MediaItem) obj;
                if (!C24750yX.areEqual(this.A0D, mediaItem.A0D) || this.A04 != mediaItem.A04 || this.A05 != mediaItem.A05 || !C24750yX.areEqual(this.A0E, mediaItem.A0E) || this.A00 != mediaItem.A00 || this.A01 != mediaItem.A01 || this.A0J != mediaItem.A0J || this.A0K != mediaItem.A0K || this.A06 != mediaItem.A06 || !C24750yX.areEqual(this.A0F, mediaItem.A0F) || !C24750yX.areEqual(this.A0C, mediaItem.A0C) || !C24750yX.areEqual(this.A0G, mediaItem.A0G) || this.A02 != mediaItem.A02 || !C24750yX.areEqual(this.A0H, mediaItem.A0H) || this.A03 != mediaItem.A03 || !C24750yX.areEqual(this.A0I, mediaItem.A0I) || !C24750yX.areEqual(this.A08, mediaItem.A08) || !C24750yX.areEqual(this.A09, mediaItem.A09) || !C24750yX.areEqual(this.A0A, mediaItem.A0A) || !C24750yX.areEqual(this.A0B, mediaItem.A0B) || this.A07 != mediaItem.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A0I, (C2N6.A04(this.A0H, (C2N6.A04(this.A0G, C2N6.A04(this.A0C, C2N6.A04(this.A0F, C2N6.A01(C2N6.A02(C2N6.A02((((C2N6.A04(this.A0E, C2N6.A01(C2N6.A01(C2N6.A03(this.A0D), this.A04), this.A05)) * 31) + this.A00) * 31) + this.A01, this.A0J), this.A0K), this.A06)))) * 31) + this.A02) * 31) + this.A03))))), this.A07);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A0D);
        parcel.writeLong(this.A04);
        parcel.writeLong(this.A05);
        parcel.writeString(this.A0E);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeLong(this.A06);
        parcel.writeString(this.A0F);
        Long l = this.A0C;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            AbstractC22360AkL.A10(parcel, l);
        }
        parcel.writeString(this.A0G);
        parcel.writeInt(this.A02);
        parcel.writeString(this.A0H);
        parcel.writeInt(this.A03);
        parcel.writeString(this.A0I);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A08);
        while (c4ggA0a.hasNext()) {
            parcel.writeLong(AnonymousClass001.A07(c4ggA0a.next()));
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A09);
        while (c4ggA0a2.hasNext()) {
            parcel.writeLong(AnonymousClass001.A07(c4ggA0a2.next()));
        }
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A0A);
        while (c4ggA0a3.hasNext()) {
            C18O.A0z(parcel, c4ggA0a3);
        }
        C4GG c4ggA0a4 = C18P.A0a(parcel, this.A0B);
        while (c4ggA0a4.hasNext()) {
            C18O.A0z(parcel, c4ggA0a4);
        }
        parcel.writeLong(this.A07);
    }
}
