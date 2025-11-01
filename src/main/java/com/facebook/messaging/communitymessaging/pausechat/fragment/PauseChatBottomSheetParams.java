package com.facebook.messaging.communitymessaging.pausechat.fragment;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18Q;
import p000X.C22441Alg;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class PauseChatBottomSheetParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(54);
    public final long A00;
    public final ThreadKey A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public PauseChatBottomSheetParams(ThreadKey threadKey, String str, String str2, String str3, long j) {
        C18Q.A0W(threadKey, str, str2);
        C24750yX.A0G(str3, 5);
        this.A01 = threadKey;
        this.A04 = str;
        this.A02 = str2;
        this.A00 = j;
        this.A03 = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PauseChatBottomSheetParams) {
                PauseChatBottomSheetParams pauseChatBottomSheetParams = (PauseChatBottomSheetParams) obj;
                if (!C24750yX.areEqual(this.A01, pauseChatBottomSheetParams.A01) || !C24750yX.areEqual(this.A04, pauseChatBottomSheetParams.A04) || !C24750yX.areEqual(this.A02, pauseChatBottomSheetParams.A02) || this.A00 != pauseChatBottomSheetParams.A00 || !C24750yX.areEqual(this.A03, pauseChatBottomSheetParams.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A03, AbstractC22364AkP.A00(this.A00, AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A04, C18N.A06(this.A01)))));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A04);
        parcel.writeString(this.A02);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A03);
    }
}
