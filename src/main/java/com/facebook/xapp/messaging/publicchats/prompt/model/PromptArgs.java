package com.facebook.xapp.messaging.publicchats.prompt.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC22364AkP;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes6.dex */
public final class PromptArgs extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(53);
    public final long A00;
    public final ThreadKey A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;

    public PromptArgs(ThreadKey threadKey, String str, String str2, String str3, long j, boolean z, boolean z2) {
        C18P.A1I(str, str2);
        this.A02 = str;
        this.A03 = str2;
        this.A00 = j;
        this.A01 = threadKey;
        this.A05 = z;
        this.A04 = str3;
        this.A06 = z2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PromptArgs) {
                PromptArgs promptArgs = (PromptArgs) obj;
                if (!C24750yX.areEqual(this.A02, promptArgs.A02) || !C24750yX.areEqual(this.A03, promptArgs.A03) || this.A00 != promptArgs.A00 || !C24750yX.areEqual(this.A01, promptArgs.A01) || this.A05 != promptArgs.A05 || !C24750yX.areEqual(this.A04, promptArgs.A04) || this.A06 != promptArgs.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AbstractC56782gY.A01((AbstractC22364AkP.A00(this.A00, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A02))) + AnonymousClass001.A00(this.A01)) * 31, this.A05) + AbstractC93734aB.A04(this.A04)) * 31, this.A06);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeLong(this.A00);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A06 ? 1 : 0);
    }
}
