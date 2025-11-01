package com.facebook.messaging.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.common.base.Preconditions;
import p000X.AnonymousClass001;
import p000X.C22441Alg;
import p000X.GSX;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class MenuDialogItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C22441Alg(85);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Parcelable A04;
    public CharSequence A05;
    public CharSequence A06;
    public String A07;

    public MenuDialogItem(GSX gsx) {
        Preconditions.checkArgument(AnonymousClass001.A1O(gsx.A03) ^ (gsx.A05 == null));
        this.A02 = gsx.A02;
        this.A03 = gsx.A03;
        this.A01 = gsx.A01;
        this.A00 = gsx.A00;
        this.A06 = gsx.A05;
        this.A05 = null;
        this.A07 = gsx.A06;
        this.A04 = gsx.A04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        TextUtils.writeToParcel(this.A06, parcel, 0);
        TextUtils.writeToParcel(this.A05, parcel, 0);
        parcel.writeString(this.A07);
        parcel.writeParcelable(this.A04, 0);
    }
}
