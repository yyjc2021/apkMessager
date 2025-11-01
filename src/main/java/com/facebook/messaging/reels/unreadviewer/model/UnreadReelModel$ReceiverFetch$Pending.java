package com.facebook.messaging.reels.unreadviewer.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EGL;

/* loaded from: classes6.dex */
public final class UnreadReelModel$ReceiverFetch$Pending extends C0JW implements UnreadReelModel {
    public static final Parcelable.Creator CREATOR = new EGL(45);
    public SenderInfo A00;
    public Long A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel
    public String AzR() {
        return this.A02;
    }

    @Override // com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel
    public SenderInfo BD2() {
        return this.A00;
    }

    @Override // com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel
    public Long BDF() {
        return this.A01;
    }

    @Override // com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel
    public String BPW() {
        return this.A04;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UnreadReelModel$ReceiverFetch$Pending) {
                UnreadReelModel$ReceiverFetch$Pending unreadReelModel$ReceiverFetch$Pending = (UnreadReelModel$ReceiverFetch$Pending) obj;
                if (!C24750yX.areEqual(this.A04, unreadReelModel$ReceiverFetch$Pending.A04) || !C24750yX.areEqual(this.A03, unreadReelModel$ReceiverFetch$Pending.A03) || !C24750yX.areEqual(this.A00, unreadReelModel$ReceiverFetch$Pending.A00) || !C24750yX.areEqual(this.A02, unreadReelModel$ReceiverFetch$Pending.A02) || !C24750yX.areEqual(this.A01, unreadReelModel$ReceiverFetch$Pending.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A00, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A04))) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        this.A00.writeToParcel(parcel, i);
        parcel.writeString(this.A02);
        Long l = this.A01;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            AbstractC22360AkL.A10(parcel, l);
        }
    }
}
