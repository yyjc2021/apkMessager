package com.facebook.messaging.highlightstab.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C47R;
import p000X.ELt;
import p000X.HHF;

@Serializable
/* loaded from: classes7.dex */
public final class HighlightsGenAiContent extends C0JW implements Parcelable {
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = ELt.A00(44);

    public final class Companion {
        public final C47R serializer() {
            return HHF.A00;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof HighlightsGenAiContent) {
                HighlightsGenAiContent highlightsGenAiContent = (HighlightsGenAiContent) obj;
                if (!C24750yX.areEqual(this.A03, highlightsGenAiContent.A03) || !C24750yX.areEqual(this.A02, highlightsGenAiContent.A02) || this.A00 != highlightsGenAiContent.A00 || !C24750yX.areEqual(this.A04, highlightsGenAiContent.A04) || this.A01 != highlightsGenAiContent.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A04, (AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A03)) + this.A00) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A01);
    }
}
