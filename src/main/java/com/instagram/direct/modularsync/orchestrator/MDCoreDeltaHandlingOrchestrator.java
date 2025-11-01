package com.instagram.direct.modularsync.orchestrator;

import com.instagram.direct.modularsync.manager.intf.MDCoreSyncConfig;
import com.instagram.direct.modularsync.retry.C0423x964fed90;
import com.meta.common.appcontext.AppContext;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36439HSu;
import p000X.AbstractC39277Il6;
import p000X.AbstractC40741JQk;
import p000X.AbstractC41991JtM;
import p000X.AbstractC42501to;
import p000X.AbstractC42681u7;
import p000X.AbstractC42831uN;
import p000X.AbstractC56275RzR;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.AnonymousClass062;
import p000X.C06E;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C22471AmB;
import p000X.C22481AmL;
import p000X.C24750yX;
import p000X.C28997Dkn;
import p000X.C36497HVq;
import p000X.C36646Hav;
import p000X.C37141HjC;
import p000X.C40875JWb;
import p000X.C41015Jam;
import p000X.C41834JqE;
import p000X.C41859Jqf;
import p000X.C43297Kcf;
import p000X.C43336Kdd;
import p000X.C43502KgV;
import p000X.C43503KgW;
import p000X.C43788KlA;
import p000X.C4D0;
import p000X.C50368OOe;
import p000X.C56636SMt;
import p000X.C56637SMu;
import p000X.C56638SMv;
import p000X.C56714SSx;
import p000X.C57248Sjc;
import p000X.C65882yc;
import p000X.C8RU;
import p000X.EnumC39834Ivf;
import p000X.EnumC39901Iwk;
import p000X.HUP;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC43091uq;
import p000X.InterfaceC44143Krn;
import p000X.InterfaceC44158Ks2;
import p000X.InterfaceC44487KxT;
import p000X.InterfaceC44626Kzk;
import p000X.InterfaceC60136UAa;
import p000X.InterfaceC60206UDl;
import p000X.J8X;
import p000X.JGH;
import p000X.JJM;
import p000X.JQx;
import p000X.KK8;
import p000X.OYv;
import p000X.TRd;
import p000X.U6v;

