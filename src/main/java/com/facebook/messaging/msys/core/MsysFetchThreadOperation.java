package com.facebook.messaging.msys.core;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadUpdate;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC57752iI;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0Js;
import p000X.C0RU;
import p000X.C0SJ;
import p000X.C113095Sc;
import p000X.C18N;
import p000X.C1C4;
import p000X.C1OA;
import p000X.C1OF;
import p000X.C4AI;
import p000X.C5SA;
import p000X.C5T1;
import p000X.EnumC114065Wr;

/* loaded from: classes4.dex */
public final class MsysFetchThreadOperation extends C4AI {
    public static final C0Js A0C = RealtimeSinceBootClock.A00;
    public long A00;
    public FetchThreadResult A01;
    public Boolean A02;
    public Integer A03;
    public final C0SJ A04;
    public final FbUserSession A05;
    public final C1OF A06;
    public final ThreadKey A07;
    public final C5SA A08;
    public final Object A09;
    public final ArrayList A0A;
    public final C1OA A0B;

    public MsysFetchThreadOperation(FbUserSession fbUserSession, C1OF c1of, ThreadKey threadKey, C5SA c5sa, C1OA c1oa) {
        Object obj = new Object();
        this.A09 = obj;
        this.A00 = 0L;
        this.A04 = new C0SJ(0);
        this.A0A = new ArrayList();
        this.A05 = fbUserSession;
        this.A08 = c5sa;
        this.A0B = c1oa;
        this.A06 = c1of;
        this.A07 = threadKey;
        synchronized (obj) {
            this.A03 = 0;
            this.A02 = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A00(MsysFetchThreadOperation msysFetchThreadOperation, FetchThreadResult fetchThreadResult) {
        if (fetchThreadResult != null) {
            MessagesCollection messagesCollection = fetchThreadResult.A03;
            synchronized (msysFetchThreadOperation.A09) {
                msysFetchThreadOperation.A03 = Integer.valueOf(messagesCollection == null ? 0 : messagesCollection.A01.size());
                msysFetchThreadOperation.A02 = Boolean.valueOf(messagesCollection == null ? false : messagesCollection.A02);
                if (messagesCollection != null) {
                    ThreadKey threadKey = messagesCollection.A00;
                    if (threadKey == null) {
                        throw AnonymousClass001.A0T("Null thread key");
                    }
                    threadKey.toString();
                    C0SJ c0sj = msysFetchThreadOperation.A04;
                    c0sj.clear();
                    ImmutableList immutableList = messagesCollection.A01;
                    int size = immutableList.size();
                    for (int i = 0; i < size; i++) {
                        Message message = (Message) immutableList.get(i);
                        String str = message.A1f;
                        if (str == null) {
                            Preconditions.checkNotNull(str);
                            throw C0RU.createAndThrow();
                        }
                        c0sj.put(str, message);
                    }
                }
            }
            C1OA.A00(msysFetchThreadOperation.A05, new ThreadUpdate(messagesCollection, fetchThreadResult.A05, fetchThreadResult.A07, null, null, fetchThreadResult.A01));
        }
        synchronized (msysFetchThreadOperation) {
            msysFetchThreadOperation.A00 = A0C.now();
        }
    }

    @NeverInline
    public void A01() {
        this.A08.A01(this.A07);
        synchronized (this) {
            this.A01 = null;
        }
        A00(this, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    @Override // p000X.C4II
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void CQV(Object obj) {
        C5T1 c5t1A00;
        String str;
        FetchThreadResult fetchThreadResultA00 = (FetchThreadResult) obj;
        ThreadSummary threadSummary = fetchThreadResultA00.A05;
        if (threadSummary != null) {
            ThreadKey threadKey = threadSummary.A0i;
            ThreadKey threadKey2 = this.A07;
            if (threadKey.equals(threadKey2) || !threadKey2.A1U()) {
                synchronized (this.A09) {
                    ArrayList arrayList = this.A0A;
                    if (!arrayList.isEmpty() && threadSummary != null) {
                        C113095Sc c113095Sc = new C113095Sc(fetchThreadResultA00);
                        MessagesCollection messagesCollection = fetchThreadResultA00.A03;
                        ThreadKey threadKey3 = threadSummary.A0i;
                        if (messagesCollection == null) {
                            c5t1A00 = new C5T1();
                            c5t1A00.A00 = this.A07;
                            c5t1A00.A01(C1C4.A02(ImmutableList.builder(), arrayList));
                            c5t1A00.A00 = threadKey3;
                        } else {
                            C0SJ c0sj = new C0SJ(0);
                            ImmutableList immutableList = messagesCollection.A01;
                            int size = immutableList.size();
                            boolean z = false;
                            for (int i = 0; i < size; i++) {
                                Message messageA0i = AbstractC93734aB.A0i(immutableList, i);
                                if (messageA0i.A1q != null) {
                                    c0sj.put(messageA0i.A1q, messageA0i);
                                }
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                Message messageA0h = AbstractC93734aB.A0h(it);
                                if (z || ((str = messageA0h.A1q) != null && c0sj.containsKey(str))) {
                                    it.remove();
                                    z = true;
                                }
                            }
                            c5t1A00 = MessagesCollection.A00(messagesCollection);
                            ImmutableList.Builder builder = ImmutableList.builder();
                            builder.addAll(arrayList);
                            c5t1A00.A01(C1C4.A02(builder, immutableList));
                        }
                        c5t1A00.A02 = true;
                        c113095Sc.A02 = new MessagesCollection(c5t1A00);
                        fetchThreadResultA00 = c113095Sc.A00();
                    }
                }
            } else {
                this.A06.A0J(threadKey2, threadSummary, "com.facebook.messaging.msys.core.MsysFetchThreadOperation");
                A01();
                fetchThreadResultA00 = FetchThreadResult.A0C;
            }
        }
        synchronized (this) {
            if (AbstractC57752iI.A00(this.A01, fetchThreadResultA00)) {
                return;
            }
            FetchThreadResult fetchThreadResult = this.A01;
            if (fetchThreadResult != null) {
                ThreadSummary threadSummary2 = fetchThreadResult.A05;
                ThreadSummary threadSummary3 = fetchThreadResultA00.A05;
                if (threadSummary2 != null && threadSummary3 != null) {
                    String str2 = threadSummary2.A1s;
                    String str3 = threadSummary3.A1s;
                    if (str2 != null && !str2.equals(str3)) {
                        C113095Sc c113095Sc2 = new C113095Sc(fetchThreadResultA00);
                        c113095Sc2.A0A = true;
                        fetchThreadResultA00 = c113095Sc2.A00();
                    }
                }
            }
            this.A01 = fetchThreadResultA00;
            A00(this, fetchThreadResultA00);
            if (!fetchThreadResultA00.A02.A08) {
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putSerializable("broadcast_cause", EnumC114065Wr.THREADS_REMOVE);
                this.A06.A07(bundleA0G, this.A05, this.A07, "com.facebook.messaging.msys.core.MsysFetchThreadOperation");
                return;
            }
            ThreadKey threadKey4 = this.A07;
            if (!ThreadKey.A0V(threadKey4) || !fetchThreadResultA00.A0A) {
                this.A06.A09(this.A05, threadKey4, "com.facebook.messaging.msys.core.MsysFetchThreadOperation");
                return;
            }
            Bundle bundleA0G2 = C18N.A0G();
            bundleA0G2.putSerializable("broadcast_cause", EnumC114065Wr.THREAD_RENAME);
            this.A06.A08(bundleA0G2, this.A05, threadKey4, "com.facebook.messaging.msys.core.MsysFetchThreadOperation");
        }
    }
}
