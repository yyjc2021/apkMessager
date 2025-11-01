package p000X;

import android.content.Context;
import com.facebook.assistant.stella.ipc.common.model.StellaContact;
import com.facebook.assistant.stella.ipc.common.model.StellaContactGroupParticipant;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F4u extends GSH implements CallerContextable {
    public static final CallerContext A06 = CallerContext.A06(F4u.class);
    public static final String __redex_internal_original_name = "FetchGroupsRequestHandler";
    public long A00;
    public C34336GIs A01;
    public List A02;
    public final C0M4 A04 = ECG.A0C();
    public final C0M4 A03 = C271818c.A00(67424);
    public final C0M4 A05 = C271818c.A00(16427);

    @Override // p000X.GSH
    public ListenableFuture handleRequest(final Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, final FbUserSession fbUserSession) {
        ListenableFuture listenableFutureA0f;
        if (jSONObject == null) {
            return GSH.A01();
        }
        final boolean z = false;
        final boolean zOptBoolean = jSONObject.optBoolean("fetch_marketplace_threads", false);
        final boolean zOptBoolean2 = jSONObject.optBoolean("is_paginated", false);
        final int iOptInt = jSONObject.optInt("batch_size", -1);
        final int iOptInt2 = jSONObject.optInt(AbstractC36434HSp.A00(53), -1);
        final boolean zOptBoolean3 = jSONObject.optBoolean("fetch_group_participants", false);
        final boolean zOptBoolean4 = jSONObject.optBoolean("fetch_contacts_icon_url", false);
        if (zOptBoolean2 && this.A02 != null) {
            z = true;
        }
        final C34639Gcp c34639Gcp = (C34639Gcp) C1C7.A04(fbUserSession, 99761);
        AbstractC272018e.A05(164277);
        if (z) {
            listenableFutureA0f = C1E6.A09(this.A01);
        } else {
            FY6 fy6 = new FY6();
            fy6.A01 = ECG.A0C();
            fy6.A00 = RealtimeSinceBootClock.A00;
            F7q f7q = new F7q((C4GJ) C1C7.A02(context, fbUserSession, 16585));
            fy6.A02 = f7q;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            listenableFutureA0f = C18N.A0f();
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = f7q.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, EDK.A01(f7q, mailboxFutureImplA04, 71), false);
            mailboxFutureImplA04.addResultCallback(C18N.A14(fy6.A01), C35681Gye.A00(fy6, listenableFutureA0f, 23, fy6.A00.now()));
        }
        return ECI.A0n(this.A04, new InterfaceC878647k() { // from class: X.H82
            @Override // p000X.InterfaceC878647k
            public final ListenableFuture A8o(Object obj) {
                ListenableFuture listenableFutureA02;
                final F4u f4u = this;
                boolean z2 = z;
                final FbUserSession fbUserSession2 = fbUserSession;
                final C34639Gcp c34639Gcp2 = c34639Gcp;
                final boolean z3 = zOptBoolean;
                final boolean z4 = zOptBoolean3;
                final boolean z5 = zOptBoolean4;
                final boolean z6 = zOptBoolean2;
                final int i = iOptInt2;
                final int i2 = iOptInt;
                final C34336GIs c34336GIs = (C34336GIs) obj;
                if (z2) {
                    listenableFutureA02 = ECH.A0o();
                } else {
                    f4u.A03.get();
                    listenableFutureA02 = C1E6.A02(ECH.A0o(), ((C114285Ys) C1C7.A04(fbUserSession2, 49289)).A01(-1, true));
                }
                return ECI.A0n(f4u.A04, new InterfaceC878647k() { // from class: X.H81
                    @Override // p000X.InterfaceC878647k
                    public final ListenableFuture A8o(Object obj2) {
                        final F4u f4u2 = f4u;
                        final C34639Gcp c34639Gcp3 = c34639Gcp2;
                        final FbUserSession fbUserSession3 = fbUserSession2;
                        final boolean z7 = z3;
                        final boolean z8 = z4;
                        final C34336GIs c34336GIs2 = c34336GIs;
                        final boolean z9 = z5;
                        final boolean z10 = z6;
                        final int i3 = i;
                        final int i4 = i2;
                        final List list = (List) obj2;
                        C2AH c2ahA01 = c34639Gcp3.A01(false, true);
                        return ECI.A0o(f4u2.A04, new Function() { // from class: X.H7K
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r4v0, types: [java.util.AbstractCollection, java.util.ArrayList, java.util.List] */
                            /* JADX WARN: Type inference failed for: r4v1 */
                            /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
                            @Override // com.google.common.base.Function
                            public final Object apply(Object obj3) {
                                final F4u f4u3 = f4u2;
                                C34639Gcp c34639Gcp4 = c34639Gcp3;
                                FbUserSession fbUserSession4 = fbUserSession3;
                                boolean z11 = z7;
                                List list2 = list;
                                boolean z12 = z8;
                                C34336GIs c34336GIs3 = c34336GIs2;
                                boolean z13 = z9;
                                boolean z14 = z10;
                                int i5 = i3;
                                int i6 = i4;
                                Map map = (Map) obj3;
                                List listA0t = AnonymousClass001.A0t();
                                List list3 = (List) list2.stream().flatMap(new HGU(0)).sorted(new C36129HFt(6)).collect(Collectors.toList());
                                HashSet hashSetA0x = AnonymousClass001.A0x();
                                long jA0B = C18N.A0B(C1CO.A08(), 36594594556676469L);
                                long jA00 = c34639Gcp4.A00();
                                Iterator it = list3.iterator();
                                int i7 = 0;
                                while (it.hasNext()) {
                                    ThreadSummary threadSummaryA0M = C18N.A0M(it);
                                    if (threadSummaryA0M.A0c == EnumC28011By.A0M && (threadSummaryA0M.A0l == null || z11)) {
                                        ThreadKey threadKey = threadSummaryA0M.A0i;
                                        threadKey.toString();
                                        if (threadKey.A11() || threadKey.A1L()) {
                                            String string = threadKey.A15() ? Long.toString(threadKey.A01) : C18O.A0g(threadKey);
                                            if (!hashSetA0x.contains(string)) {
                                                hashSetA0x.add(string);
                                                final EUF euf = new EUF(threadSummaryA0M, f4u3, c34336GIs3, z13);
                                                if (z12) {
                                                    final C2NK c2nk = (C2NK) C1C7.A04(fbUserSession4, 16775);
                                                    threadSummaryA0M.A1B.forEach(new Consumer() { // from class: X.HGT
                                                        @Override // java.util.function.Consumer
                                                        public final void accept(Object obj4) {
                                                            F4u f4u4 = f4u3;
                                                            StellaContact stellaContact = euf;
                                                            C2NK c2nk2 = c2nk;
                                                            ThreadParticipant threadParticipant = (ThreadParticipant) obj4;
                                                            stellaContact.isEpdRestricted |= C18O.A1W(threadParticipant.A05.A0J, C1CS.A02);
                                                            List<StellaContactGroupParticipant> list4 = stellaContact.groupChatParticipant;
                                                            Preconditions.checkNotNull(list4);
                                                            list4.add(new EUH(c2nk2, threadParticipant, f4u4));
                                                        }
                                                    });
                                                } else {
                                                    C4GG it2 = threadSummaryA0M.A1B.iterator();
                                                    while (true) {
                                                        if (!it2.hasNext()) {
                                                            break;
                                                        }
                                                        if (AbstractC93734aB.A0j(it2).A05.A0J == C1CS.A02) {
                                                            euf.isEpdRestricted = true;
                                                            break;
                                                        }
                                                    }
                                                }
                                                String str = euf.fullName;
                                                if (str != null && !AbstractC33005Fhg.A00(str)) {
                                                    if (i7 < jA0B && threadSummaryA0M.A0N >= jA00) {
                                                        euf.msgRank = Integer.valueOf(i7);
                                                        i7++;
                                                    }
                                                    if (map.containsKey(threadKey)) {
                                                        Integer num = (Integer) map.get(threadKey);
                                                        if (num.intValue() < jA0B) {
                                                            euf.callRank = num;
                                                        }
                                                    }
                                                }
                                                listA0t.add(euf);
                                            }
                                        }
                                    }
                                }
                                if (z14) {
                                    if (!listA0t.isEmpty()) {
                                        f4u3.A02 = listA0t;
                                        f4u3.A01 = c34336GIs3;
                                        f4u3.A00 = System.currentTimeMillis();
                                        final long jA0B2 = C18N.A0B(C1CO.A08(), 36594332543158442L);
                                        ((ScheduledExecutorService) f4u3.A05.get()).schedule(new Runnable() { // from class: X.HD7
                                            public static final String __redex_internal_original_name = "FetchGroupsRequestHandler$$ExternalSyntheticLambda2";

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                F4u f4u4 = f4u3;
                                                if (AbstractC93734aB.A07(System.currentTimeMillis() - f4u4.A00) >= jA0B2) {
                                                    f4u4.A02 = null;
                                                    f4u4.A01 = null;
                                                }
                                            }
                                        }, jA0B2 + 1, TimeUnit.SECONDS);
                                    }
                                    List list4 = f4u3.A02;
                                    if (list4 != null) {
                                        listA0t = GG0.A01(list4, i5, i6);
                                    }
                                }
                                try {
                                    String strA0T = C37991kY.A00().A0T(new EUL(f4u3, listA0t, i6, i5, z14));
                                    strA0T.getBytes(StandardCharsets.UTF_8);
                                    return GSH.success(strA0T);
                                } catch (AbstractC79203mA e) {
                                    FN3 fn3 = FN3.A0U;
                                    C18960nH.A08(F4u.class, fn3.message, e, new Object[0]);
                                    return GSH.error(fn3);
                                }
                            }
                        }, c2ahA01);
                    }
                }, listenableFutureA02);
            }
        }, listenableFutureA0f);
    }
}
