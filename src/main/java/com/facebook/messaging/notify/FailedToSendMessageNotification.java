package com.facebook.messaging.notify;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import p000X.C24750yX;
import p000X.C4IE;
import p000X.C51T;
import p000X.EIV;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FailedToSendMessageNotification extends MessagingNotification {
    public static final Parcelable.Creator CREATOR = EIV.A00(58);
    public ThreadKey A00;
    public C4IE A01;
    public boolean A02;

    public FailedToSendMessageNotification(ThreadKey threadKey, C4IE c4ie) {
        super(EnumC83273tb.A0A, null);
        this.A00 = threadKey;
        this.A01 = c4ie;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String string;
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        ThreadKey threadKey = this.A00;
        if (threadKey == null || (string = threadKey.toString()) == null) {
            string = "";
        }
        parcel.writeString(string);
        parcel.writeInt(this.A02 ? 1 : 0);
        C51T.A0F(parcel, this.A01);
    }
}
