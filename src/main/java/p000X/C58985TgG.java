package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.polling.datamodels.PollingDraftOption;
import com.facebook.messaging.polling.datamodels.PollingPublishedOption;
import com.facebook.messaging.polling.plugins.core.graphqlmutation.PollMutationGraphQLImplementation;
import com.facebook.messaging.polling.plugins.core.msysmutation.PollMutationMsysImplementation;
import com.facebook.messaging.polling.plugins.core.tammutation.PollMutationTamImplementation;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.TgG */
/* loaded from: classes11.dex */
public final class C58985TgG implements S2B {

    /* renamed from: $t */
    public final int f3369$t;
    public final Object A00;

    public C58985TgG(Object obj, int i) {
        this.f3369$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:489:0x0353 A[Catch: all -> 0x0466, TRY_LEAVE, TryCatch #3 {all -> 0x0466, blocks: (B:487:0x034d, B:489:0x0353, B:499:0x0385, B:538:0x0431, B:539:0x0434, B:491:0x0360, B:493:0x0366, B:495:0x0373, B:497:0x0379, B:490:0x035b, B:536:0x042f, B:494:0x036e, B:498:0x0381), top: B:648:0x034d, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0360 A[Catch: all -> 0x0466, TRY_ENTER, TryCatch #3 {all -> 0x0466, blocks: (B:487:0x034d, B:489:0x0353, B:499:0x0385, B:538:0x0431, B:539:0x0434, B:491:0x0360, B:493:0x0366, B:495:0x0373, B:497:0x0379, B:490:0x035b, B:536:0x042f, B:494:0x036e, B:498:0x0381), top: B:648:0x034d, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:505:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x07d3  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x0828  */
    @Override // p000X.S2B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        ImmutableList immutableListA0a;
        ThreadKey threadKey;
        C112715Pz c112715PzA0r;
        long j;
        MailboxCallback gxS;
        ImmutableList immutableListBuild;
        String str;
        TRq tRq;
        long j2;
        PollingInputParams pollingInputParams;
        String str2;
        if (this.f3369$t != 0) {
            C56483S9v c56483S9v = ((C57198SiY) this.A00).A06.A00;
            if (c56483S9v.getContext() != null) {
                TSA tsa = c56483S9v.A06;
                if (tsa == null) {
                    str2 = "presenter";
                } else {
                    C57237SjO c57237SjO = c56483S9v.A05;
                    if (c57237SjO == null) {
                        str2 = "mutationHandler";
                    } else {
                        Fe7 fe7 = c56483S9v.A04;
                        if (fe7 == null) {
                            str2 = "dialogUtil";
                        } else {
                            if (c56483S9v.A00 != null) {
                                Context context = c56483S9v.getContext();
                                if (context == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                C34820Gfu c34820GfuA01 = ((GDQ) C273418w.A0D(fe7.A02)).A01(context, 2132030618);
                                C24750yX.A0G(c57237SjO, 0);
                                C58973Tg0 c58973Tg0 = new C58973Tg0(c34820GfuA01, tsa);
                                PollingInputParams pollingInputParams2 = tsa.A07;
                                if (pollingInputParams2 != null) {
                                    ThreadKey threadKey2 = pollingInputParams2.A01;
                                    String str3 = pollingInputParams2.A04;
                                    if (str3 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) tsa.A0D);
                                    ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) tsa.A0C);
                                    TRq tRq2 = c57237SjO.A00.A00;
                                    AtomicInteger atomicIntegerA15 = C18N.A15();
                                    C1YE c1ye = tRq2.A04;
                                    c1ye.A05("messaging.polling.pollmutation.PollMutationHandlerInterfaceSpec", "updatePollVotes");
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (TRq.A02(tRq2)) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.polling.core.tammutation.PollMutationTamImplementation", "updatePollVotes");
                                                                PollMutationTamImplementation pollMutationTamImplementation = tRq2.A07;
                                                                AbstractC93764aE.A0j(0, threadKey2, immutableListCopyOf, immutableListCopyOf2);
                                                                ImmutableList immutableListA00 = TI7.A00(immutableListCopyOf2, immutableListCopyOf);
                                                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                Iterator<E> it = immutableListA00.iterator();
                                                                while (it.hasNext()) {
                                                                    String str4 = ((PollingDraftOption) it.next()).A05;
                                                                    C24750yX.A0C(str4);
                                                                    if (str4.length() > 0) {
                                                                        arrayListA0t.add(str4);
                                                                    }
                                                                }
                                                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                                Iterator<E> it2 = immutableListA00.iterator();
                                                                while (it2.hasNext()) {
                                                                    PollingDraftOption pollingDraftOption = (PollingDraftOption) it2.next();
                                                                    String str5 = pollingDraftOption.A05;
                                                                    if (str5 != null && str5.length() != 0) {
                                                                        long j3 = pollMutationTamImplementation.A00;
                                                                        boolean z = pollingDraftOption.A09;
                                                                        pollMutationTamImplementation.A00 = j3 + (z ? 1L : 0L);
                                                                        Boolean boolValueOf = Boolean.valueOf(z);
                                                                        if (boolValueOf != null) {
                                                                            arrayListA0t2.add(boolValueOf);
                                                                        }
                                                                    }
                                                                }
                                                                pollMutationTamImplementation.A01 = arrayListA0t2.size();
                                                                C37781kC c37781kC = (C37781kC) AbstractC29061Hl.A06(pollMutationTamImplementation.A03, 65700);
                                                                long j4 = threadKey2.A01;
                                                                long j5 = Long.parseLong(str3);
                                                                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                                                Iterator<E> it3 = immutableListCopyOf.iterator();
                                                                while (it3.hasNext()) {
                                                                    PollingPublishedOption pollingPublishedOption = (PollingPublishedOption) it3.next();
                                                                    if (pollingPublishedOption.A06) {
                                                                        String str6 = pollingPublishedOption.A04;
                                                                        C24750yX.A0C(str6);
                                                                        Long lA0c = C18O.A0c(str6);
                                                                        if (lA0c != null) {
                                                                            arrayListA0t3.add(lA0c);
                                                                        }
                                                                    }
                                                                }
                                                                C56232Ryg c56232Ryg = new C56232Ryg(c58973Tg0, pollMutationTamImplementation, 27);
                                                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c37781kC, 0);
                                                                C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rA0P);
                                                                int iA00 = AbstractC62092re.A00(c56232Ryg, c1070751e, "runTamClientPollUpdate");
                                                                C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rA0P, new C59074Thn(c1070751e, c37781kC, arrayListA0t, arrayListA0t2, arrayListA0t3, iA00, j4, j5), false), iA00);
                                                            } else if (TRq.A01(tRq2)) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.polling.core.msysmutation.PollMutationMsysImplementation", "updatePollVotes");
                                                                PollMutationMsysImplementation pollMutationMsysImplementation = tRq2.A06;
                                                                AbstractC93764aE.A0j(0, threadKey2, immutableListCopyOf, immutableListCopyOf2);
                                                                ImmutableList immutableListA002 = TI7.A00(immutableListCopyOf2, immutableListCopyOf);
                                                                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                                                Iterator<E> it4 = immutableListA002.iterator();
                                                                while (it4.hasNext()) {
                                                                    PollingDraftOption pollingDraftOption2 = (PollingDraftOption) it4.next();
                                                                    String str7 = pollingDraftOption2.A05;
                                                                    if (str7 != null && str7.length() != 0) {
                                                                        long j6 = pollMutationMsysImplementation.A00;
                                                                        boolean z2 = pollingDraftOption2.A09;
                                                                        pollMutationMsysImplementation.A00 = j6 + (z2 ? 1L : 0L);
                                                                        ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) str7, (Object) Boolean.valueOf(z2));
                                                                        if (immutableMapM424of != null) {
                                                                            arrayListA0t4.add(immutableMapM424of);
                                                                        }
                                                                    }
                                                                }
                                                                pollMutationMsysImplementation.A01 = arrayListA0t4.size();
                                                                C56582SIw c56582SIw = (C56582SIw) C273418w.A0D(pollMutationMsysImplementation.A04);
                                                                long j7 = threadKey2.A04;
                                                                long j8 = Long.parseLong(str3);
                                                                ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                                                                Iterator<E> it5 = immutableListCopyOf.iterator();
                                                                while (it5.hasNext()) {
                                                                    PollingPublishedOption pollingPublishedOption2 = (PollingPublishedOption) it5.next();
                                                                    if (pollingPublishedOption2.A06 && (str = pollingPublishedOption2.A04) != null) {
                                                                        arrayListA0t5.add(str);
                                                                    }
                                                                }
                                                                C56232Ryg c56232Ryg2 = new C56232Ryg(c58973Tg0, pollMutationMsysImplementation, 25);
                                                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c56582SIw, 0);
                                                                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rA0P2);
                                                                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P2, c56232Ryg2);
                                                                if (!interfaceExecutorC879147rA0P2.CtE(new C59068Thh(2, j8, j7, c56582SIw, arrayListA0t5, arrayListA0t4, mailboxFutureImpl, mailboxFutureImplA06))) {
                                                                    mailboxFutureImpl.cancel(false);
                                                                    mailboxFutureImplA06.cancel(false);
                                                                }
                                                            } else {
                                                                if (TRq.A00(tRq2)) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A04("messaging.polling.core.graphqlmutation.PollMutationGraphQLImplementation", "updatePollVotes");
                                                                    PollMutationGraphQLImplementation pollMutationGraphQLImplementation = tRq2.A05;
                                                                    C24750yX.A0J(immutableListCopyOf, immutableListCopyOf2);
                                                                    ImmutableList immutableListA003 = TI7.A00(immutableListCopyOf2, immutableListCopyOf);
                                                                    if (immutableListA003.isEmpty()) {
                                                                        immutableListBuild = ImmutableList.m410of();
                                                                    } else {
                                                                        ImmutableList.Builder builder = new ImmutableList.Builder();
                                                                        C4GG c4ggA0e = C18N.A0e(immutableListA003);
                                                                        while (c4ggA0e.hasNext()) {
                                                                            String str8 = ((PollingDraftOption) c4ggA0e.next()).A05;
                                                                            if (str8 != null && str8.length() != 0) {
                                                                                builder.add((Object) str8);
                                                                            }
                                                                        }
                                                                        immutableListBuild = builder.build();
                                                                    }
                                                                    C24750yX.A0C(immutableListBuild);
                                                                    HashSet hashSetA0x = AnonymousClass001.A0x();
                                                                    ImmutableList.Builder builder2 = new ImmutableList.Builder();
                                                                    Iterator<E> it6 = immutableListCopyOf2.iterator();
                                                                    while (it6.hasNext()) {
                                                                        PollingDraftOption pollingDraftOption3 = (PollingDraftOption) it6.next();
                                                                        String str9 = pollingDraftOption3.A05;
                                                                        C24750yX.A0C(str9);
                                                                        if (str9.length() > 0 && pollingDraftOption3.A09 && !hashSetA0x.contains(str9)) {
                                                                            builder2.add((Object) str9);
                                                                            hashSetA0x.add(str9);
                                                                        }
                                                                    }
                                                                    ImmutableList immutableListBuild2 = builder2.build();
                                                                    if (immutableListBuild2 == null) {
                                                                        immutableListBuild2 = C18N.A0c();
                                                                    }
                                                                    pollMutationGraphQLImplementation.A01 = immutableListBuild.size();
                                                                    pollMutationGraphQLImplementation.A00 = immutableListBuild2.size();
                                                                    C57160ShN c57160ShN = (C57160ShN) C273418w.A0D(pollMutationGraphQLImplementation.A04);
                                                                    FbUserSession fbUserSession = pollMutationGraphQLImplementation.A03;
                                                                    ImmutableList.Builder builder3 = new ImmutableList.Builder();
                                                                    Iterator<E> it7 = immutableListCopyOf.iterator();
                                                                    while (it7.hasNext()) {
                                                                        PollingPublishedOption pollingPublishedOption3 = (PollingPublishedOption) it7.next();
                                                                        if (pollingPublishedOption3.A06) {
                                                                            builder3.add((Object) pollingPublishedOption3.A04);
                                                                        }
                                                                    }
                                                                    ImmutableList immutableListA01 = C1C4.A01(builder3);
                                                                    C58971Tfy c58971Tfy = new C58971Tfy(c58973Tg0);
                                                                    C24750yX.A0G(fbUserSession, 0);
                                                                    C5LB c5lbA0d = ECH.A0d(c57160ShN.A03);
                                                                    C56531SCo c56531SCo = new C56531SCo();
                                                                    EZI ezi = new EZI(22);
                                                                    ezi.A0A("question_id", str3);
                                                                    ezi.A0C("selected_options", immutableListA01);
                                                                    ezi.A0C("new_option_text", immutableListBuild);
                                                                    ezi.A0C("selected_new_options", immutableListBuild2);
                                                                    c56531SCo.A02(ezi, "input");
                                                                    c5lbA0d.A04(new SAH(c57160ShN, c58971Tfy, 2), AbstractC119455kA.A00(ECI.A0p(C1O9.A02(fbUserSession), new C99824lL(c56531SCo), 303710824046315L)), "task_key_update_vote_batch");
                                                                }
                                                                c1ye.A00();
                                                                c34820GfuA01.ABM();
                                                                long jA00 = c57237SjO.A00();
                                                                tRq = c57237SjO.A00.A00;
                                                                atomicIntegerA15.getAndIncrement();
                                                                C1YE c1ye2 = tRq.A04;
                                                                c1ye2.A05("messaging.polling.pollmutation.PollMutationHandlerInterfaceSpec", "getSelectedNewPollOptionSize");
                                                                if (!TRq.A02(tRq)) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye2.A04("messaging.polling.core.tammutation.PollMutationTamImplementation", "getSelectedNewPollOptionSize");
                                                                    j2 = tRq.A07.A00;
                                                                } else if (TRq.A01(tRq)) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye2.A04("messaging.polling.core.msysmutation.PollMutationMsysImplementation", "getSelectedNewPollOptionSize");
                                                                    j2 = tRq.A06.A00;
                                                                } else if (TRq.A00(tRq)) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye2.A04("messaging.polling.core.graphqlmutation.PollMutationGraphQLImplementation", "getSelectedNewPollOptionSize");
                                                                    j2 = tRq.A05.A00;
                                                                } else {
                                                                    c1ye2.A00();
                                                                    j2 = 0;
                                                                    long j9 = 0;
                                                                    long j10 = 0;
                                                                    for (PollingPublishedOption pollingPublishedOption4 : tsa.A0D) {
                                                                        if (pollingPublishedOption4 != null) {
                                                                            boolean z3 = pollingPublishedOption4.A07;
                                                                            if (z3) {
                                                                                if (z3 && !pollingPublishedOption4.A06) {
                                                                                    j10++;
                                                                                }
                                                                            } else if (pollingPublishedOption4.A06) {
                                                                                j9++;
                                                                            }
                                                                        }
                                                                    }
                                                                    TTy tTy = (TTy) C273418w.A0D(tsa.A05);
                                                                    FbUserSession fbUserSession2 = tsa.A03;
                                                                    long j11 = j2 + j9;
                                                                    pollingInputParams = tsa.A07;
                                                                    if (pollingInputParams != null) {
                                                                        ThreadKey threadKey3 = pollingInputParams.A01;
                                                                        C24750yX.A0C(threadKey3);
                                                                        C24750yX.A0G(fbUserSession2, 0);
                                                                        C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC187008qz.A00(), C18M.A00(2144)), 214);
                                                                        if (c56332fO.A00.isSampled()) {
                                                                            EnumC56823SXl enumC56823SXl = EnumC56823SXl.TEXT_POLL;
                                                                            EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey3);
                                                                            if (threadKey3.A15()) {
                                                                                c112715PzA0r = AbstractC22359AkK.A0r(fbUserSession2);
                                                                                j = threadKey3.A01;
                                                                                gxS = new C59048ThN(c56332fO, enumC77263iLA00, enumC56823SXl, tTy, jA00, j11, j10);
                                                                                C24750yX.A0F(c112715PzA0r.A01(gxS, j));
                                                                                return;
                                                                            }
                                                                            String strA00 = TTy.A00(tTy, C18O.A0g(threadKey3));
                                                                            S9U s9u = new S9U();
                                                                            s9u.A07("thread_id", strA00);
                                                                            s9u.A06("options_added", Long.valueOf(jA00));
                                                                            s9u.A06("options_selected", Long.valueOf(j11));
                                                                            s9u.A06("options_unselected", Long.valueOf(j10));
                                                                            AbstractC56225RyY.A1C(enumC56823SXl, enumC77263iLA00, c56332fO, s9u);
                                                                            return;
                                                                        }
                                                                        return;
                                                                    }
                                                                }
                                                                long j92 = 0;
                                                                long j102 = 0;
                                                                while (r9.hasNext()) {
                                                                }
                                                                TTy tTy2 = (TTy) C273418w.A0D(tsa.A05);
                                                                FbUserSession fbUserSession22 = tsa.A03;
                                                                long j112 = j2 + j92;
                                                                pollingInputParams = tsa.A07;
                                                                if (pollingInputParams != null) {
                                                                }
                                                            }
                                                            if (!TRq.A02(tRq)) {
                                                            }
                                                            long j922 = 0;
                                                            long j1022 = 0;
                                                            while (r9.hasNext()) {
                                                            }
                                                            TTy tTy22 = (TTy) C273418w.A0D(tsa.A05);
                                                            FbUserSession fbUserSession222 = tsa.A03;
                                                            long j1122 = j2 + j922;
                                                            pollingInputParams = tsa.A07;
                                                            if (pollingInputParams != null) {
                                                            }
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    } finally {
                                                    }
                                                } finally {
                                                }
                                                c1ye.A00();
                                                c34820GfuA01.ABM();
                                                long jA002 = c57237SjO.A00();
                                                tRq = c57237SjO.A00.A00;
                                                atomicIntegerA15.getAndIncrement();
                                                C1YE c1ye22 = tRq.A04;
                                                c1ye22.A05("messaging.polling.pollmutation.PollMutationHandlerInterfaceSpec", "getSelectedNewPollOptionSize");
                                            } catch (Exception e2) {
                                                throw e2;
                                            }
                                        } finally {
                                        }
                                    } finally {
                                    }
                                }
                                C24750yX.A0O("pollingInputParams");
                                throw C0RU.createAndThrow();
                            }
                            str2 = "fbUserSession";
                        }
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            }
            return;
        }
        C56482S9u c56482S9u = ((C27329Csm) this.A00).A03.A00;
        if (c56482S9u.getContext() == null) {
            return;
        }
        TG3 tg3 = c56482S9u.A03;
        if (tg3 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        C57237SjO c57237SjO2 = c56482S9u.A05;
        C24750yX.A0F(c57237SjO2);
        Fe7 fe72 = (Fe7) C273418w.A0D(c56482S9u.A07);
        if (c56482S9u.A00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Context context2 = c56482S9u.getContext();
        if (context2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C34820Gfu c34820GfuA012 = ((GDQ) C273418w.A0D(fe72.A02)).A01(context2, 2132030607);
        C24750yX.A0G(c57237SjO2, 0);
        C58972Tfz c58972Tfz = new C58972Tfz(c34820GfuA012, tg3);
        ThreadKey threadKey4 = tg3.A04;
        C24750yX.A0F(threadKey4);
        String str10 = tg3.A06;
        ImmutableList immutableListCopyOf3 = ImmutableList.copyOf((Collection) tg3.A07);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(tg3.A08);
        TRq tRq3 = c57237SjO2.A00.A00;
        AtomicInteger atomicIntegerA152 = C18N.A15();
        C1YE c1ye3 = tRq3.A04;
        c1ye3.A05("messaging.polling.pollmutation.PollMutationHandlerInterfaceSpec", "createPoll");
        try {
            try {
                try {
                    if (TRq.A02(tRq3)) {
                        atomicIntegerA152.getAndIncrement();
                        c1ye3.A04("messaging.polling.core.tammutation.PollMutationTamImplementation", "createPoll");
                        PollMutationTamImplementation pollMutationTamImplementation2 = tRq3.A07;
                        C24750yX.A0H(threadKey4, 0, immutableListCopyOf3);
                        if (str10 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                        Iterator<E> it8 = immutableListCopyOf3.iterator();
                        while (it8.hasNext()) {
                            String str11 = ((PollingDraftOption) it8.next()).A05;
                            C24750yX.A0C(str11);
                            AbstractC56225RyY.A1K(AbstractC93744aC.A0r(str11), arrayListA0t6);
                        }
                        pollMutationTamImplementation2.A01 = arrayListA0t6.size();
                        C37781kC c37781kC2 = (C37781kC) AbstractC29061Hl.A06(pollMutationTamImplementation2.A03, 65700);
                        long j12 = threadKey4.A01;
                        C56232Ryg c56232Ryg3 = new C56232Ryg(c58972Tfz, pollMutationTamImplementation2, 26);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P3 = C18N.A0P(c37781kC2, 0);
                        C1070751e c1070751e2 = new C1070751e(interfaceExecutorC879147rA0P3);
                        int iA002 = AbstractC62092re.A00(c56232Ryg3, c1070751e2, "runTamClientPollCreate");
                        C18N.A1U(C18P.A1V(c1070751e2, interfaceExecutorC879147rA0P3, new C59055ThU(c37781kC2, arrayListA0t6, c1070751e2, str10, iA002, 1, j12), false), iA002);
                    } else {
                        if (!TRq.A01(tRq3)) {
                            if (TRq.A00(tRq3)) {
                                atomicIntegerA152.getAndIncrement();
                                c1ye3.A04("messaging.polling.core.graphqlmutation.PollMutationGraphQLImplementation", "createPoll");
                                PollMutationGraphQLImplementation pollMutationGraphQLImplementation2 = tRq3.A05;
                                AbstractC93764aE.A0j(0, threadKey4, immutableListCopyOf3, immutableMapCopyOf);
                                String strA0g = C18O.A0g(threadKey4);
                                FbUserSession fbUserSession3 = pollMutationGraphQLImplementation2.A03;
                                Object obj = HTY.A01;
                                C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder("Question", C64Z.class, -1863968103);
                                if (str10 != null) {
                                    c64z.setString("text", str10);
                                    ImmutableList immutableListA004 = TI7.A00(immutableListCopyOf3, C18N.A0c());
                                    if (C0DB.A00(immutableListA004)) {
                                        C64Z c64z2 = (C64Z) C58482jf.A00().newTreeBuilder("QuestionOptionsConnection", C64Z.class, -156769861);
                                        ImmutableList.Builder builder4 = ImmutableList.builder();
                                        C4GG c4ggA0e2 = C18N.A0e(immutableListA004);
                                        while (c4ggA0e2.hasNext()) {
                                            String str12 = ((PollingDraftOption) c4ggA0e2.next()).A05;
                                            C24750yX.A0C(str12);
                                            if (str12.length() != 0) {
                                                ((C64Z) C58482jf.A00().newTreeBuilder("TextWithEntities", C64Z.class, 802898961)).setString("text", str12);
                                                C64Z c64z3 = (C64Z) C58482jf.A00().newTreeBuilder("QuestionOption", C64Z.class, -389748053);
                                                c64z3.setTree("text_with_entities", r4.getResult(C58462jc.class, 802898961));
                                                C58462jc c58462jc = (C58462jc) c64z3.getResult(C58462jc.class, -389748053);
                                                C24750yX.A0C(c58462jc);
                                                builder4.add((Object) c58462jc);
                                            }
                                        }
                                        c64z2.setTreeList("nodes", (Iterable) builder4.build());
                                        c64z.setTree("options", c64z2.getResult(C58462jc.class, -156769861));
                                    }
                                }
                                C58462jc c58462jc2 = (C58462jc) c64z.getResult(C58462jc.class, -1863968103);
                                C24750yX.A0C(c58462jc2);
                                C58462jc c58462jc3 = (C58462jc) c58462jc2.A0L(-1249474914, C58462jc.class, -156769861);
                                pollMutationGraphQLImplementation2.A01 = (c58462jc3 == null || (immutableListA0a = c58462jc3.A0a(-389748053, C58462jc.class)) == null) ? 0L : immutableListA0a.size();
                                C57160ShN c57160ShN2 = (C57160ShN) C273418w.A0D(pollMutationGraphQLImplementation2.A04);
                                C58970Tfx c58970Tfx = new C58970Tfx(c58972Tfz);
                                C24750yX.A0G(fbUserSession3, 0);
                                C5LB c5lbA0d2 = ECH.A0d(c57160ShN2.A03);
                                C56530SCn c56530SCn = new C56530SCn();
                                EZI ezi2 = new EZI(12);
                                ezi2.A0A("target_id", strA0g);
                                ezi2.A0A("answers_state", "OPEN");
                                ezi2.A0A(AbstractC165597oP.A00(694), "CHOOSE_MULTIPLE");
                                ezi2.A0A("question_text", c58462jc2.A0k());
                                C58462jc c58462jc4 = (C58462jc) c58462jc2.A0L(-1249474914, C58462jc.class, -156769861);
                                ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                                if (c58462jc4 != null) {
                                    C4GG c4ggA0e3 = C18N.A0e(c58462jc4.A0a(-389748053, C58462jc.class));
                                    while (c4ggA0e3.hasNext()) {
                                        C58462jc c58462jc5 = (C58462jc) c4ggA0e3.next();
                                        C58462jc c58462jc6 = (C58462jc) c58462jc5.A0L(1854819208, C58462jc.class, 802898961);
                                        if (c58462jc6 != null) {
                                            C58462jc c58462jc7 = (C58462jc) c58462jc5.A0L(987100247, C58462jc.class, -860530864);
                                            String strA0m = c58462jc7 != null ? c58462jc7.A0m() : null;
                                            C58472je c58472je = new C58472je(76);
                                            c58472je.A0A("option_text", c58462jc6.A0k());
                                            c58472je.A0A(AbstractC165597oP.A00(673), strA0m);
                                            c58472je.A07("is_selected", Boolean.valueOf(c58462jc5.getBooleanValue(-768777496)));
                                            arrayListA0t7.add(c58472je);
                                        }
                                    }
                                }
                                ezi2.A0C("options", arrayListA0t7);
                                c56530SCn.A02(ezi2, "input");
                                c5lbA0d2.A04(new SAH(c57160ShN2, c58970Tfx, 1), AbstractC119455kA.A00(ECI.A0p(C1O9.A02(fbUserSession3), new C99824lL(c56530SCn), 303710824046315L)), "task_key_create_poll");
                            }
                            c1ye3.A00();
                            c34820GfuA012.ABM();
                            TTy tTy3 = (TTy) C273418w.A0D(tg3.A03);
                            FbUserSession fbUserSession4 = tg3.A02;
                            EnumC198449Za enumC198449Za = tg3.A01;
                            long jA003 = c57237SjO2.A00();
                            threadKey = tg3.A04;
                            if (threadKey != null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C24750yX.A0G(fbUserSession4, 0);
                            C56332fO c56332fO2 = new C56332fO(C18O.A0A(AbstractC187008qz.A00(), C18M.A00(2145)), 215);
                            if (c56332fO2.A00.isSampled()) {
                                EnumC56823SXl enumC56823SXl2 = EnumC56823SXl.TEXT_POLL;
                                EnumC77263iL enumC77263iLA002 = AbstractC77253iK.A00(threadKey);
                                if (enumC198449Za == null) {
                                    enumC198449Za = EnumC198449Za.UNKNOWN;
                                }
                                if (!threadKey.A15()) {
                                    TTy.A02(c56332fO2, enumC77263iLA002, enumC198449Za, enumC56823SXl2, TTy.A00(tTy3, C18O.A0g(threadKey)), jA003);
                                    return;
                                }
                                c112715PzA0r = AbstractC22359AkK.A0r(fbUserSession4);
                                j = threadKey.A01;
                                gxS = new GxS(2, jA003, enumC56823SXl2, enumC77263iLA002, enumC198449Za, c56332fO2, tTy3);
                                C24750yX.A0F(c112715PzA0r.A01(gxS, j));
                                return;
                            }
                            return;
                        }
                        atomicIntegerA152.getAndIncrement();
                        c1ye3.A04("messaging.polling.core.msysmutation.PollMutationMsysImplementation", "createPoll");
                        PollMutationMsysImplementation pollMutationMsysImplementation2 = tRq3.A06;
                        int iA04 = AbstractC93754aD.A04(threadKey4, immutableListCopyOf3, 0);
                        if (str10 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        ArrayList arrayListA0t8 = AnonymousClass001.A0t();
                        Iterator<E> it9 = immutableListCopyOf3.iterator();
                        while (it9.hasNext()) {
                            AbstractC56225RyY.A1K(((PollingDraftOption) it9.next()).A05, arrayListA0t8);
                        }
                        pollMutationMsysImplementation2.A01 = arrayListA0t8.size();
                        C56582SIw c56582SIw2 = (C56582SIw) C273418w.A0D(pollMutationMsysImplementation2.A04);
                        long j13 = threadKey4.A04;
                        C56232Ryg c56232Ryg4 = new C56232Ryg(c58972Tfz, pollMutationMsysImplementation2, 24);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P4 = C18N.A0P(c56582SIw2, 0);
                        MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rA0P4);
                        MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rA0P4, c56232Ryg4);
                        if (!interfaceExecutorC879147rA0P4.CtE(new DTI(c56582SIw2, mailboxFutureImpl2, mailboxFutureImplA062, arrayListA0t8, str10, iA04, j13))) {
                            mailboxFutureImpl2.cancel(false);
                            mailboxFutureImplA062.cancel(false);
                        }
                    }
                    C18P.A18(c1ye3);
                    c1ye3.A00();
                    c34820GfuA012.ABM();
                    TTy tTy32 = (TTy) C273418w.A0D(tg3.A03);
                    FbUserSession fbUserSession42 = tg3.A02;
                    EnumC198449Za enumC198449Za2 = tg3.A01;
                    long jA0032 = c57237SjO2.A00();
                    threadKey = tg3.A04;
                    if (threadKey != null) {
                    }
                } catch (Exception e3) {
                    throw e3;
                }
            } finally {
            }
        } finally {
        }
    }
}
