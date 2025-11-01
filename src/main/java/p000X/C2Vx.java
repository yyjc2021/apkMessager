package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.SessionedNotificationCenter;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.2Vx */
/* loaded from: classes2.dex */
public final class C2Vx {
    public boolean A00;
    public final Map A01 = new ConcurrentHashMap();
    public final C52612Vy A02;

    public C2Vx(C4GJ c4gj) {
        this.A02 = new C52612Vy(c4gj);
    }

    public C2YX A00(int i) {
        Map map = this.A01;
        Integer numValueOf = Integer.valueOf(i);
        if (!map.containsKey(numValueOf)) {
            map.put(numValueOf, new C2YX());
        }
        return (C2YX) map.get(numValueOf);
    }

    public synchronized void A01(InterfaceC76403fG interfaceC76403fG, AccountSession accountSession) {
        if (!this.A00) {
            this.A00 = true;
            SessionedNotificationCenter sessionedNotificationCenter = accountSession.getSessionedNotificationCenter();
            Preconditions.checkNotNull(sessionedNotificationCenter);
            sessionedNotificationCenter.addObserver(new C4BH(interfaceC76403fG, this.A01) { // from class: X.2W0
                public final InterfaceC76403fG A00;
                public final Map A01;

                public C2W0(InterfaceC76403fG interfaceC76403fG2, Map map) {
                    this.A01 = map;
                    this.A00 = interfaceC76403fG2;
                }

                @Override // com.facebook.msys.mci.NotificationCenterInternal.NotificationCallbackInternal
                public void onNewNotification(String str, InterfaceC89124Do interfaceC89124Do, Map map) {
                    Object obj;
                    C2YX c2yx;
                    HashSet hashSetA0y;
                    if (map != null) {
                        Number number = (Number) map.get("MSCStatusUpdateDatabaseIdUserInfoKey");
                        Number number2 = (Number) map.get("MSCStatusUpdateSyncStatusUserInfoKey");
                        Object obj2 = map.get("MSCStatusUpdateSyncTimestampMSUserInfoKey");
                        Number number3 = (Number) map.get("MSCStatusUpdatePagingProgressCompleteUserInfoKey");
                        Number number4 = (Number) map.get("MSCSyncStatusUpdatePagingProgressTotalUserInfoKey");
                        if (number == null) {
                            Preconditions.checkNotNull(number);
                        } else if (number2 == null) {
                            Preconditions.checkNotNull(number2);
                        } else if (obj2 == null) {
                            Preconditions.checkNotNull(obj2);
                        } else if (number3 == null) {
                            Preconditions.checkNotNull(number3);
                        } else {
                            if (number4 != null) {
                                Map map2 = this.A01;
                                synchronized (map2) {
                                    if (!map2.containsKey(number)) {
                                        map2.put(number, new C2YX());
                                    }
                                    obj = map2.get(number);
                                    c2yx = (C2YX) obj;
                                    if (c2yx == null) {
                                        Preconditions.checkNotNull(c2yx);
                                        throw C0RU.createAndThrow();
                                    }
                                }
                                int iIntValue = number2.intValue();
                                synchronized (obj) {
                                    c2yx.A02 = iIntValue;
                                }
                                if (iIntValue == 1) {
                                    synchronized (obj) {
                                    }
                                    this.A00.CZ4(number.intValue(), true);
                                    return;
                                }
                                if (iIntValue != 2) {
                                    if (iIntValue == 4) {
                                        synchronized (obj) {
                                        }
                                        this.A00.CZ4(number.intValue(), false);
                                        return;
                                    }
                                    return;
                                }
                                int iIntValue2 = number3.intValue();
                                int iIntValue3 = number4.intValue();
                                synchronized (obj) {
                                    c2yx.A05 = true;
                                    c2yx.A03 = false;
                                    System.currentTimeMillis();
                                    c2yx.A00 = iIntValue2;
                                    c2yx.A01 = iIntValue3;
                                    Set set = c2yx.A06;
                                    if (set.isEmpty()) {
                                        hashSetA0y = null;
                                    } else {
                                        hashSetA0y = C18N.A0y(set);
                                        set.clear();
                                    }
                                }
                                if (hashSetA0y != null) {
                                    Iterator it = hashSetA0y.iterator();
                                    while (it.hasNext()) {
                                        ((AbstractC879847y) ((C47762Mnm) it.next()).A00).A0U(C0Es.A00);
                                    }
                                }
                                this.A00.CZ3(number.intValue());
                                return;
                            }
                            Preconditions.checkNotNull(number4);
                        }
                        throw C0RU.createAndThrow();
                    }
                }
            }, "MCDSyncStatusUpdateNotification", 2, null);
            sessionedNotificationCenter.addObserver(new C4BH(interfaceC76403fG2) { // from class: X.2W1
                public final InterfaceC76403fG A00;

                public C2W1(InterfaceC76403fG interfaceC76403fG2) {
                    this.A00 = interfaceC76403fG2;
                }

                @Override // com.facebook.msys.mci.NotificationCenterInternal.NotificationCallbackInternal
                public void onNewNotification(String str, InterfaceC89124Do interfaceC89124Do, Map map) {
                    this.A00.BnB();
                }
            }, "MEMOfflineHandlingCompletionNotification", 1, null);
            sessionedNotificationCenter.addObserver(new C4BH(interfaceC76403fG2) { // from class: X.2W2
                public final InterfaceC76403fG A00;

                public C2W2(InterfaceC76403fG interfaceC76403fG2) {
                    this.A00 = interfaceC76403fG2;
                }

                @Override // com.facebook.msys.mci.NotificationCenterInternal.NotificationCallbackInternal
                public void onNewNotification(String str, InterfaceC89124Do interfaceC89124Do, Map map) {
                    InterfaceC76403fG interfaceC76403fG2 = this.A00;
                    if (map != null) {
                        interfaceC76403fG2.BnA(((Number) (map.containsKey("totalCount") ? map.get("totalCount") : 0L)).longValue(), ((Number) (map.containsKey("messageCount") ? map.get("messageCount") : 0L)).longValue(), ((Number) (map.containsKey("receiptCount") ? map.get("receiptCount") : 0L)).longValue(), ((Number) (map.containsKey("notificationCount") ? map.get("notificationCount") : 0L)).longValue());
                    }
                }
            }, "MEMOfflineHandlingPreviewNotification", 1, null);
            C52612Vy c52612Vy = this.A02;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52612Vy.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C62912sz(c52612Vy, mailboxFutureImplA04, 16), false);
            mailboxFutureImplA04.addResultCallback(new C56234Ryi(this, interfaceC76403fG2, 15));
        }
    }
}
