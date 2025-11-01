package com.facebook.messaging.afs.notify;

import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import p000X.HVy;

/* loaded from: classes7.dex */
public final class MessengerAFSCancelationIncompleteNotification extends MessagingNotification {
    public static final Parcelable.Creator CREATOR = new HVy(29);
    public ThreadKey A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
