package com.facebook.messaging.media.mediapicker.dialog.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import p000X.C24750yX;
import p000X.ELt;
import p000X.FKM;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class PickMediaDialogParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(95);
    public CropImageParams A00;
    public FKM A01;
    public ImmutableSet A02;
    public String A03;
    public boolean A04 = false;
    public boolean A05;

    public PickMediaDialogParams(CropImageParams cropImageParams, FKM fkm, String str, Set set, boolean z) {
        this.A01 = fkm;
        this.A00 = cropImageParams;
        this.A05 = z;
        this.A02 = ImmutableSet.A08(set);
        this.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeSerializable(this.A01);
        parcel.writeParcelable(this.A00, i);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeSerializable(this.A02);
        String str = this.A03;
        if (str == null) {
            str = "";
        }
        parcel.writeString(str);
    }
}
