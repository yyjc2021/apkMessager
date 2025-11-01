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
public interface UnreadReelModel extends Parcelable {

    /* loaded from: classes7.dex */
    public final class SenderCopy extends C0JW implements UnreadReelModel {
        public static final Parcelable.Creator CREATOR = EGL.A00(46);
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
                if (obj instanceof SenderCopy) {
                    SenderCopy senderCopy = (SenderCopy) obj;
                    if (!C24750yX.areEqual(this.A04, senderCopy.A04) || !C24750yX.areEqual(this.A03, senderCopy.A03) || !C24750yX.areEqual(this.A00, senderCopy.A00) || !C24750yX.areEqual(this.A02, senderCopy.A02) || !C24750yX.areEqual(this.A01, senderCopy.A01)) {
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

    String AzR();

    SenderInfo BD2();

    Long BDF();

    String BPW();
}
