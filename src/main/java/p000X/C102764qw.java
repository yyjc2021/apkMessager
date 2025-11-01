package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.4qw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102764qw implements InterfaceC164087lY, OSg, InterfaceC21925Acj {
    public Boolean A00;
    public boolean A01;
    public C102794qz A02;
    public final Context A03;
    public final C101944pS A04;
    public final C102684qn A05;
    public final InterfaceC161897hr A0A;
    public final C102804r0 A0B;
    public final C102814r1 A0C;
    public final InterfaceC161337gx A0D;
    public final Map A07 = new HashMap();
    public final Object A06 = new Object();
    public final OZY A09 = new C102784qy(new C102774qx());
    public final Map A08 = new HashMap();

    static {
        C101804pE.A00("GreedyScheduler");
    }

    public C102764qw(Context context, C101944pS configuration, C102684qn trackers, InterfaceC161897hr processor, C102614qg workLauncher, InterfaceC161337gx taskExecutor) {
        this.A03 = context;
        InterfaceC163427kR interfaceC163427kR = configuration.A03;
        this.A02 = new C102794qz(configuration.A01, interfaceC163427kR, this);
        this.A0B = new C102804r0(interfaceC163427kR, processor);
        this.A0D = taskExecutor;
        this.A0C = new C102814r1(workLauncher);
        this.A04 = configuration;
        this.A05 = trackers;
        this.A0A = processor;
    }

    @Override // p000X.InterfaceC164087lY
    public void ADu(String workSpecId) {
        Runnable runnable;
        Boolean boolValueOf = this.A00;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(AbstractC102884rE.A00(this.A03, this.A04));
            this.A00 = boolValueOf;
        }
        if (!boolValueOf.booleanValue()) {
            C101804pE.A01();
            return;
        }
        if (!this.A01) {
            this.A05.A01(this);
            this.A01 = true;
        }
        C101804pE.A01();
        C102794qz c102794qz = this.A02;
        if (c102794qz != null && (runnable = (Runnable) c102794qz.A02.remove(workSpecId)) != null) {
            c102794qz.A00.ADt(runnable);
        }
        for (C5KQ c5kq : this.A09.Cny(workSpecId)) {
            this.A0B.A00(c5kq);
            InterfaceC161897hr interfaceC161897hr = this.A0A;
            C24750yX.A0G(c5kq, 1);
            interfaceC161897hr.DDV(c5kq, -512);
        }
    }

    @Override // p000X.InterfaceC164087lY
    public boolean BRX() {
        return false;
    }

    @Override // p000X.InterfaceC21925Acj
    public void Bxk(MMO workSpec, C101824pG state) {
        C103674t1 c103674t1A00 = AbstractC103664t0.A00(state);
        if (!(workSpec instanceof C111395Kh)) {
            C101804pE.A01();
            C5KQ c5kqCnx = this.A09.Cnx(c103674t1A00);
            if (c5kqCnx != null) {
                this.A0B.A00(c5kqCnx);
                this.A0A.DDV(c5kqCnx, ((C45054LMv) workSpec).A00);
                return;
            }
            return;
        }
        OZY ozy = this.A09;
        if (ozy.AI1(c103674t1A00)) {
            return;
        }
        C101804pE.A01();
        C5KQ c5kqDFN = ozy.DFN(c103674t1A00);
        this.A0B.A01(c5kqDFN);
        InterfaceC161897hr interfaceC161897hr = this.A0A;
        C24750yX.A0G(c5kqDFN, 1);
        C102754qv c102754qv = (C102754qv) interfaceC161897hr;
        InterfaceC161337gx interfaceC161337gx = c102754qv.A01;
        ((C102044pc) interfaceC161337gx).A01.execute(new C5KR(null, c5kqDFN, c102754qv));
    }

    @Override // p000X.OSg
    public void C3u(C103674t1 id, boolean needsReschedule) {
        InterfaceC880948m interfaceC880948m;
        C5KQ c5kqCnx = this.A09.Cnx(id);
        if (c5kqCnx != null) {
            this.A0B.A00(c5kqCnx);
        }
        Object obj = this.A06;
        synchronized (obj) {
            interfaceC880948m = (InterfaceC880948m) this.A07.remove(id);
        }
        if (interfaceC880948m != null) {
            C101804pE.A01();
            interfaceC880948m.ADv(null);
        }
        if (needsReschedule) {
            return;
        }
        synchronized (obj) {
            this.A08.remove(id);
        }
    }

    @Override // p000X.InterfaceC164087lY
    public void Ctt(C101824pG... workSpecs) {
        long jMax;
        Boolean boolValueOf = this.A00;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(AbstractC102884rE.A00(this.A03, this.A04));
            this.A00 = boolValueOf;
        }
        if (!boolValueOf.booleanValue()) {
            C101804pE.A01();
            return;
        }
        if (!this.A01) {
            this.A05.A01(this);
            this.A01 = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (final C101824pG c101824pG : workSpecs) {
            C103674t1 c103674t1A00 = AbstractC103664t0.A00(c101824pG);
            OZY ozy = this.A09;
            if (!ozy.AI1(c103674t1A00)) {
                synchronized (this.A06) {
                    C103674t1 c103674t1A002 = AbstractC103664t0.A00(c101824pG);
                    Map map = this.A08;
                    C103724t7 c103724t7 = (C103724t7) map.get(c103674t1A002);
                    if (c103724t7 == null) {
                        c103724t7 = new C103724t7(c101824pG.A02, System.currentTimeMillis());
                        map.put(c103674t1A002, c103724t7);
                    }
                    jMax = c103724t7.A01 + (Math.max((c101824pG.A02 - c103724t7.A00) - 5, 0) * LocationComponentOptions.STALE_STATE_DELAY_MS);
                }
                long jMax2 = Math.max(c101824pG.A00(), jMax);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c101824pG.A0E == EnumC101844pI.ENQUEUED) {
                    if (jCurrentTimeMillis < jMax2) {
                        final C102794qz c102794qz = this.A02;
                        if (c102794qz != null) {
                            Map map2 = c102794qz.A02;
                            String str = c101824pG.A0N;
                            Runnable runnable = (Runnable) map2.remove(str);
                            if (runnable != null) {
                                c102794qz.A00.ADt(runnable);
                            }
                            Runnable runnable2 = new Runnable() { // from class: X.4t8
                                public static final String __redex_internal_original_name = "DelayedWorkTracker$1";

                                @Override // java.lang.Runnable
                                public void run() {
                                    C101804pE.A01();
                                    c102794qz.A01.Ctt(c101824pG);
                                }
                            };
                            map2.put(str, runnable2);
                            c102794qz.A00.Cu5(runnable2, jMax2 - System.currentTimeMillis());
                        }
                    } else if (!C24750yX.areEqual(C101884pM.A09, c101824pG.A0B)) {
                        C101884pM c101884pM = c101824pG.A0B;
                        if (c101884pM.A07 || !c101884pM.A04.isEmpty()) {
                            C101804pE.A01();
                        } else {
                            hashSet.add(c101824pG);
                            hashSet2.add(c101824pG.A0N);
                        }
                    } else if (!ozy.AI1(AbstractC103664t0.A00(c101824pG))) {
                        C101804pE.A01();
                        C5KQ c5kqDFN = ozy.DFN(AbstractC103664t0.A00(c101824pG));
                        this.A0B.A01(c5kqDFN);
                        InterfaceC161897hr interfaceC161897hr = this.A0A;
                        C24750yX.A0G(c5kqDFN, 1);
                        C102754qv c102754qv = (C102754qv) interfaceC161897hr;
                        ((C102044pc) c102754qv.A01).A01.execute(new C5KR(null, c5kqDFN, c102754qv));
                    }
                }
            }
        }
        synchronized (this.A06) {
            if (!hashSet.isEmpty()) {
                TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, hashSet2);
                C101804pE.A01();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    C101824pG c101824pG2 = (C101824pG) it.next();
                    C103674t1 c103674t1A003 = AbstractC103664t0.A00(c101824pG2);
                    Map map3 = this.A07;
                    if (!map3.containsKey(c103674t1A003)) {
                        map3.put(c103674t1A003, C5KO.A00(this, this.A0C, c101824pG2, ((C102044pc) this.A0D).A03));
                    }
                }
            }
        }
    }
}
