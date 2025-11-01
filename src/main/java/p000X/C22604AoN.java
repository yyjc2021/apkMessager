package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent;
import java.util.concurrent.TimeUnit;

/* renamed from: X.AoN */
/* loaded from: classes6.dex */
public final class C22604AoN implements InterfaceC30531Og {
    public String A00;
    public boolean A01;
    public final Context A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final ThreadKey A09;

    public C22604AoN(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        AbstractC93764aE.A0j(1, fbUserSession, context, threadKey);
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A09 = threadKey;
        this.A04 = C273518x.A00(69071);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 82890);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 68614);
        this.A05 = C273518x.A00(67957);
        this.A07 = C273518x.A00(83159);
        this.A01 = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        InterfaceC164647mX interfaceC164647mX;
        String strA0r;
        C24750yX.A0I(interfaceC872644c, str);
        switch (str.hashCode()) {
            case -1991585123:
                if (AbstractC22353AkE.A1b(str)) {
                    AbstractC22360AkL.A0a((C5Rw) C273318u.A05(this.A02, 99300), this.A09).A03(new DLw(this, AbstractC29061Hl.A02(this.A03, 16774), 4));
                    CV4 cv4 = (CV4) C273418w.A0D(this.A06);
                    C27450CvJ c27450CvJ = new C27450CvJ(this);
                    cv4.A01 = c27450CvJ;
                    C03R c03r = cv4.A02;
                    if (c03r != null) {
                        c27450CvJ.A00((String) c03r.first, AbstractC22356AkH.A00(c03r));
                    }
                    InterfaceC880948m interfaceC880948m = cv4.A04;
                    if (interfaceC880948m != null) {
                        interfaceC880948m.ADv(null);
                    }
                    cv4.A04 = AbstractC42681u7.A02(null, null, new C22494AmY(cv4, null, 29), AbstractC93754aD.A10(), 3);
                    return;
                }
                throw C18P.A0c(str);
            case -1604835060:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent")) {
                    OnSendingMessageSent onSendingMessageSent = (OnSendingMessageSent) interfaceC872644c;
                    C24750yX.A0G(onSendingMessageSent, 0);
                    interfaceC164647mX = onSendingMessageSent.A01;
                    break;
                }
                throw C18P.A0c(str);
            case 540395578:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered")) {
                    OnNewMessagesRendered onNewMessagesRendered = (OnNewMessagesRendered) interfaceC872644c;
                    C24750yX.A0G(onNewMessagesRendered, 0);
                    interfaceC164647mX = (InterfaceC164647mX) AbstractC12100Xa.A0a(onNewMessagesRendered.A00, 0);
                    break;
                }
                throw C18P.A0c(str);
            case 1956440992:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    ((C188588uj) C273418w.A0D(this.A08)).Aid(this.A09).A01.A00(C130526Cg.A01);
                    this.A00 = null;
                    CV4 cv42 = (CV4) C273418w.A0D(this.A06);
                    cv42.A01 = null;
                    InterfaceC880948m interfaceC880948m2 = cv42.A03;
                    if (interfaceC880948m2 != null) {
                        interfaceC880948m2.ADv(null);
                    }
                    cv42.A03 = null;
                    InterfaceC880948m interfaceC880948m3 = cv42.A04;
                    if (interfaceC880948m3 != null) {
                        interfaceC880948m3.ADv(null);
                    }
                    cv42.A04 = null;
                    cv42.A02 = null;
                    N26 n26 = cv42.A05;
                    if (n26 != null) {
                        n26.A01 = null;
                    }
                    cv42.A05 = null;
                    return;
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
        C188588uj c188588uj = (C188588uj) C273418w.A0D(this.A08);
        ThreadKey threadKey = this.A09;
        C5O2 c5o2Aid = c188588uj.Aid(threadKey);
        Object obj = c5o2Aid.A02.get();
        if (obj == null) {
            obj = C130526Cg.A01;
        }
        if (this.A00 != null && System.currentTimeMillis() - ((C22551AnW) C273418w.A0D(this.A07)).A05() > TimeUnit.SECONDS.toMillis(C18N.A0B(AbstractC165617oR.A0Q(this.A05), 72622730130228346L))) {
            C130526Cg c130526Cg = C130526Cg.A01;
            if (!C24750yX.areEqual(obj, c130526Cg)) {
                c5o2Aid.A01.A00(c130526Cg);
            }
        }
        if (C24750yX.areEqual(interfaceC164647mX != null ? ((AbstractC187088rA) interfaceC164647mX).A08 : null, this.A00) || !(interfaceC164647mX instanceof C5W2)) {
            return;
        }
        C141886kM c141886kM = (C141886kM) C273418w.A0D(this.A04);
        Context context = this.A02;
        FbUserSession fbUserSession = this.A03;
        boolean z = this.A01;
        C24750yX.A0G(interfaceC164647mX, 3);
        if (c141886kM.A01(context, fbUserSession, threadKey, interfaceC164647mX, z)) {
            C5W2 c5w2 = (C5W2) interfaceC164647mX;
            int size = (c5w2 == null || (strA0r = AbstractC93744aC.A0r(c5w2.A03)) == null) ? 0 : AbstractC93744aC.A0x(strA0r, "\\s+", 0).size();
            C0M4 c0m4 = c141886kM.A01.A00;
            long j = size;
            if (C18N.A0B(C1CO.A04(c0m4), 72622730130097273L) > j || j > C18N.A0B(C1CO.A04(c0m4), 72622730130031736L)) {
                return;
            }
            c0m4.get();
            if (AbstractC31971Xk.A00(context) || !C18N.A1X(C1CO.A03(), 72341255153195702L)) {
                return;
            }
            if (C141886kM.A00(c141886kM).A06() >= C18N.A0B(C1CO.A04(c0m4), 72622730130621566L) || C141886kM.A00(c141886kM).A04() >= C18N.A0B(C1CO.A04(c0m4), 72622730130490492L)) {
                c0m4.get();
                if (AbstractC31971Xk.A00(context) || !C18N.A1X(C1CO.A03(), 72341255154047671L)) {
                    return;
                }
                C22551AnW c22551AnWA00 = C141886kM.A00(c141886kM);
                if (!AbstractC22355AkG.A1X(C273418w.A0B(c22551AnWA00.A00), C22551AnW.A02(c22551AnWA00), "meta_ai_intent_detection_nux_impression_reset")) {
                    return;
                } else {
                    C141886kM.A00(c141886kM).A0B(fbUserSession);
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis() - C141886kM.A00(c141886kM).A05();
                TimeUnit timeUnit = TimeUnit.DAYS;
                if (jCurrentTimeMillis < timeUnit.toMillis(C18N.A0B(C1CO.A04(c0m4), 72622730130687103L))) {
                    return;
                }
                if (C141886kM.A00(c141886kM).A07() >= C18N.A0B(C1CO.A04(c0m4), 72622730130556029L)) {
                    if (!C141886kM.A00(c141886kM).A0C()) {
                        return;
                    }
                    if (System.currentTimeMillis() - C141886kM.A00(c141886kM).A05() < timeUnit.toMillis(C18N.A0B(C1CO.A04(c0m4), 72622730130359419L))) {
                        return;
                    }
                    long jA06 = C141886kM.A00(c141886kM).A06();
                    C141886kM.A00(c141886kM).A08();
                    C141886kM.A00(c141886kM).A09();
                    C141886kM.A00(c141886kM).A0A(jA06 + 1);
                }
            }
            String str2 = c5w2.A08;
            this.A00 = str2;
            CV4 cv43 = (CV4) C273418w.A0D(this.A06);
            String str3 = c5w2.A03;
            C24750yX.A0G(str2, 0);
            C03R c03r2 = cv43.A02;
            if (!C24750yX.areEqual(c03r2 != null ? c03r2.first : null, str2)) {
                InterfaceC880948m interfaceC880948m4 = cv43.A03;
                if (interfaceC880948m4 != null) {
                    interfaceC880948m4.ADv(null);
                }
                cv43.A03 = AbstractC42681u7.A02(null, null, new C29022Dlk(cv43, str3, str2, (InterfaceC09350Kg) null, 6), AbstractC93754aD.A10(), 3);
                return;
            }
            C27450CvJ c27450CvJ2 = cv43.A01;
            if (c27450CvJ2 != null) {
                C03R c03r3 = cv43.A02;
                c27450CvJ2.A00(str2, c03r3 != null ? AbstractC22356AkH.A00(c03r3) : 0.0d);
            }
        }
    }
}
