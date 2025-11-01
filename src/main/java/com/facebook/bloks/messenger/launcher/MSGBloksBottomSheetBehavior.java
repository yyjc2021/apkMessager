package com.facebook.bloks.messenger.launcher;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.L85;

/* loaded from: classes9.dex */
public final class MSGBloksBottomSheetBehavior extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(55);
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;

    @NeverInline
    public MSGBloksBottomSheetBehavior(boolean z, boolean z2, boolean z3) {
        this.A00 = z;
        this.A01 = z2;
        this.A02 = z3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MSGBloksBottomSheetBehavior) {
                MSGBloksBottomSheetBehavior mSGBloksBottomSheetBehavior = (MSGBloksBottomSheetBehavior) obj;
                if (this.A00 != mSGBloksBottomSheetBehavior.A00 || this.A01 != mSGBloksBottomSheetBehavior.A01 || this.A02 != mSGBloksBottomSheetBehavior.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A00), this.A01), this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A00 ? 1 : 0);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
    }

    public MSGBloksBottomSheetBehavior() {
        this(true, true, true);
    }
}
