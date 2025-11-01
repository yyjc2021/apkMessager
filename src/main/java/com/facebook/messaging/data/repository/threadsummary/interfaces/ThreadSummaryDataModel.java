package com.facebook.messaging.data.repository.threadsummary.interfaces;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C186178pZ;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C5Rl;
import p000X.InterfaceC163647kn;

/* loaded from: classes4.dex */
public final class ThreadSummaryDataModel implements Parcelable, InterfaceC163647kn {
    public static final Parcelable.Creator CREATOR = new C186178pZ(21);
    public final ThreadSummary A00;
    public final String A01;
    public final String A02;

    public ThreadSummaryDataModel(Parcel parcel) {
        getClass().getClassLoader();
        this.A00 = parcel.readInt() == 0 ? null : (ThreadSummary) ThreadSummary.CREATOR.createFromParcel(parcel);
        this.A01 = parcel.readString();
        this.A02 = parcel.readString();
    }

    public ThreadSummaryDataModel(ThreadSummary threadSummary, String str, String str2) {
        this.A00 = threadSummary;
        this.A01 = str;
        this.A02 = str2;
        C5Rl.A00(this);
    }

    @Override // p000X.InterfaceC163647kn
    public String Ans() {
        return this.A01;
    }

    @Override // p000X.InterfaceC163647kn
    public String BFa() {
        return this.A02;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadSummaryDataModel) {
                ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                if (!C24750yX.areEqual(this.A00, threadSummaryDataModel.A00) || !C24750yX.areEqual(this.A01, threadSummaryDataModel.A01) || !C24750yX.areEqual(this.A02, threadSummaryDataModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ThreadSummary threadSummary = this.A00;
        if (threadSummary == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadSummary.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
