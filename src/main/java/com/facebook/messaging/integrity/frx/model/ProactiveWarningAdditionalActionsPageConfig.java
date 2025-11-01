package com.facebook.messaging.integrity.frx.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.User;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ELt;

/* loaded from: classes7.dex */
public final class ProactiveWarningAdditionalActionsPageConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(72);
    public User A00;
    public User A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ProactiveWarningAdditionalActionsPageConfig) {
                ProactiveWarningAdditionalActionsPageConfig proactiveWarningAdditionalActionsPageConfig = (ProactiveWarningAdditionalActionsPageConfig) obj;
                if (!C24750yX.areEqual(this.A00, proactiveWarningAdditionalActionsPageConfig.A00) || !C24750yX.areEqual(this.A01, proactiveWarningAdditionalActionsPageConfig.A01) || this.A02 != proactiveWarningAdditionalActionsPageConfig.A02 || this.A03 != proactiveWarningAdditionalActionsPageConfig.A03 || this.A04 != proactiveWarningAdditionalActionsPageConfig.A04 || this.A05 != proactiveWarningAdditionalActionsPageConfig.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A01, C2N6.A03(this.A00)), this.A02), this.A03), this.A04), this.A05);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A00, i);
        C18P.A0w(parcel, this.A01, i);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
    }
}
