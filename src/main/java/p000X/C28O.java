package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.folders.FolderCounts;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.msys.core.MsysFetchThreadListOperation;
import com.facebook.messaging.msys.core.MsysFetchThreadOperation;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.service.model.MarkThreadFields;

/* renamed from: X.28O */
/* loaded from: classes2.dex */
public final class C28O implements InterfaceC90534Kk, InterfaceC76373fA {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;
    public final /* synthetic */ C28P A03;

    public C28O(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = (C28P) C1C7.A01(null, null, fbUserSession, 65770);
        this.A02 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 16581);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 67236);
    }

    @Override // p000X.InterfaceC90534Kk
    public FolderCounts ApG(EnumC28011By enumC28011By) {
        FolderCounts folderCounts;
        MsysFetchThreadListOperation msysFetchThreadListOperationA00 = ((C30401Np) this.A01.A00.get()).A00(enumC28011By, EnumC28201Db.A02);
        if (msysFetchThreadListOperationA00 != null) {
            synchronized (msysFetchThreadListOperationA00) {
                FetchThreadListResult fetchThreadListResult = msysFetchThreadListOperationA00.A02;
                folderCounts = fetchThreadListResult != null ? fetchThreadListResult.A03 : FolderCounts.A03;
            }
            if (folderCounts != null) {
                return folderCounts;
            }
        }
        return FolderCounts.A03;
    }

    @Override // p000X.InterfaceC76373fA
    public Message Az9(ThreadKey threadKey, String str) {
        return this.A03.Az9(threadKey, str);
    }

    @Override // p000X.InterfaceC90534Kk
    public ThreadsCollection BIz(EnumC28011By enumC28011By) {
        ThreadsCollection threadsCollection;
        C24750yX.A0G(enumC28011By, 0);
        MsysFetchThreadListOperation msysFetchThreadListOperationA00 = ((C30401Np) this.A01.A00.get()).A00(enumC28011By, EnumC28201Db.A02);
        if (msysFetchThreadListOperationA00 != null) {
            synchronized (msysFetchThreadListOperationA00) {
                FetchThreadListResult fetchThreadListResult = msysFetchThreadListOperationA00.A02;
                threadsCollection = fetchThreadListResult != null ? fetchThreadListResult.A07 : ThreadsCollection.A03;
            }
            if (threadsCollection != null) {
                return threadsCollection;
            }
        }
        return ThreadsCollection.A03;
    }

    @Override // p000X.InterfaceC90534Kk
    public long BJ0(EnumC28011By enumC28011By) {
        MsysFetchThreadListOperation msysFetchThreadListOperationA00 = ((C30401Np) this.A01.A00.get()).A00(enumC28011By, EnumC28201Db.A02);
        if (msysFetchThreadListOperationA00 == null) {
            return 0L;
        }
        synchronized (msysFetchThreadListOperationA00) {
            FetchThreadListResult fetchThreadListResult = msysFetchThreadListOperationA00.A02;
            if (fetchThreadListResult == null) {
                return -1L;
            }
            return fetchThreadListResult.A00;
        }
    }

    @Override // p000X.InterfaceC76373fA
    public MessagesCollection BJ1(ThreadKey threadKey) {
        return this.A03.BJ1(threadKey);
    }

    @Override // p000X.InterfaceC76373fA
    public MessagesCollection BJ2(ThreadKey threadKey) {
        return null;
    }

    @Override // p000X.InterfaceC90534Kk
    public ThreadSummary BJ9(ThreadKey threadKey) {
        ThreadSummary threadSummary;
        ThreadSummary threadSummary2;
        FetchThreadResult fetchThreadResult;
        long j;
        long j2;
        ThreadSummary threadSummary3;
        C24750yX.A0G(threadKey, 0);
        if (threadKey.A1T() || ThreadKey.A0i(threadKey)) {
            C83313tf c83313tf = (C83313tf) this.A00.A00.get();
            synchronized (c83313tf) {
                C83323tg c83323tgA00 = C83313tf.A00(threadKey, c83313tf);
                if (c83323tgA00 != null) {
                    synchronized (c83323tgA00) {
                        C60P c60p = (C60P) c83323tgA00.A0Q.get();
                        threadSummary = c60p != null ? c60p.A02 : null;
                    }
                } else {
                    threadSummary = null;
                }
            }
            if (threadSummary == null) {
                MsysFetchThreadListOperation msysFetchThreadListOperationA00 = ((C30401Np) this.A01.A00.get()).A00(EnumC28011By.A0M, EnumC28201Db.A02);
                if (msysFetchThreadListOperationA00 == null) {
                    return null;
                }
                synchronized (msysFetchThreadListOperationA00) {
                    threadSummary2 = (ThreadSummary) msysFetchThreadListOperationA00.A06.get(threadKey);
                }
                return threadSummary2;
            }
        } else {
            C0M4 c0m4 = this.A01.A00;
            MsysFetchThreadOperation msysFetchThreadOperationA01 = ((C30401Np) c0m4.get()).A01(threadKey);
            threadSummary = null;
            if (msysFetchThreadOperationA01 != null) {
                synchronized (msysFetchThreadOperationA01) {
                    fetchThreadResult = msysFetchThreadOperationA01.A01;
                }
            } else {
                fetchThreadResult = null;
            }
            MsysFetchThreadListOperation msysFetchThreadListOperationA002 = ((C30401Np) c0m4.get()).A00(EnumC28011By.A0M, EnumC28201Db.A02);
            if (msysFetchThreadOperationA01 == null || fetchThreadResult == null) {
                j = -1;
            } else {
                synchronized (msysFetchThreadOperationA01) {
                    j = msysFetchThreadOperationA01.A00;
                }
            }
            if (msysFetchThreadListOperationA002 != null) {
                synchronized (msysFetchThreadListOperationA002) {
                    j2 = msysFetchThreadListOperationA002.A01;
                }
            } else {
                j2 = -1;
            }
            if (j == -1 && j2 == -1) {
                C18960nH.A0O("MsysThreadsCache", "getThreadSummaryByKey when thread/thread list is not loaded: %s", threadKey.A0z());
            } else if (j > j2) {
                if (msysFetchThreadOperationA01 != null && fetchThreadResult != null) {
                    return fetchThreadResult.A05;
                }
            } else if (msysFetchThreadListOperationA002 != null) {
                synchronized (msysFetchThreadListOperationA002) {
                    threadSummary3 = (ThreadSummary) msysFetchThreadListOperationA002.A06.get(threadKey);
                }
                return threadSummary3;
            }
        }
        return threadSummary;
    }

    @Override // p000X.InterfaceC76373fA
    public boolean BZE(Message message) {
        this.A03.BZE(message);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC90534Kk
    public boolean Bbs(EnumC28011By enumC28011By) {
        boolean z;
        MsysFetchThreadListOperation msysFetchThreadListOperationA00 = ((C30401Np) this.A01.A00.get()).A00(enumC28011By, EnumC28201Db.A02);
        if (msysFetchThreadListOperationA00 != null) {
            synchronized (msysFetchThreadListOperationA00) {
                z = msysFetchThreadListOperationA00.A02 != null;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC90534Kk
    public boolean Bbt(EnumC28011By enumC28011By) {
        boolean z;
        MsysFetchThreadListOperation msysFetchThreadListOperationA00 = ((C30401Np) this.A01.A00.get()).A00(enumC28011By, EnumC28201Db.A02);
        if (msysFetchThreadListOperationA00 != null) {
            synchronized (msysFetchThreadListOperationA00) {
                z = msysFetchThreadListOperationA00.A02 != null;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC90534Kk
    public boolean Bbv(ThreadKey threadKey, int i) {
        C24750yX.A0G(threadKey, 0);
        return BJ9(threadKey) != null;
    }

    @Override // p000X.InterfaceC90534Kk
    public void Bla(MarkThreadFields markThreadFields) {
    }
}
