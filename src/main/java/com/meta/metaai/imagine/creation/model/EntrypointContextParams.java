package com.meta.metaai.imagine.creation.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class EntrypointContextParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(24);
    public Integer A00 = null;
    public String A01 = null;
    public String A02 = null;

    public EntrypointContextParams() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EntrypointContextParams) {
                EntrypointContextParams entrypointContextParams = (EntrypointContextParams) obj;
                if (this.A00 != entrypointContextParams.A00 || !C24750yX.areEqual(this.A01, entrypointContextParams.A01) || !C24750yX.areEqual(this.A02, entrypointContextParams.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A00;
        return ((((num == null ? 0 : (-319531453) + num.intValue()) * 31) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A02);
    }

    public String toString() {
        return AbstractC10760Rg.A14("EntrypointContextParams(contextType=", this.A00 != null ? "FB_POST" : StrictModeDI.empty, ", contextId=", this.A01, ", feedbackContextId=", this.A02, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        if (this.A00 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString("FB_POST");
        }
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
