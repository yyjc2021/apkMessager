package com.facebook.messaging.sharedalbum.notifications;

import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class MessengerSharedAlbumNotification extends MessagingNotification implements Parcelable {
    public ThreadKey A00;
    public PushProperty A01;

    public static void A01(ThreadKey threadKey, MessengerSharedAlbumNotification messengerSharedAlbumNotification, PushProperty pushProperty) {
        messengerSharedAlbumNotification.A00 = threadKey;
        messengerSharedAlbumNotification.A01 = pushProperty;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
