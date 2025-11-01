package com.facebook.xapp.messaging.aibot.initparams;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes6.dex */
public final class AiComposerPreviewMetadata extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(28);
    public final Uri A00;
    public final Integer A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;

    public AiComposerPreviewMetadata(Uri uri, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6) {
        C24750yX.A0G(num2, 9);
        this.A08 = str;
        this.A06 = str2;
        this.A07 = str3;
        this.A00 = uri;
        this.A04 = str4;
        this.A01 = num;
        this.A05 = str5;
        this.A03 = str6;
        this.A02 = num2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AiComposerPreviewMetadata) {
                AiComposerPreviewMetadata aiComposerPreviewMetadata = (AiComposerPreviewMetadata) obj;
                if (!C24750yX.areEqual(this.A08, aiComposerPreviewMetadata.A08) || !C24750yX.areEqual(this.A06, aiComposerPreviewMetadata.A06) || !C24750yX.areEqual(this.A07, aiComposerPreviewMetadata.A07) || !C24750yX.areEqual(this.A00, aiComposerPreviewMetadata.A00) || !C24750yX.areEqual(this.A04, aiComposerPreviewMetadata.A04) || !C24750yX.areEqual(this.A01, aiComposerPreviewMetadata.A01) || !C24750yX.areEqual(this.A05, aiComposerPreviewMetadata.A05) || !C24750yX.areEqual(this.A03, aiComposerPreviewMetadata.A03) || this.A02 != aiComposerPreviewMetadata.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = ((((((((((((((C18P.A05(this.A08) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A07)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A05)) * 31) + AbstractC93734aB.A04(this.A03)) * 31;
        int iIntValue = this.A02.intValue();
        return iA05 + AbstractC22353AkE.A04(1 != iIntValue ? "DIGEST" : "LOOKUP", iIntValue);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A08);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A04);
        parcel.writeInt(AbstractC22364AkP.A01(parcel, this.A01));
        parcel.writeString(this.A05);
        parcel.writeString(this.A03);
        parcel.writeString(1 - this.A02.intValue() != 0 ? "DIGEST" : "LOOKUP");
    }
}
