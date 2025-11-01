package com.facebook.messaging.aibot.digest.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.HVy;

/* loaded from: classes6.dex */
public final class MetaAiDigestSuggestedAction extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(38);
    public String A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiDigestSuggestedAction) {
                MetaAiDigestSuggestedAction metaAiDigestSuggestedAction = (MetaAiDigestSuggestedAction) obj;
                if (!C24750yX.areEqual(this.A00, metaAiDigestSuggestedAction.A00) || !C24750yX.areEqual(this.A01, metaAiDigestSuggestedAction.A01) || !C24750yX.areEqual(this.A02, metaAiDigestSuggestedAction.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
