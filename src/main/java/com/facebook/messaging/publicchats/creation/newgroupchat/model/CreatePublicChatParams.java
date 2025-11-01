package com.facebook.messaging.publicchats.creation.newgroupchat.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165597oP;
import p000X.AbstractC165647oU;
import p000X.AbstractC56223RyW;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class CreatePublicChatParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(27);
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CreatePublicChatParams) {
                CreatePublicChatParams createPublicChatParams = (CreatePublicChatParams) obj;
                if (!C24750yX.areEqual(this.A02, createPublicChatParams.A02) || this.A06 != createPublicChatParams.A06 || this.A07 != createPublicChatParams.A07 || this.A08 != createPublicChatParams.A08 || this.A09 != createPublicChatParams.A09 || !C24750yX.areEqual(this.A03, createPublicChatParams.A03) || !C24750yX.areEqual(this.A00, createPublicChatParams.A00) || !C24750yX.areEqual(this.A04, createPublicChatParams.A04) || !C24750yX.areEqual(this.A01, createPublicChatParams.A01) || !C24750yX.areEqual(this.A05, createPublicChatParams.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A01, C2N6.A04(this.A04, C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A03(this.A02), this.A06), this.A07), this.A08), this.A09))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CreatePublicChatParams{entryPoint=");
        sbA0k.append(this.A02);
        sbA0k.append(", isAdminApprovalEnabled=");
        sbA0k.append(this.A06);
        sbA0k.append(", isBroadcast=");
        sbA0k.append(this.A07);
        sbA0k.append(", isFeaturedUnitEnabled=");
        sbA0k.append(this.A08);
        sbA0k.append(", isPinChannelToInboxEnabled=");
        sbA0k.append(this.A09);
        sbA0k.append(AbstractC56223RyW.A00(0));
        sbA0k.append(this.A03);
        sbA0k.append(", recipients=");
        sbA0k.append(this.A00);
        sbA0k.append(", selectedEmoji=");
        sbA0k.append(this.A04);
        sbA0k.append(", selectedGradientColors=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC165597oP.A00(60));
        return AbstractC165647oU.A0b(this.A05, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        C18P.A10(parcel, this.A03);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        C18P.A10(parcel, this.A04);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A01);
        while (c4ggA0a2.hasNext()) {
            C18O.A0z(parcel, c4ggA0a2);
        }
        parcel.writeString(this.A05);
    }
}
