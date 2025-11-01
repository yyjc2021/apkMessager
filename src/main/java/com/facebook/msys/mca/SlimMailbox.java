package com.facebook.msys.mca;

import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.Database;
import com.facebook.msys.mci.NotificationCenter;
import com.facebook.simplejni.NativeHolder;
import java.util.Map;
import java.util.concurrent.Executor;
import p000X.C1TH;
import p000X.C41651s1;
import p000X.C5UI;
import p000X.InterfaceC75893dr;
import p000X.InterfaceC872544b;

/* loaded from: classes2.dex */
public class SlimMailbox implements InterfaceC872544b {
    public static final SlimMailbox $redex_init_class = null;
    public final AccountSession mAccountSession;
    public final Executor mCallbackExecutor;
    public final NativeHolder mNativeHolder;
    public NotificationCenter mNotificationCenter;
    public InterfaceC75893dr mNotificationCenterCallbackManager;
    public C41651s1 mSessionedNotificationCenterCallbackManager;

    static {
        C1TH.A00();
    }

    public SlimMailbox(AccountSession accountSession, NotificationCenter notificationCenter, String str, Executor executor) {
        this.mAccountSession = accountSession;
        this.mNotificationCenter = notificationCenter;
        this.mCallbackExecutor = executor;
        this.mNativeHolder = initNativeHolder(accountSession, notificationCenter, str);
    }

    private native NotificationCenter getNotificationCenterNative();

    private native NativeHolder initNativeHolder(AccountSession accountSession, NotificationCenter notificationCenter, String str);

    private native boolean nativeEquals(SlimMailbox slimMailbox);

    public native void deployEarlyDatabaseConnection(String str, String str2, Database.OpenCallback openCallback, Database.SchemaDeployer schemaDeployer, Database.SchemaDeployer schemaDeployer2, boolean z, Map map, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SlimMailbox) {
            return nativeEquals((SlimMailbox) obj);
        }
        return false;
    }

    public synchronized NotificationCenter getNotificationCenter() {
        NotificationCenter notificationCenterNative;
        notificationCenterNative = this.mNotificationCenter;
        if (notificationCenterNative == null) {
            notificationCenterNative = getNotificationCenterNative();
            this.mNotificationCenter = notificationCenterNative;
        }
        return notificationCenterNative;
    }

    public synchronized InterfaceC75893dr getNotificationCenterCallbackManager() {
        InterfaceC75893dr c5ui;
        c5ui = this.mNotificationCenterCallbackManager;
        if (c5ui == null) {
            c5ui = new C5UI(getNotificationCenter());
            this.mNotificationCenterCallbackManager = c5ui;
        }
        return c5ui;
    }

    @Override // p000X.InterfaceC872544b
    public synchronized C41651s1 getSessionedNotificationCenterCallbackManager() {
        C41651s1 c41651s1;
        c41651s1 = this.mSessionedNotificationCenterCallbackManager;
        if (c41651s1 == null) {
            c41651s1 = new C41651s1(this.mAccountSession.getSessionedNotificationCenter());
            this.mSessionedNotificationCenterCallbackManager = c41651s1;
        }
        return c41651s1;
    }

    public native int hashCode();
}
