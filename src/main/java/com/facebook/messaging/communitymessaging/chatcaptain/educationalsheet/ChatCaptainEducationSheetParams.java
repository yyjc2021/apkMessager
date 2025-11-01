package com.facebook.messaging.communitymessaging.chatcaptain.educationalsheet;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class ChatCaptainEducationSheetParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(11);
    public long A00;
    public long A01;
    public ThreadKey A02;
    public String A03;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ChatCaptainEducationSheetParams) {
                ChatCaptainEducationSheetParams chatCaptainEducationSheetParams = (ChatCaptainEducationSheetParams) obj;
                if (!C24750yX.areEqual(this.A03, chatCaptainEducationSheetParams.A03) || this.A01 != chatCaptainEducationSheetParams.A01 || this.A00 != chatCaptainEducationSheetParams.A00 || !C24750yX.areEqual(this.A02, chatCaptainEducationSheetParams.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass002.A01(this.A00, AnonymousClass002.A01(this.A01, AbstractC93734aB.A03(this.A03))));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A03);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A00);
        parcel.writeParcelable(this.A02, i);
    }
}
