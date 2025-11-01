package com.facebook.messaging.encryptedbackups.nux.viewdata;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC12960b4;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC42681u7;
import p000X.AbstractC62132rj;
import p000X.AbstractC63672uT;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C18N;
import p000X.C18O;
import p000X.C21n;
import p000X.C21y;
import p000X.C22378Ake;
import p000X.C22400Al0;
import p000X.C22458Aly;
import p000X.C22479AmJ;
import p000X.C22W;
import p000X.C22X;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27546Cx8;
import p000X.C27845D9m;
import p000X.C29006Dkw;
import p000X.C29007Dkx;
import p000X.C29008Dky;
import p000X.C29966E3h;
import p000X.C462121l;
import p000X.C468624h;
import p000X.C468824j;
import p000X.C469624s;
import p000X.C469824u;
import p000X.C61632qs;
import p000X.CIp;
import p000X.CKW;
import p000X.CLT;
import p000X.D9G;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC43091uq;
import p000X.InterfaceC89114Dn;

/* loaded from: classes6.dex */
public final class NuxLoadingViewData {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public AtomicBoolean A0J;
    public AtomicBoolean A0K;
    public InterfaceC43091uq A0L;
    public InterfaceC17500kW A0M;

    public static C21n A00(NuxLoadingViewData nuxLoadingViewData) {
        return ((C462121l) nuxLoadingViewData.A02.A00.get()).A01();
    }

