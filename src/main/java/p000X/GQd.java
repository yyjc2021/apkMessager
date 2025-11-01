package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.model.folders.FolderCounts;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class GQd {
    public Context A00;
    public FbUserSession A01;
    public C101074nl A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2 */
    public static FetchThreadListResult A00(GQd gQd, EnumC28011By enumC28011By, ThreadKey threadKey) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadsCollection threadsCollectionBIz;
        boolean zBbt;
        FolderCounts folderCountsApG;
        ImmutableList immutableList;
        ?? A1T = AnonymousClass001.A1T(enumC28011By);
        Preconditions.checkArgument(A1T != AnonymousClass001.A1T(threadKey));
        C101074nl c101074nl = gQd.A02;
        try {
            if (threadKey != null) {
                C101104no c101104noA05 = C101074nl.A05(c101074nl);
                try {
                    C56B c56bA03 = C101074nl.A03(c101074nl, threadKey);
                    if (c56bA03 != null) {
                        ThreadsCollection threadsCollection = ThreadsCollection.A03;
                        C101094nn c101094nn = c56bA03.A06;
                        c101094nn.A01();
                        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) c56bA03.A05.A01);
                        c101094nn.A01();
                        threadsCollectionBIz = new ThreadsCollection(immutableListCopyOf, c56bA03.A02);
                        immutableList = immutableListCopyOf;
                    } else {
                        ThreadsCollection threadsCollection2 = ThreadsCollection.A03;
                        ImmutableList immutableListM410of = ImmutableList.m410of();
                        threadsCollectionBIz = new ThreadsCollection(immutableListM410of, false);
                        immutableList = immutableListM410of;
                    }
                    if (c101104noA05 != null) {
                        c101104noA05.close();
                    }
                    zBbt = c101074nl.A0f(threadKey);
                    A1T = immutableList;
                } catch (Throwable th) {
                    if (c101104noA05 == null) {
                        throw th;
                    }
                    c101104noA05.close();
                    throw th;
                }
            } else {
                Preconditions.checkNotNull(enumC28011By);
                threadsCollectionBIz = c101074nl.BIz(enumC28011By);
                Preconditions.checkNotNull(enumC28011By);
                zBbt = c101074nl.Bbt(enumC28011By);
                A1T = A1T;
            }
            DataFetchDisposition dataFetchDisposition = zBbt ? DataFetchDisposition.A0D : DataFetchDisposition.A0C;
            if (threadKey != null) {
                C101104no c101104noA052 = C101074nl.A05(c101074nl);
                try {
                    C56B c56bA032 = C101074nl.A03(c101074nl, threadKey);
                    if (c56bA032 != null) {
                        c56bA032.A06.A01();
                        folderCountsApG = c56bA032.A01;
                    } else {
                        folderCountsApG = FolderCounts.A03;
                    }
                    if (c101104noA052 != null) {
                        c101104noA052.close();
                    }
                } catch (Throwable th2) {
                    if (c101104noA052 == null) {
                        throw th2;
                    }
                    c101104noA052.close();
                    throw th2;
                }
            } else {
                Preconditions.checkNotNull(enumC28011By);
                folderCountsApG = c101074nl.ApG(enumC28011By);
            }
            C1OK c1ok = new C1OK();
            c1ok.A02 = dataFetchDisposition;
            c1ok.A07 = threadsCollectionBIz;
            c1ok.A03 = folderCountsApG;
            c1ok.A05 = threadKey;
            c1ok.A04 = enumC28011By;
            return new FetchThreadListResult(c1ok);
        } catch (Throwable th3) {
            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(A1T, th3);
            throw A1T;
        }
    }

    public static FetchThreadResult A01(GQd gQd, ThreadSummary threadSummary) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (threadSummary == null) {
            return FetchThreadResult.A0C;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator<ThreadParticipant> it = C2P5.A04(threadSummary).iterator();
        while (it.hasNext()) {
            User userA00 = ((C48332Ba) C1C7.A04(gQd.A01, 65744)).A00(C2NN.A00(AbstractC93734aB.A0j(it)));
            if (userA00 != null) {
                builder.add((Object) userA00);
            }
        }
        C101074nl c101074nl = gQd.A02;
        ThreadKey threadKey = threadSummary.A0i;
        MessagesCollection messagesCollectionBJ1 = c101074nl.BJ1(threadKey);
        DataFetchDisposition dataFetchDisposition = gQd.A02.Bbv(threadKey, messagesCollectionBJ1 == null ? 0 : messagesCollectionBJ1.A01.size()) ? DataFetchDisposition.A0D : DataFetchDisposition.A0C;
        FetchThreadResult fetchThreadResult = FetchThreadResult.A0C;
        C113095Sc c113095Sc = new C113095Sc();
        if (messagesCollectionBJ1 != null) {
            c113095Sc.A02 = messagesCollectionBJ1;
        }
        c113095Sc.A01 = dataFetchDisposition;
        c113095Sc.A04 = threadSummary;
        c113095Sc.A06 = builder.build();
        c113095Sc.A00 = -1L;
        return c113095Sc.A00();
    }

    public static boolean A02(EnumC28211Dd enumC28211Dd, GQd gQd, ThreadSummary threadSummary, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (threadSummary != null) {
            int iOrdinal = enumC28211Dd.ordinal();
            if (iOrdinal == 3) {
                MessagesCollection messagesCollectionBJ1 = gQd.A02.BJ1(threadSummary.A0i);
                if (messagesCollectionBJ1 != null && (messagesCollectionBJ1.A02 || i <= messagesCollectionBJ1.A01.size())) {
                    return true;
                }
            } else if (iOrdinal == 0 || iOrdinal == 2) {
                return gQd.A02.Bbv(threadSummary.A0i, i);
            }
        }
        return false;
    }

    public Message A03(ThreadKey threadKey, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (threadKey == null || str == null) {
            return null;
        }
        C101074nl c101074nl = this.A02;
        C101104no c101104noA05 = C101074nl.A05(c101074nl);
        try {
            Message messageA01 = c101074nl.A0A.A01(threadKey, str);
            if (c101104noA05 == null) {
                return messageA01;
            }
            c101104noA05.close();
            return messageA01;
        } catch (Throwable th) {
            if (c101104noA05 != null) {
                try {
                    c101104noA05.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public ThreadSummary A04(ThreadCriteria threadCriteria) {
        ThreadKey threadKeyA00 = threadCriteria.A00();
        if (threadKeyA00 != null) {
            return this.A02.BJ9(threadKeyA00);
        }
        throw AnonymousClass001.A0L("No threadkey specified.");
    }

    public FetchThreadResult A05(C1NL c1nl) {
        Bundle bundle = c1nl.A00;
        FetchThreadParams fetchThreadParams = (FetchThreadParams) bundle.getParcelable("fetchThreadParams");
        if (fetchThreadParams == null) {
            return null;
        }
        ThreadCriteria threadCriteria = fetchThreadParams.A05;
        ThreadSummary threadSummaryA04 = A04(threadCriteria);
        ThreadKey threadKey = threadSummaryA04 != null ? threadSummaryA04.A0i : null;
        FbUserSession fbUserSession = this.A01;
        EnumC28211Dd enumC28211Dd = fetchThreadParams.A03;
        EnumC28211Dd enumC28211Dd2 = enumC28211Dd;
        EnumC28211Dd enumC28211Dd3 = fetchThreadParams.A04;
        ImmutableList immutableList = fetchThreadParams.A06;
        int i = fetchThreadParams.A01;
        boolean z = fetchThreadParams.A0A;
        boolean z2 = fetchThreadParams.A08;
        boolean z3 = fetchThreadParams.A07;
        boolean z4 = fetchThreadParams.A00;
        boolean z5 = fetchThreadParams.A09;
        long j = fetchThreadParams.A02;
        EnumC28211Dd enumC28211Dd4 = ((C56532fv) C1C7.A04(fbUserSession, 16823)).A01(enumC28211Dd, threadKey).A00;
        if (enumC28211Dd4 != enumC28211Dd) {
            Preconditions.checkNotNull(enumC28211Dd4);
            enumC28211Dd2 = enumC28211Dd4;
            enumC28211Dd3 = enumC28211Dd;
        }
        FetchThreadParams fetchThreadParams2 = new FetchThreadParams(enumC28211Dd2, enumC28211Dd3, threadCriteria, immutableList, i, j, z3, z2, z4, z5, z);
        bundle.putParcelable("fetchThreadParams", fetchThreadParams2);
        if (A02(fetchThreadParams2.A03, this, threadSummaryA04, fetchThreadParams2.A01)) {
            return A01(this, threadSummaryA04);
        }
        return null;
    }
}
