package com.meta.metaai.imagine.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class MediaEditE2eeParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(40);
    public MediaEditE2eeAttachment A00;
    public Long A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaEditE2eeParams) {
                MediaEditE2eeParams mediaEditE2eeParams = (MediaEditE2eeParams) obj;
                if (!C24750yX.areEqual(this.A01, mediaEditE2eeParams.A01) || !C24750yX.areEqual(this.A00, mediaEditE2eeParams.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass001.A00(this.A01) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MediaEditE2eeParams(serverThreadKey=");
        sbA0k.append(this.A01);
        sbA0k.append(", editE2eeAttachment=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Long l = this.A01;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            AbstractC22360AkL.A10(parcel, l);
        }
        this.A00.writeToParcel(parcel, i);
    }
}
