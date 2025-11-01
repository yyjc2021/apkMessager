package com.facebook.messaging.notify;

import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class MessengerChatEncouragementNotification extends MessagingNotification {
    public static final Parcelable.Creator CREATOR = EIV.A00(71);
    public ThreadKey A00;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
