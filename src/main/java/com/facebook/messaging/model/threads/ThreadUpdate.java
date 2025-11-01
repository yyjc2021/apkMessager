package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class ThreadUpdate implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(38);
    public final long A00;
    public final MessagesCollection A01;
    public final ThreadSummary A02;
    public final ImmutableList A03;
    public final String A04;
    public final String A05;

    public ThreadUpdate(Parcel parcel) {
        this.A02 = (ThreadSummary) C18O.A07(parcel, ThreadSummary.class);
        this.A01 = (MessagesCollection) C18O.A07(parcel, MessagesCollection.class);
        ArrayList arrayListA0p = C18O.A0p(parcel, User.class);
        C24750yX.A0K(arrayListA0p, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.user.model.User>");
        this.A03 = ImmutableList.copyOf((Collection) arrayListA0p);
        this.A00 = parcel.readLong();
        this.A05 = parcel.readString();
        this.A04 = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeList(this.A03);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
    }

    public ThreadUpdate(MessagesCollection messagesCollection, ThreadSummary threadSummary, ImmutableList immutableList, String str, String str2, long j) {
        C24750yX.A0G(immutableList, 3);
        this.A02 = threadSummary;
        this.A01 = messagesCollection;
        this.A03 = immutableList;
        this.A00 = j;
        this.A05 = str;
        this.A04 = str2;
    }
}
