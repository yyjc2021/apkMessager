package com.facebook.messaging.avatar.socialstickers.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.C24750yX;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class DisclaimerTriggerSource implements Parcelable {

    public final class DxmaTap extends DisclaimerTriggerSource {
        public static final DxmaTap A00 = new DxmaTap();
        public static final Parcelable.Creator CREATOR = new HVy(47);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            AbstractC22360AkL.A0y(parcel);
        }
    }

    public final class StickerReceive extends DisclaimerTriggerSource {
        public static final Parcelable.Creator CREATOR = new HVy(48);
        public String A00;

        public StickerReceive(String str) {
            this.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A00);
        }
    }

    public final class StickerSend extends DisclaimerTriggerSource {
        public static final StickerSend A00 = new StickerSend();
        public static final Parcelable.Creator CREATOR = new HVy(49);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            AbstractC22360AkL.A0y(parcel);
        }
    }

    public final class StickerTrayOpen extends DisclaimerTriggerSource {
        public static final StickerTrayOpen A00 = new StickerTrayOpen();
        public static final Parcelable.Creator CREATOR = new HVy(50);

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            AbstractC22360AkL.A0y(parcel);
        }
    }
}
