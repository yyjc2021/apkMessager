package com.facebook.messenger.notification.engine;

import com.facebook.simplejni.NativeHolder;
import p000X.C157457a4;
import p000X.C94604bk;

/* loaded from: classes4.dex */
public final class MSGNotificationEngineUnreadMessage {
    public static final C157457a4 Companion = new C157457a4();
    public NativeHolder mNativeHolder;

    static {
        C94604bk.A00();
    }

    public MSGNotificationEngineUnreadMessage(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    public static final native NativeHolder initNativeHolder(long j, String str, Long l, String str2, String str3, String str4);

    public final native String getMessageId();

    public final native String getPreviewUrl();

    public final native Long getSenderId();

    public final native String getSenderName();

    public final native String getText();

    public final native long getTimestampMs();
}
