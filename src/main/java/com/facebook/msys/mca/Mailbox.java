package com.facebook.msys.mca;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.Database;
import com.facebook.msys.mci.NotificationCenter;
import com.facebook.msys.mcs.SyncHandler;
import com.facebook.msys.util.NotificationScope;
import com.facebook.simplejni.NativeHolder;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p000X.AbstractC89974Hq;
import p000X.AbstractRunnableC50869Og6;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C18P;
import p000X.C1TH;
import p000X.C41651s1;
import p000X.C4AO;
import p000X.C4BH;
import p000X.C62232rt;
import p000X.C62412sB;
import p000X.InterfaceC76223ei;
import p000X.InterfaceC872544b;
import p000X.InterfaceC90064Id;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes2.dex */
public class Mailbox implements InterfaceC872544b {
    public static final Mailbox $redex_init_class = null;
    public Database mDatabase;
    public final boolean mIsAsapModeEnabled;
    public final NativeHolder mNativeHolder;
    public final SlimMailbox mSlimMailbox;
    public final Set mStoredProcedureChangedListeners = Collections.newSetFromMap(new ConcurrentHashMap());
    public final C4BH mDbCommitCallback = new C62412sB(this, 7);
    public final C4BH mDbCommitV2Callback = new C62412sB(this, 8);
    public InterfaceExecutorC879147r mSynchronousMailboxApiHandleProvider = null;

    static {
        C1TH.A00();
    }

    public Mailbox(SlimMailbox slimMailbox, boolean z, MailboxConfig mailboxConfig) {
        this.mIsAsapModeEnabled = z;
        this.mSlimMailbox = slimMailbox;
        this.mNativeHolder = initNativeHolder(mailboxConfig);
        if (this.mDatabase == null) {
            throw AnonymousClass001.A0R("mDatabase must be initialized in native initNativeHolder() method");
        }
        getAccountSession().getSessionedNotificationCenter().addObserver(this.mDbCommitCallback, "MCIDatabaseCommitNotificationV1", 1, null);
        getAccountSession().getSessionedNotificationCenter().addObserver(this.mDbCommitV2Callback, "MCIDatabaseCommitNotificationV2", 6, null);
    }

    public static native boolean deleteDatabaseFilesNative(String str, String str2, int i);

    private void disableStoredProcedureChangedListeners() {
        this.mStoredProcedureChangedListeners.clear();
        getAccountSession().getSessionedNotificationCenter().removeObserver(this.mDbCommitCallback, "MCIDatabaseCommitNotificationV1", null);
        getAccountSession().getSessionedNotificationCenter().removeObserver(this.mDbCommitV2Callback, "MCIDatabaseCommitNotificationV2", null);
    }

    private native void enableTaskProcessingForNonCriticalTasksNative();

    private NotificationScope getFutureSessionedNotificationScope(final MailboxFutureImpl mailboxFutureImpl, String str, int i) {
        NotificationScope notificationScopeA00 = ((C41651s1) getAccountSession().getNotificationCenterCallbackManager()).A00(new InterfaceC90064Id() { // from class: X.3Sv
            @Override // p000X.InterfaceC90064Id
            public void CQS(Map map) {
                mailboxFutureImpl.setResult(null);
            }
        }, str);
        mailboxFutureImpl.setNotification(str, notificationScopeA00);
        return notificationScopeA00;
    }

    private native int getStateNative();

    private native SyncHandler getSyncHandlerNative();

    private InterfaceExecutorC879147r getSynchronousMailboxApiHandleProvider() {
        InterfaceExecutorC879147r interfaceExecutorC879147r = this.mSynchronousMailboxApiHandleProvider;
        if (interfaceExecutorC879147r != null) {
            return interfaceExecutorC879147r;
        }
        InterfaceExecutorC879147r interfaceExecutorC879147r2 = new AbstractC89974Hq() { // from class: X.34S
            @Override // p000X.C4GJ
            public boolean A05() {
                return this.A00.isValid();
            }

            @Override // p000X.C4GJ
            public boolean A08(MailboxCallback mailboxCallback) {
                mailboxCallback.onCompletion(this.A00);
                return true;
            }

            @Override // p000X.C4GJ
            public boolean A09(MailboxCallback mailboxCallback) {
                mailboxCallback.onCompletion(this.A00);
                return true;
            }
        }.A00;
        this.mSynchronousMailboxApiHandleProvider = interfaceExecutorC879147r2;
        return interfaceExecutorC879147r2;
    }

    private native NativeHolder initNativeHolder(MailboxConfig mailboxConfig);

    private native void invalidateNative_TestOnly();

