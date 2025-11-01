package com.meta.metaai.psi.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165597oP;
import p000X.AbstractC22363AkO;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class MetaAiPsiMessageModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(75);
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;

    public MetaAiPsiMessageModel(String str, String str2, String str3, String str4) {
        AbstractC22363AkO.A1U(str, str2, str3, str4);
        this.A01 = str;
        this.A02 = str2;
        this.A00 = str3;
        this.A03 = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiPsiMessageModel) {
                MetaAiPsiMessageModel metaAiPsiMessageModel = (MetaAiPsiMessageModel) obj;
                if (!C24750yX.areEqual(this.A01, metaAiPsiMessageModel.A01) || !C24750yX.areEqual(this.A02, metaAiPsiMessageModel.A02) || !C24750yX.areEqual(this.A00, metaAiPsiMessageModel.A00) || !C24750yX.areEqual(this.A03, metaAiPsiMessageModel.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A03, AnonymousClass001.A04(this.A00, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A01))));
    }

    public String toString() {
        return AbstractC10760Rg.A17("MetaAiPsiMessageModel(senderName=", this.A01, ", senderProfilePicUrl=", this.A02, AbstractC165597oP.A00(118), this.A00, ", timeStamp=", this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A00);
        parcel.writeString(this.A03);
    }
}
