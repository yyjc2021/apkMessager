package com.meta.metaai.imagine.cameraroll.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22357AkI;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.EnumC39780Iun;
import p000X.InterfaceC30062E6z;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class CanvasCameraRollParams implements Parcelable, InterfaceC30062E6z {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(23);
    public int A00;
    public EnumC39780Iun A01;

    public CanvasCameraRollParams() {
        EnumC39780Iun enumC39780Iun = EnumC39780Iun.A03;
        this.A00 = AbstractC22357AkI.A1Z(enumC39780Iun) ? 1 : 0;
        this.A01 = enumC39780Iun;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CanvasCameraRollParams) {
                CanvasCameraRollParams canvasCameraRollParams = (CanvasCameraRollParams) obj;
                if (this.A00 != canvasCameraRollParams.A00 || this.A01 != canvasCameraRollParams.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, this.A00 * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CanvasCameraRollParams(maxNumberOfImagesSelected=");
        sbA0k.append(this.A00);
        sbA0k.append(", mediaPickerType=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00);
        C18N.A1D(parcel, this.A01);
    }
}
