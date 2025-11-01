package com.facebook.messaging.aibot.digest.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.HVy;

/* loaded from: classes6.dex */
public final class MetaAiDigestAction extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(32);
    public final String A00;
    public final String A01;
    public final List A02;

    public MetaAiDigestAction(String str, List list, String str2) {
        C18Q.A0W(str, list, str2);
        this.A00 = str;
        this.A02 = list;
        this.A01 = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiDigestAction) {
                MetaAiDigestAction metaAiDigestAction = (MetaAiDigestAction) obj;
                if (!C24750yX.areEqual(this.A00, metaAiDigestAction.A00) || !C24750yX.areEqual(this.A02, metaAiDigestAction.A02) || !C24750yX.areEqual(this.A01, metaAiDigestAction.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AnonymousClass002.A03(this.A02, AbstractC93734aB.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeStringList(this.A02);
        parcel.writeString(this.A01);
    }
}
