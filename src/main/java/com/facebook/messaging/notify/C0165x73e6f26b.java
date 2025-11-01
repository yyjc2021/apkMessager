package com.facebook.messaging.notify;

import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import p000X.EIV;

/* renamed from: com.facebook.messaging.notify.MessengerAFSUnlinkingDeferredDowngradeNextBillingCycleNotification */
/* loaded from: classes7.dex */
public final class C0165x73e6f26b extends MessagingNotification {
    public static final Parcelable.Creator CREATOR = EIV.A00(68);
    public ThreadKey A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
