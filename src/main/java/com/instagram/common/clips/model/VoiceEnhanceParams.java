package com.instagram.common.clips.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C42123Jvq;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class VoiceEnhanceParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(6);
    public Float A01 = null;
    public Float A00 = null;
    public boolean A02 = true;

    public VoiceEnhanceParams() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VoiceEnhanceParams) {
                VoiceEnhanceParams voiceEnhanceParams = (VoiceEnhanceParams) obj;
                if (!C24750yX.areEqual(this.A01, voiceEnhanceParams.A01) || !C24750yX.areEqual(this.A00, voiceEnhanceParams.A00) || this.A02 != voiceEnhanceParams.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(((AnonymousClass001.A00(this.A01) * 31) + AbstractC93734aB.A02(this.A00)) * 31, this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VoiceEnhanceParams(repair=");
        sbA0k.append(this.A01);
        sbA0k.append(", enhance=");
        sbA0k.append(this.A00);
        sbA0k.append(", useClientMl=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Float f = this.A01;
        if (f == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f.floatValue());
        }
        Float f2 = this.A00;
        if (f2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f2.floatValue());
        }
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
