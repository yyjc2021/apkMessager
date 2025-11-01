package com.instagram.direct.modularsync.orchestrator;

import com.instagram.direct.modularsync.manager.intf.MDCoreSyncConfig;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC40741JQk;
import p000X.AbstractC56275RzR;
import p000X.AbstractC56639SMw;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C27545Cx7;
import p000X.C39275Il4;
import p000X.C56634SMr;
import p000X.C56635SMs;
import p000X.C56636SMt;
import p000X.C56637SMu;
import p000X.C56638SMv;
import p000X.C56714SSx;
import p000X.C58378TCe;
import p000X.C59247Tkq;
import p000X.HIZ;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44143Krn;
import p000X.InterfaceC44626Kzk;
import p000X.InterfaceC60201UDg;
import p000X.InterfaceC60206UDl;
import p000X.SZZ;
import p000X.TDO;
import p000X.TRd;
import p000X.U0N;
import p000X.U6v;

/* loaded from: classes11.dex */
public final class MDCoreDeltaProcessor {
    public U6v A00;
    public MDCoreSyncConfig A01;
    public MDCoreCommandHandler A02;
    public MDCoreDataFetcher A03;
    public C27545Cx7 A04;
    public String A05;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.JQk] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C59247Tkq c59247Tkq, TDO tdo, MDCoreDeltaProcessor mDCoreDeltaProcessor, InterfaceC09350Kg interfaceC09350Kg) {
        HIZ hiz;
        long j;
        ?? r5;
        C0AY c0ay;
        if (HIZ.A01(5, interfaceC09350Kg)) {
            hiz = (HIZ) interfaceC09350Kg;
            int i = hiz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                hiz.A00 = i - Integer.MIN_VALUE;
            } else {
                hiz = new HIZ(mDCoreDeltaProcessor, interfaceC09350Kg, 5);
            }
        }
        Object obj = hiz.A03;
        C0AY c0ay2 = C0AY.A02;
        int i2 = hiz.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            j = c59247Tkq.A00;
            C39275Il4 c39275Il4 = new C39275Il4();
            tdo.A03++;
            StringBuilder sbA0n = AnonymousClass001.A0n("Delta[seqId: ");
            sbA0n.append(j);
            C24750yX.A0I("MDCoreDeltaProcessor", AnonymousClass001.A0e("] - processing skipped: unsupported", sbA0n));
            MDCoreCommandHandler mDCoreCommandHandler = mDCoreDeltaProcessor.A02;
            C17700kr c17700kr = C17700kr.A00;
            hiz.A02 = c39275Il4;
            hiz.A01 = j;
            hiz.A00 = 1;
            c0ay = c0ay2;
            if (mDCoreCommandHandler.A00(c17700kr, hiz, j) != c0ay2) {
                r5 = c39275Il4;
            }
            return c0ay;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        j = hiz.A01;
        AbstractC40741JQk abstractC40741JQk = (AbstractC40741JQk) hiz.A02;
        C0AX.A01(obj);
        r5 = abstractC40741JQk;
        r5.A00 = j;
        c0ay = r5;
        return c0ay;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(InterfaceC60201UDg interfaceC60201UDg, TDO tdo, MDCoreDeltaProcessor mDCoreDeltaProcessor, InterfaceC09350Kg interfaceC09350Kg) {
        U0N u0n;
        long jBD4;
        C58378TCe c58378TCe;
        AbstractC40741JQk abstractC40741JQkB1O;
        StringBuilder sbA0n;
        String str;
        AbstractC40741JQk c56636SMt;
        if (interfaceC09350Kg instanceof U0N) {
            u0n = (U0N) interfaceC09350Kg;
            if (u0n.f3461$t == 2) {
                int i = u0n.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    u0n.A00 = i - Integer.MIN_VALUE;
                } else {
                    u0n = new U0N(mDCoreDeltaProcessor, interfaceC09350Kg, 2);
                }
            }
        }
        Object objA02 = u0n.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = u0n.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            jBD4 = interfaceC60201UDg.AzE().BD4();
            SZZ szzAib = interfaceC60201UDg.Aib();
            if (szzAib == null) {
                c58378TCe = null;
                abstractC40741JQkB1O = interfaceC60201UDg.B1O(c58378TCe, mDCoreDeltaProcessor.A05);
                if (abstractC40741JQkB1O instanceof C56635SMs) {
                    if (abstractC40741JQkB1O instanceof C56636SMt) {
                        tdo.A02++;
                        sbA0n = AnonymousClass001.A0n("Delta[seqId: ");
                        sbA0n.append(jBD4);
                        str = "] - processed successfully";
                    } else if (abstractC40741JQkB1O instanceof C39275Il4) {
                        tdo.A03++;
                        sbA0n = AnonymousClass001.A0n("Delta[seqId: ");
                        sbA0n.append(jBD4);
                        str = "] - processing skipped: unsupported";
                    } else if (abstractC40741JQkB1O instanceof C56634SMr) {
                        tdo.A01++;
                        sbA0n = AnonymousClass001.A0n("Delta[seqId: ");
                        sbA0n.append(jBD4);
                        sbA0n.append("] - processing dropped: Ok: ");
                        sbA0n.append(((C56634SMr) abstractC40741JQkB1O).A00);
                        sbA0n.append(" : ");
                        str = "Thread data is null";
                    } else if (abstractC40741JQkB1O instanceof C56638SMv) {
                        sbA0n = AnonymousClass001.A0n("Delta[seqId: ");
                        sbA0n.append(jBD4);
                        str = "] - processed successfully, inbox resnapshot required";
                    } else {
                        if (!(abstractC40741JQkB1O instanceof C56637SMu)) {
                            throw C18N.A16();
                        }
                        sbA0n = AnonymousClass001.A0n("Delta[seqId: ");
                        sbA0n.append(jBD4);
                        str = "] - processed successfully, thread resnapshot required";
                    }
                    C24750yX.A0I("MDCoreDeltaProcessor", AnonymousClass001.A0e(str, sbA0n));
                } else {
                    tdo.A00++;
                    StringBuilder sbA0n2 = AnonymousClass001.A0n("Delta[seqId: ");
                    sbA0n2.append(jBD4);
                    sbA0n2.append("]: failed to process delta: ");
                    C56635SMs c56635SMs = (C56635SMs) abstractC40741JQkB1O;
                    sbA0n2.append(c56635SMs.A00);
                    sbA0n2.append(" : ");
                    String strA0e = AnonymousClass001.A0e(c56635SMs.A01, sbA0n2);
                    C24750yX.A0I("MDCoreDeltaProcessor", strA0e);
                    C18960nH.A0E("MDCoreDeltaProcessor", strA0e);
                }
                if (!(abstractC40741JQkB1O instanceof AbstractC56639SMw)) {
                    abstractC40741JQkB1O.A00 = jBD4;
                    return abstractC40741JQkB1O;
                }
                List list = (List) (abstractC40741JQkB1O instanceof C56636SMt ? ((C56636SMt) abstractC40741JQkB1O).A00 : null);
                if (list == null) {
                    list = C17700kr.A00;
                }
                MDCoreCommandHandler mDCoreCommandHandler = mDCoreDeltaProcessor.A02;
                u0n.A02 = mDCoreDeltaProcessor;
                u0n.A03 = abstractC40741JQkB1O;
                u0n.A04 = null;
                u0n.A01 = jBD4;
                u0n.A00 = 2;
                objA02 = mDCoreCommandHandler.A00(list, u0n, jBD4);
                if (objA02 == c0ay) {
                    return c0ay;
                }
                if (AnonymousClass001.A1U(objA02)) {
                }
                c56636SMt.A00 = jBD4;
                return c56636SMt;
            }
            MDCoreDataFetcher mDCoreDataFetcher = mDCoreDeltaProcessor.A03;
            u0n.A02 = mDCoreDeltaProcessor;
            u0n.A03 = interfaceC60201UDg;
            u0n.A04 = tdo;
            u0n.A01 = jBD4;
            u0n.A00 = 1;
            objA02 = mDCoreDataFetcher.A02(szzAib, u0n);
            if (objA02 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                jBD4 = u0n.A01;
                abstractC40741JQkB1O = (AbstractC40741JQk) u0n.A03;
                C0AX.A01(objA02);
                if (AnonymousClass001.A1U(objA02)) {
                    String strA0X = AbstractC10760Rg.A0X("Delta[seqId: ", jBD4, "] - failed to handle commands; resnapshotting");
                    C24750yX.A0I("MDCoreDeltaProcessor", strA0X);
                    C18960nH.A0E("MDCoreDeltaProcessor", strA0X);
                    c56636SMt = C56638SMv.A00;
                } else {
                    C24750yX.A0I("MDCoreDeltaProcessor", AbstractC10760Rg.A0X("Delta[seqId: ", jBD4, "] - successfully handled commands"));
                    boolean z = abstractC40741JQkB1O.A01;
                    C0Es c0Es = C0Es.A00;
                    if (z) {
                        C56636SMt c56636SMt2 = new C56636SMt(c0Es);
                        c56636SMt2.A01 = true;
                        return c56636SMt2;
                    }
                    c56636SMt = new C56636SMt(c0Es);
                }
                c56636SMt.A00 = jBD4;
                return c56636SMt;
            }
            jBD4 = u0n.A01;
            tdo = (TDO) u0n.A04;
            interfaceC60201UDg = (InterfaceC60201UDg) u0n.A03;
            mDCoreDeltaProcessor = (MDCoreDeltaProcessor) u0n.A02;
            C0AX.A01(objA02);
        }
        c58378TCe = (C58378TCe) objA02;
        abstractC40741JQkB1O = interfaceC60201UDg.B1O(c58378TCe, mDCoreDeltaProcessor.A05);
        if (abstractC40741JQkB1O instanceof C56635SMs) {
        }
        if (!(abstractC40741JQkB1O instanceof AbstractC56639SMw)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(InterfaceC44143Krn interfaceC44143Krn, InterfaceC09350Kg interfaceC09350Kg) {
        U0N u0n;
        InterfaceC60206UDl interfaceC60206UDlA00;
        TDO tdo;
        long jBD4;
        MDCoreDeltaProcessor mDCoreDeltaProcessor;
        if (interfaceC09350Kg instanceof U0N) {
            u0n = (U0N) interfaceC09350Kg;
            if (u0n.f3461$t == 1) {
                int i = u0n.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    u0n.A00 = i - Integer.MIN_VALUE;
                } else {
                    u0n = new U0N(this, interfaceC09350Kg, 1);
                }
            }
        }
        Object objA00 = u0n.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = u0n.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            interfaceC60206UDlA00 = TRd.A00();
            tdo = new TDO();
            tdo.A04 = -1L;
            tdo.A00 = 0;
            tdo.A02 = 0;
            tdo.A03 = 0;
            tdo.A01 = 0;
            if (interfaceC44143Krn instanceof InterfaceC60201UDg) {
                InterfaceC60201UDg interfaceC60201UDg = (InterfaceC60201UDg) interfaceC44143Krn;
                jBD4 = interfaceC60201UDg.AzE().BD4();
                C24750yX.A0K(interfaceC44143Krn, "null cannot be cast to non-null type com.facebook.xapp.mdcore.intf.MDCoreDeltaApplicatorWithMutationCommands<AppThreadModel of com.instagram.direct.modularsync.orchestrator.MDCoreDeltaProcessor, AppMessageModel of com.instagram.direct.modularsync.orchestrator.MDCoreDeltaProcessor, AppContactModel of com.instagram.direct.modularsync.orchestrator.MDCoreDeltaProcessor>");
                u0n.A02 = this;
                u0n.A03 = interfaceC60206UDlA00;
                u0n.A04 = tdo;
                u0n.A01 = jBD4;
                u0n.A00 = 1;
                objA00 = A01(interfaceC60201UDg, tdo, this, u0n);
            } else {
                if (!(interfaceC44143Krn instanceof C59247Tkq)) {
                    throw C18N.A16();
                }
                C59247Tkq c59247Tkq = (C59247Tkq) interfaceC44143Krn;
                jBD4 = c59247Tkq.A00;
                C24750yX.A0K(interfaceC44143Krn, "null cannot be cast to non-null type com.facebook.xapp.mdcore.intf.MDCoreDeltaApplicatorWithoutMutationCommands<AppThreadModel of com.instagram.direct.modularsync.orchestrator.MDCoreDeltaProcessor, AppMessageModel of com.instagram.direct.modularsync.orchestrator.MDCoreDeltaProcessor, AppContactModel of com.instagram.direct.modularsync.orchestrator.MDCoreDeltaProcessor>");
                u0n.A02 = this;
                u0n.A03 = interfaceC60206UDlA00;
                u0n.A04 = tdo;
                u0n.A01 = jBD4;
                u0n.A00 = 2;
                objA00 = A00(c59247Tkq, tdo, this, u0n);
            }
            if (objA00 == c0ay) {
                return c0ay;
            }
            mDCoreDeltaProcessor = this;
        } else {
            if (i2 != 1 && i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            jBD4 = u0n.A01;
            tdo = (TDO) u0n.A04;
            interfaceC60206UDlA00 = (InterfaceC60206UDl) u0n.A03;
            mDCoreDeltaProcessor = (MDCoreDeltaProcessor) u0n.A02;
            C0AX.A01(objA00);
        }
        tdo.A04 = jBD4;
        InterfaceC44626Kzk.A00.A00(mDCoreDeltaProcessor.A05);
        if (interfaceC60206UDlA00 != null) {
            long j = tdo.A04;
            int i3 = tdo.A02;
            int i4 = tdo.A00;
            int i5 = tdo.A03;
            int i6 = tdo.A01;
            C56714SSx c56714SSx = (C56714SSx) interfaceC60206UDlA00;
            AbstractC56275RzR.A04(c56714SSx.A0A, "delta_processed", c56714SSx);
            c56714SSx.A02 += i3;
            c56714SSx.A03 = c56714SSx.A03;
            c56714SSx.A00 += i4;
            c56714SSx.A01 += i6;
            c56714SSx.A04 += i5;
            C56714SSx.A00(c56714SSx, "local_seq_id", j);
        }
        return objA00;
    }
}