    private native boolean isValidNative();

    public native void logoutAndDeleteNative(NotificationScope notificationScope);

    public native void logoutAndEncryptNative(NotificationScope notificationScope);

    public native void pauseSendSyncRequestsNative(NotificationScope notificationScope);

    public native void resumeSendSyncRequestsNative(NotificationScope notificationScope);

    public native void scheduleTaskProcessingIfNeededNative();

    public native void setStateNative(int i);

    public native void shutdownAndDeleteNative(NotificationScope notificationScope);

    public native void shutdownAndEncryptNative(NotificationScope notificationScope);

    public native void shutdownNative(NotificationScope notificationScope);

    public native void startAllDelayedSyncGroupsNative();

    private native void startDelayedSyncGroupsNative(List list);

    public void addStoredProcedureChangedListener(InterfaceC76223ei interfaceC76223ei) {
        if (this.mStoredProcedureChangedListeners.add(interfaceC76223ei)) {
            return;
        }
        C18960nH.A0P("Mailbox", "StoredProcedureChangedListener %s was already registered, when going to add it", interfaceC76223ei);
    }

    public void enableTaskProcessingForNonCriticalTasks() {
        enableTaskProcessingForNonCriticalTasksNative();
    }

    public synchronized AccountSession getAccountSession() {
        return this.mSlimMailbox.mAccountSession;
    }

    public NotificationCenter getNotificationCenter() {
        SlimMailbox slimMailbox;
        synchronized (this) {
            slimMailbox = this.mSlimMailbox;
        }
        return slimMailbox.getNotificationCenter();
    }

    @Override // p000X.InterfaceC872544b
    public C41651s1 getSessionedNotificationCenterCallbackManager() {
        return (C41651s1) getAccountSession().getNotificationCenterCallbackManager();
    }

    public SyncHandler getSyncHandler() {
        return getSyncHandlerNative();
    }

    public boolean isValid() {
        return isValidNative();
    }

    /* renamed from: lambda$logoutAndDelete$0$com-facebook-msys-mca-Mailbox */
    public /* synthetic */ void m556lambda$logoutAndDelete$0$comfacebookmsysmcaMailbox(Void r1) {
        disableStoredProcedureChangedListeners();
    }

    /* renamed from: lambda$logoutAndEncrypt$1$com-facebook-msys-mca-Mailbox */
    public /* synthetic */ void m557lambda$logoutAndEncrypt$1$comfacebookmsysmcaMailbox(Void r1) {
        disableStoredProcedureChangedListeners();
    }

    /* renamed from: lambda$shutdown$2$com-facebook-msys-mca-Mailbox */
    public /* synthetic */ void m558lambda$shutdown$2$comfacebookmsysmcaMailbox(Void r1) {
        disableStoredProcedureChangedListeners();
    }

    /* renamed from: lambda$shutdownAndDelete$3$com-facebook-msys-mca-Mailbox */
    public /* synthetic */ void m559lambda$shutdownAndDelete$3$comfacebookmsysmcaMailbox(Void r1) {
        disableStoredProcedureChangedListeners();
    }

    /* renamed from: lambda$shutdownAndEncrypt$4$com-facebook-msys-mca-Mailbox */
    public /* synthetic */ void m560lambda$shutdownAndEncrypt$4$comfacebookmsysmcaMailbox(Void r1) {
        disableStoredProcedureChangedListeners();
    }

