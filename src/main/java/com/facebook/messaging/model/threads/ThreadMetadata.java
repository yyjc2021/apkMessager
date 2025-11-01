package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableMap;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECJ;
import p000X.ECL;
import p000X.EDQ;
import p000X.HRR;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ThreadMetadata implements Parcelable, HRR {
    public static final Parcelable.Creator CREATOR = EDQ.A00(56);
    public int A00;
    public ThreadKey A01;
    public MentorshipThreadData A02;
    public ImmutableMap A03;
    public boolean A04;

    public ThreadMetadata(ThreadKey threadKey, MentorshipThreadData mentorshipThreadData, ImmutableMap immutableMap, int i, boolean z) {
        this.A04 = z;
        this.A03 = immutableMap;
        this.A02 = mentorshipThreadData;
        this.A00 = i;
        C2N6.A07(threadKey, "threadKey");
        this.A01 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadMetadata) {
                ThreadMetadata threadMetadata = (ThreadMetadata) obj;
                if (this.A04 != threadMetadata.A04 || !C24750yX.areEqual(this.A03, threadMetadata.A03) || !C24750yX.areEqual(this.A02, threadMetadata.A02) || this.A00 != threadMetadata.A00 || !C24750yX.areEqual(this.A01, threadMetadata.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, (C2N6.A04(this.A02, C2N6.A04(this.A03, C2N6.A05(this.A04))) * 31) + this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A04 ? 1 : 0);
        ImmutableMap immutableMap = this.A03;
        if (immutableMap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y = ECJ.A0Y(parcel, immutableMap);
            while (c4ggA0Y.hasNext()) {
                ((ThreadGameData) ECL.A0B(parcel, c4ggA0Y)).writeToParcel(parcel, i);
            }
        }
        C18P.A0w(parcel, this.A02, i);
        parcel.writeInt(this.A00);
        this.A01.writeToParcel(parcel, i);
    }
}
