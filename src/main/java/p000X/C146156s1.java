package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessagesContainerLayoutCreateEnd;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.6s1 */
/* loaded from: classes4.dex */
public final class C146156s1 extends C1H4 {
    public static final InterfaceC89594Fw A0m;
    public final FbUserSession A00;
    public final C62082rd A01;
    public final AbstractC90674Kz A02;
    public final C184748mW A03;
    public final C52082Sn A04;
    public final ThreadKey A05;
    public final C144646pA A06;
    public final C144716pH A07;
    public final C5OA A08;
    public final AbstractC1727184t A09;
    public final C146086rt A0A;
    public final C6BA A0B;
    public final C144816pR A0C;
    public final C4H5 A0D;
    public final C47E A0E;
    public final InterfaceC875945w A0F;
    public final C144976pi A0G;
    public final HeterogeneousMap A0H;
    public final InterfaceC22138AgO A0I;
    public final C143536nK A0J;
    public final InterfaceC164637mW A0K;
    public final MailboxThreadSourceKey A0L;
    public final C144656pB A0M;
    public final C169137vQ A0N;
    public final InterfaceC22249AiT A0O;
    public final InterfaceC90084Ig A0P;
    public final InterfaceC22242AiM A0Q;
    public final C169147vR A0R;
    public final C144736pJ A0S;
    public final C144636p9 A0T;
    public final EA0 A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final int A0X;
    public final InterfaceC118555i8 A0Y;
    public final C144996pk A0Z;
    public final C140666i4 A0a;
    public final C6Z1 A0b;
    public final C144986pj A0c;
    public final InterfaceC22147AgX A0d;
    public final C143636nW A0e;
    public final List A0f;
    public final List A0g;
    public final boolean A0h;
    public final boolean A0i;
    public final boolean A0j;
    public final boolean A0k;
    public final boolean A0l;
    public final boolean isKeyboardOpen;

    static {
        OvershootInterpolator overshootInterpolator = new OvershootInterpolator(1.0f);
        InterfaceC89594Fw interfaceC89594Fw = AbstractC51872Rq.A01;
        A0m = new C2S0(overshootInterpolator, 250);
    }

