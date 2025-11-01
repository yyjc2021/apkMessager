package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* renamed from: X.6sd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146476sd implements InterfaceC30531Og {
    public boolean A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final InterfaceC875945w A04;
    public final C146536sj A05;
    public final C146496sf A06;
    public final Context A07;
    public final MailboxThreadSourceKey A08;

    public C146476sd(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC875945w interfaceC875945w, MailboxThreadSourceKey mailboxThreadSourceKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(mailboxThreadSourceKey, 3);
        C24750yX.A0G(fbUserSession, 4);
        C24750yX.A0G(interfaceC875945w, 5);
        this.A07 = context;
        this.A03 = threadKey;
        this.A08 = mailboxThreadSourceKey;
        this.A01 = fbUserSession;
        this.A04 = interfaceC875945w;
        AbstractC272018e.A05(68542);
        this.A06 = new C146496sf(fbUserSession, threadKey);
        this.A05 = new C146536sj(context, fbUserSession, mailboxThreadSourceKey);
        this.A02 = C273318u.A00(69015);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0216  */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) throws NumberFormatException {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P;
        MailboxFutureImpl mailboxFutureImplA06;
        C59115TiS c59115TiS;
        boolean zA02;
        List listB9h;
        int iIntValue;
        int i;
        Integer num;
        InterfaceC21908AcS interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        int iHashCode = str.hashCode();
        if (iHashCode != -1991585123) {
            if (iHashCode != -798010397) {
                if (iHashCode == 1956440992 && str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    C146496sf c146496sf = this.A06;
                    C146556sl c146556sl = (C146556sl) c146496sf.A05.A00.get();
                    c146556sl.A02 = false;
                    c146556sl.A01 = false;
                    c146556sl.A00 = false;
                    C61Y c61y = ((C1280761l) c146496sf.A04.A00.get()).Aid(c146496sf.A07).A01;
                    C130506Ce c130506Ce = C130506Ce.A02;
                    c61y.A00(c130506Ce);
                    ListenableFuture listenableFuture = c146496sf.A02;
                    if (listenableFuture != null) {
                        listenableFuture.cancel(true);
                    }
                    c146496sf.A00 = c130506Ce;
                    C144826pS c144826pS = C144826pS.A08;
                    c146496sf.A01 = c144826pS;
                    c146496sf.A0A.A00(c144826pS);
                    return;
                }
            } else if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart")) {
                OnDataFetchRenderStart onDataFetchRenderStart = (OnDataFetchRenderStart) interfaceC872644c;
                C24750yX.A0G(onDataFetchRenderStart, 0);
                C146496sf c146496sf2 = this.A06;
                InterfaceC22249AiT interfaceC22249AiT = onDataFetchRenderStart.A00;
                InterfaceC875945w interfaceC875945w = this.A04;
                C0M4 c0m4 = c146496sf2.A05.A00;
                if (!((C146556sl) c0m4.get()).A00 && interfaceC22249AiT.Awf() == 2) {
                    long jAvj = interfaceC22249AiT.Avj();
                    List listB9h2 = interfaceC22249AiT.B9h();
                    c146496sf2.A00 = new C130506Ce(jAvj, ((listB9h2 == null || (interfaceC21908AcS = (InterfaceC21908AcS) AbstractC12100Xa.A0V(listB9h2)) == null || (interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00) == null) ? 0L : ((AbstractC187088rA) interfaceC164647mX).A02) > jAvj);
                    ((C146556sl) c0m4.get()).A01 = true;
                }
                if (!((C146556sl) c0m4.get()).A00 && c146496sf2.A00.A01) {
                    List listB9h3 = interfaceC22249AiT.B9h();
                    C144826pS c144826pSA00 = listB9h3 != null ? ((C168677ud) c146496sf2.A06.A00.get()).A00(listB9h3, interfaceC22249AiT.At2(), true) : null;
                    C2AU c2au = c146496sf2.A08;
                    int i2 = c144826pSA00 != null ? c144826pSA00.A00 : 0;
                    if (i2 < ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621239777559000L)) || i2 > ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621239777493463L))) {
                        zA02 = false;
                        c146496sf2.A03 = Boolean.valueOf(zA02);
                        listB9h = interfaceC22249AiT.B9h();
                        if (listB9h != null) {
                            c146496sf2.A01 = C24750yX.areEqual(c146496sf2.A03, true) ? ((C168677ud) C273418w.A0D(c146496sf2.A06)).A00(listB9h, c146496sf2.A00.A00, true) : C144826pS.A08;
                        }
                    } else {
                        if (c144826pSA00 == null || (num = c144826pSA00.A03) == null) {
                            iIntValue = 0;
                            if (c144826pSA00 == null) {
                                i = 0;
                            }
                            if (!c2au.A00(iIntValue, i)) {
                                zA02 = c2au.A02(c146496sf2.A07, interfaceC22249AiT.Ae2(), interfaceC22249AiT.At2(), c144826pSA00 != null ? c144826pSA00.A06 : false);
                            }
                            c146496sf2.A03 = Boolean.valueOf(zA02);
                            listB9h = interfaceC22249AiT.B9h();
                            if (listB9h != null) {
                            }
                        } else {
                            iIntValue = num.intValue();
                        }
                        i = c144826pSA00.A00;
                        if (!c2au.A00(iIntValue, i)) {
                        }
                        c146496sf2.A03 = Boolean.valueOf(zA02);
                        listB9h = interfaceC22249AiT.B9h();
                        if (listB9h != null) {
                        }
                    }
                }
                C146496sf.A00(interfaceC875945w, c146496sf2);
                if (this.A00) {
                    this.A02.A00.get();
                    boolean zA15 = this.A03.A15();
                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(zA15 ? 72339764799867716L : 72339764799802179L)) {
                        C146536sj c146536sj = this.A05;
                        C1280761l c1280761l = (C1280761l) C273418w.A0D(c146536sj.A03);
                        ThreadKey threadKey = c146536sj.A05.A00;
                        C130506Ce c130506Ce2 = (C130506Ce) c1280761l.Aid(threadKey).A02.get();
                        if (c130506Ce2 != null && c130506Ce2.A01) {
                            boolean zA19 = threadKey.A19();
                            long j = c130506Ce2.A00;
                            if (zA19) {
                                C140336hR c140336hR = c146536sj.A00;
                                long j2 = Long.parseLong(AbstractC93744aC.A0n(threadKey));
                                PrivacyContext privacyContext = c146536sj.A04;
                                C22406Al6 c22406Al6 = new C22406Al6(c146536sj, 20);
                                interfaceExecutorC879147rA0P = C18N.A0P(c140336hR, 0);
                                mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22406Al6);
                                c59115TiS = new C59115TiS(c140336hR, mailboxFutureImplA06, privacyContext, 3, j2, j);
                            } else {
                                C140336hR c140336hR2 = c146536sj.A00;
                                long j3 = Long.parseLong(AbstractC93744aC.A0n(threadKey));
                                PrivacyContext privacyContext2 = c146536sj.A04;
                                C22406Al6 c22406Al62 = new C22406Al6(c146536sj, 21);
                                interfaceExecutorC879147rA0P = C18N.A0P(c140336hR2, 0);
                                mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22406Al62);
                                c59115TiS = new C59115TiS(c140336hR2, mailboxFutureImplA06, privacyContext2, 0, j3, j);
                            }
                            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, c59115TiS, false);
                        }
                    }
                }
                this.A00 = false;
                return;
            }
        } else if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            C146496sf c146496sf3 = this.A06;
            InterfaceC875945w interfaceC875945w2 = this.A04;
            ((C146556sl) c146496sf3.A05.A00.get()).A02 = true;
            C146496sf.A00(interfaceC875945w2, c146496sf3);
            this.A00 = true;
            return;
        }
        throw C18P.A0c(str);
    }
}