    public static final C27845D9m A01(NuxLoadingViewData nuxLoadingViewData) {
        return (C27845D9m) C273418w.A0D(nuxLoadingViewData.A09);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(LifecycleOwner lifecycleOwner, InterfaceC89114Dn interfaceC89114Dn, NuxLoadingViewData nuxLoadingViewData, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C29008Dky c29008Dky;
        C21n c21n;
        String string;
        int iOrdinal;
        CKW ckw;
        int i;
        if (C29008Dky.A02(10, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i2 = c29008Dky.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(nuxLoadingViewData, interfaceC09350Kg, 10);
            }
        }
        Object obj = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i3 = c29008Dky.A00;
        if (i3 == 0) {
            C0AX.A01(obj);
            c21n = z ? null : (C21n) interfaceC89114Dn.BeV();
            c29008Dky.A01 = nuxLoadingViewData;
            C29008Dky.A00(lifecycleOwner, interfaceC89114Dn, c21n, c29008Dky, 1);
            if (A03(c21n, nuxLoadingViewData, c29008Dky) == c0ay) {
                return c0ay;
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            c21n = (C21n) c29008Dky.A04;
            interfaceC89114Dn = (InterfaceC89114Dn) c29008Dky.A03;
            lifecycleOwner = (LifecycleOwner) c29008Dky.A02;
            nuxLoadingViewData = (NuxLoadingViewData) c29008Dky.A01;
            C0AX.A01(obj);
        }
        if (c21n == null || (iOrdinal = c21n.ordinal()) == -1) {
            D9G d9g = (D9G) C273418w.A0D(nuxLoadingViewData.A07);
            Object objBeV = interfaceC89114Dn.BeV();
            Long l = d9g.A00;
            if (l != null) {
                long jLongValue = l.longValue();
                AbstractC93744aC.A0O(d9g.A01).flowMarkPoint(jLongValue, "FETCH_BACKUP_STATUS_START");
                AbstractC93744aC.A0O(d9g.A01).flowAnnotateWithCrucialData(jLongValue, "STAGE", "FETCH_BACKUP_STATUS");
                UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(d9g.A01);
                if (objBeV == null || (string = objBeV.toString()) == null) {
                    string = StrictModeDI.empty;
                }
                userFlowLoggerA0O.flowAnnotate(jLongValue, "CACHED_BACKUP_STATUS", string);
            }
            C27845D9m.A02(A01(nuxLoadingViewData), "FETCH_BACKUP_API_START", 17);
            C24750yX.A0G(lifecycleOwner, 0);
            AbstractC42681u7.A02(null, null, new C22458Aly(lifecycleOwner, nuxLoadingViewData, null, 9), AbstractC22358AkJ.A11(lifecycleOwner), 3);
            ((C21y) C273418w.A0D(nuxLoadingViewData.A03)).A05("NuxLoadingViewData");
        } else if (iOrdinal == 3) {
            ((D9G) C273418w.A0D(nuxLoadingViewData.A07)).A06("FETCH_BACKUP_FAILED");
            A08(nuxLoadingViewData);
        } else if (iOrdinal == 0) {
            ((D9G) C273418w.A0D(nuxLoadingViewData.A07)).A03(c21n);
            D9G d9g2 = (D9G) C273418w.A0D(nuxLoadingViewData.A07);
            Long l2 = d9g2.A00;
            if (l2 != null) {
                D9G.A01(d9g2, l2, "NO_BACKUP");
            }
            C21y c21y = (C21y) C273418w.A0D(nuxLoadingViewData.A03);
            C21y.A04(c21y);
            if (C18O.A1Y(((InterfaceC89114Dn) c21y.A0G.getValue()).BeV(), true)) {
                AbstractC63672uT abstractC63672uTA00 = ((C469824u) C273418w.A0D(nuxLoadingViewData.A01)).A00();
                if (abstractC63672uTA00 instanceof C22X) {
                    int iOrdinal2 = ((CLT) ((C22X) abstractC63672uTA00).A00).ordinal();
                    if (iOrdinal2 == 12) {
                        A07(nuxLoadingViewData);
                        ckw = CKW.A02;
                    } else if (iOrdinal2 == 13) {
                        A07(nuxLoadingViewData);
                        ckw = CKW.A04;
                    } else if (iOrdinal2 == 14) {
                        A07(nuxLoadingViewData);
                        ckw = CKW.A03;
                    }
                    A06(ckw, nuxLoadingViewData);
                } else if (!(abstractC63672uTA00 instanceof C22W)) {
                    throw C18N.A16();
                }
                AbstractC63672uT abstractC63672uTA002 = ((C469624s) C273418w.A0D(nuxLoadingViewData.A05)).A00();
                if (abstractC63672uTA002 instanceof C22X) {
                    int iOrdinal3 = ((CIp) ((C22X) abstractC63672uTA002).A00).ordinal();
                    if (iOrdinal3 == 0) {
                        A07(nuxLoadingViewData);
                        ckw = CKW.A05;
                    } else {
                        if (iOrdinal3 != 1) {
                            throw C18N.A16();
                        }
                        A07(nuxLoadingViewData);
                        ckw = CKW.A06;
                    }
                    A06(ckw, nuxLoadingViewData);
                } else {
                    if (!(abstractC63672uTA002 instanceof C22W)) {
                        throw C18N.A16();
                    }
                    A0B(nuxLoadingViewData);
                }
            } else if (AbstractC22356AkH.A0U(nuxLoadingViewData.A0B).A0N()) {
                A09(nuxLoadingViewData);
            } else if (((C27546Cx8) C273418w.A0D(nuxLoadingViewData.A0H)).A00(nuxLoadingViewData.A00).ordinal() == 16) {
                A0A(nuxLoadingViewData);
            } else {
                C27845D9m.A02(C27845D9m.A00(A01(nuxLoadingViewData), nuxLoadingViewData, "SETUP"), "STATUS_SETUP", 17);
                ckw = CKW.A0H;
                A06(ckw, nuxLoadingViewData);
            }
        } else if (iOrdinal == 1) {
            nuxLoadingViewData.A05(lifecycleOwner, C29966E3h.A00(nuxLoadingViewData, 41));
            ((D9G) C273418w.A0D(nuxLoadingViewData.A07)).A03(c21n);
            D9G d9g3 = (D9G) C273418w.A0D(nuxLoadingViewData.A07);
            Long l3 = d9g3.A00;
            if (l3 != null) {
                D9G.A01(d9g3, l3, "ONBOARDED");
            }
        } else {
            if (iOrdinal != 2) {
                throw C18N.A16();
            }
            ((D9G) C273418w.A0D(nuxLoadingViewData.A07)).A03(c21n);
            if (!C18N.A1V(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(nuxLoadingViewData.A08), 2342158735837374565L)) {
                C27845D9m.A02(A01(nuxLoadingViewData), "REFRESH_VD_SET_START", 17);
                i = 39;
            } else if (((C468824j) C273418w.A0D(nuxLoadingViewData.A0E)).A05(A00(nuxLoadingViewData))) {
                C27845D9m.A02(A01(nuxLoadingViewData), "REFRESH_VD_SET_START", 17);
                i = 40;
            } else {
                A0C(nuxLoadingViewData);
            }
            nuxLoadingViewData.A05(lifecycleOwner, C29966E3h.A00(nuxLoadingViewData, i));
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(C21n c21n, NuxLoadingViewData nuxLoadingViewData, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        Object obj;
        if (C29007Dkx.A03(13, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(nuxLoadingViewData, interfaceC09350Kg, 13);
            }
        }
        Object objA04 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA04);
            if (c21n != null) {
                C21y c21y = (C21y) C273418w.A0D(nuxLoadingViewData.A03);
                C21y.A04(c21y);
                C0WC c0wc = c21y.A0G;
                C29007Dkx.A00(nuxLoadingViewData, c21n, c29007Dkx, 1);
                objA04 = A04(nuxLoadingViewData, c29007Dkx, c0wc);
                obj = c21n;
                if (objA04 == c0ay) {
                    return c0ay;
                }
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        Object obj2 = c29007Dkx.A02;
        nuxLoadingViewData = (NuxLoadingViewData) c29007Dkx.A01;
        C0AX.A01(objA04);
        obj = obj2;
        C27845D9m c27845D9mA01 = A01(nuxLoadingViewData);
        boolean zA1a = AbstractC22358AkJ.A1a((Boolean) objA04);
        C24750yX.A0G(obj, 0);
        C27845D9m.A03(c27845D9mA01, new C22400Al0(9, c27845D9mA01, obj, zA1a));
        C27845D9m.A02(A01(nuxLoadingViewData), "FETCH_BACKUP_API_END", 17);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(NuxLoadingViewData nuxLoadingViewData, InterfaceC09350Kg interfaceC09350Kg, C0WF c0wf) {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(23, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(nuxLoadingViewData, interfaceC09350Kg, 23);
            }
        }
        Object objA02 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            C22479AmJ c22479AmJ = new C22479AmJ(c0wf, 10);
            c29006DkwA00.A00 = 1;
            objA02 = AbstractC12960b4.A02(c29006DkwA00, c22479AmJ);
            if (objA02 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA02);
        }
        return ((InterfaceC89114Dn) objA02).BeV();
    }

    private final void A05(LifecycleOwner lifecycleOwner, Function1 function1) {
        C24750yX.A0G(lifecycleOwner, 0);
        AbstractC42681u7.A02(null, null, new C22378Ake(lifecycleOwner, function1, this, (InterfaceC09350Kg) null, 2), AbstractC22356AkH.A13(lifecycleOwner), 3);
        D9G d9g = (D9G) C273418w.A0D(this.A07);
        Long l = d9g.A00;
        if (l != null) {
            AbstractC93744aC.A0O(d9g.A01).flowMarkPoint(l.longValue(), "FETCH_RESTORE_OPTIONS_START");
        }
        AbstractC22357AkI.A0U(this.A0I).A02();
    }

    public static final void A06(CKW ckw, NuxLoadingViewData nuxLoadingViewData) {
        C468624h c468624h = (C468624h) C273418w.A0D(nuxLoadingViewData.A06);
        C61632qs c61632qsA00 = C468624h.A00(c468624h);
        if (c61632qsA00.A00 == ckw) {
            C273418w.A0G(c468624h.A05);
        }
        C468624h.A01(new C61632qs(ckw, (Long) c61632qsA00.A01, c61632qsA00.A02), c468624h);
        C22458Aly.A03(ckw, nuxLoadingViewData, AbstractC93754aD.A10(), 8);
    }

    public static void A07(NuxLoadingViewData nuxLoadingViewData) {
        C27845D9m.A01(A01(nuxLoadingViewData), "DEFAULT_EB_UPSELL");
        A01(nuxLoadingViewData).A04("STATUS_USER_OPT_OUT");
    }

    public static final void A08(NuxLoadingViewData nuxLoadingViewData) {
        C27845D9m.A02(C27845D9m.A00(A01(nuxLoadingViewData), nuxLoadingViewData, "FETCH_BACKUP_ERROR"), "STATUS_ERROR", 14);
        ((C468624h) C273418w.A0D(nuxLoadingViewData.A06)).A02();
        A06(CKW.A08, nuxLoadingViewData);
    }

    public static final void A09(NuxLoadingViewData nuxLoadingViewData) {
        C27845D9m.A00(A01(nuxLoadingViewData), nuxLoadingViewData, "ONBOARDED").A04("STATUS_ON_BOARDED");
        ((C468624h) C273418w.A0D(nuxLoadingViewData.A06)).A03();
        A06(CKW.A09, nuxLoadingViewData);
    }

    public static final void A0A(NuxLoadingViewData nuxLoadingViewData) {
        C27845D9m.A00(A01(nuxLoadingViewData), nuxLoadingViewData, "SKIP").A04("STATUS_SKIP");
        ((C468624h) C273418w.A0D(nuxLoadingViewData.A06)).A03();
        A06(CKW.A0I, nuxLoadingViewData);
    }

    public static final void A0B(NuxLoadingViewData nuxLoadingViewData) {
        C27845D9m.A00(A01(nuxLoadingViewData), nuxLoadingViewData, "OPT_OUT").A04("STATUS_USER_OPT_OUT");
        D9G d9g = (D9G) C273418w.A0D(nuxLoadingViewData.A07);
        Long l = d9g.A00;
        if (l != null) {
            AbstractC93744aC.A0O(d9g.A01).flowAnnotateWithCrucialData(l.longValue(), "OPTED_OUT", 1);
        }
        D9G d9g2 = (D9G) C273418w.A0D(nuxLoadingViewData.A07);
        Long l2 = d9g2.A00;
        if (l2 != null) {
            D9G.A01(d9g2, l2, "OPTED_OUT");
        }
        ((C468624h) C273418w.A0D(nuxLoadingViewData.A06)).A03();
        A06(CKW.A0C, nuxLoadingViewData);
    }

    public static final void A0C(NuxLoadingViewData nuxLoadingViewData) {
        C21y c21y = (C21y) C273418w.A0D(nuxLoadingViewData.A03);
        C21y.A04(c21y);
        if (AbstractC22359AkK.A1Y(((InterfaceC89114Dn) c21y.A0G.getValue()).BeV())) {
            A0B(nuxLoadingViewData);
        } else if (!AbstractC22356AkH.A0U(nuxLoadingViewData.A0B).A0O(nuxLoadingViewData.A00) && AbstractC22356AkH.A0U(nuxLoadingViewData.A0B).A0N()) {
            A09(nuxLoadingViewData);
        } else {
            C27845D9m.A02(C27845D9m.A00(A01(nuxLoadingViewData), nuxLoadingViewData, "RESTORE"), "STATUS_RESTORE", 17);
            A06(CKW.A0G, nuxLoadingViewData);
        }
    }
}