    public C146156s1(FbUserSession fbUserSession, C62082rd c62082rd, AbstractC90674Kz abstractC90674Kz, C184748mW c184748mW, C52082Sn c52082Sn, InterfaceC118555i8 interfaceC118555i8, C144996pk c144996pk, ThreadKey threadKey, C144646pA c144646pA, C144716pH c144716pH, C5OA c5oa, AbstractC1727184t abstractC1727184t, C146086rt c146086rt, C6BA c6ba, C140666i4 c140666i4, C144816pR c144816pR, C6Z1 c6z1, C4H5 c4h5, C47E c47e, InterfaceC875945w interfaceC875945w, C144986pj c144986pj, C144976pi c144976pi, HeterogeneousMap heterogeneousMap, InterfaceC22138AgO interfaceC22138AgO, C143536nK c143536nK, InterfaceC164637mW interfaceC164637mW, InterfaceC22147AgX interfaceC22147AgX, MailboxThreadSourceKey mailboxThreadSourceKey, C143636nW c143636nW, C144656pB c144656pB, C169137vQ c169137vQ, InterfaceC22249AiT interfaceC22249AiT, InterfaceC90084Ig interfaceC90084Ig, InterfaceC22242AiM interfaceC22242AiM, C169147vR c169147vR, C144736pJ c144736pJ, C144636p9 c144636p9, EA0 ea0, List list, List list2, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        C24750yX.A0G(c143636nW, 1);
        C18P.A1K(mailboxThreadSourceKey, c52082Sn);
        C24750yX.A0G(interfaceC22147AgX, 6);
        C24750yX.A0G(c6ba, 8);
        AbstractC93764aE.A0l(15, c140666i4, c144816pR, interfaceC22242AiM);
        C24750yX.A0G(c4h5, 22);
        C24750yX.A0G(interfaceC875945w, 23);
        C24750yX.A0G(c146086rt, 26);
        C24750yX.A0G(interfaceC164637mW, 29);
        C24750yX.A0G(c62082rd, 31);
        C24750yX.A0G(interfaceC90084Ig, 32);
        C24750yX.A0G(c47e, 33);
        C24750yX.A0G(abstractC90674Kz, 35);
        C24750yX.A0G(c144636p9, 37);
        C24750yX.A0G(c144646pA, 38);
        C24750yX.A0G(c144656pB, 39);
        C24750yX.A0G(c144976pi, 42);
        C24750yX.A0G(c144986pj, 43);
        C24750yX.A0G(c184748mW, 44);
        C24750yX.A0G(c144996pk, 46);
        C24750yX.A0G(interfaceC22138AgO, 49);
        this.A0e = c143636nW;
        this.A0i = z;
        this.A05 = threadKey;
        this.A0L = mailboxThreadSourceKey;
        this.A04 = c52082Sn;
        this.A0d = interfaceC22147AgX;
        this.A0O = interfaceC22249AiT;
        this.A0B = c6ba;
        this.A0g = list;
        this.A0f = list2;
        this.A0Y = interfaceC118555i8;
        this.A0R = c169147vR;
        this.A0S = c144736pJ;
        this.A0b = c6z1;
        this.A0a = c140666i4;
        this.A0C = c144816pR;
        this.A0Q = interfaceC22242AiM;
        this.A0j = z2;
        this.A0k = z3;
        this.A0W = z4;
        this.A0V = z5;
        this.A0D = c4h5;
        this.A0F = interfaceC875945w;
        this.A0h = z6;
        this.A0X = i;
        this.A0A = c146086rt;
        this.A08 = c5oa;
        this.A07 = c144716pH;
        this.A0K = interfaceC164637mW;
        this.A0U = ea0;
        this.A01 = c62082rd;
        this.A0P = interfaceC90084Ig;
        this.A0E = c47e;
        this.A00 = fbUserSession;
        this.A02 = abstractC90674Kz;
        this.A0H = heterogeneousMap;
        this.A0T = c144636p9;
        this.A06 = c144646pA;
        this.A0M = c144656pB;
        this.A0N = c169137vQ;
        this.A09 = abstractC1727184t;
        this.A0G = c144976pi;
        this.A0c = c144986pj;
        this.A03 = c184748mW;
        this.A0J = c143536nK;
        this.A0Z = c144996pk;
        this.isKeyboardOpen = z7;
        this.A0l = z8;
        this.A0I = interfaceC22138AgO;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04a3  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        InterfaceC78173k9 interfaceC78173k9;
        boolean zAc4;
        long j;
        boolean zAc42;
        long j2;
        C9NY c9ny;
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(AbstractC480329m.A00(c479229a), 66203);
        AbstractC272018e.A05(69026);
        final Context contextA00 = AbstractC480329m.A00(c479229a);
        final FbUserSession fbUserSession = this.A00;
        C43621vt c43621vt = new C43621vt(fbUserSession, contextA00) { // from class: X.62Q
            public final C273418w A00;

            {
                C24750yX.A0G(fbUserSession, 2);
                this.A00 = AbstractC29061Hl.A00(contextA00, fbUserSession, 69185);
                ((C4Hv) this).A00 = false;
            }

            @Override // p000X.C43621vt, p000X.C4Hv
            public boolean A0R(C44C c44c) {
                C24750yX.A0G(c44c, 0);
                View view = c44c.A0I;
                C24750yX.A0B(view);
                if (view.findViewWithTag("369239383222810") == null) {
                    Object tag = view.getTag();
                    if (!C24750yX.areEqual(tag != null ? tag.toString() : null, "THREAD_HEADER")) {
                        return super.A0R(c44c);
                    }
                }
                A0J(c44c);
                A0O(c44c);
                if (A0B()) {
                    return true;
                }
                A06();
                return true;
            }

            @Override // p000X.C43621vt, p000X.C4Hv
            public boolean A0S(C44C c44c) {
                C61R c61r;
                C24750yX.A0G(c44c, 0);
                C61P c61p = (C61P) this.A00.A00.get();
                synchronized (c61p) {
                    c61r = c61p.A01;
                }
                if (c61r == null || !(!c61r.A00.A06.isEmpty())) {
                    return super.A0S(c44c);
                }
                A0N(c44c);
                A0Q(c44c);
                if (A0B()) {
                    return true;
                }
                A06();
                return true;
            }

            @Override // p000X.C43621vt, p000X.C4Hv
            public boolean A0T(C44C c44c, int i, int i2, int i3, int i4) {
                C61R c61r;
                C61P c61p = (C61P) this.A00.A00.get();
                synchronized (c61p) {
                    c61r = c61p.A01;
                }
                if (c61r == null || !(!c61r.A00.A06.isEmpty())) {
                    return super.A0T(c44c, i, i2, i3, i4);
                }
                A0L(c44c);
                A0P(c44c);
                if (A0B()) {
                    return true;
                }
                A06();
                return true;
            }
        };
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C272118f.A01(68586);
        C41681s6 c41681s6 = c479229a.A06;
        Resources resources = c41681s6.A0C.getResources();
        C24750yX.A0C(resources);
        C272118f.A01(82605);
        C2JG c2jgA00 = C2JB.A00(c479229a, C147396uA.A00);
        C2JI.A00(c479229a, new C186688qS(19, c2jgA00, this), new Object[]{this.A0C});
        C2J4.A00(c479229a, new C186648qN(this, 9), new Object[]{fbUserSession});
        C146146rz c146146rz = (C146146rz) AbstractC51082Nu.A00(c479229a, this.A0Q.AcJ());
        C2JG c2jgA002 = C2JB.A00(c479229a, C147546uQ.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C147556uR.A00);
        C5OA c5oa = this.A08;
        ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) C2J4.A00(c479229a, new C186648qN(this, 15), new Object[]{c5oa});
        HeterogeneousMap heterogeneousMap = this.A0H;
        int iIntValue = ((Number) C2J4.A00(c479229a, new C186688qS(24, migColorScheme, this), new Object[]{migColorScheme, heterogeneousMap})).intValue();
        ThreadKey threadKey = this.A05;
        int iIntValue2 = ((Number) C2J4.A00(c479229a, new C186768qa(3, c479229a, this, threadThemeInfo, migColorScheme), new Object[]{threadThemeInfo, migColorScheme, threadKey, heterogeneousMap})).intValue();
        Uri uri = (Uri) C2J4.A00(c479229a, new C186688qS(23, threadThemeInfo, this), new Object[]{threadThemeInfo, threadKey, heterogeneousMap});
        Uri uri2 = (Uri) C2J4.A00(c479229a, new C186688qS(22, threadThemeInfo, this), new Object[]{threadThemeInfo, threadKey, fbUserSession, heterogeneousMap});
        Object objA00 = C2J4.A00(c479229a, new C186648qN(threadThemeInfo, 10), new Object[]{threadThemeInfo});
        boolean zBooleanValue = ((Boolean) C2J4.A00(c479229a, new C186648qN(objA00, 13), new Object[]{objA00})).booleanValue();
        C147656ub c147656ub = (C147656ub) C2J4.A00(c479229a, C147646ua.A00, new Object[0]);
        EnumC40731qI enumC40731qI = (EnumC40731qI) C2J4.A00(c479229a, new C186648qN(c479229a, 8), new Object[0]);
        C147666uc c147666uc = (C147666uc) C2J4.A00(c479229a, new C186648qN(this, 14), new Object[]{threadKey});
        C146086rt c146086rt = this.A0A;
        C143536nK c143536nK = this.A0J;
        C144716pH c144716pH = this.A07;
        InterfaceC164637mW interfaceC164637mW = this.A0K;
        EA0 ea0 = this.A0U;
        C62082rd c62082rd = this.A01;
        InterfaceC90084Ig interfaceC90084Ig = this.A0P;
        C4H5 c4h5 = this.A0D;
        C47E c47e = this.A0E;
        C52082Sn c52082Sn = this.A04;
        C144736pJ c144736pJ = zBooleanValue ? this.A0S : null;
        C6BA c6ba = this.A0B;
        AbstractC90674Kz abstractC90674Kz = this.A02;
        InterfaceC875945w interfaceC875945w = this.A0F;
        InterfaceC22138AgO interfaceC22138AgO = this.A0I;
        C168337u4 c168337u4 = (C168337u4) C2J4.A00(c479229a, new C186688qS(25, c479229a, this), new Object[]{c146086rt, c5oa, c143536nK, c144716pH, interfaceC164637mW, ea0, c62082rd, interfaceC90084Ig, c4h5, c47e, threadKey, fbUserSession, c52082Sn, c144736pJ, c6ba, abstractC90674Kz, interfaceC875945w, heterogeneousMap, interfaceC22138AgO});
        EnumC51922Rv enumC51922Rv = EnumC51922Rv.LOCAL;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "JUMP_PILL_BOTTOM_TRANSITION_KEY");
        AnonymousClass488 anonymousClass488 = C2IU.A08;
        c51932RwA00.A03(anonymousClass488);
        Integer num = C0RG.A0N;
        c51932RwA00.A04(new C125505vU(num, 50.0f));
        c51932RwA00.A02 = A0m;
        c51932RwA00.A03(C2IU.A00);
        c51932RwA00.A02(0.0f);
        C2S1.A00(c479229a, c51932RwA00);
        C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, "JUMP_PILL_TOP_TRANSITION_KEY");
        c51932RwA002.A03(anonymousClass488);
        c51932RwA002.A01(-250.0f);
        c51932RwA002.A02(-250.0f);
        c51932RwA002.A02 = new C2S0(400);
        C2S1.A00(c479229a, c51932RwA002);
        C2JI.A00(c479229a, new C186688qS(20, objA00, this), new Object[]{this.A0R, objA00});
        C2JI.A00(c479229a, new C186688qS(21, threadThemeInfo, this), new Object[]{threadThemeInfo});
        InterfaceC22249AiT interfaceC22249AiT = this.A0O;
        C2JI.A00(c479229a, new C186648qN(this, 7), new Object[]{interfaceC22249AiT.Ae2(), this.A03});
        C29Y c29y = C29X.A02;
        Integer num2 = C0RG.A00;
        C196329Nb c196329Nb = null;
        C29X c29x = new C29X(null, new C61692qy(num2, new C480229l(iIntValue), 2));
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C41681s6 c41681s62 = c2h4.A00;
        C168397uA c168397uA = new C168397uA(c41681s62, new C168387u9());
        c168397uA.A2P(fbUserSession);
        boolean zA1S = threadKey.A1S();
        C168387u9 c168387u9 = c168397uA.A01;
        c168387u9.A0h = zA1S;
        c168387u9.A0a = false;
        c168387u9.A06 = c43621vt;
        c168387u9.A0R = this.A0e;
        c168397uA.A0Y(1.0f);
        c168387u9.A0N = c6ba;
        c168397uA.A15(iIntValue2);
        c168387u9.A04 = uri;
        c168387u9.A03 = uri2;
        c168397uA.A2Q(C2H5.A0H(c41681s62, null, new C29X(null, new C61682qx(C0RG.A0C, 0, Double.doubleToRawLongBits(EnumC45451zD.A07.A00()))), null, null, null, null, null, false));
        c168387u9.A0W = "DEFAULT_FOOTER_COMPONENT_KEY";
        c168387u9.A0d = this.A0i;
        c168387u9.A0K = c52082Sn;
        c168387u9.A0T = c168337u4;
        c168397uA.A2R(this.A0d);
        c168397uA.A2S(interfaceC22249AiT);
        c168387u9.A0E = new C49332Fj(new C186608qJ(this, 42));
        c168387u9.A0G = new C49332Fj(new C186668qQ(14, c147656ub, this));
        c168387u9.A0H = new C49332Fj(new C187548ry(c2jgA003, this, c147656ub, enumC40731qI, threadThemeInfo));
        c168387u9.A0I = new C49332Fj(new C186608qJ(this, 43));
        c168387u9.A0F = new C49332Fj(new C186608qJ(this, 44));
        c168387u9.A0J = new C49332Fj(new C186608qJ(this, 45));
        c168387u9.A0B = new C49332Fj(new C186608qJ(this, 46));
        c168387u9.A0C = new C49332Fj(new C186668qQ(15, c2jgA002, this));
        c168387u9.A0D = new C49332Fj(new C186608qJ(this, 47));
        c168387u9.A0n = true;
        c168387u9.A0f = !C24750yX.areEqual(interfaceC22249AiT.AZ0(), C130566Ck.A03);
        c168387u9.A0M = this.A0Y;
        c168397uA.A0q(100.0f);
        c168397uA.A0b(100.0f);
        List list = this.A0g;
        if (list != null) {
            if (c168387u9.A0Y.isEmpty()) {
                c168387u9.A0Y = list;
            } else {
                c168387u9.A0Y.addAll(list);
            }
        }
        c168387u9.A0Z = this.A0f;
        c168387u9.A05 = C135886Ys.A00;
        c168387u9.A0V = zBooleanValue ? this.A0S : null;
        c168387u9.A0P = interfaceC22138AgO;
        c168387u9.A0j = this.A0j;
        c168387u9.A0k = this.A0k;
        c168387u9.A0l = this.A0W;
        c168387u9.A0c = this.A0h;
        c168387u9.A0m = this.A0l;
        c168387u9.A01 = this.A0X;
        c168387u9.A0U = c147666uc;
        c168387u9.A0O = this.A0b;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        c168387u9.A0g = mobileConfigUnsafeContext.Ac4(36323255682158707L);
        c168387u9.A0i = mobileConfigUnsafeContext.Ac4(36323715243659855L);
        C24750yX.A0G(fbUserSession, 0);
        c168387u9.A0b = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325549194369630L);
        c168387u9.A0e = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325549194435167L);
        C02M.A05("MessagesContainerRootComponent.createLayoutHandlerFactory", -709892382);
        try {
            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325549194828385L) || ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325549196532334L)) {
                C02M.A00(1272308321);
                interfaceC78173k9 = null;
            } else {
                final C273418w c273418wA00 = C273518x.A00(68568);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325549195549286L)) {
                    ((AnonymousClass469) C272118f.A01(16407)).execute(new Runnable() { // from class: X.83n
                        public static final String __redex_internal_original_name = "MessagesContainerRootComponent$createLayoutHandlerFactory$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C273418w c273418w = c273418wA00;
                            InterfaceC89594Fw interfaceC89594Fw = C146156s1.A0m;
                            C6F5 c6f5 = (C6F5) ((C1723583c) c273418w.A00.get()).A00.getValue();
                            C02M.A05("ThreadPoolLayoutHandler.mayPreStartCorePoolThreads", -1444196579);
                            try {
                                if (c6f5.A00) {
                                    c6f5.A01.prestartAllCoreThreads();
                                    c6f5.A00 = false;
                                }
                                C02M.A00(-899787039);
                            } catch (Throwable th) {
                                C02M.A00(2108877589);
                                throw th;
                            }
                        }
                    });
                }
                interfaceC78173k9 = new InterfaceC78173k9() { // from class: X.83o
                    @Override // p000X.InterfaceC78173k9
                    public InterfaceC873444p AKm(C4Ln c4Ln) {
                        C273418w c273418w = c273418wA00;
                        InterfaceC89594Fw interfaceC89594Fw = C146156s1.A0m;
                        return (C6F5) ((C1723583c) c273418w.A00.get()).A00.getValue();
                    }

                    @Override // p000X.InterfaceC78173k9
                    public boolean D98(C4Ln c4Ln, C4Ln c4Ln2) {
                        return false;
                    }
                };
                C02M.A00(-1765727518);
            }
            c168387u9.A0L = interfaceC78173k9;
            C4A5 c4a5A03 = C1CO.A03();
            if (zA1S) {
                j = 72342169981428069L;
            } else {
                if (!threadKey.A19()) {
                    zAc4 = false;
                    c168387u9.A0p = zAc4;
                    C4A5 c4a5A032 = C1CO.A03();
                    if (!zA1S) {
                        j2 = 72342169981559143L;
                    } else {
                        if (!threadKey.A19()) {
                            zAc42 = false;
                            c168387u9.A0o = zAc42;
                            String strA0z = threadKey.A0z();
                            C24750yX.A0C(strA0z);
                            c168387u9.A0X = AbstractC10760Rg.A0Z("theme_background_video", strA0z);
                            c2h4.A00(c168397uA.A2N());
                            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343462766192596L)) {
                                c2h4.A00(new C24917BnW(c29y, this.A0a, migColorScheme));
                            } else {
                                if (C24750yX.areEqual(c2jgA00.A00(), C147406uB.A01)) {
                                    c9ny = null;
                                } else {
                                    C29X c29x2 = new C29X(new C29X(new C29X(new C29X(new C29X(null, new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1)), new C61692qy(num2, C28u.CENTER, 1)), new C61682qx(num, 1, AbstractC480029j.A05(c2h4, EnumC45451zD.A03.sizeRes))), new C61682qx(C0RG.A0G, 0, AbstractC480029j.A05(c2h4, EnumC45451zD.A06.sizeRes))), new C123305rI(c41681s62, enumC51922Rv, "JUMP_PILL_TOP_TRANSITION_KEY"));
                                    String quantityString = resources.getQuantityString(R.plurals._name_removed__res_0x7f12013a, 0, 0);
                                    C24750yX.A0C(quantityString);
                                    c9ny = new C9NY(fbUserSession, c29x2, (C147406uB) c2jgA00.A00(), migColorScheme, quantityString, new C186648qN(this, 11), new C186648qN(this, 12));
                                }
                                c2h4.A00(c9ny);
                            }
                            if (c146146rz.A0G) {
                                c196329Nb = new C196329Nb(fbUserSession, new C29X(new C29X(new C29X(null, new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1)), new C123305rI(c41681s62, enumC51922Rv, "JUMP_PILL_BOTTOM_TRANSITION_KEY")), new C61692qy(C0RG.A1G, new C186728qW(4, this, c2jgA002, c146146rz), 2)), migColorScheme, c4h5, c146146rz, threadThemeInfo != null ? Integer.valueOf(threadThemeInfo.A05) : null, AbstractC480029j.A08(c2h4, 2132019355), C160417fT.A00);
                            }
                            c2h4.A00(c196329Nb);
                            C26T c26tA0H = C2H5.A0H(c41681s6, c2h4, c29x, null, null, null, null, null, false);
                            C25W.A01(null, new MessagesContainerLayoutCreateEnd(threadKey.A0z().hashCode()));
                            return c26tA0H;
                        }
                        j2 = 72342169981624680L;
                    }
                    zAc42 = ((MobileConfigUnsafeContext) c4a5A032).Ac4(j2);
                    c168387u9.A0o = zAc42;
                    String strA0z2 = threadKey.A0z();
                    C24750yX.A0C(strA0z2);
                    c168387u9.A0X = AbstractC10760Rg.A0Z("theme_background_video", strA0z2);
                    c2h4.A00(c168397uA.A2N());
                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343462766192596L)) {
                    }
                    if (c146146rz.A0G) {
                    }
                    c2h4.A00(c196329Nb);
                    C26T c26tA0H2 = C2H5.A0H(c41681s6, c2h4, c29x, null, null, null, null, null, false);
                    C25W.A01(null, new MessagesContainerLayoutCreateEnd(threadKey.A0z().hashCode()));
                    return c26tA0H2;
                }
                j = 72342169981493606L;
            }
            zAc4 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(j);
            c168387u9.A0p = zAc4;
            C4A5 c4a5A0322 = C1CO.A03();
            if (!zA1S) {
            }
            zAc42 = ((MobileConfigUnsafeContext) c4a5A0322).Ac4(j2);
            c168387u9.A0o = zAc42;
            String strA0z22 = threadKey.A0z();
            C24750yX.A0C(strA0z22);
            c168387u9.A0X = AbstractC10760Rg.A0Z("theme_background_video", strA0z22);
            c2h4.A00(c168397uA.A2N());
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343462766192596L)) {
            }
            if (c146146rz.A0G) {
            }
            c2h4.A00(c196329Nb);
            C26T c26tA0H22 = C2H5.A0H(c41681s6, c2h4, c29x, null, null, null, null, null, false);
            C25W.A01(null, new MessagesContainerLayoutCreateEnd(threadKey.A0z().hashCode()));
            return c26tA0H22;
        } catch (Throwable th) {
            C02M.A00(1778434998);
            throw th;
        }
    }
}
