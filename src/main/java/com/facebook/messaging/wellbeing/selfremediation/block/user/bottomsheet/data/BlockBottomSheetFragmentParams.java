package com.facebook.messaging.wellbeing.selfremediation.block.user.bottomsheet.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.EnumC32502FMu;
import p000X.EnumC32520FNw;
import p000X.FNA;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class BlockBottomSheetFragmentParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(99);
    public EnumC32520FNw A00;
    public ThreadSummary A01;
    public FNA A02;
    public EnumC32502FMu A03;
    public User A04;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BlockBottomSheetFragmentParams) {
                BlockBottomSheetFragmentParams blockBottomSheetFragmentParams = (BlockBottomSheetFragmentParams) obj;
                if (!C24750yX.areEqual(this.A04, blockBottomSheetFragmentParams.A04) || this.A02 != blockBottomSheetFragmentParams.A02 || !C24750yX.areEqual(this.A01, blockBottomSheetFragmentParams.A01) || this.A03 != blockBottomSheetFragmentParams.A03 || this.A00 != blockBottomSheetFragmentParams.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass002.A03(this.A02, C18N.A06(this.A04)) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BlockBottomSheetFragmentParams(user=");
        sbA0k.append(this.A04);
        sbA0k.append(", entryPoint=");
        sbA0k.append(this.A02);
        sbA0k.append(", threadSummary=");
        sbA0k.append(this.A01);
        sbA0k.append(", source=");
        sbA0k.append(this.A03);
        sbA0k.append(", sourceType=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A04, i);
        C18N.A1D(parcel, this.A02);
        parcel.writeParcelable(this.A01, i);
        EnumC32502FMu enumC32502FMu = this.A03;
        if (enumC32502FMu == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, enumC32502FMu);
        }
        EnumC32520FNw enumC32520FNw = this.A00;
        if (enumC32520FNw == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, enumC32520FNw);
        }
    }
}
