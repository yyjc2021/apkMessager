package com.facebook.p116ui.media.attachments.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.media.editing.filters.model.MessengerIgluFilter;
import kotlinx.serialization.Serializable;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2WV;
import p000X.C47R;
import p000X.C51248OoS;
import p000X.C55103RaK;

@Serializable
/* loaded from: classes10.dex */
public final class VideoTranscodeParams extends C0JW implements Parcelable {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public MessengerIgluFilter A04;
    public int[] A05;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(63);
    public static final C47R[] A06 = {null, null, null, null, null, C2WV.A00("com.facebook.messaging.media.editing.filters.model.MessengerIgluFilter", MessengerIgluFilter.values())};

    public final class Companion {
        public final C47R serializer() {
            return C55103RaK.A00;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeIntArray(this.A05);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A03);
        C18N.A1D(parcel, this.A04);
    }
}
