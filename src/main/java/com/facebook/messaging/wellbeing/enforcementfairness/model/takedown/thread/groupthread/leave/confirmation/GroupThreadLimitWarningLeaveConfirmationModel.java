package com.facebook.messaging.wellbeing.enforcementfairness.model.takedown.thread.groupthread.leave.confirmation;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class GroupThreadLimitWarningLeaveConfirmationModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(92);
    public ImmutableList A00;
    public ImmutableList A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GroupThreadLimitWarningLeaveConfirmationModel) {
                GroupThreadLimitWarningLeaveConfirmationModel groupThreadLimitWarningLeaveConfirmationModel = (GroupThreadLimitWarningLeaveConfirmationModel) obj;
                if (!C24750yX.areEqual(this.A00, groupThreadLimitWarningLeaveConfirmationModel.A00) || !C24750yX.areEqual(this.A02, groupThreadLimitWarningLeaveConfirmationModel.A02) || !C24750yX.areEqual(this.A03, groupThreadLimitWarningLeaveConfirmationModel.A03) || !C24750yX.areEqual(this.A01, groupThreadLimitWarningLeaveConfirmationModel.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((ListItem) c4ggA0a.next(), i);
        }
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A01);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((UserKey) c4ggA0a2.next(), i);
        }
    }
}
