package com.facebook.messaging.model.send;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import p000X.C0RU;
import p000X.C18O;
import p000X.C2U8;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class PendingSendQueueKey implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(34);
    public final C2U8 A00;
    public final ThreadKey A01;

    @NeverInline
    public PendingSendQueueKey(Parcel parcel) {
        this.A01 = (ThreadKey) C18O.A07(parcel, ThreadKey.class);
        this.A00 = (C2U8) parcel.readSerializable();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                PendingSendQueueKey pendingSendQueueKey = (PendingSendQueueKey) obj;
                if (this.A00 != pendingSendQueueKey.A00 || !this.A01.equals(pendingSendQueueKey.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01.hashCode() * 31) + this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A01, i);
        parcel.writeSerializable(this.A00);
    }

    public PendingSendQueueKey(C2U8 c2u8, ThreadKey threadKey) {
        if (threadKey != null) {
            if (c2u8 != null) {
                this.A01 = threadKey;
                this.A00 = c2u8;
                return;
            }
            Preconditions.checkNotNull(c2u8);
        } else {
            Preconditions.checkNotNull(threadKey);
        }
        throw C0RU.createAndThrow();
    }
}
