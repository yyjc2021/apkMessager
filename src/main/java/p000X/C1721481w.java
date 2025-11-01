package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.xapp.messaging.threadview.presence.event.OnTypingIndicatorRendered;
import com.facebook.xapp.messaging.xma.event.OnXmaLoadingRendered;
import com.facebook.xapp.messaging.xma.event.OnXmaRendered;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.81w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1721481w implements InterfaceC30531Og {
    public final long A00;
    public final long A01;
    public final long A02;
    public final Context A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final ThreadKey A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final long A0B;

    public C1721481w(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(threadKey, 3);
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A06 = threadKey;
        this.A05 = C273518x.A00(68596);
        this.A08 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321082429031690L);
        this.A00 = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36602557405796661L);
        this.A01 = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36602557406320953L);
        this.A09 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321082429162763L);
        this.A02 = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36602557405927734L);
        this.A0B = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36602557406058808L);
        this.A0A = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321082429424908L);
        this.A07 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321082429687055L);
    }

    public static final void A00(final C56308S0a c56308S0a, final C1721481w c1721481w, final C66V c66v, final C37781kC c37781kC, final Integer num, final String str, final int i, final long j) {
        c66v.A02(new C4Z9() { // from class: X.8xm
            @Override // p000X.C4Z9
            public void C4b(String str2) {
                C24750yX.A0G(str2, 0);
                C1721481w c1721481w2 = c1721481w;
                if (c1721481w2.A08) {
                    int i2 = i;
                    if (i2 < c1721481w2.A00) {
                        long j2 = j;
                        String str3 = str;
                        C1721481w.A00(c56308S0a, c1721481w2, c66v, c37781kC, num, str3, i2 + 1, j2);
                        return;
                    }
                }
                boolean z = c1721481w2.A0A;
                if (z) {
                    C1721481w.A03(c37781kC, 2, j);
                }
                int i3 = i;
                if (i3 >= c1721481w2.A00 && z && c1721481w2.A07) {
                    long j3 = j;
                    C56308S0a c56308S0a2 = c56308S0a;
                    String strValueOf = String.valueOf(j3);
                    long j4 = c1721481w2.A01;
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c56308S0a2, 0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59013Tgk(c56308S0a2, mailboxFutureImplA04, strValueOf, 2, j4), false);
                    mailboxFutureImplA04.addResultCallback(new C35635Gwk(c56308S0a2, str2, i3, j3));
                }
                C1721481w.A01(c56308S0a, c1721481w2, str2, j, false);
            }

            @Override // p000X.C4Z9
            public void CXj(C92434Tx c92434Tx) {
                C24750yX.A0G(c92434Tx, 0);
                C1721481w c1721481w2 = c1721481w;
                C139866gc c139866gc = (C139866gc) C273418w.A0D(c1721481w2.A05);
                long j2 = j;
                C139866gc.A01(c139866gc).markerPoint(973799425, C139866gc.A00(c139866gc, j2), "preview_fetch_start");
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "fetch_params");
                C06T.A00(c06tA0Q, null, "video_ps_product_holdout_2024h2_launch");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C9EN.class, null, "MSGXMAReceiverFetchDeidentifiedQuery", null, "fbandroid", null, -217182212, 1536, 2041686318L, 2041686318L, false, true));
                c84793wtA0F.A0D(c92434Tx.A00);
                c84793wtA0F.A0E(c92434Tx.A01);
                if (c1721481w2.A09) {
                    c84793wtA0F.A0A((int) c1721481w2.A02);
                }
                C1OB c1obA02 = C1O9.A02(c1721481w2.A04);
                C37781kC c37781kC2 = c37781kC;
                C56308S0a c56308S0a2 = c56308S0a;
                c1obA02.ASc(new C21167AAx(c56308S0a2, c1721481w2, c37781kC2, j2), new AB0(c56308S0a2, this, c1721481w2, c37781kC2, num, j2), c84793wtA0F, C1E5.A01);
            }
        }, new C56311S0e(c1721481w.A04, (C139866gc) c1721481w.A05.A00.get(), i, j), Integer.valueOf((int) c1721481w.A0B), "LS_MsgrXmaReceiverFetch");
    }

    public static final void A01(C56308S0a c56308S0a, C1721481w c1721481w, String str, long j, boolean z) {
        short s;
        C139866gc c139866gc = (C139866gc) C273418w.A0D(c1721481w.A05);
        C139866gc.A01(c139866gc).markerPoint(973799425, C139866gc.A00(c139866gc, j), "preview_fetch_completed");
        C139866gc.A01(c139866gc).markerAnnotate(973799425, C139866gc.A00(c139866gc, j), "preview_fetch_task_state", z);
        QuickPerformanceLogger quickPerformanceLoggerA01 = C139866gc.A01(c139866gc);
        int iA00 = C139866gc.A00(c139866gc, j);
        if (z) {
            s = 2;
        } else {
            quickPerformanceLoggerA01.markerAnnotate(973799425, iA00, "preview_fetch_task_error", str);
            quickPerformanceLoggerA01 = C139866gc.A01(c139866gc);
            iA00 = C139866gc.A00(c139866gc, j);
            s = 3;
        }
        quickPerformanceLoggerA01.markerEnd(973799425, iA00, s);
        String strValueOf = String.valueOf(j);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c56308S0a.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new S0Y(c56308S0a, mailboxFutureImplA04, strValueOf, 5))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    public static final void A02(final C1721481w c1721481w, InterfaceC164647mX interfaceC164647mX, boolean z) {
        final C139876gd c139876gd;
        Integer num;
        if (interfaceC164647mX instanceof C113955Wf) {
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
            AnonymousClass690 anonymousClass690 = AnonymousClass690.A00;
            C139876gd c139876gd2 = (C139876gd) abstractC187088rA.B09(anonymousClass690);
            if (c139876gd2 == null || c139876gd2.A01 == null) {
                return;
            }
            if (((C139796gU) C272118f.A01(67737)).A00() && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321082428638470L) && (c139876gd = (C139876gd) abstractC187088rA.B09(anonymousClass690)) != null) {
                Set set = (Set) ((C139866gc) c1721481w.A05.A00.get()).A00.get(c1721481w.A06);
                if (set == null || !set.contains(Long.valueOf(c139876gd.A00))) {
                    final FbUserSession fbUserSession = c1721481w.A04;
                    final long j = c139876gd.A00;
                    final InterfaceC138806en interfaceC138806en = c139876gd.A01;
                    if (interfaceC138806en != null) {
                        if (z || !((num = c139876gd.A02) == C0RG.A0C || num == C0RG.A0N)) {
                            final C4GJ c4gj = (C4GJ) AbstractC29061Hl.A06(fbUserSession, 16585);
                            C56308S0a c56308S0a = new C56308S0a(c4gj);
                            String strValueOf = String.valueOf(j);
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c56308S0a.mMailboxApiHandleMetaProvider.ARm(0);
                            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                            if (!interfaceExecutorC879147rARm.CtE(new S0Y(c56308S0a, mailboxFutureImpl, strValueOf, 4))) {
                                mailboxFutureImpl.cancel(false);
                            }
                            mailboxFutureImpl.addResultCallback(new MailboxCallback() { // from class: X.8xQ
                                @Override // com.facebook.msys.mca.MailboxCallback
                                public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                                    ECS ecs = (ECS) ((MailboxNullable) obj).value;
                                    if (ecs != null && C18N.A04(ecs) != 0) {
                                        C139866gc c139866gc = (C139866gc) C273418w.A0D(c1721481w.A05);
                                        C139866gc.A01(c139866gc).markerAnnotate(973799425, C139866gc.A00(c139866gc, c139876gd.A00), "is_duplicate_request", true);
                                        return;
                                    }
                                    C1721481w c1721481w2 = c1721481w;
                                    C139866gc c139866gc2 = (C139866gc) C273418w.A0D(c1721481w2.A05);
                                    ThreadKey threadKey = c1721481w2.A06;
                                    long j2 = c139876gd.A00;
                                    Map map = c139866gc2.A00;
                                    Object objA1B = map.get(threadKey);
                                    if (objA1B == null) {
                                        objA1B = AbstractC165607oQ.A1B();
                                        map.put(threadKey, objA1B);
                                    }
                                    ((Set) objA1B).add(Long.valueOf(j2));
                                    C139866gc.A01(c139866gc2).markerStart(973799425, C139866gc.A00(c139866gc2, j2));
                                    C139866gc.A01(c139866gc2).markerPoint(973799425, C139866gc.A00(c139866gc2, j2), "new_xma_message_received");
                                    C139866gc.A01(c139866gc2).markerAnnotate(973799425, C139866gc.A00(c139866gc2, j2), "new_xma_message_is_hummingbird", true);
                                    long j3 = j;
                                    InterfaceC138806en interfaceC138806en2 = interfaceC138806en;
                                    C4GJ c4gj2 = c4gj;
                                    FbUserSession fbUserSession2 = c1721481w2.A04;
                                    C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession2, 66310);
                                    C6FI c6fiAAA = interfaceC138806en2.AAA();
                                    Integer numValueOf = null;
                                    AbstractC187648sH abstractC187648sHA02 = c6fiAAA != null ? c6fiAAA.A02(C6FJ.class, "fetch_params") : null;
                                    C24750yX.A0K(abstractC187648sHA02, "null cannot be cast to non-null type com.facebook.graphql.minimal.model.MinimalFragmentModel");
                                    String strA03 = C24750yX.A03(abstractC187648sHA02.A01);
                                    C6FI c6fiAAA2 = interfaceC138806en2.AAA();
                                    if (c6fiAAA2 != null) {
                                        JSONObject jSONObject = c6fiAAA2.A00;
                                        if (!jSONObject.isNull("xma_content_type")) {
                                            numValueOf = Integer.valueOf(jSONObject.optInt("xma_content_type"));
                                        }
                                    }
                                    C37781kC c37781kC = (C37781kC) AbstractC29061Hl.A06(fbUserSession2, 65700);
                                    C56308S0a c56308S0a2 = new C56308S0a(c4gj2);
                                    String strValueOf2 = String.valueOf(j3);
                                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c56308S0a2.mMailboxApiHandleMetaProvider.ARm(0);
                                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm2, new S0X(c56308S0a2, mailboxFutureImplA04, strValueOf2, 7), false);
                                    C1721481w.A00(c56308S0a2, c1721481w2, (C66V) C273418w.A0D(c273418wA02), c37781kC, numValueOf, strA03, 0, j3);
                                }
                            });
                        }
                    }
                }
            }
        }
    }

    public static final void A03(C37781kC c37781kC, int i, long j) {
        C1070751e c1070751e;
        int iA02;
        MailboxCallback c59008Tgf;
        boolean zA1X = C18N.A1X(C1CO.A08(), 36321082429555982L);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
        if (zA1X) {
            c1070751e = new C1070751e(interfaceExecutorC879147rARm);
            iA02 = AbstractC62092re.A02(c1070751e, "runTamClientXmaDataclassUpdateRFXmaDataclassWithDefaultFirstPartyFallback");
            c59008Tgf = new S1U(iA02, i, 2, j, c37781kC, c1070751e);
        } else {
            c1070751e = new C1070751e(interfaceExecutorC879147rARm);
            iA02 = AbstractC62092re.A02(c1070751e, "runTamClientXmaDataclassUpdateRFXmaDataclassWithFallback");
            c59008Tgf = new C59008Tgf(iA02, 4, j, c1070751e, c37781kC);
        }
        C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rARm, c59008Tgf, false), iA02);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        boolean z;
        InterfaceC164647mX interfaceC164647mX;
        C139876gd c139876gd;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case 28300024:
                if (str.equals("com.facebook.xapp.messaging.xma.event.OnXmaRendered")) {
                    OnXmaRendered onXmaRendered = (OnXmaRendered) interfaceC872644c;
                    C24750yX.A0G(onXmaRendered, 0);
                    C113955Wf c113955Wf = onXmaRendered.A00;
                    if (c113955Wf.B09(C69U.A00) != null && this.A0A && this.A07 && (c139876gd = (C139876gd) c113955Wf.B09(AnonymousClass690.A00)) != null && c139876gd.A02 == C0RG.A0N) {
                        C56308S0a c56308S0a = new C56308S0a((C4GJ) AbstractC29061Hl.A06(this.A04, 16585));
                        String strValueOf = String.valueOf(c139876gd.A00);
                        long j = this.A01;
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c56308S0a, 0);
                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59013Tgk(c56308S0a, mailboxFutureImplA04, strValueOf, 2, j), false);
                        mailboxFutureImplA04.addResultCallback(new C188448uV(0, c113955Wf, this, c139876gd));
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case 1429490450:
                if (str.equals("com.facebook.xapp.messaging.threadview.presence.event.OnTypingIndicatorRendered")) {
                    OnTypingIndicatorRendered onTypingIndicatorRendered = (OnTypingIndicatorRendered) interfaceC872644c;
                    z = false;
                    C24750yX.A0G(onTypingIndicatorRendered, 0);
                    interfaceC164647mX = onTypingIndicatorRendered.A00;
                    break;
                }
                throw C18P.A0c(str);
            case 1956440992:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    ((C139866gc) this.A05.A00.get()).A00.remove(this.A06);
                    return;
                }
                throw C18P.A0c(str);
            case 2090694254:
                if (str.equals("com.facebook.xapp.messaging.xma.event.OnXmaLoadingRendered")) {
                    OnXmaLoadingRendered onXmaLoadingRendered = (OnXmaLoadingRendered) interfaceC872644c;
                    z = false;
                    C24750yX.A0G(onXmaLoadingRendered, 0);
                    interfaceC164647mX = onXmaLoadingRendered.A00;
                    break;
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
        A02(this, interfaceC164647mX, z);
    }
}
