package com.facebook.presence.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class NoteMentionEntry extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(69);
    public final long A00;
    public final long A01;
    public final long A02;

    @NeverInline
    public NoteMentionEntry(long j, long j2, long j3) {
        this.A02 = j;
        this.A01 = j2;
        this.A00 = j3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NoteMentionEntry) {
                NoteMentionEntry noteMentionEntry = (NoteMentionEntry) obj;
                if (this.A02 != noteMentionEntry.A02 || this.A01 != noteMentionEntry.A01 || this.A00 != noteMentionEntry.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A02;
        int iA01 = AnonymousClass002.A01(this.A01, ((int) (j ^ (j >>> 32))) * 31);
        long j2 = this.A00;
        return iA01 + ((int) (j2 ^ (j2 >>> 32)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A02);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A00);
    }
}
