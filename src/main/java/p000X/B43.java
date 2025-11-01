package p000X;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.mci.PrivacyContext;
import java.util.concurrent.ExecutionException;

/* loaded from: classes6.dex */
public abstract class B43 extends C62082rd {
    public static final String __redex_internal_original_name = "GroupInviteFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public C34820Gfu A02;
    public LithoView A03;
    public ThreadSummary A04;
    public C5E0 A05;
    public CZQ A06;
    public C112345Ob A07;
    public C112365Od A08;
    public C112335Oa A09;
    public MigColorScheme A0A;
    public String A0B;
    public boolean A0C;
    public C117575fp A0D;
    public EN0 A0E;
    public final C27027Cnd A0G = new C27027Cnd(this);
    public final MailboxCallback A0H = C22388Ako.A00(this, 141);
    public final Handler A0F = AnonymousClass001.A09();

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        setRetainInstance(true);
        this.A0A = AbstractC22361AkM.A0V(this);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C24750yX.A0G(fbUserSessionA0L, 0);
        this.A00 = fbUserSessionA0L;
        this.A0B = ((FbUserSessionImpl) A1X()).A00;
        this.A05 = (C5E0) C272118f.A01(82138);
        CZQ czq = (CZQ) AbstractC165617oR.A0l(this, 82766);
        C24750yX.A0G(czq, 0);
        this.A06 = czq;
        this.A0D = (C117575fp) AbstractC29061Hl.A06(A1X(), 49297);
        this.A0E = (EN0) AbstractC272018e.A05(100081);
    }

    public final FbUserSession A1X() {
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            return fbUserSession;
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    public final ThreadSummary A1Y() {
        ThreadSummary threadSummary = this.A04;
        if (threadSummary != null) {
            return threadSummary;
        }
        C24750yX.A0O("threadSummary");
        throw C0RU.createAndThrow();
    }

    public final void A1Z() {
        C34820Gfu c34820GfuA01 = this.A02;
        if (c34820GfuA01 == null) {
            c34820GfuA01 = ((GDQ) AbstractC165617oR.A0l(this, 82473)).A01(requireContext(), 2132023349);
            this.A02 = c34820GfuA01;
        }
        c34820GfuA01.ABM();
        CZQ czq = this.A06;
        if (czq == null) {
            C24750yX.A0O("messageRequestsActionHelper");
            throw C0RU.createAndThrow();
        }
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(A1Y());
        String strA0i = C18P.A0i();
        EnumC28011By enumC28011By = A1Y().A0c;
        MailboxCallback mailboxCallback = this.A0H;
        FbUserSession fbUserSessionA1X = A1X();
        boolean zA1a = AbstractC22357AkI.A1a(mailboxCallback);
        C5QX c5qx = (C5QX) AbstractC93754aD.A0m(czq.A00, fbUserSessionA1X, 100890);
        if (!ThreadKey.A0V(threadKeyA0b)) {
            throw C18N.A0k();
        }
        C30276EGe c30276EGeA02 = C5QX.A02(c5qx);
        if (C18N.A1X(C1CO.A08(), 36318707313293378L)) {
            MailboxFeature mailboxFeature = (MailboxFeature) c30276EGeA02.A04.get();
            C0M4 c0m4 = c30276EGeA02.A07;
            C48272Au c48272Au = (C48272Au) c0m4.get();
            String string = Long.toString(798981217579266L);
            PrivacyContext privacyContextA00 = c48272Au.A00(string);
            String strA01 = ((C112785Qg) c30276EGeA02.A06.get()).A01(threadKeyA0b);
            c30276EGeA02.A02.get();
            LoggingOption loggingOptionA00 = C112735Qb.A00(((C48272Au) c0m4.get()).A00(string), null, 320, null, null, ((C105094wT) c30276EGeA02.A08.get()).A00(320), null, null);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA042, interfaceExecutorC879147rA0P, new C59056ThV(mailboxFutureImplA04, privacyContextA00, mailboxFeature, loggingOptionA00, mailboxFutureImplA042, strA01, zA1a ? 1 : 0), false);
            C22388Ako.A04(mailboxFutureImplA04, mailboxCallback, 102);
        } else {
            MailboxFeature mailboxFeature2 = (MailboxFeature) c30276EGeA02.A05.get();
            long j = threadKeyA0b.A01;
            PrivacyContext privacyContextA002 = ((C48272Au) c30276EGeA02.A07.get()).A00(Long.toString(798981217579266L));
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature2.mMailboxApiHandleMetaProvider.ARm(0);
            C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
            int iA00 = AbstractC1070851f.A00("runTamClientJoinGroupThreadUsingGroupInviteCode", C18M.A00(11));
            c1070751e.A00 = iA00;
            C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rARm, new NsG(iA00, 0, j, c1070751e, privacyContextA002, mailboxFeature2), false), iA00);
            c1070751e.addResultCallback(mailboxCallback);
        }
        EN0 en0 = (EN0) C273418w.A0D(czq.A03);
        if (enumC28011By == null) {
            enumC28011By = EnumC28011By.A0S;
        }
        en0.A05(enumC28011By, threadKeyA0b, strA0i, zA1a ? 1 : 0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 403489702);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA0G = AbstractC22361AkM.A0G(this);
        AbstractC22359AkK.A19(lithoViewA0G);
        this.A03 = lithoViewA0G;
        C0DX.A08(1331785139, iA05);
        return lithoViewA0G;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1442613667);
        super.onResume();
        if (this.A0C) {
            InterfaceC875145m interfaceC875145m = this.A01;
            if (interfaceC875145m == null) {
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            }
            interfaceC875145m.Coh("group_invite_fragment");
        }
        C0DX.A08(-1839078288, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-1764151804);
        super.onStop();
        C34820Gfu c34820Gfu = this.A02;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
        C0DX.A08(1984876323, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f5  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws ExecutionException, InterruptedException {
        String str;
        CZQ czq;
        C24750yX.A0G(view, 0);
        LithoView lithoView = this.A03;
        if (lithoView != null) {
            this.A01 = new C112925Rc(lithoView);
            super.onViewCreated(view, bundle);
            C5Q4 c5q4 = (C5Q4) AbstractC29061Hl.A06(A1X(), 68027);
            A1X();
            long j = A1Y().A0i.A01;
            try {
                C37781kC c37781kCA01 = C5Q4.A01(c5q4);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c37781kCA01, 0);
                C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rA0P);
                int iA00 = AbstractC1070851f.A00("runTamClientGroupInviteFetchInfo", C18M.A00(11));
                c1070751e.A00 = iA00;
                C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rA0P, new DT1(iA00, 8, j, c37781kCA01, c1070751e), false), iA00);
                c1070751e.get();
                C183488kJ c183488kJA00 = C5Q4.A00(AbstractC22352AkD.A0b(A1Y()), c5q4, null, false, true, false);
                if (c183488kJA00 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                this.A09 = c183488kJA00.A05;
                this.A07 = c183488kJA00.A02;
                C112365Od c112365Od = c183488kJA00.A04;
                if (c112365Od == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                this.A08 = c112365Od;
                LithoView lithoView2 = this.A03;
                if (lithoView2 != null) {
                    lithoView2.postDelayed(new RunnableC28643DeS(this), 100L);
                    EN0 en0 = this.A0E;
                    if (en0 == null) {
                        str = "messageRequestsAnalyticsLogger";
                    } else {
                        A1X();
                        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(A1Y());
                        EnumC28011By enumC28011By = A1Y().A0c;
                        if (enumC28011By == null) {
                            enumC28011By = EnumC28011By.A0S;
                        }
                        en0.A03(enumC28011By, threadKeyA0b, C18P.A0i());
                        InterfaceC875145m interfaceC875145m = this.A01;
                        str = "contentViewManager";
                        if (interfaceC875145m != null) {
                            if (interfaceC875145m.Baj()) {
                                InterfaceC875145m interfaceC875145m2 = this.A01;
                                if (interfaceC875145m2 != null) {
                                    interfaceC875145m2.Coh(C18M.A00(219));
                                    czq = this.A06;
                                    if (czq == null) {
                                    }
                                }
                            } else {
                                czq = this.A06;
                                if (czq == null) {
                                    czq.A04 = new C28234DRg(this);
                                    C117575fp c117575fp = this.A0D;
                                    if (c117575fp != null) {
                                        C117575fp.A01(A1Y(), c117575fp, true, true);
                                        return;
                                    }
                                    str = "readThreadManager";
                                } else {
                                    str = "messageRequestsActionHelper";
                                }
                            }
                        }
                    }
                } else {
                    str = "lithoView";
                }
            } catch (InterruptedException e) {
                throw new RuntimeException("fetchGroupInviteInfoImmediate failed: Error while getting thread for threadPk", e);
            } catch (ExecutionException e2) {
                throw new RuntimeException("fetchGroupInviteInfoImmediate failed: Error while getting thread for threadPk", e2);
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
