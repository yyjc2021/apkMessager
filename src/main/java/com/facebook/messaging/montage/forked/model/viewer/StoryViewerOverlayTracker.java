package com.facebook.messaging.montage.forked.model.viewer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.EnumSet;
import p000X.C24750yX;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class StoryViewerOverlayTracker implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(65);
    public final ImmutableSet A00;

    public StoryViewerOverlayTracker(Parcel parcel) {
        this.A00 = (ImmutableSet) parcel.readSerializable();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        ImmutableSet immutableSet = this.A00;
        if (immutableSet != null) {
            parcel.writeSerializable(immutableSet);
        }
    }

    @NeverInline
    public StoryViewerOverlayTracker(EnumSet enumSet) {
        this.A00 = ImmutableSet.A08(enumSet);
    }
}
