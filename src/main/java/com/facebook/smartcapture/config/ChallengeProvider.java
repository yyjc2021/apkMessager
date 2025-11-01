package com.facebook.smartcapture.config;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C44839L7x;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class ChallengeProvider implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(77);
    public List A03;
    public Integer A00 = null;
    public Integer A02 = null;
    public Integer A01 = null;

    public ChallengeProvider(List list) {
        this.A03 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ChallengeProvider{mSteps=");
        sbA0k.append(TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, this.A03));
        sbA0k.append(", mPhotoQuality=");
        sbA0k.append(this.A00);
        sbA0k.append(", mVideoQuality=");
        sbA0k.append(this.A02);
        sbA0k.append(", mVideoBitrate=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0f(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeList(this.A03);
        parcel.writeValue(this.A00);
        parcel.writeValue(this.A02);
        parcel.writeValue(this.A01);
    }
}
