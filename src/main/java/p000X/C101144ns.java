package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.folders.FolderCounts;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.GroupPollingInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MontageThreadPreview;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadUpdate;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.service.model.DeleteMessagesResult;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Map;

/* renamed from: X.4ns */
/* loaded from: classes4.dex */
public final class C101144ns implements CallerContextable {
    public static final String __redex_internal_original_name = "CacheInsertThreadsHandler";
    public final FbUserSession A00;
    public final C101074nl A03;
    public final C0M4 A04 = new C271918d(67925);
    public final C1OF A02 = (C1OF) C272118f.A01(16587);
    public final C2A7 A05 = (C2A7) C272118f.A01(16759);
    public final C0M4 A01 = new C271818c(32914);

    public C101144ns(FbUserSession fbUserSession, C101074nl c101074nl) {
        this.A03 = c101074nl;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.facebook.user.model.User] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.facebook.user.model.User] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.4nq] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.4nq] */
    public void A00(Attachment attachment, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ?? A0Y;
        ThreadKey threadKey;
        MessagesCollection messagesCollectionBJ2;
        int iIndexOf;
        ThreadKey threadKey2;
        MessagesCollection messagesCollectionBJ1;
        int iIndexOf2;
        C101074nl c101074nl = this.A03;
        C101094nn c101094nn = c101074nl.A0E;
        C101104no c101104noA00 = c101094nn.A00();
        try {
            try {
                ?? r5 = c101074nl.A0A;
                Message messageA02 = r5.A02(str);
                if (messageA02 != null && (threadKey2 = messageA02.A0V) != null && (messagesCollectionBJ1 = c101074nl.BJ1(threadKey2)) != null && (iIndexOf2 = messagesCollectionBJ1.A01.indexOf(messageA02)) != -1) {
                    C5QF c5qf = new C5QF(messageA02);
                    c5qf.A0F(ImmutableList.m411of((Object) attachment));
                    MessagesCollection messagesCollectionA06 = C101074nl.A06(AbstractC93734aB.A0g(c5qf), messagesCollectionBJ1, iIndexOf2);
                    A0Y = C18P.A0Y();
                    r5.A06(messagesCollectionA06, A0Y, false, false);
                }
                if (c101104noA00 != null) {
                    c101104noA00.close();
                }
                C101104no c101104noA002 = c101094nn.A00();
                try {
                    ?? r52 = c101074nl.A0B;
                    Message messageA022 = r52.A02(str);
                    if (messageA022 != null && (threadKey = messageA022.A0V) != null && (messagesCollectionBJ2 = c101074nl.BJ2(threadKey)) != null && (iIndexOf = messagesCollectionBJ2.A01.indexOf(messageA022)) != -1) {
                        C5QF c5qf2 = new C5QF(messageA022);
                        c5qf2.A0F(ImmutableList.m411of((Object) attachment));
                        MessagesCollection messagesCollectionA062 = C101074nl.A06(AbstractC93734aB.A0g(c5qf2), messagesCollectionBJ2, iIndexOf);
                        A0Y = C18P.A0Y();
                        r52.A06(messagesCollectionA062, A0Y, false, false);
                    }
                    if (c101104noA002 != null) {
                        c101104noA002.close();
                    }
                } catch (Throwable th) {
                    if (c101104noA002 == null) {
                        throw th;
                    }
                    c101104noA002.close();
                    throw th;
                }
            } catch (Throwable th2) {
                if (c101104noA00 == null) {
                    throw th2;
                }
                c101104noA00.close();
                throw th2;
            }
        } catch (Throwable th3) {
            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(A0Y, th3);
            throw A0Y;
        }
    }

    public void A01(EnumC28011By enumC28011By) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101074nl c101074nl = this.A03;
        C101104no c101104noA05 = C101074nl.A05(c101074nl);
        try {
            C56B c56bA01 = C101074nl.A01(c101074nl, enumC28011By);
            if (c56bA01 != null) {
                c56bA01.A06.A01();
                c56bA01.A04 = false;
                C101084nm c101084nm = c101074nl.A0F;
                EnumC28011By enumC28011By2 = c56bA01.A07;
                synchronized (c101084nm) {
                    if (enumC28011By2 != null) {
                        if (AbstractC93764aE.A1F() && enumC28011By2 == EnumC28011By.A0M && AbstractC93764aE.A1E()) {
                            C101084nm.A04(C101084nm.A01(null, c101084nm, null, "markThreadListStaleForFolderInCache", enumC28011By2.toString()), c101084nm);
                        }
                    }
                }
            }
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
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

    public void A02(EnumC28011By enumC28011By, DeleteMessagesResult deleteMessagesResult) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadKey threadKey = deleteMessagesResult.A00;
        if (threadKey != null) {
            C101074nl c101074nl = this.A03;
            c101074nl.BJ1(threadKey);
            ImmutableSet immutableSet = deleteMessagesResult.A03;
            C1OF c1of = this.A02;
            ImmutableSet immutableSet2 = deleteMessagesResult.A04;
            Intent intentA08 = AnonymousClass001.A08("MEDIA_UPLOAD_CACHE_PURGE");
            intentA08.putStringArrayListExtra("media_fbids", AnonymousClass001.A0v(immutableSet2));
            C1OF.A02(intentA08, c1of);
            C101104no c101104noA05 = C101074nl.A05(c101074nl);
            try {
                C101074nl.A0F(c101074nl.A0A, c101074nl, c101074nl.BJ1(threadKey), threadKey, immutableSet);
                C101074nl.A0F(c101074nl.A0B, c101074nl, c101074nl.BJ2(threadKey), threadKey, immutableSet);
                if (c101104noA05 != null) {
                    c101104noA05.close();
                }
                if (deleteMessagesResult.A05) {
                    A03(enumC28011By, ImmutableList.m411of((Object) threadKey));
                    return;
                }
                ThreadSummary threadSummary = deleteMessagesResult.A01;
                if (threadSummary != null) {
                    c101074nl.A0c(threadSummary);
                }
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
    }

    public void A03(EnumC28011By enumC28011By, ImmutableList immutableList) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.A03.A0Y(enumC28011By, immutableList);
        if (immutableList.isEmpty()) {
            return;
        }
        this.A02.A0B(this.A00, immutableList, __redex_internal_original_name);
    }

    public void A04(ThreadKey threadKey) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101074nl c101074nl = this.A03;
        if (threadKey != null) {
            C101074nl.A0N(c101074nl, threadKey);
            C101104no c101104noA05 = C101074nl.A05(c101074nl);
            try {
                C101074nl.A0O(c101074nl, threadKey);
                C0SJ c0sj = c101074nl.A02;
                int size = c0sj.size();
                for (int i = 0; i < size; i++) {
                    C101074nl.A0J(c101074nl, (EnumC28011By) c0sj.A04(i), null, threadKey);
                }
                C0SJ c0sj2 = c101074nl.A01;
                int size2 = c0sj2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    C101074nl.A0J(c101074nl, null, (ThreadKey) c0sj2.A04(i2), threadKey);
                }
                if (c101104noA05 != null) {
                    c101104noA05.close();
                }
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
    }

    public void A05(ThreadKey threadKey, long j, long j2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C101074nl c101074nl = this.A03;
        C101104no c101104noA05 = C101074nl.A05(c101074nl);
        try {
            C101074nl.A0N(c101074nl, threadKey);
            ThreadSummary threadSummaryBJ9 = c101074nl.BJ9(threadKey);
            if (threadSummaryBJ9 != null && j >= threadSummaryBJ9.A0N) {
                C2MQ c2mq = new C2MQ(threadSummaryBJ9);
                c2mq.A0L = j2;
                c2mq.A0C = j;
                c2mq.A0O = 0L;
                C101074nl.A0P(c101074nl, c2mq);
            }
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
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

    public void A06(ThreadKey threadKey, ImmutableList immutableList, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadKey threadKey2;
        MessagesCollection messagesCollectionBJ1;
        int iIndexOf;
        C101074nl c101074nl = this.A03;
        C101104no c101104noA05 = C101074nl.A05(c101074nl);
        try {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                MessageRepliedTo messageRepliedTo = null;
                Message messageAz9 = c101074nl.Az9(null, AnonymousClass001.A0h(it));
                if (messageAz9 != null && (threadKey2 = messageAz9.A0V) != null && (messagesCollectionBJ1 = c101074nl.BJ1(threadKey2)) != null && (iIndexOf = messagesCollectionBJ1.A01.indexOf(messageAz9)) != -1) {
                    if (z) {
                        C8WK c8wk = new C8WK();
                        c8wk.A0C = "DELETED";
                        MessageRepliedTo messageRepliedTo2 = messageAz9.A0G;
                        c8wk.A05 = messageRepliedTo2 != null ? messageRepliedTo2.A05 : EnumC182988jL.A03;
                        messageRepliedTo = new MessageRepliedTo(c8wk);
                    }
                    C5QF c5qf = new C5QF(messageAz9);
                    c5qf.A0G = messageRepliedTo;
                    c101074nl.A0A.A06(C101074nl.A06(AbstractC93734aB.A0g(c5qf), messagesCollectionBJ1, iIndexOf), C18P.A0Y(), false, false);
                }
            }
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            this.A02.A09(this.A00, threadKey, __redex_internal_original_name);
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

    /* JADX WARN: Multi-variable type inference failed */
    public void A07(ThreadUpdate threadUpdate, int i, boolean z, boolean z2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ParticipantInfo participantInfo;
        ImmutableList immutableList;
        if (!z && (immutableList = threadUpdate.A03) != null) {
            ((C48332Ba) C1C7.A04(this.A00, 65744)).A03(immutableList);
        }
        this.A04.get();
        FbUserSession fbUserSession = this.A00;
        C1OA.A00(fbUserSession, threadUpdate);
        ThreadSummary threadSummary = threadUpdate.A02;
        if (threadSummary != null) {
            C101074nl c101074nl = this.A03;
            c101074nl.A0c(threadSummary);
            if (i > 0) {
                MessagesCollection messagesCollection = threadUpdate.A01;
                C0CO.A02(messagesCollection);
                C101074nl.A0I(c101074nl.A0A, c101074nl, messagesCollection, false);
            }
            if (threadSummary.A0c == EnumC28011By.A0Q) {
                C101104no c101104noA05 = C101074nl.A05(c101074nl);
                try {
                    Context context = c101074nl.A00;
                    String str = (String) AbstractC272018e.A07(context, 66270);
                    if (str != null) {
                        ImmutableList immutableList2 = threadSummary.A1B;
                        if (immutableList2.size() == 2 && ((participantInfo = threadSummary.A0e) == null || !str.equals(participantInfo.A0G.f3830id))) {
                            String strA02 = C2NN.A02((ThreadParticipant) C18N.A0p(immutableList2));
                            String strA022 = C2NN.A02((ThreadParticipant) immutableList2.get(1));
                            String str2 = (String) AbstractC272018e.A07(context, 66270);
                            if (str2 == null) {
                                C0NH c0nhA0I = C18N.A0I(c101074nl.A05);
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("Got a null other user for thread key ");
                                sbA0k.append(threadSummary.A0i);
                                sbA0k.append(" with participants ");
                                AnonymousClass001.A1H(sbA0k, immutableList2);
                                c0nhA0I.DBI("montage-null-other-user-id", sbA0k.toString());
                            } else {
                                boolean zEquals = str2.equals(strA02);
                                if (!zEquals || str2.equals(strA022)) {
                                    if (str2.equals(strA022) && !zEquals) {
                                        strA022 = strA02;
                                    }
                                    C0NH c0nhA0I2 = C18N.A0I(c101074nl.A05);
                                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                    sbA0k2.append("Got a null other user for thread key ");
                                    sbA0k2.append(threadSummary.A0i);
                                    sbA0k2.append(" with participants ");
                                    AnonymousClass001.A1H(sbA0k2, immutableList2);
                                    c0nhA0I2.DBI("montage-null-other-user-id", sbA0k2.toString());
                                }
                                ThreadSummary threadSummaryBJ9 = c101074nl.BJ9(AbstractC76803hP.A0A(strA022, str));
                                if (threadSummaryBJ9 != null) {
                                    MessagesCollection messagesCollection2 = threadUpdate.A01;
                                    MontageThreadPreview montageThreadPreviewA09 = messagesCollection2 != null ? ((C6GH) c101074nl.A08.get()).A09(messagesCollection2.A01) : null;
                                    C2MQ c2mq = new C2MQ(threadSummaryBJ9);
                                    c2mq.A0f = threadSummary.A0i;
                                    c2mq.A0m = montageThreadPreviewA09;
                                    C101074nl.A0P(c101074nl, c2mq);
                                }
                            }
                        }
                    }
                    if (c101104noA05 != null) {
                        c101104noA05.close();
                    }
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
            Bundle bundleA0G = C18N.A0G();
            if (z2) {
                bundleA0G.putSerializable("broadcast_cause", EnumC114065Wr.CACHE_UPDATE_FROM_FETCH_THREAD_RESULT);
            }
            this.A02.A08(bundleA0G, fbUserSession, threadSummary.A0i, __redex_internal_original_name);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A08(FetchThreadListResult fetchThreadListResult) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        EnumC28011By enumC28011By = fetchThreadListResult.A04;
        ThreadKey threadKey = fetchThreadListResult.A05;
        if (enumC28011By == null) {
            z = threadKey != null;
        }
        C18N.A1T(z);
        FbUserSession fbUserSession = this.A00;
        ((C48332Ba) C1C7.A04(fbUserSession, 65744)).A03(fetchThreadListResult.A0A);
        C1OA c1oa = (C1OA) this.A04.get();
        C24750yX.A0G(fbUserSession, 1);
        ThreadsCollection threadsCollection = fetchThreadListResult.A07;
        C24750yX.A0B(threadsCollection);
        c1oa.A01(fbUserSession, enumC28011By, threadsCollection);
        if (threadKey == null) {
            C0CO.A02(enumC28011By);
            C101074nl c101074nl = this.A03;
            c101074nl.A0X(fetchThreadListResult.A03, enumC28011By);
            C101074nl.A0L(c101074nl, enumC28011By, null, threadsCollection, fetchThreadListResult.A00);
            if (enumC28011By == EnumC28011By.A0M && fetchThreadListResult.A02.A07 == EnumC37111iy.SERVER) {
                this.A02.A0N(false);
                return;
            }
            return;
        }
        C101074nl c101074nl2 = this.A03;
        FolderCounts folderCounts = fetchThreadListResult.A03;
        C101104no c101104noA05 = C101074nl.A05(c101074nl2);
        try {
            C56B c56bA02 = C101074nl.A02(c101074nl2, threadKey);
            c56bA02.A06.A01();
            if (folderCounts == null) {
                C18960nH.A0G("FolderCacheData", "Passed in null folder counts!");
                c56bA02.A01 = FolderCounts.A03;
            } else {
                c56bA02.A01 = folderCounts;
            }
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            C101074nl.A0L(c101074nl2, null, threadKey, threadsCollection, fetchThreadListResult.A00);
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

    public void A09(FetchThreadResult fetchThreadResult) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummary = fetchThreadResult.A05;
        C0CO.A02(threadSummary);
        MessagesCollection messagesCollection = fetchThreadResult.A03;
        C0CO.A02(messagesCollection);
        ImmutableList immutableList = fetchThreadResult.A07;
        if (immutableList != null) {
            ((C48332Ba) C1C7.A04(this.A00, 65744)).A03(immutableList);
        }
        C101074nl c101074nl = this.A03;
        c101074nl.A0c(threadSummary);
        C101104no c101104noA05 = C101074nl.A05(c101074nl);
        try {
            ThreadKey threadKey = threadSummary.A0i;
            C101074nl.A0N(c101074nl, threadKey);
            C101114np c101114np = c101074nl.A0C;
            c101114np.A04.A01();
            LiveData liveData = (LiveData) c101114np.A02.get(threadKey);
            if (liveData == null || liveData.getValue() == null) {
                C101074nl.A0I(c101074nl.A0A, c101074nl, messagesCollection, false);
            } else {
                C101074nl.A0M(c101074nl, AbstractC93734aB.A0i(messagesCollection.A01, 0), messagesCollection, C34041G1k.A02, C0RG.A00, -1L);
            }
            if (c101104noA05 != null) {
                c101104noA05.close();
            }
            this.A02.A09(this.A00, threadKey, __redex_internal_original_name);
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

    public void A0A(FetchThreadResult fetchThreadResult, int i, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        A07(new ThreadUpdate(fetchThreadResult.A03, fetchThreadResult.A05, fetchThreadResult.A07, null, null, fetchThreadResult.A01), i, z, true);
    }

    public void A0B(NewMessageResult newMessageResult, long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        A0C(newMessageResult, C34041G1k.A02, j);
    }

    public void A0C(NewMessageResult newMessageResult, C34041G1k c34041G1k, long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Map map;
        Number numberA0m;
        Message message = newMessageResult.A01;
        this.A03.A0Z(message, newMessageResult.A02, c34041G1k, j);
        FbUserSession fbUserSession = this.A00;
        C78T c78t = (C78T) C1C7.A04(fbUserSession, 68477);
        if (!C2A7.A0B(fbUserSession, message)) {
            ParticipantInfo participantInfo = message.A0L;
            C0CO.A02(participantInfo);
            UserKey userKey = participantInfo.A0G;
            long j2 = message.A05;
            if (userKey != null && ((numberA0m = C18N.A0m(userKey, (map = c78t.A00))) == null || numberA0m.longValue() < j2)) {
                AnonymousClass001.A1B(userKey, j2, map);
            }
            C1OF c1of = this.A02;
            c1of.A0N(false);
            ThreadSummary threadSummary = newMessageResult.A03;
            if (threadSummary != null && threadSummary.A0c == EnumC28011By.A0Q) {
                c1of.A06();
            }
        }
        if (C2A7.A0o(message)) {
            GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
            C0CO.A02(genericAdminMessageInfo);
            GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
            if (genericAdminMessageExtensibleData == null) {
                genericAdminMessageExtensibleData = null;
            }
            GroupPollingInfoProperties groupPollingInfoProperties = (GroupPollingInfoProperties) genericAdminMessageExtensibleData;
            if (groupPollingInfoProperties != null) {
                FT2 ft2 = (FT2) C1C7.A04(fbUserSession, 100828);
                String str = groupPollingInfoProperties.A02;
                synchronized (ft2) {
                    ft2.A00.remove(str);
                }
            }
        }
    }

    @NeverInline
    public void A0D(Collection collection) {
        ((C48332Ba) C1C7.A04(this.A00, 65744)).A03(collection);
    }
}