    public C4AO logoutAndDelete() {
        Thread thread = MailboxFutureImpl.UI_THREAD;
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(getSynchronousMailboxApiHandleProvider());
        final NotificationScope futureSessionedNotificationScope = getFutureSessionedNotificationScope(mailboxFutureImpl, "MCAMailboxDidShutdownNotification", 1);
        C18P.A1B(new AbstractRunnableC50869Og6() { // from class: X.34b
            public static final String __redex_internal_original_name = "Mailbox$7";

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("delete");
            }

            @Override // java.lang.Runnable
            public void run() {
                this.A00.logoutAndDeleteNative(futureSessionedNotificationScope);
            }
        });
        mailboxFutureImpl.addResultCallback(new C62232rt(this, 29));
        return mailboxFutureImpl;
    }

    public C4AO logoutAndEncrypt() {
        Thread thread = MailboxFutureImpl.UI_THREAD;
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(getSynchronousMailboxApiHandleProvider());
        final NotificationScope futureSessionedNotificationScope = getFutureSessionedNotificationScope(mailboxFutureImpl, "MCAMailboxDidShutdownNotification", 1);
        C18P.A1B(new AbstractRunnableC50869Og6() { // from class: X.34c
            public static final String __redex_internal_original_name = "Mailbox$8";

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("logoutAndEncrypt");
            }

            @Override // java.lang.Runnable
            public void run() {
                this.A00.logoutAndEncryptNative(futureSessionedNotificationScope);
            }
        });
        mailboxFutureImpl.addResultCallback(new C62232rt(this, 27));
        return mailboxFutureImpl;
    }

    public C4AO pauseSendSyncRequests() {
        Thread thread = MailboxFutureImpl.UI_THREAD;
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(getSynchronousMailboxApiHandleProvider());
        final NotificationScope futureSessionedNotificationScope = getFutureSessionedNotificationScope(mailboxFutureImpl, "MCAMailboxDidPauseSendSyncRequestsNotification", 1);
        C18P.A1B(new AbstractRunnableC50869Og6() { // from class: X.34Z
            public static final String __redex_internal_original_name = "Mailbox$15";

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("pauseSendSyncRequests");
            }

            @Override // java.lang.Runnable
            public void run() {
                this.A00.pauseSendSyncRequestsNative(futureSessionedNotificationScope);
            }
        });
        return mailboxFutureImpl;
    }

    public void removeStoredProcedureChangedListener(InterfaceC76223ei interfaceC76223ei) {
        this.mStoredProcedureChangedListeners.remove(interfaceC76223ei);
    }

    public C4AO resumeSendSyncRequests() {
        Thread thread = MailboxFutureImpl.UI_THREAD;
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(getSynchronousMailboxApiHandleProvider());
        final NotificationScope futureSessionedNotificationScope = getFutureSessionedNotificationScope(mailboxFutureImpl, "MCAMailboxDidResumeSendSyncRequestsNotification", 1);
        C18P.A1B(new AbstractRunnableC50869Og6() { // from class: X.34a
            public static final String __redex_internal_original_name = "Mailbox$16";

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("resumeSendSyncRequests");
            }

            @Override // java.lang.Runnable
            public void run() {
                this.A00.resumeSendSyncRequestsNative(futureSessionedNotificationScope);
            }
        });
        return mailboxFutureImpl;
    }

    public C4AO shutdown() {
        Thread thread = MailboxFutureImpl.UI_THREAD;
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(getSynchronousMailboxApiHandleProvider());
        final NotificationScope futureSessionedNotificationScope = getFutureSessionedNotificationScope(mailboxFutureImpl, "MCAMailboxDidShutdownNotification", 1);
        C18P.A1B(new AbstractRunnableC50869Og6() { // from class: X.34d
            public static final String __redex_internal_original_name = "Mailbox$9";

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("shutdown");
            }

            @Override // java.lang.Runnable
            public void run() {
                this.A00.shutdownNative(futureSessionedNotificationScope);
            }
        });
        mailboxFutureImpl.addResultCallback(new C62232rt(this, 25));
        return mailboxFutureImpl;
    }

    public C4AO shutdownAndDelete() {
        Thread thread = MailboxFutureImpl.UI_THREAD;
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(getSynchronousMailboxApiHandleProvider());
        final NotificationScope futureSessionedNotificationScope = getFutureSessionedNotificationScope(mailboxFutureImpl, "MCAMailboxDidShutdownNotification", 1);
        C18P.A1B(new AbstractRunnableC50869Og6() { // from class: X.34X
            public static final String __redex_internal_original_name = "Mailbox$10";

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("shutdownAndDelete");
            }

            @Override // java.lang.Runnable
            public void run() {
                this.A00.shutdownAndDeleteNative(futureSessionedNotificationScope);
            }
        });
        mailboxFutureImpl.addResultCallback(new C62232rt(this, 28));
        return mailboxFutureImpl;
    }

    public C4AO shutdownAndEncrypt() {
        Thread thread = MailboxFutureImpl.UI_THREAD;
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(getSynchronousMailboxApiHandleProvider());
        final NotificationScope futureSessionedNotificationScope = getFutureSessionedNotificationScope(mailboxFutureImpl, "MCAMailboxDidShutdownNotification", 1);
        C18P.A1B(new AbstractRunnableC50869Og6() { // from class: X.34Y
            public static final String __redex_internal_original_name = "Mailbox$11";

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("shutdownAndEncrypt");
            }

            @Override // java.lang.Runnable
            public void run() {
                this.A00.shutdownAndEncryptNative(futureSessionedNotificationScope);
            }
        });
        mailboxFutureImpl.addResultCallback(new C62232rt(this, 26));
        return mailboxFutureImpl;
    }

    public native void trimMemory();

    public native void updateAppStateToBackground();

    public native void updateAppStateToForeground();
}
