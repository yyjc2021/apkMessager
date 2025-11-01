package com.facebook.messaging.data.repository.user;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.User;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C5Rl;
import p000X.InterfaceC163647kn;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class UserDataModel implements Parcelable, InterfaceC163647kn {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(81);
    public User A00;
    public String A01 = "";
    public String A02;

    public UserDataModel(User user, String str) {
        this.A00 = user;
        this.A02 = str;
        C5Rl.A00(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC163647kn
    public String Ans() {
        return this.A01;
    }

    @Override // p000X.InterfaceC163647kn
    public String BFa() {
        return this.A02;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UserDataModel) {
                UserDataModel userDataModel = (UserDataModel) obj;
                if (!C24750yX.areEqual(this.A00, userDataModel.A00) || !C24750yX.areEqual(this.A01, userDataModel.A01) || !C24750yX.areEqual(this.A02, userDataModel.A02)) {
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
        User user = this.A00;
        if (user == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(user, i);
        }
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
