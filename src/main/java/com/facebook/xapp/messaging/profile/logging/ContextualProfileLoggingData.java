package com.facebook.xapp.messaging.profile.logging;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableMap;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import p000X.C4GG;
import p000X.ECJ;
import p000X.ECL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ContextualProfileLoggingData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(51);
    public ThreadKey A00;
    public ImmutableMap A01;
    public String A02;
    public String A03;
    public boolean A04;

    public ContextualProfileLoggingData(ThreadKey threadKey, ImmutableMap immutableMap, String str, String str2, boolean z) {
        this.A02 = str;
        this.A03 = str2;
        this.A04 = z;
        C2N6.A07(immutableMap, "metadata");
        this.A01 = immutableMap;
        this.A00 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ContextualProfileLoggingData) {
                ContextualProfileLoggingData contextualProfileLoggingData = (ContextualProfileLoggingData) obj;
                if (!C24750yX.areEqual(this.A02, contextualProfileLoggingData.A02) || !C24750yX.areEqual(this.A03, contextualProfileLoggingData.A03) || this.A04 != contextualProfileLoggingData.A04 || !C24750yX.areEqual(this.A01, contextualProfileLoggingData.A01) || !C24750yX.areEqual(this.A00, contextualProfileLoggingData.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A01, C2N6.A02(C2N6.A04(this.A03, C2N6.A03(this.A02)), this.A04)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A04 ? 1 : 0);
        C4GG c4ggA0Y = ECJ.A0Y(parcel, this.A01);
        while (c4ggA0Y.hasNext()) {
            parcel.writeString((String) ECL.A0B(parcel, c4ggA0Y));
        }
        ThreadKey threadKey = this.A00;
        if (threadKey == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey.writeToParcel(parcel, i);
        }
    }
}
