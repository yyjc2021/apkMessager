package com.facebook.messaging.extensions.common;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.ECJ;
import p000X.ECK;
import p000X.ELt;
import p000X.EnumC34141dR;
import p000X.EnumC84673wg;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ExtensionIconModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(22);
    public int A00;
    public EnumC34141dR A01;
    public EnumC84673wg A02 = null;

    @NeverInline
    public ExtensionIconModel(EnumC34141dR enumC34141dR, int i) {
        this.A01 = enumC34141dR;
        this.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ExtensionIconModel) {
                ExtensionIconModel extensionIconModel = (ExtensionIconModel) obj;
                if (this.A02 != extensionIconModel.A02 || this.A01 != extensionIconModel.A01 || this.A00 != extensionIconModel.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA08 = AbstractC165647oU.A08(this.A02) + 31;
        return (((iA08 * 31) + ECJ.A01(this.A01)) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(ECK.A02(parcel, this.A02));
        AbstractC93734aB.A1J(parcel, this.A01);
        parcel.writeInt(this.A00);
    }
}
