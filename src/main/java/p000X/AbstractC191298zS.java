package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.facebook.rtc.views.self.SelfOverlayContentView;
import java.util.Iterator;

/* renamed from: X.8zS */
/* loaded from: classes5.dex */
public abstract class AbstractC191298zS {
    public void A00() {
        if (this instanceof C191408zd) {
            C191408zd c191408zd = (C191408zd) this;
            switch (c191408zd.f605$t) {
                case 3:
                    C176178Kg.A01((C176178Kg) c191408zd.A00);
                    break;
                case 4:
                    C176168Kf.A03((C176168Kf) c191408zd.A00);
                    break;
                case 11:
                    C8GH c8gh = (C8GH) c191408zd.A00;
                    if (!((C40531pn) C8GH.A02(c8gh)).A0H) {
                        if (!((C40531pn) C8GH.A02(c8gh)).A0O) {
                            C8GH.A05(c8gh);
                            break;
                        }
                    } else if (C8r3.A0S(c8gh)) {
                        C8G2 c8g2 = (C8G2) C8r3.A0N(c8gh);
                        C8G2.A02(c8g2);
                        C8G2.A03(c8g2);
                        break;
                    }
                    break;
                case 12:
                    C8GW c8gw = (C8GW) c191408zd.A00;
                    C8GW.A01(c8gw, c8gw.A02);
                    break;
            }
        }
    }

    public void A01() {
        if (this instanceof C1917191o) {
            C1917191o c1917191o = (C1917191o) this;
            if (8 - c1917191o.f626$t == 0) {
                C8KY.A01((C8KY) c1917191o.A00);
            }
        }
    }

    public void A02() {
        if (!(this instanceof C1917191o)) {
            if (this instanceof C191408zd) {
                C191408zd c191408zd = (C191408zd) this;
                switch (c191408zd.f605$t) {
                    case 3:
                        C176178Kg c176178Kg = (C176178Kg) c191408zd.A00;
                        if (!C18N.A1X(C1CO.A08(), 36323895631958869L)) {
                            C176178Kg.A01(c176178Kg);
                            C174278Bu.A00(c176178Kg.A0C).markerPoint(887558797, "button_updated");
                            break;
                        }
                        break;
                    case 15:
                        C176128Kb.A0F((C176128Kb) c191408zd.A00);
                        break;
                }
            }
            return;
        }
        C1917191o c1917191o = (C1917191o) this;
        switch (c1917191o.f626$t) {
            case 3:
                F3B f3b = (F3B) c1917191o.A00;
                C273418w.A0G(f3b.A0C);
                f3b.A00.postValue(f3b.A04());
                break;
            case 7:
                C98W c98w = (C98W) c1917191o.A00;
                boolean z = !AbstractC165637oT.A0m(c98w.A07).A0R;
                if (z != c98w.A01) {
                    c98w.A01 = z;
                    C98J c98j = c98w.A00;
                    if (c98j != null) {
                        C176128Kb.A0C(c98j.A00);
                        break;
                    }
                }
                break;
            case 10:
                SelfOverlayContentView.A01((SelfOverlayContentView) c1917191o.A00);
                break;
        }
    }

