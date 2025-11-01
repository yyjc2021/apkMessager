package com.meta.metaai.imagine.creation.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36441HSw;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C42123Jvq;
import p000X.EnumC40037IzD;
import p000X.EnumC40058IzY;
import p000X.EnumC77263iL;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MEmuClientInteractionParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(28);
    public EnumC40037IzD A01 = null;
    public EnumC40058IzY A02 = null;
    public EnumC77263iL A00 = null;
    public String A03 = null;

    public MEmuClientInteractionParams() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MEmuClientInteractionParams) {
                MEmuClientInteractionParams mEmuClientInteractionParams = (MEmuClientInteractionParams) obj;
                if (this.A01 != mEmuClientInteractionParams.A01 || this.A02 != mEmuClientInteractionParams.A02 || this.A00 != mEmuClientInteractionParams.A00 || !C24750yX.areEqual(this.A03, mEmuClientInteractionParams.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((AnonymousClass001.A00(this.A01) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A04(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MEmuClientInteractionParams(memuClientInteractionEntrypoint=");
        sbA0k.append(this.A01);
        sbA0k.append(", threadType=");
        sbA0k.append(this.A02);
        sbA0k.append(", lsThreadType=");
        sbA0k.append(this.A00);
        sbA0k.append(", threadId=");
        return AbstractC22360AkL.A0t(this.A03, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        AbstractC36441HSw.A0P(parcel, this.A01);
        AbstractC36441HSw.A0P(parcel, this.A02);
        AbstractC36441HSw.A0P(parcel, this.A00);
        parcel.writeString(this.A03);
    }
}
