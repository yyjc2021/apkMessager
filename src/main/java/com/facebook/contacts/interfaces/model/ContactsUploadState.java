package com.facebook.contacts.interfaces.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import p000X.AbstractC44810L6p;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.EnumC46566MFt;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ContactsUploadState implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(35);
    public int A00;
    public int A01;
    public int A02;
    public EnumC46566MFt A03;
    public OperationResult A04;
    public ServiceException A05;

    public ContactsUploadState(EnumC46566MFt enumC46566MFt, OperationResult operationResult, ServiceException serviceException, int i, int i2, int i3) {
        this.A03 = enumC46566MFt;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = i3;
        this.A04 = operationResult;
        this.A05 = serviceException;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static ContactsUploadState A00(int i, int i2, int i3) {
        return new ContactsUploadState(EnumC46566MFt.RUNNING, null, null, i, i2, i3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ContactsUploadState (");
        sbA0k.append(this.A03);
        sbA0k.append(") (processed/matched/total): ");
        sbA0k.append(this.A01);
        sbA0k.append("/");
        sbA0k.append(this.A00);
        sbA0k.append("/");
        return AbstractC93734aB.A1A(sbA0k, this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03.toString());
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A02);
        parcel.writeParcelable(this.A04, 0);
        parcel.writeParcelable(this.A05, 0);
    }
}
