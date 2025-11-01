package com.facebook.messaging.contacts.picker.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.facebook.common.util.TriState;
import p000X.C0Tt;
import p000X.C34543GbG;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ContactPickerListItem$SavedState extends View.BaseSavedState {
    public static final Parcelable.Creator CREATOR;
    public TriState A00;

    static {
        C34543GbG c34543GbG = new C34543GbG();
        C0Tt c0Tt = new C0Tt();
        c0Tt.A00 = c34543GbG;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CREATOR = c0Tt;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeSerializable(this.A00);
    }
}
