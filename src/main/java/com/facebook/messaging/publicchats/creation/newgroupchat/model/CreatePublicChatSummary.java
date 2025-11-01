package com.facebook.messaging.publicchats.creation.newgroupchat.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EGL;

/* loaded from: classes6.dex */
public final class CreatePublicChatSummary implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EGL(29);
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CreatePublicChatSummary) {
                CreatePublicChatSummary createPublicChatSummary = (CreatePublicChatSummary) obj;
                if (!C24750yX.areEqual(this.A00, createPublicChatSummary.A00) || !C24750yX.areEqual(this.A01, createPublicChatSummary.A01) || !C24750yX.areEqual(this.A02, createPublicChatSummary.A02) || !C24750yX.areEqual(this.A03, createPublicChatSummary.A03) || this.A05 != createPublicChatSummary.A05 || !C24750yX.areEqual(this.A04, createPublicChatSummary.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))), this.A05));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CreatePublicChatSummary{errorCode=");
        sbA0k.append(this.A00);
        sbA0k.append(", errorDescription=");
        sbA0k.append(this.A01);
        sbA0k.append(", errorSummary=");
        sbA0k.append(this.A02);
        sbA0k.append(", inviteUri=");
        sbA0k.append(this.A03);
        sbA0k.append(", status=");
        sbA0k.append(this.A05);
        sbA0k.append(", threadId=");
        return AbstractC165647oU.A0b(this.A04, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0y(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        parcel.writeInt(this.A05 ? 1 : 0);
        String str = this.A04;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
