package com.facebook.messaging.livelocation.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class LiveLocationParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(77);
    public ThreadKey A00;
    public String A01;

    @NeverInline
    public LiveLocationParams(ThreadKey threadKey, String str) {
        this.A01 = str;
        if (threadKey == null) {
            C24750yX.A0O("threadKey");
            throw C0RU.createAndThrow();
        }
        this.A00 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeParcelable(this.A00, i);
    }
}
