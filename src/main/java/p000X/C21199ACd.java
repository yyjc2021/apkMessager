package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.translation.piiredaction.PiiRedaction;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.ACd, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21199ACd implements InterfaceC22167Agv {
    public final View A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final ThreadKey A08;
    public final MigColorScheme A09;
    public final C9ZB A0A;
    public final C4H5 A0B;
    public final InterfaceC90084Ig A0C;
    public final AIA A0D;

    public C21199ACd(View view, FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, C4H5 c4h5, InterfaceC90084Ig interfaceC90084Ig) {
        C18Q.A0W(threadKey, fbUserSession, migColorScheme);
        AbstractC93754aD.A1M(interfaceC90084Ig, c4h5);
        this.A08 = threadKey;
        this.A01 = fbUserSession;
        this.A09 = migColorScheme;
        this.A00 = view;
        this.A0C = interfaceC90084Ig;
        this.A0B = c4h5;
        this.A07 = AbstractC165607oQ.A0M();
        this.A04 = C273318u.A00(69474);
        this.A05 = C273518x.A00(16469);
        this.A02 = AbstractC93734aB.A0W();
        this.A06 = C273318u.A00(69321);
        this.A03 = C273518x.A00(66247);
        this.A0A = C9ZB.A0p;
        this.A0D = new AIA(this, 5);
    }

    public static final void A00(C41681s6 c41681s6, C21199ACd c21199ACd, InterfaceC21908AcS interfaceC21908AcS) {
        C6Ed c6Ed;
        C6Ed c6Ed2;
        FbUserSession fbUserSession = c21199ACd.A01;
        C1280361h c1280361h = (C1280361h) AbstractC29061Hl.A06(fbUserSession, 68560);
        ThreadKey threadKey = c21199ACd.A08;
        C5O2 c5o2Aid = c1280361h.Aid(threadKey);
        C61Y c61y = c5o2Aid.A01;
        C24750yX.A0G(c61y, 2);
        C201049gH c201049gH = new C201049gH();
        c201049gH.A01 = c5o2Aid;
        c201049gH.A00 = c61y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.text.TextMessage");
        C5W2 c5w2 = (C5W2) interfaceC164647mX;
        C131006Ej c131006Ej = c131016Ek.A01;
        C130986Ec c130986Ec = (C130986Ec) c131006Ej.A01.A00(C130986Ec.A01);
        Integer num = null;
        if (c131006Ej.A06) {
            Integer num2 = (c130986Ec == null || (c6Ed2 = c130986Ec.A00) == null) ? null : c6Ed2.A00;
            Integer num3 = C0RG.A0C;
            if (num2 == num3) {
                c201049gH.A00(c5w2, C0RG.A0N);
                return;
            }
            if (c130986Ec != null && (c6Ed = c130986Ec.A00) != null) {
                num = c6Ed.A00;
            }
            if (num == C0RG.A0N) {
                c201049gH.A00(c5w2, num3);
                return;
            }
        }
        c201049gH.A00(c5w2, C0RG.A01);
        Context contextA00 = C41681s6.A00(c41681s6);
        AEH aeh = (AEH) AbstractC29061Hl.A06(fbUserSession, 69473);
        String strA03 = C24750yX.A03(((C1D3) C273418w.A0D(c21199ACd.A05)).A04());
        C29979E3u c29979E3u = new C29979E3u(44, contextA00, c5w2, c21199ACd, c201049gH);
        C0M4 c0m4 = c21199ACd.A06.A00;
        A2F a2f = (A2F) c0m4.get();
        String str = c5w2.A08;
        C2M9 c2m9 = threadKey.A06;
        C24750yX.A0B(c2m9);
        a2f.A01(c2m9, str);
        if (!threadKey.A15()) {
            aeh.CrC(str, strA03, c29979E3u, threadKey.A04);
            return;
        }
        A2F a2f2 = (A2F) c0m4.get();
        C24750yX.A0G(str, 0);
        C273418w.A0C(a2f2.A00).markerAnnotate(302907393, str.hashCode(), "is_graphql", false);
        long j = Long.parseLong(str);
        String str2 = c5w2.A03;
        C203329kb c203329kb = PiiRedaction.Companion;
        String redactedMessage = PiiRedaction.getRedactedMessage(str2, String.valueOf(j));
        C29714Dx7 c29714Dx7 = new C29714Dx7(6, j, c29979E3u, aeh);
        MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(aeh.A01);
        C187208rO c187208rO = new C187208rO(c29714Dx7, 32);
        C22388Ako c22388Ako = new C22388Ako((Function1) c29714Dx7, 133);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22388Ako);
        mailboxFutureImplA04.D4A(c187208rO);
        if (interfaceExecutorC879147rA0P.CtE(new S0K(mailboxFeature, mailboxFutureImplA06, mailboxFutureImplA04, strA03, redactedMessage, 2, j))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
        mailboxFutureImplA06.cancel(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    @Override // p000X.InterfaceC22167Agv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C209489xe AL5(InterfaceC21908AcS interfaceC21908AcS) {
        int i;
        Integer num;
        C6Ed c6Ed;
        C6Ed c6Ed2;
        C6Ed c6Ed3;
        C131006Ej c131006Ej = AbstractC165627oS.A11(interfaceC21908AcS).A01;
        C130986Ec c130986Ec = (C130986Ec) c131006Ej.A01.A00(C130986Ec.A01);
        boolean z = c131006Ej.A06;
        Integer num2 = null;
        if (z) {
            if (((c130986Ec == null || (c6Ed3 = c130986Ec.A00) == null) ? null : c6Ed3.A00) == C0RG.A0C) {
                i = 2132025740;
            } else {
                i = 2132025741;
                if (((c130986Ec == null || (c6Ed2 = c130986Ec.A00) == null) ? null : c6Ed2.A00) != C0RG.A0N) {
                }
            }
        } else {
            i = 2132025748;
        }
        C273418w.A0G(this.A06);
        FbUserSession fbUserSession = this.A01;
        ThreadKey threadKey = this.A08;
        if (z) {
            if (c130986Ec != null && (c6Ed = c130986Ec.A00) != null) {
                num2 = c6Ed.A00;
            }
            num = C0RG.A0C;
            if (num2 != num) {
            }
        } else {
            num = C0RG.A00;
        }
        A2F.A00(fbUserSession, threadKey, num);
        C186938qr c186938qrA00 = C186938qr.A00();
        c186938qrA00.A02(this.A0D);
        C9ZB c9zb = this.A0A;
        c186938qrA00.A06 = c9zb;
        C2N6.A07(c9zb, "type");
        c186938qrA00.A04 = i;
        c186938qrA00.A00 = R.attr._name_removed__res_0x7f040bca;
        return C186938qr.A01(EnumC34131dQ.A7g, AbstractC165617oR.A0D(this.A07), c186938qrA00);
    }

    @Override // p000X.InterfaceC22167Agv
    public C9ZB BLS() {
        return this.A0A;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ce A[RETURN] */
    @Override // p000X.InterfaceC22167Agv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BWn(Capabilities capabilities, InterfaceC164647mX interfaceC164647mX) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC164647mX, capabilities);
        C206899re c206899re = (C206899re) C273418w.A0D(this.A04);
        FbUserSession fbUserSession = this.A01;
        ThreadKey threadKey = this.A08;
        if (interfaceC164647mX instanceof C5W2) {
            C5W2 c5w2 = (C5W2) interfaceC164647mX;
            String str = c5w2.A03;
            if (!AbstractC18130li.A0Q(str) && !c5w2.A04 && AbstractC165607oQ.A1Z(interfaceC164647mX) && !c5w2.A0F) {
                C0M4 c0m4 = c206899re.A01.A00;
                List listA00 = ((C1280261g) c0m4.get()).A00();
                C0M4 c0m42 = c206899re.A00.A00;
                if (!listA00.contains(((C1D3) c0m42.get()).A04().toString())) {
                    C1C7.A02(null, fbUserSession, 68022);
                    if (C18N.A1X(C1CO.A08(), 36326163374955478L)) {
                        CYC cyc = (CYC) C1C7.A05(fbUserSession, 83268);
                        if (cyc.A00 != null) {
                            C46107LqW c46107LqWA00 = cyc.A00(str);
                            if (!((C1D3) c0m42.get()).A04().getLanguage().equals(C24750yX.A04(((BRY) c46107LqWA00.A00).A01.toString())) || r1.A00 < ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37170588305326899L)) {
                            }
                        } else {
                            AbstractC93734aB.A1F(16436).execute(new RunnableC21503APf(cyc));
                        }
                        if (!((C1280261g) c0m4.get()).A03(threadKey)) {
                            return zA0Q;
                        }
                    } else if (!((C1280261g) c0m4.get()).A03(threadKey)) {
                    }
                }
            }
        }
        return false;
    }
}
