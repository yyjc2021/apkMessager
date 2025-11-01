package com.facebook.messaging.threadview.surfaceoptions.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.orca.R$drawable.C01892;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class CustomUpButtonConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(86);
    public int A00 = 2132029581;
    public int A01 = C01892.fb_ic_app_messenger_filled_24;

    public CustomUpButtonConfig() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CustomUpButtonConfig) {
                CustomUpButtonConfig customUpButtonConfig = (CustomUpButtonConfig) obj;
                if (this.A00 != customUpButtonConfig.A00 || this.A01 != customUpButtonConfig.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.A00 + 31) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
