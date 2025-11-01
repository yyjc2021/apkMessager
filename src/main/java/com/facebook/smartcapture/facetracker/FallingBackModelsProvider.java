package com.facebook.smartcapture.facetracker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import p000X.C05A;
import p000X.C24750yX;
import p000X.C44839L7x;
import p000X.C46675MLd;

/* loaded from: classes9.dex */
public final class FallingBackModelsProvider implements Parcelable, FaceTrackerModelsProvider {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(82);
    public FaceTrackerModelsProvider A00;
    public FaceTrackerModelsProvider A01;

    @Override // com.facebook.smartcapture.facetracker.FaceTrackerModelsProvider
    public Map B0u(Context context) {
        Map mapA0E;
        C24750yX.A0G(context, 0);
        try {
            mapA0E = this.A00.B0u(context);
        } catch (C46675MLd unused) {
            mapA0E = C05A.A0E();
        }
        return mapA0E.isEmpty() ? this.A01.B0u(context) : mapA0E;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A01, i);
    }
}
