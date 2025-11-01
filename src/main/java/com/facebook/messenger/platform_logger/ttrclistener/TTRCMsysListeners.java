package com.facebook.messenger.platform_logger.ttrclistener;

import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.NotificationCenter;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.simplejni.NativeHolder;
import java.util.ArrayList;
import p000X.C32491a7;
import p000X.C32621aL;

/* loaded from: classes2.dex */
public final class TTRCMsysListeners {
    public static final C32491a7 Companion = new C32491a7();
    public NativeHolder mNativeHolder;

    public TTRCMsysListeners() {
        C32621aL.A00();
    }

    public static final native void disableTTRCMsysQueryTrackerNative(int i);

    public static final native void enableTTRCMsysQueryTrackerNative(int i);

    public static final native NativeHolder initNativeHolder(ArrayList arrayList);

    public static final native void loadInitialSyncStates(SqliteHolder sqliteHolder);

    public static final native void registerNotificationCenter(NotificationCenter notificationCenter, AccountSession accountSession, boolean z, boolean z2, boolean z3, long j, boolean z4, boolean z5, boolean z6);

    public static final native void syncGroupStateListenForCompletion(int[] iArr, int i, NotificationCenter notificationCenter);
}
