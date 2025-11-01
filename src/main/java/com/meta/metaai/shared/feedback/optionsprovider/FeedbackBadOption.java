package com.meta.metaai.shared.feedback.optionsprovider;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.EnumC39840Ivl;

/* loaded from: classes8.dex */
public final class FeedbackBadOption implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(78);
    public final int A00;
    public final EnumC39840Ivl A01;

    public FeedbackBadOption(EnumC39840Ivl enumC39840Ivl, int i) {
        C24750yX.A0G(enumC39840Ivl, 2);
        this.A00 = i;
        this.A01 = enumC39840Ivl;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FeedbackBadOption) {
                FeedbackBadOption feedbackBadOption = (FeedbackBadOption) obj;
                if (this.A00 != feedbackBadOption.A00 || this.A01 != feedbackBadOption.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, this.A00 * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FeedbackBadOption(titleResId=");
        sbA0k.append(this.A00);
        sbA0k.append(", feedbackSource=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
        C18N.A1D(parcel, this.A01);
    }
}
