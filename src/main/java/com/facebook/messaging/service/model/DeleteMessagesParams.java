package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import p000X.AbstractC36434HSp;
import p000X.C18960nH;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class DeleteMessagesParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(82);
    public ThreadKey A00;
    public ImmutableSet A01;
    public ImmutableSet A02;
    public Integer A03;

    public DeleteMessagesParams(ThreadKey threadKey, ImmutableSet immutableSet, Integer num) {
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
        this.A01 = immutableSet;
        this.A02 = regularImmutableSet;
        this.A03 = num;
        this.A00 = threadKey;
        if (threadKey == null) {
            C18960nH.A0G("DeleteMessagesParams", "Thread key is null");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.A01.asList());
        parcel.writeString(1 - this.A03.intValue() != 0 ? "MUST_UPDATE_SERVER" : AbstractC36434HSp.A00(32));
        parcel.writeParcelable(this.A00, i);
        parcel.writeStringList(this.A02.asList());
    }
}
