package com.facebook.messaging.business.agent.plugins.biim.takeoverbottomsheet;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.HVy;

/* loaded from: classes6.dex */
public final class AiAgentTakeOverBottomSheetDialogModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(56);
    public String A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AiAgentTakeOverBottomSheetDialogModel) {
                AiAgentTakeOverBottomSheetDialogModel aiAgentTakeOverBottomSheetDialogModel = (AiAgentTakeOverBottomSheetDialogModel) obj;
                if (!C24750yX.areEqual(this.A00, aiAgentTakeOverBottomSheetDialogModel.A00) || !C24750yX.areEqual(this.A01, aiAgentTakeOverBottomSheetDialogModel.A01) || !C24750yX.areEqual(this.A02, aiAgentTakeOverBottomSheetDialogModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
