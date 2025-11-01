package com.facebook.contacts.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.contacts.model.PhonebookContact;
import com.google.common.base.Preconditions;
import p000X.AbstractC44810L6p;
import p000X.EnumC46551MFb;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class UploadBulkContactChange implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(62);
    public PhonebookContact A00;
    public EnumC46551MFb A01;
    public String A02;
    public String A03;

    /* JADX WARN: Removed duplicated region for block: B:15:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public UploadBulkContactChange(PhonebookContact phonebookContact, EnumC46551MFb enumC46551MFb, String str, String str2) {
        boolean z;
        Preconditions.checkNotNull(str);
        if (enumC46551MFb != EnumC46551MFb.DELETE) {
            z = phonebookContact != null;
        }
        Preconditions.checkArgument(z);
        Preconditions.checkNotNull(str2);
        this.A02 = str;
        this.A00 = phonebookContact;
        this.A01 = enumC46551MFb;
        this.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A01.toString());
        parcel.writeString(this.A03);
    }
}
