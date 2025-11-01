package com.facebook.messaging.reels.unreadviewer.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC165637oT;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EGL;

/* loaded from: classes6.dex */
public final class UnreadReelModel$ReceiverFetch$Fetched extends C0JW implements UnreadReelModel {
    public static final Parcelable.Creator CREATOR = new EGL(44);
    public final String A00;
    public final String A01;
    public final SenderInfo A02;
    public final Long A03;
    public final String A04;
    public final String A05;

    public UnreadReelModel$ReceiverFetch$Fetched(SenderInfo senderInfo, Long l, String str, String str2, String str3, String str4) {
        AbstractC165637oT.A1P(str, str2, senderInfo);
        this.A05 = str;
        this.A00 = str2;
        this.A01 = str3;
        this.A02 = senderInfo;
        this.A04 = str4;
        this.A03 = l;
    }

    @Override // com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel
    public String AzR() {
        return this.A04;
    }

    @Override // com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel
    public SenderInfo BD2() {
        return this.A02;
    }

    @Override // com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel
    public Long BDF() {
        return this.A03;
    }

    @Override // com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel
    public String BPW() {
        return this.A05;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UnreadReelModel$ReceiverFetch$Fetched) {
                UnreadReelModel$ReceiverFetch$Fetched unreadReelModel$ReceiverFetch$Fetched = (UnreadReelModel$ReceiverFetch$Fetched) obj;
                if (!C24750yX.areEqual(this.A05, unreadReelModel$ReceiverFetch$Fetched.A05) || !C24750yX.areEqual(this.A00, unreadReelModel$ReceiverFetch$Fetched.A00) || !C24750yX.areEqual(this.A01, unreadReelModel$ReceiverFetch$Fetched.A01) || !C24750yX.areEqual(this.A02, unreadReelModel$ReceiverFetch$Fetched.A02) || !C24750yX.areEqual(this.A04, unreadReelModel$ReceiverFetch$Fetched.A04) || !C24750yX.areEqual(this.A03, unreadReelModel$ReceiverFetch$Fetched.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A02, (AnonymousClass001.A04(this.A00, AbstractC93734aB.A03(this.A05)) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A02(this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A05);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        this.A02.writeToParcel(parcel, i);
        parcel.writeString(this.A04);
        Long l = this.A03;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            AbstractC22360AkL.A10(parcel, l);
        }
    }
}
