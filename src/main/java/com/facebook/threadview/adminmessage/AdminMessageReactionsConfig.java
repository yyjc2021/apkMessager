package com.facebook.threadview.adminmessage;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.dialog.MenuDialogParams;
import p000X.C0RU;
import p000X.C51248OoS;

/* loaded from: classes10.dex */
public final class AdminMessageReactionsConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(51);
    public MenuDialogParams A00;
    public boolean A01;

    public abstract class MenuDialogListener implements Parcelable {
        public MenuDialogListener() {
            throw C0RU.createAndThrow();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A00, i);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeParcelable(null, i);
    }
}
