package com.facebook.xapp.messaging.composer.send.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.InterfaceC118405he;

/* loaded from: classes6.dex */
public final class GenAIPromptContextMetadata extends C0JW implements Parcelable, InterfaceC118405he {
    public static final Parcelable.Creator CREATOR = new C36455HTq(38);
    public final Boolean A00;
    public final Integer A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final List A0A;
    public final List A0B;

    @NeverInline
    public GenAIPromptContextMetadata(Boolean bool, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, List list2) {
        this.A06 = str;
        this.A01 = num;
        this.A03 = str2;
        this.A02 = str3;
        this.A04 = str4;
        this.A07 = str5;
        this.A05 = str6;
        this.A08 = str7;
        this.A09 = str8;
        this.A0B = list;
        this.A0A = list2;
        this.A00 = bool;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GenAIPromptContextMetadata) {
                GenAIPromptContextMetadata genAIPromptContextMetadata = (GenAIPromptContextMetadata) obj;
                if (!C24750yX.areEqual(this.A06, genAIPromptContextMetadata.A06) || !C24750yX.areEqual(this.A01, genAIPromptContextMetadata.A01) || !C24750yX.areEqual(this.A03, genAIPromptContextMetadata.A03) || !C24750yX.areEqual(this.A02, genAIPromptContextMetadata.A02) || !C24750yX.areEqual(this.A04, genAIPromptContextMetadata.A04) || !C24750yX.areEqual(this.A07, genAIPromptContextMetadata.A07) || !C24750yX.areEqual(this.A05, genAIPromptContextMetadata.A05) || !C24750yX.areEqual(this.A08, genAIPromptContextMetadata.A08) || !C24750yX.areEqual(this.A09, genAIPromptContextMetadata.A09) || !C24750yX.areEqual(this.A0B, genAIPromptContextMetadata.A0B) || !C24750yX.areEqual(this.A0A, genAIPromptContextMetadata.A0A) || !C24750yX.areEqual(this.A00, genAIPromptContextMetadata.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((((C18P.A05(this.A06) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A09)) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + AnonymousClass001.A00(this.A0A)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A06);
        C18P.A0y(parcel, this.A01);
        parcel.writeString(this.A03);
        parcel.writeString(this.A02);
        parcel.writeString(this.A04);
        parcel.writeString(this.A07);
        parcel.writeString(this.A05);
        parcel.writeString(this.A08);
        parcel.writeString(this.A09);
        parcel.writeStringList(this.A0B);
        parcel.writeStringList(this.A0A);
        Boolean bool = this.A00;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }
}
