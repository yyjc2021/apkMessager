package com.facebook.messaging.notify;

import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class MessengerAFSMultipleSubscriptionVariablePricingNotification extends MessagingNotification {
    public static final Parcelable.Creator CREATOR = EIV.A00(66);
    public ThreadKey A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
