package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.GlA, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35135GlA implements InterfaceC30155EAp {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ EWG A01;
    public final /* synthetic */ ThreadSummary A02;

    public C35135GlA(Context context, EWG ewg, ThreadSummary threadSummary) {
        this.A01 = ewg;
        this.A02 = threadSummary;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC30155EAp
    public void ByR(View view, String str) {
        String str2;
        if (str != null) {
            Context context = this.A00;
            EWG ewg = this.A01;
            GSl.A03(context, view, AbstractC165627oS.A0o(ewg.A05), str);
            C273418w.A0G(ewg.A08);
            if (ewg.A00 == null) {
                str2 = "fbUserSession";
            } else {
                ThreadKey threadKey = ewg.A03;
                if (threadKey != null) {
                    Long lA12 = AbstractC165607oQ.A12(threadKey);
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1459));
                    if (c62112rgA0A.isSampled()) {
                        ECI.A1H(c62112rgA0A, lA12);
                        c62112rgA0A.Beo();
                        return;
                    }
                    return;
                }
                str2 = "threadKey";
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC30155EAp
    public void CNY(String str) {
    }

    @Override // p000X.InterfaceC30155EAp
    public void CPw() {
        EWG ewg = this.A01;
        C273418w.A0G(ewg.A09);
        if (ewg.A00 == null) {
            C24750yX.A0O("fbUserSession");
        } else if (C18N.A1X(C1CO.A08(), 36319965737402218L)) {
            FbUserSession fbUserSession = ewg.A00;
            if (fbUserSession != null) {
                MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A02(null, fbUserSession, 82841);
                ThreadKey threadKey = ewg.A03;
                if (threadKey != null) {
                    long j = threadKey.A04;
                    PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(ewg.A0A).A00("303646520704038");
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    if (interfaceExecutorC879147rARm.CtE(new C35646Gwv(16, j, privacyContextA00, mailboxFeature, mailboxFutureImplA04))) {
                        return;
                    }
                    mailboxFutureImplA04.cancel(false);
                    return;
                }
                C24750yX.A0O("threadKey");
            }
            C24750yX.A0O("fbUserSession");
        } else {
            C273418w.A0G(ewg.A07);
            FbUserSession fbUserSession2 = ewg.A00;
            if (fbUserSession2 != null) {
                ThreadKey threadKey2 = ewg.A03;
                if (threadKey2 != null) {
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, C18O.A0g(threadKey2), "thread_fbid");
                    C1OB c1obA02 = C1O9.A02(fbUserSession2);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "data");
                    C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C30998EfP.class, "ResetLinkMutation", null, "data", "fbandroid", 1056646838, 128, 2743827358L, 2743827358L, false, true));
                    AbstractC93734aB.A1N(c99824lLA02, 303646520704038L);
                    c1obA02.A04(c99824lLA02);
                    return;
                }
                C24750yX.A0O("threadKey");
            }
            C24750yX.A0O("fbUserSession");
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30155EAp
    public void CTL(String str) {
        if (str != null) {
            EWG ewg = this.A01;
            C273418w.A0G(ewg.A08);
            String str2 = "fbUserSession";
            if (ewg.A00 != null) {
                ThreadKey threadKey = ewg.A03;
                if (threadKey == null) {
                    str2 = "threadKey";
                } else {
                    Long lA12 = AbstractC165607oQ.A12(threadKey);
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1461));
                    if (c62112rgA0A.isSampled()) {
                        ECI.A1H(c62112rgA0A, lA12);
                        c62112rgA0A.Beo();
                    }
                    FbUserSession fbUserSession = ewg.A00;
                    if (fbUserSession != null) {
                        Context context = this.A00;
                        ThreadSummary threadSummary = this.A02;
                        ThreadKey threadKey2 = threadSummary.A0i;
                        FLX flx = ThreadKey.A0a(threadKey2) ? FLX.A02 : C2TH.A08(threadSummary) ? FLX.A06 : C2TH.A07(threadSummary) ? FLX.A05 : FLX.A07;
                        FbUserSession fbUserSession2 = ewg.A00;
                        if (fbUserSession2 != null) {
                            C5TN c5tnA04 = ((C5TM) C1C7.A02(null, fbUserSession2, 65584)).A04(threadSummary);
                            if (c5tnA04 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C125475vR c125475vR = (C125475vR) AbstractC165627oS.A12(context, 65585);
                            String strA01 = c5tnA04.A03;
                            if (strA01 == null) {
                                strA01 = c125475vR.A01(c5tnA04.A02);
                            }
                            GSl.A01(context, threadSummary.A0S, fbUserSession, flx, threadKey2, C18O.A0Z(), str, strA01, "thread_settings", AbstractC22351AkC.A00(570), null, null, null, false, false);
                            return;
                        }
                    }
                }
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC30155EAp
    public void CUB(String str) {
        if (str != null) {
            EWG ewg = this.A01;
            C273418w.A0G(ewg.A08);
            String str2 = "fbUserSession";
            if (ewg.A00 != null) {
                ThreadKey threadKey = ewg.A03;
                if (threadKey == null) {
                    str2 = "threadKey";
                } else {
                    Long lA12 = AbstractC165607oQ.A12(threadKey);
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1462));
                    if (c62112rgA0A.isSampled()) {
                        ECI.A1H(c62112rgA0A, lA12);
                        c62112rgA0A.Beo();
                    }
                    if (ewg.A00 != null) {
                        GSl.A04(this.A00, str);
                        return;
                    }
                }
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC30155EAp
    public void CaJ(boolean z) {
        EWG ewg = this.A01;
        C273418w.A0G(ewg.A09);
        if (ewg.A00 == null) {
            C24750yX.A0O("fbUserSession");
        } else if (C18N.A1X(C1CO.A08(), 36319965737402218L)) {
            FbUserSession fbUserSession = ewg.A00;
            if (fbUserSession != null) {
                MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 82841);
                ThreadKey threadKey = ewg.A03;
                if (threadKey != null) {
                    long j = threadKey.A04;
                    int i = !z ? 1 : 0;
                    PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(ewg.A0A).A00("303646520704038");
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    if (interfaceExecutorC879147rARm.CtE(new Th4(i, 5, j, mailboxFeatureA0Z, privacyContextA00, mailboxFutureImplA04))) {
                        return;
                    }
                    mailboxFutureImplA04.cancel(false);
                    return;
                }
                C24750yX.A0O("threadKey");
            }
            C24750yX.A0O("fbUserSession");
        } else {
            C273418w.A0G(ewg.A07);
            FbUserSession fbUserSession2 = ewg.A00;
            if (fbUserSession2 != null) {
                ThreadKey threadKey2 = ewg.A03;
                if (threadKey2 != null) {
                    int i2 = !z ? 1 : 0;
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, C18O.A0g(threadKey2), "thread_fbid");
                    C06T.A00(c06tA0Q, i2 != 0 ? "JOINABLE" : "PRIVATE", "mode");
                    C1OB c1obA02 = C1O9.A02(fbUserSession2);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "data");
                    C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C30997EfO.class, "ChangeJoinableModeMutation", null, "data", "fbandroid", -1245935241, 128, 1421206870L, 1421206870L, false, true));
                    AbstractC93734aB.A1N(c99824lLA02, 303646520704038L);
                    c1obA02.A04(c99824lLA02);
                    return;
                }
                C24750yX.A0O("threadKey");
            }
            C24750yX.A0O("fbUserSession");
        }
        throw C0RU.createAndThrow();
    }
}