/* loaded from: classes8.dex */
public final class MDCoreDeltaHandlingOrchestrator implements InterfaceC60136UAa {
    public C57248Sjc A00;
    public U6v A01;
    public J8X A02;
    public MDCoreSyncConfig A03;
    public InterfaceC44487KxT A04;
    public MDCoreResnapshotHandler A05;
    public C40875JWb A06;
    public OYv A07;
    public C41859Jqf A08;
    public String A09;
    public AtomicInteger A0A;
    public Function1 A0B;
    public C4D0 A0C;

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(AbstractC40741JQk abstractC40741JQk, MDCoreDeltaHandlingOrchestrator mDCoreDeltaHandlingOrchestrator, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        AbstractC40741JQk abstractC40741JQk2;
        if (C28997Dkn.A00(19, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(mDCoreDeltaHandlingOrchestrator, interfaceC09350Kg, 19);
            }
        }
        Object obj = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            if (abstractC40741JQk instanceof C56638SMv) {
                A04(mDCoreDeltaHandlingOrchestrator, HUP.A00(EnumC39901Iwk.A02, mDCoreDeltaHandlingOrchestrator, 14));
            } else if (abstractC40741JQk instanceof C56637SMu) {
                int iIncrementAndGet = mDCoreDeltaHandlingOrchestrator.A0A.incrementAndGet();
                C41834JqE.A00(C43502KgV.A00, iIncrementAndGet).A09();
                C06E c06e = AbstractC41991JtM.A01;
                AbstractC41991JtM.A01(Integer.valueOf(iIncrementAndGet), "Thread", "resnapshot_required");
                AbstractC41991JtM.A01(AbstractC22352AkD.A0k(iIncrementAndGet), AbstractC22352AkD.A0k(iIncrementAndGet), "thread_resnapshot_request_initiated");
                String str = ((C56637SMu) abstractC40741JQk).A00;
                String str2 = EnumC39901Iwk.A02.value;
                AbstractC36439HSu.A1V(mDCoreDeltaHandlingOrchestrator, abstractC40741JQk, c28997Dkn, 1);
                abstractC40741JQk2 = abstractC40741JQk;
                if (mDCoreDeltaHandlingOrchestrator.A05.A02(str, str2, c28997Dkn, iIncrementAndGet) == c0ay) {
                    return c0ay;
                }
            } else if (abstractC40741JQk instanceof AbstractC39277Il6) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Delta processing dropped [seqid-");
                AbstractC39277Il6 abstractC39277Il6 = (AbstractC39277Il6) abstractC40741JQk;
                sbA0k.append(abstractC39277Il6.A00);
                sbA0k.append("]: ");
                sbA0k.append(abstractC39277Il6.A00());
                sbA0k.append(" : ");
                C24750yX.A0I("MDCoreDeltaHandlingOrchestrator", AnonymousClass001.A0e(abstractC39277Il6.A01(), sbA0k));
                abstractC40741JQk2 = abstractC39277Il6;
            } else {
                boolean z = abstractC40741JQk.A01;
                abstractC40741JQk2 = abstractC40741JQk;
                if (!z) {
                }
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        AbstractC40741JQk abstractC40741JQk3 = (AbstractC40741JQk) c28997Dkn.A02;
        mDCoreDeltaHandlingOrchestrator = (MDCoreDeltaHandlingOrchestrator) c28997Dkn.A01;
        C0AX.A01(obj);
        abstractC40741JQk2 = abstractC40741JQk3;
        C41859Jqf c41859Jqf = mDCoreDeltaHandlingOrchestrator.A08;
        if (abstractC40741JQk2.A00 >= c41859Jqf.A00) {
            C41859Jqf.A00(c41859Jqf, EnumC39834Ivf.A06);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d6 -> B:13:0x0034). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00da -> B:13:0x0034). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00dc -> B:13:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(MDCoreDeltaHandlingOrchestrator mDCoreDeltaHandlingOrchestrator, List list, InterfaceC09350Kg interfaceC09350Kg, byte[] bArr) {
        C43297Kcf c43297Kcf;
        Iterator it;
        long jMax;
        Object obj;
        InterfaceC44143Krn interfaceC44143Krn;
        J8X j8x;
        AbstractC40741JQk abstractC40741JQk;
        AbstractC40741JQk abstractC40741JQk2;
        if (interfaceC09350Kg instanceof C43297Kcf) {
            c43297Kcf = (C43297Kcf) interfaceC09350Kg;
            int i = c43297Kcf.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43297Kcf.label = i - Integer.MIN_VALUE;
            } else {
                c43297Kcf = new C43297Kcf(mDCoreDeltaHandlingOrchestrator, interfaceC09350Kg);
            }
        }
        Object objA02 = c43297Kcf.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c43297Kcf.label;
        if (i2 == 0) {
            C0AX.A01(objA02);
            it = list.iterator();
            jMax = -1;
        } else {
            if (i2 == 1) {
                jMax = c43297Kcf.J$0;
                interfaceC44143Krn = (InterfaceC44143Krn) c43297Kcf.L$4;
                abstractC40741JQk = (AbstractC40741JQk) c43297Kcf.L$3;
                it = (Iterator) c43297Kcf.L$2;
                bArr = (byte[]) c43297Kcf.L$1;
                mDCoreDeltaHandlingOrchestrator = (MDCoreDeltaHandlingOrchestrator) c43297Kcf.L$0;
                C0AX.A01(objA02);
                abstractC40741JQk2 = (AbstractC40741JQk) objA02;
                if (!abstractC40741JQk.A01) {
                    jMax = abstractC40741JQk2.A00;
                }
                c43297Kcf.L$0 = mDCoreDeltaHandlingOrchestrator;
                c43297Kcf.L$1 = bArr;
                c43297Kcf.L$2 = it;
                c43297Kcf.L$3 = interfaceC44143Krn;
                c43297Kcf.L$4 = abstractC40741JQk2;
                c43297Kcf.J$0 = jMax;
                c43297Kcf.label = 2;
                if (A00(abstractC40741JQk2, mDCoreDeltaHandlingOrchestrator, c43297Kcf) != c0ay) {
                    obj = abstractC40741JQk2;
                    if (obj instanceof C56636SMt) {
                        j8x.A00(interfaceC44143Krn);
                    }
                }
                return c0ay;
            }
            if (i2 == 2) {
                jMax = c43297Kcf.J$0;
                obj = c43297Kcf.L$4;
                interfaceC44143Krn = (InterfaceC44143Krn) c43297Kcf.L$3;
                it = (Iterator) c43297Kcf.L$2;
                bArr = (byte[]) c43297Kcf.L$1;
                mDCoreDeltaHandlingOrchestrator = (MDCoreDeltaHandlingOrchestrator) c43297Kcf.L$0;
                C0AX.A01(objA02);
                if ((obj instanceof C56636SMt) && (j8x = mDCoreDeltaHandlingOrchestrator.A02) != null) {
                    j8x.A00(interfaceC44143Krn);
                }
            } else {
                if (i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
                jMax = c43297Kcf.J$0;
                it = (Iterator) c43297Kcf.L$2;
                bArr = (byte[]) c43297Kcf.L$1;
                mDCoreDeltaHandlingOrchestrator = (MDCoreDeltaHandlingOrchestrator) c43297Kcf.L$0;
                C0AX.A01(objA02);
            }
        }
        while (it.hasNext()) {
            abstractC40741JQk = (AbstractC40741JQk) it.next();
            if (abstractC40741JQk instanceof C56636SMt) {
                interfaceC44143Krn = (InterfaceC44143Krn) ((C56636SMt) abstractC40741JQk).A00;
                if (interfaceC44143Krn != null) {
                    MDCoreDeltaProcessor mDCoreDeltaProcessor = mDCoreDeltaHandlingOrchestrator.A06.A01;
                    c43297Kcf.L$0 = mDCoreDeltaHandlingOrchestrator;
                    c43297Kcf.L$1 = bArr;
                    c43297Kcf.L$2 = it;
                    c43297Kcf.L$3 = abstractC40741JQk;
                    c43297Kcf.L$4 = interfaceC44143Krn;
                    c43297Kcf.J$0 = jMax;
                    c43297Kcf.label = 1;
                    objA02 = mDCoreDeltaProcessor.A02(interfaceC44143Krn, c43297Kcf);
                    if (objA02 != c0ay) {
                        abstractC40741JQk2 = (AbstractC40741JQk) objA02;
                        if (!abstractC40741JQk.A01) {
                        }
                        c43297Kcf.L$0 = mDCoreDeltaHandlingOrchestrator;
                        c43297Kcf.L$1 = bArr;
                        c43297Kcf.L$2 = it;
                        c43297Kcf.L$3 = interfaceC44143Krn;
                        c43297Kcf.L$4 = abstractC40741JQk2;
                        c43297Kcf.J$0 = jMax;
                        c43297Kcf.label = 2;
                        if (A00(abstractC40741JQk2, mDCoreDeltaHandlingOrchestrator, c43297Kcf) != c0ay) {
                        }
                    }
                    return c0ay;
                }
            } else {
                if (!abstractC40741JQk.A01) {
                    jMax = Math.max(jMax, abstractC40741JQk.A00);
                }
                c43297Kcf.L$0 = mDCoreDeltaHandlingOrchestrator;
                c43297Kcf.L$1 = bArr;
                c43297Kcf.L$2 = it;
                c43297Kcf.L$3 = null;
                c43297Kcf.L$4 = null;
                c43297Kcf.J$0 = jMax;
                c43297Kcf.label = 3;
                if (A00(abstractC40741JQk, mDCoreDeltaHandlingOrchestrator, c43297Kcf) == c0ay) {
                    return c0ay;
                }
            }
        }
        new String(bArr, AnonymousClass062.A05);
        C41015Jam.A00(AppContext.A00());
        return new Long(jMax);
    }

    public static final void A02(EnumC39901Iwk enumC39901Iwk, MDCoreDeltaHandlingOrchestrator mDCoreDeltaHandlingOrchestrator, Function0 function0, boolean z) {
        C24750yX.A0G(enumC39901Iwk, 1);
        EnumC39834Ivf enumC39834Ivf = mDCoreDeltaHandlingOrchestrator.A08.A01;
        if (enumC39834Ivf == EnumC39834Ivf.A06) {
            function0.invoke();
            return;
        }
        EnumC39834Ivf enumC39834Ivf2 = EnumC39834Ivf.A07;
        if (enumC39834Ivf != enumC39834Ivf2) {
            C50368OOe c50368OOe = new C50368OOe(mDCoreDeltaHandlingOrchestrator, 30);
            InterfaceC60206UDl interfaceC60206UDlA00 = TRd.A00();
            if (interfaceC60206UDlA00 != null) {
                C56714SSx c56714SSx = (C56714SSx) interfaceC60206UDlA00;
                AbstractC56275RzR.A05(c56714SSx.A0A, "get_sync_info", c56714SSx);
            }
            C41859Jqf.A00(mDCoreDeltaHandlingOrchestrator.A08, enumC39834Ivf2);
            OYv oYv = mDCoreDeltaHandlingOrchestrator.A07;
            C43788KlA c43788KlA = new C43788KlA(4, enumC39901Iwk, null, c50368OOe, mDCoreDeltaHandlingOrchestrator, interfaceC60206UDlA00, z);
            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
            C36497HVq.A00(c43788KlA, oYv, AbstractC42831uN.A02(C8RU.A01), 15);
        }
        AbstractC42681u7.A02(null, null, C43336Kdd.A00(mDCoreDeltaHandlingOrchestrator, function0, null, 0), mDCoreDeltaHandlingOrchestrator.A0C, 3);
    }

    public static final void A03(MDCoreDeltaHandlingOrchestrator mDCoreDeltaHandlingOrchestrator, String str, Function1 function1, Function1 function12, boolean z) {
        int iIncrementAndGet = mDCoreDeltaHandlingOrchestrator.A0A.incrementAndGet();
        C06E c06e = AbstractC41991JtM.A01;
        Integer numValueOf = Integer.valueOf(iIncrementAndGet);
        AbstractC41991JtM.A01(numValueOf, numValueOf, "inbox_resnapshot_request_initiated");
        C41834JqE.A00(C43503KgW.A00, iIncrementAndGet).A09();
        KK8 kk8 = new KK8(mDCoreDeltaHandlingOrchestrator, str, iIncrementAndGet, z);
        C0423x964fed90 c0423x964fed90 = new C0423x964fed90(Integer.MAX_VALUE);
        InterfaceC44158Ks2 interfaceC44158Ks2 = JJM.A00;
        C41859Jqf.A00(mDCoreDeltaHandlingOrchestrator.A08, EnumC39834Ivf.A05);
        C4D0 c4d0 = mDCoreDeltaHandlingOrchestrator.A0C;
        C36646Hav c36646HavA00 = C36646Hav.A00(mDCoreDeltaHandlingOrchestrator, function1, 3);
        C36646Hav c36646HavA002 = C36646Hav.A00(mDCoreDeltaHandlingOrchestrator, function12, 4);
        C24750yX.A0G(c4d0, 0);
        C24750yX.A0G(interfaceC44158Ks2, 3);
        JQx jQx = new JQx();
        C37141HjC c37141HjC = new C37141HjC(jQx);
        jQx.A00 = c37141HjC;
        C65882yc.A02.add(c37141HjC);
        JGH.A00(jQx, c0423x964fed90, interfaceC44158Ks2, kk8, null, C36646Hav.A00(c36646HavA00, jQx, 9), C36646Hav.A00(c36646HavA002, jQx, 8), c4d0, 1);
    }

    public static final void A04(MDCoreDeltaHandlingOrchestrator mDCoreDeltaHandlingOrchestrator, Function0 function0) {
        EnumC39834Ivf enumC39834Ivf = mDCoreDeltaHandlingOrchestrator.A08.A01;
        if (enumC39834Ivf == EnumC39834Ivf.A08 || enumC39834Ivf == EnumC39834Ivf.A03) {
            function0.invoke();
            return;
        }
        C40875JWb c40875JWb = mDCoreDeltaHandlingOrchestrator.A06;
        InterfaceC43091uq interfaceC43091uq = c40875JWb.A00;
        if (interfaceC43091uq != null) {
            interfaceC43091uq.ADv(null);
        }
        c40875JWb.A00 = null;
        AbstractC42681u7.A02(null, null, new C22471AmB(function0, (InterfaceC09350Kg) null, mDCoreDeltaHandlingOrchestrator, 49), mDCoreDeltaHandlingOrchestrator.A0C, 3);
        mDCoreDeltaHandlingOrchestrator.A04.unsubscribeFromSync();
    }

    @Override // p000X.InterfaceC60136UAa
    public void CA7(long j, long j2) {
        InterfaceC60206UDl interfaceC60206UDlA00 = TRd.A00();
        if (interfaceC60206UDlA00 != null) {
            C56714SSx c56714SSx = (C56714SSx) interfaceC60206UDlA00;
            AbstractC56275RzR.A04(c56714SSx.A0A, "iris_subscribe", c56714SSx);
            C56714SSx.A00(c56714SSx, "subscribed_seq_id", j);
            C56714SSx.A00(c56714SSx, "server_latest_seq_id", j2);
        }
        InterfaceC44626Kzk.A00.A00(this.A09);
        C24750yX.A0I("MDCoreDeltaHandlingOrchestrator", AbstractC10760Rg.A0j("onIrisSubscribeCallback with seqId: ", " and latestSeq ", j, j2));
        C41859Jqf c41859Jqf = this.A08;
        c41859Jqf.A00 = j2;
        C41859Jqf.A00(c41859Jqf, j >= j2 ? EnumC39834Ivf.A06 : EnumC39834Ivf.A02);
    }

    @Override // p000X.InterfaceC60136UAa
    public void CA8() {
        InterfaceC60206UDl interfaceC60206UDlA00 = TRd.A00();
        if (interfaceC60206UDlA00 != null) {
            C56714SSx c56714SSx = (C56714SSx) interfaceC60206UDlA00;
            AbstractC56275RzR.A03(c56714SSx.A0A, "iris_unsubscribe", c56714SSx);
        }
        C24750yX.A0I("MDCoreDeltaHandlingOrchestrator", "onIrisUnsubscribeCallback");
        C41859Jqf c41859Jqf = this.A08;
        C41859Jqf.A00(c41859Jqf, EnumC39834Ivf.A03);
        c41859Jqf.A00 = -1L;
    }

    @Override // p000X.InterfaceC60136UAa
    public void COF(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        InterfaceC60206UDl interfaceC60206UDlA00 = TRd.A00();
        if (interfaceC60206UDlA00 != null) {
            C56714SSx c56714SSx = (C56714SSx) interfaceC60206UDlA00;
            AbstractC56275RzR.A03(c56714SSx.A0A, "receive_delta_success", c56714SSx);
        }
        InterfaceC44626Kzk.A00.A00(this.A09);
        C24750yX.A0I("MDCoreDeltaHandlingOrchestrator", "didReceive delta");
        C41859Jqf.A00(this.A08, EnumC39834Ivf.A02);
        this.A06.A00(new C36497HVq(bArr, this, (InterfaceC09350Kg) null, 12));
    }

    @Override // p000X.InterfaceC60136UAa
    public void COJ(String str) {
        C24750yX.A0I("MDCoreDeltaHandlingOrchestrator", AbstractC10760Rg.A0Z(AbstractC22351AkC.A00(516), str));
        A03(this, EnumC39901Iwk.A06.value, new C22481AmL(str, this, 42), new C22481AmL(str, this, 43), false);
    }
}
