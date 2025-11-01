package com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C22441Alg;
import p000X.C24750yX;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AdminAssistCommandSequenceViewModel extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(4);
    public AdminAssistCommandSequence A00 = null;
    public boolean A01 = true;

    public AdminAssistCommandSequenceViewModel() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AdminAssistCommandSequenceViewModel) {
                AdminAssistCommandSequenceViewModel adminAssistCommandSequenceViewModel = (AdminAssistCommandSequenceViewModel) obj;
                if (!C24750yX.areEqual(this.A00, adminAssistCommandSequenceViewModel.A00) || this.A01 != adminAssistCommandSequenceViewModel.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass001.A00(this.A00) * 31, this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeInt(this.A01 ? 1 : 0);
    }
}