    public void A03() {
        if (this instanceof C191408zd) {
            C191408zd c191408zd = (C191408zd) this;
            switch (c191408zd.f605$t) {
                case 13:
                    C8LI.A01((C8LI) c191408zd.A00);
                    break;
                case 14:
                    C176138Kc.A05((C176138Kc) c191408zd.A00);
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x026f A[LOOP:0: B:239:0x0269->B:241:0x026f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0298  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(int i, int i2) {
        RtcCallStartParams rtcCallStartParams;
        String str;
        String str2;
        Iterator it;
        C8BY c8by;
        C40531pn c40531pn;
        int i3;
        boolean z;
        C175818Im c175818ImA01;
        if (!(this instanceof C191408zd)) {
            if (this instanceof C8CG) {
                C8CG c8cg = (C8CG) this;
                if (i != 0 || i2 != 1) {
                    if (i2 == 1 || i2 == 2) {
                    }
                    if (i >= 0 && i2 == 0) {
                        c8by = c8cg.A01;
                        c40531pn = c8by.A1W;
                        if (c40531pn.A0A != null && (i3 = c40531pn.A01) != -1) {
                            InterfaceC22336Ajx interfaceC22336AjxA03 = C8oM.A03(c40531pn, c8by);
                            String strValueOf = String.valueOf(c40531pn.A01);
                            if (i3 != 1) {
                                interfaceC22336AjxA03.ADu(strValueOf);
                            } else {
                                interfaceC22336AjxA03.ATA(strValueOf);
                            }
                        }
                    }
                    C8BY c8by2 = c8cg.A01;
                    C40531pn c40531pn2 = c8by2.A1W;
                    ThreadKey threadKey = c40531pn2.A05;
                    long j = c40531pn2.A03;
                    boolean z2 = c40531pn2.A0V;
                    boolean z3 = c40531pn2.A0S;
                    rtcCallStartParams = c40531pn2.A08;
                    if (rtcCallStartParams == null) {
                        str = rtcCallStartParams.A0H;
                        str2 = rtcCallStartParams.A0C;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    C78343kV.A03.A05("MessengerWebrtcUiHandler", "Notifying wearables on call state change", new Object[0]);
                    it = c8by2.A1b.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC22126AgA) it.next()).Bsf(c8by2.A0M, c8by2.A0O, threadKey, String.valueOf(j), str, str2, i, i2, z2, z3);
                    }
                    if (i >= 0 || i2 != 0) {
                        return;
                    }
                    InterfaceC186898qn interfaceC186898qn = c8by2.A06;
                    if (interfaceC186898qn == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    interfaceC186898qn.CoK(c8by2.A1S);
                    C8CF c8cf = c8cg.A00;
                    FbUserSession fbUserSession = c8by2.A0O;
                    C24750yX.A0G(fbUserSession, 0);
                    ((InterfaceC89804Gu) AbstractC93754aD.A0m(c8cf.A03, fbUserSession, 65714)).Coy(c8cf.A07);
                    c8cf.A02.DGl();
                    c8cf.A00 = null;
                    c8by2.A0E = false;
                    return;
                }
                C8BY c8by3 = c8cg.A01;
                InterfaceC186898qn interfaceC186898qn2 = c8by3.A06;
                if (interfaceC186898qn2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                interfaceC186898qn2.A5L(c8by3.A1S);
                C8CF c8cf2 = c8cg.A00;
                FbUserSession fbUserSession2 = c8cg.A01.A0O;
                C24750yX.A0G(fbUserSession2, 0);
                c8cf2.A00 = fbUserSession2;
                ((InterfaceC89804Gu) AbstractC93754aD.A0m(c8cf2.A03, fbUserSession2, 65714)).A6Q(c8cf2.A07);
                c8cf2.A02.Cm1();
                if (i >= 0) {
                    c8by = c8cg.A01;
                    c40531pn = c8by.A1W;
                    if (c40531pn.A0A != null) {
                        InterfaceC22336Ajx interfaceC22336AjxA032 = C8oM.A03(c40531pn, c8by);
                        String strValueOf2 = String.valueOf(c40531pn.A01);
                        if (i3 != 1) {
                        }
                    }
                }
                C8BY c8by22 = c8cg.A01;
                C40531pn c40531pn22 = c8by22.A1W;
                ThreadKey threadKey2 = c40531pn22.A05;
                long j2 = c40531pn22.A03;
                boolean z22 = c40531pn22.A0V;
                boolean z32 = c40531pn22.A0S;
                rtcCallStartParams = c40531pn22.A08;
                if (rtcCallStartParams == null) {
                }
                C78343kV.A03.A05("MessengerWebrtcUiHandler", "Notifying wearables on call state change", new Object[0]);
                it = c8by22.A1b.iterator();
                while (it.hasNext()) {
                }
                if (i >= 0) {
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        C191408zd c191408zd = (C191408zd) this;
        switch (c191408zd.f605$t) {
            case 11:
                C8GH c8gh = (C8GH) c191408zd.A00;
                if (((C40531pn) C8GH.A02(c8gh)).A0T || i != -1) {
                    z = true;
                } else {
                    z = false;
                    if (i2 == 4) {
                    }
                }
                int i4 = 3;
                if (i2 == 2) {
                    boolean z4 = false;
                    if (C273418w.A0K(c8gh.A0P) && C273418w.A0B(c8gh.A0N).Ac7(AbstractC114915ar.A0Z, false) && C8r3.A0S(c8gh) && C18N.A1X(AbstractC93744aC.A0L(c8gh.A0R), 36311204003711918L)) {
                        AbstractC165637oT.A0n().A03(AbstractC165627oS.A0l(c8gh.A0O).A01, "AUTO_ANSWER");
                        if (C8GH.A02(c8gh).BV1() && AbstractC165627oS.A0v(c8gh.A0E).A0w(((C40531pn) C8GH.A02(c8gh)).A0V)) {
                            ((C1929998q) C273418w.A0D(c8gh.A09)).A01(((C62082rd) C8r3.A0N(c8gh)).A1Q(), c8gh.A06, AnonymousClass993.A0B, ((C40531pn) C8GH.A02(c8gh)).A0V);
                        } else {
                            z4 = true;
                        }
                        ((AnonymousClass463) C273418w.A0D(c8gh.A0V)).A0K(c8gh.A06, z4, "CallPresenter");
                        return;
                    }
                    AbstractC191518zv abstractC191518zvA00 = AbstractC185198nO.A00(((AbstractC191338zW) c8gh).A00);
                    C175818Im c175818ImA012 = C8GH.A01(c8gh);
                    c175818ImA012.A0I = C18N.A1X(AbstractC93744aC.A0L(c8gh.A0R), 36326176259595235L);
                    if (((C8I6) C273418w.A0D(c8gh.A0a)).A00()) {
                        i4 = 9;
                    } else if (!(abstractC191518zvA00 instanceof C184798mc) && !(abstractC191518zvA00 instanceof C185008n0)) {
                        i4 = 2;
                    }
                    c175818ImA012.A02 = i4;
                    C175828In.A00(c175818ImA012, c8gh);
                    return;
                }
                if (i2 == 0) {
                    z = ((C8JL) c8gh.A0r.getValue()).A01;
                    if (i != 2 || C24750yX.areEqual(((C40531pn) C8GH.A02(c8gh)).A0C, "Incoming call view declined by user quick replying")) {
                        if (((C40531pn) C8GH.A02(c8gh)).A0T) {
                            C8GH.A05(c8gh);
                        } else {
                            C175818Im c175818ImA013 = C8GH.A01(c8gh);
                            c175818ImA013.A02 = 4;
                            c175818ImA013.A0C = c8gh.A02;
                            c175818ImA013.A0I = false;
                            C175828In.A00(c175818ImA013, c8gh);
                            if (((C40531pn) C8GH.A02(c8gh)).A01 != 22 && C8r3.A0S(c8gh) && !((C8G2) C8r3.A0N(c8gh)).A0R) {
                                C8G2.A05((C8G2) C8r3.A0N(c8gh), 2000L);
                            }
                        }
                    } else if (C8r3.A0S(c8gh)) {
                        if (((C40531pn) C8GH.A02(c8gh)).A01 == 4 && (AbstractC189448wA.A00(C8r3.A0M(c8gh)) instanceof C197679Ty) && C18N.A1X(AbstractC93744aC.A0L(c8gh.A0R), 36326176259726309L)) {
                            C175818Im c175818ImA014 = C8GH.A01(c8gh);
                            c175818ImA014.A02 = 12;
                            c175818ImA014.A0C = c8gh.A02;
                            c175818ImA014.A0I = true;
                            C175828In.A00(c175818ImA014, c8gh);
                        } else {
                            C8G2 c8g2 = (C8G2) C8r3.A0N(c8gh);
                            C8G2.A02(c8g2);
                            C8G2.A03(c8g2);
                        }
                    }
                } else {
                    if (i2 == 3 || i2 == 4 || (i2 == 1 && ((C40531pn) C8GH.A02(c8gh)).A0S)) {
                        if (((C8I6) C273418w.A0D(c8gh.A0a)).A00()) {
                            c175818ImA01 = C8GH.A01(c8gh);
                            c175818ImA01.A02 = 9;
                        }
                        C8GH.A05(c8gh);
                    } else {
                        c175818ImA01 = C8GH.A01(c8gh);
                        c175818ImA01.A02 = 1;
                    }
                    C175828In.A00(c175818ImA01, c8gh);
                }
                if (z) {
                    C8JL c8jl = (C8JL) c8gh.A0r.getValue();
                    FbUserSession fbUserSession3 = c8gh.A06;
                    C24750yX.A0G(fbUserSession3, 0);
                    if (c8jl.A01) {
                        return;
                    }
                    c8jl.A01 = true;
                    if (c8jl.A02) {
                        C1GO c1go = (C1GO) C273418w.A0D(c8jl.A03);
                        C1BN.A09();
                        C1GO.A03(c1go);
                    }
                    C49W c49w = (C49W) C1C7.A05(fbUserSession3, 65713);
                    Activity activity = c8jl.A00;
                    if (!((C40531pn) c49w).A0I || activity == null) {
                        return;
                    }
                    ((C1GO) C273418w.A0D(c8jl.A03)).A0H(activity);
                    return;
                }
                return;
            case 17:
                C8JK.A01(C1BN.A03(), (C8JK) c191408zd.A00);
                return;
            default:
                return;
        }
    }

    public void A05(long j) {
        if ((this instanceof C191408zd) && 16 - ((C191408zd) this).f605$t == 0) {
            if (j == 0) {
                C176998Qn.A00(C0R9.A02);
            } else {
                C176998Qn.A01(C0R9.A02, String.valueOf(j));
            }
        }
    }

    public void A06(Integer num, Integer num2) {
        Integer num3;
        if (this instanceof C191408zd) {
            C191408zd c191408zd = (C191408zd) this;
            switch (c191408zd.f605$t) {
                case 0:
                    C175558Hj c175558Hj = (C175558Hj) c191408zd.A00;
                    if (AbstractC165637oT.A1Y(c175558Hj.A0B) || !c175558Hj.A04()) {
                        return;
                    }
                    C8HY c8hy = (C8HY) C273418w.A0D(c175558Hj.A05);
                    Integer num4 = C0RG.A05;
                    C24750yX.A0G(num4, 0);
                    InterfaceC22260Aig interfaceC22260AigA00 = C8QT.A00(c8hy.A02);
                    if (interfaceC22260AigA00 != null) {
                        interfaceC22260AigA00.CoE(num4);
                        return;
                    }
                    return;
                case 1:
                    FbUserSession fbUserSession = C19p.A07;
                    final C8I4 c8i4 = (C8I4) c191408zd.A00;
                    final FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC93744aC.A0f(c8i4.A01, 65552));
                    final C8I5 c8i5 = C8I5.A05;
                    c8i4.A03(fbUserSessionA06, c8i5);
                    if (C18N.A1X(C1CO.A08(), 36323406006538441L)) {
                        C273418w.A0E(c8i4.A02).execute(new Runnable() { // from class: X.8Fj
                            public static final String __redex_internal_original_name = "EffectListQueryManagerImpl$maybeFetchTouchUpEffect$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C8I4.A01(fbUserSessionA06, c8i4, c8i5);
                            }
                        });
                        return;
                    } else {
                        C8I4.A01(fbUserSessionA06, c8i4, c8i5);
                        return;
                    }
                case 2:
                    C8GI c8gi = (C8GI) c191408zd.A00;
                    boolean zA1Y = AbstractC165637oT.A1Y(c8gi.A0G);
                    C8KV c8kvA05 = C8GI.A05(c8gi);
                    c8kvA05.A0X = zA1Y;
                    c8kvA05.A0N = C8GI.A0I(c8gi);
                    C8KW.A00(c8kvA05, c8gi);
                    QuickPerformanceLogger quickPerformanceLoggerA00 = C174278Bu.A00(c8gi.A0I);
                    quickPerformanceLoggerA00.markerPoint(887568194, "button_updated");
                    quickPerformanceLoggerA00.markerEnd(887568194, (short) 2);
                    return;
                case 3:
                case 4:
                case 9:
                case 11:
                case 12:
                case 13:
                default:
                    return;
                case 5:
                    C8J7.A03((C8J7) c191408zd.A00);
                    return;
                case 6:
                    C78343kV.A03.A05("AvatarInRtcController", "onLocalVideoStateChanged", C18N.A1Z());
                    C8IB.A05((C8IB) c191408zd.A00);
                    return;
                case 7:
                    C175678Hw c175678Hw = (C175678Hw) c191408zd.A00;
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
                case 8:
                    C8JB.A07((C8JB) c191408zd.A00);
                    return;
                case 10:
                    C175248Fx.A02((C175248Fx) c191408zd.A00);
                    return;
                case 14:
                    C176138Kc.A05((C176138Kc) c191408zd.A00);
                    return;
                case 15:
                    C176128Kb c176128Kb = (C176128Kb) c191408zd.A00;
                    C176128Kb.A06(c176128Kb);
                    C176128Kb.A0F(c176128Kb);
                    return;
            }
        }
        if (!(this instanceof C1917191o)) {
            C8CG c8cg = (C8CG) this;
            C24750yX.A0I(num, num2);
            Integer num5 = C0RG.A01;
            if (num == num5 && num2 == C0RG.A0C) {
                return;
            }
            if (num == C0RG.A0C && num2 == num5) {
                return;
            }
            C8BY c8by = c8cg.A01;
            C40531pn c40531pn = c8by.A1W;
            if (c40531pn.A00 != 0) {
                c8by.A1X.D4V(c40531pn.BYq());
                boolean zBYq = c40531pn.BYq();
                C8LM c8lm = c40531pn.A07;
                if (!zBYq) {
                    if (c8lm != null) {
                        C8LM.A00(c8lm, new C191328zV(c8lm, zBYq));
                        return;
                    }
                    return;
                } else {
                    if (c8lm != null) {
                        C8LM.A00(c8lm, new C191328zV(c8lm, zBYq));
                    }
                    InterfaceC186898qn interfaceC186898qn = c8by.A06;
                    if (interfaceC186898qn == null) {
                        throw AnonymousClass001.A0O();
                    }
                    interfaceC186898qn.DGC();
                    return;
                }
            }
            return;
        }
        C1917191o c1917191o = (C1917191o) this;
        switch (c1917191o.f626$t) {
            case 0:
                C91Z c91z = (C91Z) c1917191o.A00;
                C8HU c8huA0O = AbstractC165627oS.A0O(c91z.A08);
                if (c8huA0O.A0C() || c8huA0O.A0D()) {
                    C40531pn c40531pnA0m = AbstractC165637oT.A0m(c91z.A07);
                    if (c40531pnA0m.A0P || !(c40531pnA0m.A09 == C0RG.A0C || c40531pnA0m.BYq())) {
                        c91z.BSS();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                C24750yX.A0I(num, num2);
                C208059uE c208059uE = (C208059uE) c1917191o.A00;
                Long l = c208059uE.A07;
                if (l != null) {
                    long jLongValue = l.longValue();
                    Integer num6 = C0RG.A01;
                    if (num2 == num6 || num2 == (num3 = C0RG.A0C)) {
                        C208059uE.A00(c208059uE);
                        return;
                    }
                    if ((num == num6 || num == num3) && num2 == C0RG.A00) {
                        C273418w.A0G(c208059uE.A05);
                        VideoEffectCommunicationApi videoEffectCommunicationApiA00 = C209919ym.A00();
                        if (videoEffectCommunicationApiA00 != null) {
                            videoEffectCommunicationApiA00.participantModuleInitialize(jLongValue);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((F3F) c1917191o.A00).A0d(null, null);
                return;
            case 3:
            default:
                return;
            case 4:
                C9RT c9rt = (C9RT) c1917191o.A00;
                C9I2 c9i2 = c9rt.A00;
                boolean zA1Y2 = AbstractC165637oT.A1Y(c9rt.A06);
                boolean z = c9i2.A03;
                EnumC174368Cd enumC174368Cd = c9i2.A00;
                BTN btn = c9i2.A01;
                C24750yX.A0G(btn, 3);
                C9I2.A00(enumC174368Cd, btn, c9rt, zA1Y2, z);
                return;
            case 5:
                C176268Kv.A00((C176268Kv) c1917191o.A00);
                return;
            case 6:
                C197389Rl.A03((C197389Rl) c1917191o.A00);
                return;
            case 7:
                C98W.A00((C98W) c1917191o.A00);
                return;
            case 8:
                C8KY.A01((C8KY) c1917191o.A00);
                return;
        }
    }

    public void A07(String str) {
        if ((this instanceof C191408zd) && 16 - ((C191408zd) this).f605$t == 0) {
            if (str.length() == 0) {
                C176998Qn.A00(C0R9.A04);
            } else {
                C176998Qn.A01(C0R9.A04, str);
            }
        }
    }
}
