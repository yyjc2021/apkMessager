package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.call.gen.CallModel;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* renamed from: X.8sY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187788sY extends C4IT {

    /* renamed from: $t */
    public final int f531$t;
    public final Object A00;

    public C187788sY(Object obj, int i) {
        this.f531$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4H8
    public void CJD() {
        switch (this.f531$t) {
            case 0:
                C175478Hb c175478Hb = (C175478Hb) this.A00;
                C4GG it = ((C4FH) c175478Hb.A09.A00.get()).AdH().iterator();
                C24750yX.A0C(it);
                int i = 0;
                while (it.hasNext()) {
                    C8MC c8mc = (C8MC) it.next();
                    if (C8MF.A03(c8mc)) {
                        c175478Hb.A0A.A00.get();
                        if (C8MF.A02(EnumC177128Rd.INTERACTIVE_MULTIPLAYER, c8mc)) {
                            i++;
                        }
                    }
                }
                AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c175478Hb.A07.A00.get()).A01();
                InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) C8R2.A07((CallModel) abstractC186988qxA01.A05(interfaceC881448s)));
                C24750yX.A0C(immutableListCopyOf);
                if (i != c175478Hb.A00) {
                    if (((C8HU) c175478Hb.A0B.A00.get()).A05().size() > 0 && i > c175478Hb.A00) {
                        if (c175478Hb.A02 == null) {
                            ((C201069gJ) C273418w.A0D(c175478Hb.A0F)).A00(c175478Hb.A05, ((C175558Hj) C273418w.A0D(c175478Hb.A0E)).A01(), null);
                        } else {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            C4GG c4ggA0e = C18N.A0e(immutableListCopyOf);
                            while (c4ggA0e.hasNext()) {
                                Object next = c4ggA0e.next();
                                ImmutableList immutableList = c175478Hb.A02;
                                if (immutableList == null || !immutableList.contains(next)) {
                                    arrayListA0t.add(next);
                                }
                            }
                            ((C201069gJ) C273418w.A0D(c175478Hb.A0F)).A00(c175478Hb.A05, ((C175558Hj) C273418w.A0D(c175478Hb.A0E)).A01(), arrayListA0t);
                        }
                    }
                    c175478Hb.A02 = immutableListCopyOf;
                    c175478Hb.A00 = i;
                    ImmutableList immutableListM410of = c175478Hb.A01;
                    if (immutableListM410of == null) {
                        C175478Hb.A00(c175478Hb, immutableListM410of);
                        immutableListM410of = ImmutableList.m410of();
                    }
                    C175478Hb.A00(c175478Hb, immutableListM410of);
                    return;
                }
                return;
            case 1:
                C175468Ha c175468Ha = (C175468Ha) this.A00;
                if (c175468Ha.A0B.A00.get() != null) {
                    AbstractC186988qx abstractC186988qxA012 = ((C40561pr) c175468Ha.A0A.A00.get()).A01();
                    InterfaceC881448s interfaceC881448s2 = CallModel.CONVERTER;
                    C24750yX.A0D(interfaceC881448s2);
                    ImmutableSet immutableSetA08 = ImmutableSet.A08(C8R2.A09((CallModel) abstractC186988qxA012.A05(interfaceC881448s2)));
                    if (immutableSetA08 == null) {
                        C24750yX.A0F(immutableSetA08);
                    }
                    LinkedHashMap linkedHashMap = c175468Ha.A0G;
                    Set setKeySet = linkedHashMap.keySet();
                    C24750yX.A0C(setKeySet);
                    for (String str : AbstractC12100Xa.A0z(setKeySet, immutableSetA08)) {
                        C24750yX.A0F(str);
                        C175468Ha.A02(c175468Ha, str, 2, AbstractC93754aD.A09((Number) linkedHashMap.get(str)), -1L);
                    }
                    return;
                }
                return;
            case 2:
                C8CF.A00((C8CF) this.A00);
                return;
            case 3:
                C8GI c8gi = (C8GI) this.A00;
                CallModel callModelA01 = C8QN.A01(((C40561pr) c8gi.A09.A00.get()).A01());
                if (!((C8HT) c8gi.A0Q.A00.get()).A02 && C8GI.A08(c8gi).A07 == C0RG.A01 && !C8R2.A0E(callModelA01)) {
                    C8GI.A08(c8gi).A0A(C0RG.A00);
                }
                C8KV c8kvA06 = C8GI.A06(c8gi);
                c8kvA06.A0a = false;
                c8kvA06.A08 = C8R2.A08(callModelA01).size();
                c8gi.A0a(new C8KW(c8kvA06));
                C8GI.A0F(c8gi);
                return;
            case 4:
                C176168Kf c176168Kf = (C176168Kf) this.A00;
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316632842251548L)) {
                    c176168Kf.A0a(C176168Kf.A01(c176168Kf, null, AbstractC165607oQ.A11()));
                    return;
                } else {
                    C176168Kf.A03(c176168Kf);
                    return;
                }
            case 5:
                C175678Hw c175678Hw = (C175678Hw) this.A00;
                C49W c49w = c175678Hw.A07;
                if (c49w == null) {
                    C24750yX.A0O("callState");
                    throw C0RU.createAndThrow();
                }
                if (c49w.BYq()) {
                    C175678Hw.A00(c175678Hw);
                    return;
                }
                return;
            case 6:
                C176318La.A00((C176318La) this.A00);
                return;
            case 7:
                C8K4.A01((C8K4) this.A00);
                return;
            case 8:
                C8LI.A01((C8LI) this.A00);
                return;
            case 9:
                C176138Kc c176138Kc = (C176138Kc) this.A00;
                C176138Kc.A04(c176138Kc);
                C176138Kc.A05(c176138Kc);
                C176138Kc.A06(c176138Kc);
                return;
            case 10:
                C176128Kb c176128Kb = (C176128Kb) this.A00;
                C176128Kb.A0B(c176128Kb);
                C176128Kb.A0E(c176128Kb);
                return;
            default:
                C8BY c8by = (C8BY) this.A00;
                C40531pn c40531pn = c8by.A1W;
                if (c40531pn.A0N) {
                    C8BY.A0G(c8by);
                }
                if (c40531pn.A0B == null || c40531pn.AkI() == null) {
                    C8MC c8mcAUH = c8by.A1X.AUH();
                    c40531pn.A08(c8mcAUH == null ? null : c8mcAUH.A03.A03);
                }
                if (C8R2.A0N(C8QN.A01(((C40561pr) c8by.A0X.get()).A01())).length == 2) {
                    InterfaceC88954Cv interfaceC88954Cv = c8by.A1X;
                    if (interfaceC88954Cv.B9T().size() == 1) {
                        ((C8BT) C273418w.A0D(c8by.A1D)).A02(String.valueOf(c40531pn.A03));
                    } else {
                        C4GG it2 = interfaceC88954Cv.AdI().iterator();
                        C24750yX.A0C(it2);
                        while (true) {
                            if (it2.hasNext()) {
                                Object next2 = it2.next();
                                C24750yX.A0C(next2);
                                C1q6 c1q6A00 = ((C8MC) next2).A03.A00();
                                C24750yX.A0C(c1q6A00);
                                if (c1q6A00 == C1q6.RINGING) {
                                    if (!c8by.A0E) {
                                        c8by.A0E = true;
                                        C8BT c8bt = (C8BT) C273418w.A0D(c8by.A1D);
                                        String strValueOf = String.valueOf(c40531pn.A03);
                                        ThreadKey threadKeyA0N = c40531pn.A05;
                                        FbUserSession fbUserSession = c8bt.A00;
                                        if (threadKeyA0N == null) {
                                            threadKeyA0N = ThreadKey.A0N(Long.parseLong(strValueOf), AbstractC93734aB.A09(C1CL.A02(fbUserSession).mUserId));
                                        }
                                        if (!C8BT.A01(fbUserSession, threadKeyA0N, c8bt, strValueOf)) {
                                            C28051Cd c28051CdA0K = C18O.A0K(AbstractC103204s7.A0Z, strValueOf);
                                            List listA00 = C8BT.A00(c8bt, strValueOf);
                                            C48c c48cA0A = C273418w.A0A(c8bt.A03);
                                            c48cA0A.CkF(c28051CdA0K, C18O.A0j(", ", AbstractC12100Xa.A0u(listA00, Math.min(4, listA00.size())), null));
                                            c48cA0A.commit();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                C4GG it3 = C8BY.A06(c8by).iterator();
                C24750yX.A0C(it3);
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    C24750yX.A0C(next3);
                    ((C4I1) next3).A06();
                }
                return;
        }
    }

    @Override // p000X.C4IT, p000X.C4H8
    public void CJE() {
        int i;
        switch (this.f531$t) {
            case 2:
                C8CF.A00((C8CF) this.A00);
                return;
            case 3:
            case 5:
            case 8:
            default:
                return;
            case 4:
                C176168Kf.A03((C176168Kf) this.A00);
                return;
            case 6:
                C176318La.A00((C176318La) this.A00);
                return;
            case 7:
                C8K4.A01((C8K4) this.A00);
                return;
            case 9:
                C176138Kc c176138Kc = (C176138Kc) this.A00;
                C176138Kc.A05(c176138Kc);
                C176138Kc.A06(c176138Kc);
                return;
            case 10:
                C176128Kb.A0E((C176128Kb) this.A00);
                return;
            case 11:
                C8BY c8by = (C8BY) this.A00;
                C40531pn c40531pn = c8by.A1W;
                if (c40531pn.BVJ(false) && c40531pn.A0V && ((i = c40531pn.A00) == 4 || i == 3)) {
                    InterfaceC186898qn interfaceC186898qn = c8by.A06;
                    if (interfaceC186898qn == null) {
                        throw AnonymousClass001.A0O();
                    }
                    interfaceC186898qn.DGC();
                }
                C4GG c4ggA0e = C18N.A0e(C8BY.A06(c8by));
                while (c4ggA0e.hasNext()) {
                    C24750yX.A0C(c4ggA0e.next());
                }
                return;
        }
    }

    @Override // p000X.C4IT, p000X.C4H8
    public void CJG() {
        switch (this.f531$t) {
            case 2:
                C8CF.A00((C8CF) this.A00);
                break;
            case 3:
                C8GI c8gi = (C8GI) this.A00;
                CallModel callModelA01 = C8QN.A01(AbstractC165637oT.A0k(c8gi.A09));
                C8KV c8kvA06 = C8GI.A06(c8gi);
                c8kvA06.A0a = false;
                c8kvA06.A08 = C8R2.A08(callModelA01).size();
                C8KW.A00(c8kvA06, c8gi);
                break;
            case 6:
                C176318La.A00((C176318La) this.A00);
                break;
            case 7:
                C8K4.A01((C8K4) this.A00);
                break;
            case 8:
                C8LI.A01((C8LI) this.A00);
                break;
            case 10:
                C176128Kb c176128Kb = (C176128Kb) this.A00;
                c176128Kb.A0I.A00.get();
                AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c176128Kb.A0R.A00.get()).A01();
                InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
                C98D c98dA03 = C176128Kb.A03(c176128Kb);
                c98dA03.A00 = C8R2.A08(callModel).size() > 2 ? 4 : 1;
                c176128Kb.A0a(new C186858qj(c98dA03));
                C176128Kb.A0B(c176128Kb);
                C176128Kb.A0E(c176128Kb);
                C176128Kb.A09(c176128Kb);
                C176128Kb.A0H(c176128Kb);
                break;
            case 11:
                C8BY c8by = (C8BY) this.A00;
                if (c8by.A1W.A0N) {
                    C8BY.A0G(c8by);
                    break;
                }
                break;
        }
    }
}
