package p000X;

import android.content.Context;
import android.os.Parcelable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.MinPrimarySortKeyParamsMetadata;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.6p3 */
/* loaded from: classes4.dex */
public final class C144576p3 {
    public LithoView A00;
    public InterfaceC164817mo A01;
    public NQ2 A02;
    public boolean A03;
    public boolean A04;
    public final Context A05;
    public final LifecycleOwner A06;
    public final FbUserSession A07;
    public final C62082rd A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C41681s6 A0D;
    public final ThreadKey A0E;
    public final C144586p4 A0F;
    public final MailboxThreadSourceKey A0G;
    public final C0K4 A0H;
    public final AbstractC10740Re A0I;
    public final C4CK A0J;
    public final AbstractC90674Kz A0K;
    public final AbstractC1727184t A0L;
    public final C6BA A0M;
    public final InterfaceC875945w A0N;
    public final HeterogeneousMap A0O;
    public final C143536nK A0P;
    public final InterfaceC164637mW A0Q;
    public final C144566p2 A0R;
    public final C143636nW A0S;
    public final InterfaceC90084Ig A0T;
    public final InterfaceC22242AiM A0U;
    public final EA0 A0V;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C144576p3(final Context context, AbstractC10740Re abstractC10740Re, LifecycleOwner lifecycleOwner, C4CK c4ck, final FbUserSession fbUserSession, C62082rd c62082rd, AbstractC90674Kz abstractC90674Kz, C41681s6 c41681s6, final ThreadKey threadKey, AbstractC1727184t abstractC1727184t, C6BA c6ba, InterfaceC875945w interfaceC875945w, HeterogeneousMap heterogeneousMap, C143536nK c143536nK, InterfaceC164637mW interfaceC164637mW, C144566p2 c144566p2, MailboxThreadSourceKey mailboxThreadSourceKey, C143636nW c143636nW, InterfaceC90084Ig interfaceC90084Ig, InterfaceC22242AiM interfaceC22242AiM, EA0 ea0) {
        C169137vQ c169137vQ;
        C51542Ov8 c51542Ov8;
        C9AO c9ao;
        boolean z;
        InterfaceC165487o4 c21407ALn;
        C24750yX.A0J(c41681s6, c6ba);
        C24750yX.A0G(interfaceC22242AiM, 21);
        this.A05 = context;
        this.A0D = c41681s6;
        this.A0M = c6ba;
        this.A08 = c62082rd;
        this.A06 = lifecycleOwner;
        this.A0T = interfaceC90084Ig;
        this.A0E = threadKey;
        this.A0G = mailboxThreadSourceKey;
        this.A07 = fbUserSession;
        this.A0R = c144566p2;
        this.A0Q = interfaceC164637mW;
        this.A0S = c143636nW;
        this.A0N = interfaceC875945w;
        this.A0K = abstractC90674Kz;
        this.A0V = ea0;
        this.A0L = abstractC1727184t;
        this.A0O = heterogeneousMap;
        this.A0P = c143536nK;
        this.A0I = abstractC10740Re;
        this.A0J = c4ck;
        this.A0U = interfaceC22242AiM;
        this.A0C = C273318u.A00(66060);
        this.A09 = C273518x.A00(67031);
        this.A0H = AnonymousClass016.A00(C0RG.A01, new C22382Aki(this, 10));
        this.A0B = C273518x.A00(66918);
        this.A0A = C273518x.A00(68586);
        C144586p4 c144586p4 = new C144586p4();
        c144586p4.A00 = context;
        c144586p4.A0P = c6ba;
        c144586p4.A0A = c62082rd;
        c144586p4.A0k = interfaceC90084Ig;
        c144586p4.A0L = threadKey;
        c144586p4.A0g = mailboxThreadSourceKey;
        c144586p4.A09 = fbUserSession;
        c144586p4.A0d = c144566p2;
        c144586p4.A0c = interfaceC164637mW;
        c144586p4.A0h = c143636nW;
        c144586p4.A0W = interfaceC875945w;
        c144586p4.A0B = abstractC90674Kz;
        c144586p4.A0p = ea0;
        c144586p4.A0O = abstractC1727184t;
        c144586p4.A0Z = heterogeneousMap;
        c144586p4.A0b = c143536nK;
        c144586p4.A02 = lifecycleOwner;
        c144586p4.A01 = abstractC10740Re;
        c144586p4.A03 = c4ck;
        c144586p4.A0l = interfaceC22242AiM;
        c144586p4.A0F = C273318u.A00(66062);
        c144586p4.A0E = C273318u.A00(66060);
        c144586p4.A0G = C273318u.A00(68997);
        c144586p4.A0C = C273318u.A00(82937);
        C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
        c144586p4.A0I = c34781ei;
        c144586p4.A0J = (C45401z8) C272118f.A01(67779);
        c144586p4.A0H = C273318u.A00(66216);
        boolean zA0Y = ThreadKey.A0Y(threadKey);
        c144586p4.A0t = zA0Y;
        C273418w.A0G(c144586p4.A0G);
        C144636p9 c144636p9 = new C144636p9(context, fbUserSession, zA0Y ? C144626p8.A00 : C87S.A00);
        c144586p4.A0o = c144636p9;
        boolean zA1S = threadKey.A1S();
        if (zA1S) {
            c169137vQ = new C169137vQ();
            c169137vQ.A01 = interfaceC875945w;
            c169137vQ.A00 = C273318u.A00(16419);
            c169137vQ.A02 = new AtomicBoolean();
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            c169137vQ.A03 = new AtomicReference(C35811gf.A02());
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c169137vQ = null;
        }
        c144586p4.A0j = c169137vQ;
        c144586p4.A0M = new C144646pA(c144566p2);
        C4H5 c4h5 = (C4H5) c62082rd;
        c144586p4.A0U = c4h5;
        c144586p4.A0V = (C47E) c62082rd;
        C144656pB c144656pB = new C144656pB(c4h5, interfaceC875945w);
        c144586p4.A0i = c144656pB;
        c144586p4.A0T = new C144696pF(context, fbUserSession, new C144666pC(c4h5), new C144676pD(c4h5));
        c144586p4.A0N = new C144716pH(abstractC10740Re, c62082rd, threadKey, interfaceC164637mW, interfaceC90084Ig);
        final Long l = null;
        c144586p4.A08 = new C144726pI(((C127485zZ) C273418w.A0D(C273318u.A00(101013))).A00(context, fbUserSession, null, "mtv_scroll_perf"), false);
        if (ThreadKey.A0X(threadKey) && c34781ei.A0o()) {
            c51542Ov8 = new C51542Ov8();
            c51542Ov8.A00 = fbUserSession;
            c51542Ov8.A01 = AnonymousClass016.A00(C0RG.A0C, new C22398Aky(21, context, abstractC90674Kz));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c51542Ov8 = null;
        }
        c144586p4.A05 = c51542Ov8;
        if (threadKey.A17()) {
            c9ao = new C9AO();
            c9ao.A00 = context;
            c9ao.A03 = threadKey;
            c9ao.A01 = fbUserSession;
            c9ao.A02 = AbstractC29061Hl.A02(fbUserSession, 67740);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c9ao = null;
        }
        c144586p4.A04 = c9ao;
        c144586p4.A06 = new C190748yV(c144586p4, 1);
        c144586p4.A07 = new C190748yV(c144586p4, 2);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36315833979054393L);
        c144586p4.A0n = !zA1X ? new C144736pJ(c143536nK.A05, 2) : null;
        c144586p4.A0m = zA1X ? new C169147vR() : null;
        c144586p4.A0a = C18N.A1X(C1CO.A03(), 72343836428347615L) ? new C144786pO(c143536nK.A05) : new C28452Dax();
        c144586p4.A0S = new C6Z1(context, new C144796pP(context, c4h5));
        c144586p4.A0R = new C144816pR(context, fbUserSession, threadKey, interfaceC90084Ig);
        C144896pZ c144896pZ = new C144896pZ();
        c144896pZ.A00 = fbUserSession;
        c144896pZ.A01 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c144586p4.A0Q = (C140666i4) new ViewModelProvider(c62082rd, c144896pZ).get(C140666i4.class);
        OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata = (OnThreadOpenSendMessageParamsMetadata) c144586p4.A0Z.A00(OnThreadOpenSendMessageParamsMetadata.A0M);
        if (onThreadOpenSendMessageParamsMetadata == null || onThreadOpenSendMessageParamsMetadata.A0G == null || !c144586p4.A0I.A1T(C18O.A0g(c144586p4.A0L))) {
            z = false;
        } else {
            FbUserSession fbUserSession2 = c144586p4.A09;
            C24750yX.A0G(fbUserSession2, 0);
            if (C34781ei.A04(fbUserSession2) instanceof C113505Ud) {
                C45401z8 c45401z8 = c144586p4.A0J;
                boolean zAc7 = C45401z8.A03(c45401z8).Ac7(C45401z8.A05(c45401z8).A00("meta_ai_thread_header_nux_accepted"), false);
                z = true;
                if (zAc7) {
                }
            }
        }
        c144586p4.A0w = z;
        AnonymousClass289 anonymousClass289 = MinPrimarySortKeyParamsMetadata.A01;
        MinPrimarySortKeyParamsMetadata minPrimarySortKeyParamsMetadata = (MinPrimarySortKeyParamsMetadata) heterogeneousMap.A00(anonymousClass289);
        c144586p4.A0r = minPrimarySortKeyParamsMetadata != null ? minPrimarySortKeyParamsMetadata.A00 : null;
        final InterfaceC112105Nb interfaceC112105NbA00 = ((C112095Na) C1C7.A02(null, fbUserSession, 68019)).A00(mailboxThreadSourceKey);
        c144586p4.A0f = interfaceC112105NbA00;
        c144586p4.A0D = AbstractC29061Hl.A02(fbUserSession, 68675);
        if (zA0Y) {
            final C144936pe c144936pe = new C144936pe();
            c144936pe.A00 = fbUserSession;
            c144936pe.A02 = threadKey;
            c144936pe.A01 = AbstractC29061Hl.A02(fbUserSession, 65700);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            final C144956pg c144956pgA00 = ((C144946pf) C273418w.A0D(c144586p4.A0D)).A00(threadKey);
            c21407ALn = new InterfaceC165487o4(interfaceC112105NbA00, c144936pe, l, c144956pgA00) { // from class: X.6ph
                public final InterfaceC163107ju A00;
                public final InterfaceC164017lR A01;
                public final Long A02;
                public final AtomicInteger A03;
                public final AtomicInteger A04;
                public final Function2 A05;

                {
                    C24750yX.A0G(interfaceC112105NbA00, 2);
                    this.A01 = c144936pe;
                    this.A00 = interfaceC112105NbA00;
                    this.A02 = l;
                    this.A05 = c144956pgA00;
                    this.A04 = new AtomicInteger(-1);
                    this.A03 = new AtomicInteger(-1);
                }

                @Override // p000X.InterfaceC22147AgX
                public boolean CrQ(InterfaceC22186AhF interfaceC22186AhF) {
                    C130376Bm c130376Bm = interfaceC22186AhF instanceof C130376Bm ? (C130376Bm) interfaceC22186AhF : null;
                    if (c130376Bm != null) {
                        AtomicInteger atomicInteger = this.A03;
                        int i = c130376Bm.A01;
                        if (atomicInteger.getAndSet(i) != i) {
                            if (i == 0 || i == 1) {
                                this.A00.CrH(0);
                            } else if (i == 2) {
                                this.A01.BeO(c130376Bm.A03);
                            }
                            this.A05.invoke(false, Integer.valueOf(i));
                            return true;
                        }
                    }
                    return false;
                }

                @Override // p000X.InterfaceC22147AgX
                public boolean CrS(InterfaceC22186AhF interfaceC22186AhF) {
                    Long l2;
                    C130376Bm c130376Bm = interfaceC22186AhF instanceof C130376Bm ? (C130376Bm) interfaceC22186AhF : null;
                    if (c130376Bm != null && ((l2 = this.A02) == null || ((C130376Bm) interfaceC22186AhF).A04 >= l2.longValue())) {
                        AtomicInteger atomicInteger = this.A04;
                        int i = c130376Bm.A02;
                        if (atomicInteger.getAndSet(i) != i) {
                            if (i == 0 || i == 1) {
                                this.A00.CrH(1);
                            } else if (i == 2) {
                                this.A01.BeP(c130376Bm.A04);
                            }
                            this.A05.invoke(true, Integer.valueOf(i));
                            return true;
                        }
                    }
                    return false;
                }

                @Override // p000X.InterfaceC165487o4
                public void Crz() {
                    this.A04.set(-1);
                    this.A03.set(-1);
                }
            };
        } else if (zA1S || ThreadKey.A0Z(threadKey)) {
            final InterfaceC164017lR interfaceC164017lR = new InterfaceC164017lR(context, fbUserSession, threadKey) { // from class: X.87T
                public final C273418w A00;
                public final Context A01;
                public final FbUserSession A02;
                public final ThreadKey A03;

                {
                    this.A01 = context;
                    this.A02 = fbUserSession;
                    this.A03 = threadKey;
                    this.A00 = AbstractC29061Hl.A00(context, fbUserSession, 65705);
                }

                @Override // p000X.InterfaceC164017lR
                public void BeO(long j) {
                    ((C2S9) C273418w.A0D(this.A00)).A04(null, Long.valueOf(this.A03.A0x()), Long.valueOf(j), 1);
                }

                @Override // p000X.InterfaceC164017lR
                public void BeP(long j) {
                    ((C2S9) C273418w.A0D(this.A00)).A04(null, Long.valueOf(this.A03.A0x()), Long.valueOf(j), -1);
                }
            };
            MinPrimarySortKeyParamsMetadata minPrimarySortKeyParamsMetadata2 = (MinPrimarySortKeyParamsMetadata) heterogeneousMap.A00(anonymousClass289);
            final Long l2 = minPrimarySortKeyParamsMetadata2 != null ? minPrimarySortKeyParamsMetadata2.A00 : null;
            final C144956pg c144956pgA002 = ((C144946pf) C273418w.A0D(c144586p4.A0D)).A00(threadKey);
            c21407ALn = new InterfaceC165487o4(interfaceC112105NbA00, interfaceC164017lR, l2, c144956pgA002) { // from class: X.6ph
                public final InterfaceC163107ju A00;
                public final InterfaceC164017lR A01;
                public final Long A02;
                public final AtomicInteger A03;
                public final AtomicInteger A04;
                public final Function2 A05;

                {
                    C24750yX.A0G(interfaceC112105NbA00, 2);
                    this.A01 = interfaceC164017lR;
                    this.A00 = interfaceC112105NbA00;
                    this.A02 = l2;
                    this.A05 = c144956pgA002;
                    this.A04 = new AtomicInteger(-1);
                    this.A03 = new AtomicInteger(-1);
                }

                @Override // p000X.InterfaceC22147AgX
                public boolean CrQ(InterfaceC22186AhF interfaceC22186AhF) {
                    C130376Bm c130376Bm = interfaceC22186AhF instanceof C130376Bm ? (C130376Bm) interfaceC22186AhF : null;
                    if (c130376Bm != null) {
                        AtomicInteger atomicInteger = this.A03;
                        int i = c130376Bm.A01;
                        if (atomicInteger.getAndSet(i) != i) {
                            if (i == 0 || i == 1) {
                                this.A00.CrH(0);
                            } else if (i == 2) {
                                this.A01.BeO(c130376Bm.A03);
                            }
                            this.A05.invoke(false, Integer.valueOf(i));
                            return true;
                        }
                    }
                    return false;
                }

                @Override // p000X.InterfaceC22147AgX
                public boolean CrS(InterfaceC22186AhF interfaceC22186AhF) {
                    Long l22;
                    C130376Bm c130376Bm = interfaceC22186AhF instanceof C130376Bm ? (C130376Bm) interfaceC22186AhF : null;
                    if (c130376Bm != null && ((l22 = this.A02) == null || ((C130376Bm) interfaceC22186AhF).A04 >= l22.longValue())) {
                        AtomicInteger atomicInteger = this.A04;
                        int i = c130376Bm.A02;
                        if (atomicInteger.getAndSet(i) != i) {
                            if (i == 0 || i == 1) {
                                this.A00.CrH(1);
                            } else if (i == 2) {
                                this.A01.BeP(c130376Bm.A04);
                            }
                            this.A05.invoke(true, Integer.valueOf(i));
                            return true;
                        }
                    }
                    return false;
                }

                @Override // p000X.InterfaceC165487o4
                public void Crz() {
                    this.A04.set(-1);
                    this.A03.set(-1);
                }
            };
        } else {
            c21407ALn = new C21407ALn(interfaceC112105NbA00);
        }
        c144586p4.A0e = c21407ALn;
        c144586p4.A0Y = new C144976pi(interfaceC112105NbA00);
        C61Y c61y = ((C1279761b) C1C7.A02(null, fbUserSession, 68552)).Aid(threadKey).A01;
        c144586p4.A0q = c61y;
        c144586p4.A0X = new C144986pj(fbUserSession, threadKey, interfaceC112105NbA00, c61y);
        c144586p4.A0K = (C144996pk) C272118f.A01(67808);
        lifecycleOwner.getLifecycle().addObserver(c144636p9);
        lifecycleOwner.getLifecycle().addObserver(c144656pB);
        if (c169137vQ != null) {
            lifecycleOwner.getLifecycle().addObserver(c169137vQ);
        }
        C145006pl c145006pl = (C145006pl) abstractC90674Kz.A00(68594);
        C52082Sn c52082Sn = c143536nK.A05;
        C24750yX.A0G(c52082Sn, 1);
        c145006pl.A02 = c143536nK;
        c145006pl.A01 = c52082Sn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0F = c144586p4;
    }

    public final void A00(boolean z) {
        InterfaceC164817mo interfaceC164817mo;
        String str;
        this.A0F.A0v = z;
        if (!C18P.A1Z(this.A0H)) {
            interfaceC164817mo = this.A01;
            if (interfaceC164817mo == null) {
                str = "data";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            interfaceC164817mo.ATL(2);
        }
        NQ2 nq2 = this.A02;
        if (nq2 == null) {
            str = "surfaceHelper";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        C48708NLv c48708NLv = nq2.A09;
        if (c48708NLv.A08.get() == null || c48708NLv.A03 == null) {
            return;
        }
        O0T o0t = nq2.A09.A02().A02;
        if (o0t == null) {
            throw AnonymousClass001.A0P("SurfaceContext is not valid");
        }
        interfaceC164817mo = o0t.A0S;
        interfaceC164817mo.ATL(2);
    }
}
