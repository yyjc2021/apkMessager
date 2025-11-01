package com.facebook.avatar.stickerguide.lib.impl;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC08010Dg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC18130li;
import p000X.AbstractC200879g0;
import p000X.AbstractC22810u3;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C05A;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C1718880k;
import p000X.C1718980n;
import p000X.C1719180r;
import p000X.C1719680w;
import p000X.C18960nH;
import p000X.C193559Bh;
import p000X.C193569Bi;
import p000X.C24750yX;
import p000X.C43305Kcn;
import p000X.C48M;
import p000X.C80q;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC22083AfQ;
import p000X.InterfaceC22281Aj1;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class StickerTypeaheadImpl {
    public C80q A00;
    public C1718880k A01;
    public C1719180r A02;
    public InterfaceC22281Aj1 A03;
    public C1718980n A04;
    public AtomicBoolean A05;
    public AtomicBoolean A06;
    public C48M A07;
    public List A08;
    public volatile boolean A09;

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0179: INVOKE (r1v0 ?? I:X.80r), (r2v2 ?? I:java.lang.String), (r4 I:int), (r0 I:java.lang.String) VIRTUAL call: X.80r.A00(java.lang.String, int, java.lang.String):void A[MD:(java.lang.String, int, java.lang.String):void (m)], block:B:51:0x0173 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C1719680w c1719680w;
        int iA00;
        int iA03;
        InterfaceC22083AfQ interfaceC22083AfQ;
        String str3 = str2;
        StickerTypeaheadImpl stickerTypeaheadImpl = this;
        if (interfaceC09350Kg instanceof C1719680w) {
            c1719680w = (C1719680w) interfaceC09350Kg;
            int i = c1719680w.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1719680w.label = i - Integer.MIN_VALUE;
            } else {
                c1719680w = new C1719680w(stickerTypeaheadImpl, interfaceC09350Kg);
            }
        }
        Object objBFq = c1719680w.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c1719680w.label;
        try {
            if (i2 == 0) {
                C0AX.A01(objBFq);
                if (str == null || str.length() == 0) {
                    return stickerTypeaheadImpl.A00;
                }
                iA03 = AbstractC08010Dg.A01.A03();
                C1719180r c1719180r = stickerTypeaheadImpl.A02;
                c1719180r.A00.markerStart(192480909, iA03);
                String string = AbstractC18130li.A0A(str).toString();
                Set setA0x = AbstractC12100Xa.A0x(AbstractC18130li.A0N(stickerTypeaheadImpl.A01.A02, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0));
                C1718980n c1718980n = stickerTypeaheadImpl.A04;
                C03R c03r = new C03R("text", string);
                C1718880k c1718880k = stickerTypeaheadImpl.A01;
                C03R c03r2 = new C03R("minLen", String.valueOf(c1718880k.A01));
                C03R c03r3 = new C03R("maxWords", String.valueOf(c1718880k.A00));
                if (str2 == null) {
                    str3 = "";
                }
                Map mapA0D = C05A.A0D(c03r, c03r2, c03r3, new C03R("thread_id", str3));
                Iterator it = c1718980n.A00.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        interfaceC22083AfQ = null;
                        break;
                    }
                    interfaceC22083AfQ = (InterfaceC22083AfQ) it.next();
                    if (setA0x.contains(interfaceC22083AfQ.BBT()) && !interfaceC22083AfQ.D91(mapA0D)) {
                        break;
                    }
                }
                if (interfaceC22083AfQ != null) {
                    c1719180r.A00.markerPoint(192480909, iA03, "do_not_trigger_suggestion");
                    QuickPerformanceLogger quickPerformanceLogger = c1719180r.A00;
                    quickPerformanceLogger.markerAnnotate(192480909, iA03, "result_size", 0);
                    quickPerformanceLogger.markerEnd(192480909, iA03, (short) 2);
                    return new C80q(interfaceC22083AfQ);
                }
                c1719180r.A00.markerPoint(192480909, iA03, "trigger_suggestion");
                if (stickerTypeaheadImpl.A05.getAndSet(true)) {
                    stickerTypeaheadImpl.A06.set(true);
                    C193559Bh c193559Bh = new AbstractC200879g0() { // from class: X.9Bh
                        {
                            this.A00 = "Recommendation already running!";
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }

                        public boolean equals(Object obj) {
                            return this == obj || (obj instanceof C193559Bh);
                        }

                        public int hashCode() {
                            return -597184088;
                        }

                        @Override // p000X.AbstractC200879g0
                        public String toString() {
                            return "MantleAlreadyRunning";
                        }
                    };
                    c1719180r.A00(c193559Bh.A00, iA03, null);
                    return new C80q(c193559Bh);
                }
                Locale locale = Locale.ROOT;
                C24750yX.A0D(locale);
                String lowerCase = string.toLowerCase(locale);
                C24750yX.A0C(lowerCase);
                InterfaceC22281Aj1 interfaceC22281Aj1 = stickerTypeaheadImpl.A03;
                c1719680w.L$0 = stickerTypeaheadImpl;
                c1719680w.I$0 = iA03;
                c1719680w.label = 1;
                objBFq = interfaceC22281Aj1.BFq(lowerCase, c1719680w);
                if (objBFq == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                iA03 = c1719680w.I$0;
                stickerTypeaheadImpl = (StickerTypeaheadImpl) c1719680w.L$0;
                C0AX.A01(objBFq);
            }
            List list = (List) objBFq;
            stickerTypeaheadImpl.A05.set(false);
            if (stickerTypeaheadImpl.A06.getAndSet(false)) {
                C1719180r c1719180r2 = stickerTypeaheadImpl.A02;
                C193569Bi c193569Bi = new AbstractC200879g0() { // from class: X.9Bi
                    {
                        this.A00 = "Stale recommendation!";
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }

                    public boolean equals(Object obj) {
                        return this == obj || (obj instanceof C193569Bi);
                    }

                    public int hashCode() {
                        return -1342763324;
                    }

                    @Override // p000X.AbstractC200879g0
                    public String toString() {
                        return "StaleRecommendation";
                    }
                };
                c1719180r2.A00(c193569Bi.A00, iA03, null);
                return new C80q(c193569Bi);
            }
            C1719180r c1719180r3 = stickerTypeaheadImpl.A02;
            int size = list.size();
            QuickPerformanceLogger quickPerformanceLogger2 = c1719180r3.A00;
            quickPerformanceLogger2.markerAnnotate(192480909, iA03, "result_size", size);
            quickPerformanceLogger2.markerEnd(192480909, iA03, (short) 2);
            return new C80q(list);
        } catch (Throwable th) {
            stickerTypeaheadImpl.A06.set(false);
            stickerTypeaheadImpl.A05.set(false);
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to get inference from Mantle";
            }
            stickerTypeaheadImpl.A02.A00(message, iA00, AbstractC22810u3.A00(th));
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A01(InterfaceC09350Kg interfaceC09350Kg) {
        C43305Kcn c43305Kcn;
        StickerTypeaheadImpl stickerTypeaheadImpl;
        C48M c48m;
        int iA03;
        StickerTypeaheadImpl stickerTypeaheadImpl2;
        if (C43305Kcn.A00(0, interfaceC09350Kg)) {
            c43305Kcn = (C43305Kcn) interfaceC09350Kg;
            int i = c43305Kcn.A01;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43305Kcn.A01 = i - Integer.MIN_VALUE;
            } else {
                c43305Kcn = new C43305Kcn(this, interfaceC09350Kg, 0);
            }
        }
        Object objBTr = c43305Kcn.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c43305Kcn.A01;
        try {
            try {
                if (i2 == 0) {
                    C0AX.A01(objBTr);
                    if (this.A09) {
                        stickerTypeaheadImpl = this;
                        return stickerTypeaheadImpl.A08;
                    }
                    c48m = this.A07;
                    c43305Kcn.A02 = this;
                    c43305Kcn.A03 = c48m;
                    c43305Kcn.A01 = 1;
                    if (c48m.Bej(c43305Kcn) != c0ay) {
                        stickerTypeaheadImpl = this;
                    }
                    return c0ay;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    iA03 = c43305Kcn.A00;
                    stickerTypeaheadImpl = (StickerTypeaheadImpl) c43305Kcn.A04;
                    c48m = (C48M) c43305Kcn.A03;
                    stickerTypeaheadImpl2 = (StickerTypeaheadImpl) c43305Kcn.A02;
                    try {
                        C0AX.A01(objBTr);
                        stickerTypeaheadImpl.A08 = (List) objBTr;
                        stickerTypeaheadImpl2.A02.A00.markerEnd(192482012, iA03, (short) 2);
                        stickerTypeaheadImpl2.A09 = true;
                        stickerTypeaheadImpl = stickerTypeaheadImpl2;
                        return stickerTypeaheadImpl.A08;
                    } catch (Throwable th) {
                        th = th;
                        C18960nH.A0Q("StickerTypeaheadImpl", th, "Failed to make first initialization call to Mantle");
                        String message = th.getMessage();
                        String str = message != null ? message : "Failed to make first initialization call to Mantle";
                        C1719180r c1719180r = stickerTypeaheadImpl2.A02;
                        c1719180r.A00.markerAnnotate(192482012, iA03, "fail_stacktrace", AbstractC22810u3.A00(th));
                        QuickPerformanceLogger quickPerformanceLogger = c1719180r.A00;
                        quickPerformanceLogger.markerAnnotate(192482012, iA03, "fail_reason", str);
                        quickPerformanceLogger.markerEnd(192482012, iA03, (short) 3);
                        throw th;
                    }
                }
                c48m = (C48M) c43305Kcn.A03;
                stickerTypeaheadImpl = (StickerTypeaheadImpl) c43305Kcn.A02;
                C0AX.A01(objBTr);
                if (!stickerTypeaheadImpl.A09) {
                    stickerTypeaheadImpl.A02.A00.markerStart(192482012, iA03);
                    InterfaceC22281Aj1 interfaceC22281Aj1 = stickerTypeaheadImpl.A03;
                    c43305Kcn.A02 = stickerTypeaheadImpl;
                    c43305Kcn.A03 = c48m;
                    c43305Kcn.A04 = stickerTypeaheadImpl;
                    c43305Kcn.A00 = iA03;
                    c43305Kcn.A01 = 2;
                    objBTr = interfaceC22281Aj1.BTr("3aacfcfd-2636-23ab-b649-bc484s93d30s", c43305Kcn);
                    if (objBTr != c0ay) {
                        stickerTypeaheadImpl2 = stickerTypeaheadImpl;
                        stickerTypeaheadImpl.A08 = (List) objBTr;
                        stickerTypeaheadImpl2.A02.A00.markerEnd(192482012, iA03, (short) 2);
                        stickerTypeaheadImpl2.A09 = true;
                        stickerTypeaheadImpl = stickerTypeaheadImpl2;
                    }
                    return c0ay;
                }
                return stickerTypeaheadImpl.A08;
            } catch (Throwable th2) {
                th = th2;
                stickerTypeaheadImpl2 = stickerTypeaheadImpl;
                C18960nH.A0Q("StickerTypeaheadImpl", th, "Failed to make first initialization call to Mantle");
                String message2 = th.getMessage();
                if (message2 != null) {
                }
                C1719180r c1719180r2 = stickerTypeaheadImpl2.A02;
                c1719180r2.A00.markerAnnotate(192482012, iA03, "fail_stacktrace", AbstractC22810u3.A00(th));
                QuickPerformanceLogger quickPerformanceLogger2 = c1719180r2.A00;
                quickPerformanceLogger2.markerAnnotate(192482012, iA03, "fail_reason", str);
                quickPerformanceLogger2.markerEnd(192482012, iA03, (short) 3);
                throw th;
            }
            iA03 = AbstractC08010Dg.A01.A03();
        } finally {
            c48m.DGa(null);
        }
    }
}
