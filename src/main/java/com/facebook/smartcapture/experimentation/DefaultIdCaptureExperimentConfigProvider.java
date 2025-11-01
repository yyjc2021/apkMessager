package com.facebook.smartcapture.experimentation;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.C44839L7x;
import p000X.InterfaceC55939Rsq;

/* loaded from: classes9.dex */
public final class DefaultIdCaptureExperimentConfigProvider implements Parcelable, IdCaptureExperimentConfigProvider {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(79);

    @Override // com.facebook.smartcapture.experimentation.IdCaptureExperimentConfigProvider
    public InterfaceC55939Rsq AWg() {
        return (InterfaceC55939Rsq) AbstractC272018e.A05(132493);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC22360AkL.A0y(parcel);
    }
}
