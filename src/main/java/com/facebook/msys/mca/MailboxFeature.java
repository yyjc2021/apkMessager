package com.facebook.msys.mca;

import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.msys.util.NotificationScope;
import java.util.Map;
import p000X.AnonymousClass066;
import p000X.C0RU;
import p000X.C1TH;
import p000X.C4GJ;
import p000X.C4KV;
import p000X.InterfaceC872544b;
import p000X.InterfaceC90064Id;
import p000X.L7B;

/* loaded from: classes3.dex */
public abstract class MailboxFeature {
    public static final MailboxFeature $redex_init_class = null;
    public final C4KV mMailboxApiHandleMetaProvider;

    public interface DbConnectionResolutionCallback {
        Object run(Mailbox mailbox, SqliteHolder sqliteHolder);
    }

    static {
        C1TH.A00();
    }

    public MailboxFeature(C4KV c4kv) {
        this.mMailboxApiHandleMetaProvider = c4kv;
    }

    public static final Object getNonNullNotificationValue(L7B l7b, Map map, String str, int i) {
        Object objA00 = l7b.A00(i);
        Object obj = map.get(objA00);
        Object[] objArr = {objA00, str};
        if (obj != null) {
            return obj;
        }
        AnonymousClass066.A02(obj, "Failed to find required key '%s' in payload for notification '%s'. Make sure that your header annotations (MAILBOX_NOTIFICATION_CONTAINS_KEY or MAILBOX_NOTIFICATION_MAY_CONTAIN_KEY) match the behavior of your Mailbox API function.", objArr);
        throw C0RU.createAndThrow();
    }

    public static final NotificationScope listenForTaskCompletion(L7B l7b, MailboxFutureImpl mailboxFutureImpl, InterfaceC872544b interfaceC872544b) {
        NotificationScope notificationScopeA01 = interfaceC872544b.getSessionedNotificationCenterCallbackManager().A01(new InterfaceC90064Id() { // from class: X.5Ql
            public C112805Ql() {
            }

            @Override // p000X.InterfaceC90064Id
            public void CQS(Map map) {
                if (map != null) {
                    Object obj = map.get("MCATaskCompletionStateUserInfoKey");
                    if (obj != null) {
                        int iIntValue = ((Number) obj).intValue();
                        Integer num = (Integer) map.get("MCATaskCompletionErrorCodeUserInfoKey");
                        String str = (String) map.get("MCATaskCompletionErrorTitleUserInfoKey");
                        MailboxFutureImpl mailboxFutureImpl2 = mailboxFutureImpl;
                        C5RU c5ru = new C5RU();
                        c5ru.A00 = iIntValue;
                        c5ru.A01 = num;
                        c5ru.A02 = str;
                        mailboxFutureImpl2.setResult(c5ru);
                        return;
                    }
                    AnonymousClass066.A00(obj);
                } else {
                    AnonymousClass066.A00(map);
                }
                throw C0RU.createAndThrow();
            }
        }, "MCATaskCompletionNotification", 1);
        mailboxFutureImpl.setNotification("MCATaskCompletionNotification", notificationScopeA01);
        return notificationScopeA01;
    }

    public static final native void safeDispatchToDbConnectionAndResolve(Mailbox mailbox, MailboxFutureImpl mailboxFutureImpl, Object obj, int i, int i2, NotificationScope notificationScope, PrivacyContext privacyContext, String str, String str2, DbConnectionResolutionCallback dbConnectionResolutionCallback);

    public static final void safeDispatchToDbConnectionAndResolve(Mailbox mailbox, MailboxFutureImpl mailboxFutureImpl, Object obj, int i, int i2, String str, String str2, DbConnectionResolutionCallback dbConnectionResolutionCallback) {
        safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, obj, i, i2, null, null, str, str2, dbConnectionResolutionCallback);
    }

    public final C4GJ getMailboxProvider() {
        C4KV c4kv = this.mMailboxApiHandleMetaProvider;
        if (c4kv instanceof C4GJ) {
            return (C4GJ) c4kv;
        }
        return null;
    }
}
