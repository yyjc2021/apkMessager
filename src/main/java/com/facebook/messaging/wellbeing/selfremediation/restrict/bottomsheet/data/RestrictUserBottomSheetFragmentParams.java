package com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC165597oP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.ECE;
import p000X.EnumC32502FMu;
import p000X.FNA;
import p000X.L8J;

/* loaded from: classes6.dex */
public final class RestrictUserBottomSheetFragmentParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new L8J(0);
    public ThreadKey A00;
    public FNA A01;
    public EnumC32502FMu A02;
    public RestrictUserBottomSheetUserModel A03;
    public Long A04;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RestrictUserBottomSheetFragmentParams) {
                RestrictUserBottomSheetFragmentParams restrictUserBottomSheetFragmentParams = (RestrictUserBottomSheetFragmentParams) obj;
                if (!C24750yX.areEqual(this.A03, restrictUserBottomSheetFragmentParams.A03) || this.A01 != restrictUserBottomSheetFragmentParams.A01 || this.A02 != restrictUserBottomSheetFragmentParams.A02 || !C24750yX.areEqual(this.A00, restrictUserBottomSheetFragmentParams.A00) || !C24750yX.areEqual(this.A04, restrictUserBottomSheetFragmentParams.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass002.A03(this.A01, C18N.A06(this.A03)) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RestrictUserBottomSheetFragmentParams(user=");
        sbA0k.append(this.A03);
        sbA0k.append(ECE.A00(36));
        sbA0k.append(this.A01);
        sbA0k.append(", source=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC165597oP.A00(30));
        sbA0k.append(this.A00);
        sbA0k.append(ECE.A00(225));
        return AnonymousClass001.A0a(this.A04, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        this.A03.writeToParcel(parcel, i);
        C18N.A1D(parcel, this.A01);
        EnumC32502FMu enumC32502FMu = this.A02;
        if (enumC32502FMu == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C18N.A1D(parcel, enumC32502FMu);
        }
        parcel.writeParcelable(this.A00, i);
        Long l = this.A04;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
    }
}
