package com.facebook.user.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC93744aC;
import p000X.C51248OoS;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class UserSmsIdentifier implements Parcelable, UserIdentifier {
    public static final Parcelable.Creator CREATOR = new C51248OoS(74);
    public String A00;
    public String A01;

    @NeverInline
    public UserSmsIdentifier(String str, String str2) {
        this.A00 = str;
        this.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                UserSmsIdentifier userSmsIdentifier = (UserSmsIdentifier) obj;
                if (!Objects.equal(this.A00, userSmsIdentifier.A00) || !Objects.equal(this.A01, userSmsIdentifier.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.facebook.user.model.UserIdentifier
    public String getId() {
        return this.A00;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
