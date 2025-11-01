package com.facebook.xapp.messaging.aibot.imagine;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes6.dex */
public final class EditWithAiE2eeAttachment extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(26);
    public final int A00;
    public final long A01;
    public final Long A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public EditWithAiE2eeAttachment(Long l, String str, String str2, String str3, String str4, String str5, int i, long j) {
        C24750yX.A0G(str2, 4);
        AbstractC93754aD.A1M(str3, str4);
        C24750yX.A0G(str5, 8);
        this.A03 = str;
        this.A02 = l;
        this.A00 = i;
        this.A04 = str2;
        this.A05 = str3;
        this.A06 = str4;
        this.A01 = j;
        this.A07 = str5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EditWithAiE2eeAttachment) {
                EditWithAiE2eeAttachment editWithAiE2eeAttachment = (EditWithAiE2eeAttachment) obj;
                if (!C24750yX.areEqual(this.A03, editWithAiE2eeAttachment.A03) || !C24750yX.areEqual(this.A02, editWithAiE2eeAttachment.A02) || this.A00 != editWithAiE2eeAttachment.A00 || !C24750yX.areEqual(this.A04, editWithAiE2eeAttachment.A04) || !C24750yX.areEqual(this.A05, editWithAiE2eeAttachment.A05) || !C24750yX.areEqual(this.A06, editWithAiE2eeAttachment.A06) || this.A01 != editWithAiE2eeAttachment.A01 || !C24750yX.areEqual(this.A07, editWithAiE2eeAttachment.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A07, AbstractC22364AkP.A00(this.A01, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A04, ((((C18P.A05(this.A03) * 31) + AbstractC93734aB.A02(this.A02)) * 31) + this.A00) * 31)))));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        Long l = this.A02;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            AbstractC22360AkL.A10(parcel, l);
        }
        parcel.writeInt(this.A00);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A07);
    }
}
