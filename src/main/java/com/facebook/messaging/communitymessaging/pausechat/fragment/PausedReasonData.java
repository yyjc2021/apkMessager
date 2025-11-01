package com.facebook.messaging.communitymessaging.pausechat.fragment;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.channels.pause.model.PausedReasonEnum;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class PausedReasonData extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(57);
    public final PausedReasonEnum A00;
    public final String A01;

    public PausedReasonData(PausedReasonEnum pausedReasonEnum, String str) {
        C18P.A1I(pausedReasonEnum, str);
        this.A00 = pausedReasonEnum;
        this.A01 = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PausedReasonData) {
                PausedReasonData pausedReasonData = (PausedReasonData) obj;
                if (this.A00 != pausedReasonData.A00 || !C24750yX.areEqual(this.A01, pausedReasonData.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, C18N.A06(this.A00));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A01);
    }
}
