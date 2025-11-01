package p000X;

import com.facebook.orca.R$dimen.C01882;
import com.facebook.rtc.interfaces.RtcCallStartParams;

/* renamed from: X.8xX */
/* loaded from: classes5.dex */
public abstract class AbstractC190188xX {
    public void A00() {
        if (!(this instanceof C1916691h)) {
            if (this instanceof C9RE) {
                C9RE c9re = (C9RE) this;
                if (2 - c9re.f690$t == 0) {
                    C197389Rl.A03((C197389Rl) c9re.A00);
                    return;
                }
                return;
            }
            return;
        }
        C1916691h c1916691h = (C1916691h) this;
        if (c1916691h.f624$t == 0) {
            C8GI c8gi = (C8GI) c1916691h.A00;
            C8KV c8kvA06 = C8GI.A06(c8gi);
            c8kvA06.A0A = C8GI.A04(c8gi);
            c8kvA06.A09 = c8gi.A06.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190022);
            c8gi.A0a(new C8KW(c8kvA06));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01() {
        int i;
        InterfaceC21880Abz interfaceC21880AbzA01;
        C176168Kf c176168Kf;
        if (!(this instanceof C1916691h)) {
            C9RE c9re = (C9RE) this;
            switch (c9re.f690$t) {
                case 1:
                    C176248Ks c176248Ks = (C176248Ks) c9re.A00;
                    boolean zA1W = C18O.A1W(AbstractC165617oR.A0N(c176248Ks.A05).A07, C0RG.A00);
                    if (c176248Ks.A0Q != zA1W) {
                        c176248Ks.A0Q = zA1W;
                        C176248Ks.A03(c176248Ks);
                        return;
                    }
                    return;
                case 2:
                    C197389Rl c197389Rl = (C197389Rl) c9re.A00;
                    if (AbstractC165617oR.A0N(c197389Rl.A05).A07 != C0RG.A00) {
                        c197389Rl.A0l = false;
                    }
                    C197389Rl.A03(c197389Rl);
                    return;
                default:
                    return;
            }
        }
        C1916691h c1916691h = (C1916691h) this;
        switch (c1916691h.f624$t) {
            case 0:
                C8GI c8gi = (C8GI) c1916691h.A00;
                if (C8GI.A08(c8gi).A07 == C0RG.A01) {
                    C8GI.A0B(c8gi);
                }
                C8KV c8kvA06 = C8GI.A06(c8gi);
                Integer num = C8GI.A08(c8gi).A07;
                c8kvA06.A0H = num;
                if (num == null) {
                    C2N6.A07(num, "controlsState");
                    throw C0RU.createAndThrow();
                }
                C8KV.A00(c8kvA06, "controlsState");
                c8kvA06.A0N = C8GI.A0I(c8gi);
                c8kvA06.A0Y = C8GI.A0K(c8gi);
                c8kvA06.A0Z = C8GI.A0J(c8gi);
                interfaceC21880AbzA01 = new C8KW(c8kvA06);
                c176168Kf = c8gi;
                break;
            case 1:
                C8HP c8hp = (C8HP) c1916691h.A00;
                C8KG c8kgA00 = C8HP.A00(c8hp);
                if (((C8GR) AbstractC165627oS.A0d(c8hp.A04)).A02 != 2) {
                    C0M4 c0m4 = c8hp.A03.A00;
                    boolean z = ((C8J7) c0m4.get()).A07 == C0RG.A01 || ((C8J7) c0m4.get()).A07 == C0RG.A0N;
                    c8kgA00.A03 = z;
                    interfaceC21880AbzA01 = new C8KH(c8kgA00);
                    c176168Kf = c8hp;
                    break;
                }
                break;
            case 2:
                C176178Kg.A01((C176178Kg) c1916691h.A00);
                return;
            case 3:
            case 7:
            default:
                return;
            case 4:
                C176168Kf c176168Kf2 = (C176168Kf) c1916691h.A00;
                if (C176168Kf.A02(c176168Kf2).A07 != C0RG.A00 || AbstractC165627oS.A0h(c176168Kf2.A06).A02 != C8JC.A08) {
                    i = 0;
                } else if (C176168Kf.A00(c176168Kf2).A03 != 0) {
                    return;
                } else {
                    i = 3;
                }
                interfaceC21880AbzA01 = C176168Kf.A01(c176168Kf2, null, Integer.valueOf(i));
                c176168Kf = c176168Kf2;
                break;
            case 5:
                C176158Ke c176158Ke = (C176158Ke) c1916691h.A00;
                if (AbstractC165617oR.A0N(c176158Ke.A07).A07 != C0RG.A00) {
                    c176158Ke.A02 = false;
                }
                C176158Ke.A02(c176158Ke);
                return;
            case 6:
                C175278Gb.A00((C175278Gb) c1916691h.A00);
                return;
            case 8:
                C176128Kb c176128Kb = (C176128Kb) c1916691h.A00;
                C176128Kb.A0H(c176128Kb);
                C176128Kb.A07(c176128Kb);
                return;
        }
        c176168Kf.A0a(interfaceC21880AbzA01);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02() {
        boolean z;
        if (this instanceof C1916691h) {
            C1916691h c1916691h = (C1916691h) this;
            switch (c1916691h.f624$t) {
                case 1:
                    C8HP c8hp = (C8HP) c1916691h.A00;
                    if (AbstractC165617oR.A0N(c8hp.A03).A09) {
                        C8BY c8byA0v = AbstractC165627oS.A0v(c8hp.A05);
                        C8BY.A0Q(c8byA0v, new RunnableC21536AQm(c8byA0v));
                        break;
                    }
                    break;
                case 4:
                    C176168Kf c176168Kf = (C176168Kf) c1916691h.A00;
                    if (!C176168Kf.A02(c176168Kf).A09) {
                        c176168Kf.A0a(C176168Kf.A01(c176168Kf, null, AbstractC165607oQ.A11()));
                        break;
                    } else {
                        C176168Kf.A03(c176168Kf);
                        break;
                    }
                case 7:
                    C8GW c8gw = (C8GW) c1916691h.A00;
                    C8GW.A01(c8gw, c8gw.A02);
                    break;
                case 8:
                    C176128Kb c176128Kb = (C176128Kb) c1916691h.A00;
                    if (!AbstractC165617oR.A0N(c176128Kb.A08).A09) {
                        C176128Kb.A0C(c176128Kb);
                        break;
                    } else if (C8r3.A0S(c176128Kb) && !c176128Kb.A0f.A07) {
                        RtcCallStartParams rtcCallStartParams = ((C40531pn) C176128Kb.A04(c176128Kb)).A08;
                        C98D c98dA03 = C176128Kb.A03(c176128Kb);
                        c98dA03.A08 = null;
                        if (rtcCallStartParams != null) {
                            z = rtcCallStartParams.A0M ? false : true;
                        }
                        c98dA03.A0J = z;
                        C186858qj.A00(c98dA03, c176128Kb);
                        break;
                    }
                    break;
            }
        }
    }

    public void A03() {
        if (this instanceof C9RE) {
            C9RE c9re = (C9RE) this;
            if (4 - c9re.f690$t == 0) {
                C8KZ c8kz = (C8KZ) c9re.A00;
                if (AbstractC165617oR.A0N(c8kz.A03).A0A) {
                    C8KZ.A01(c8kz);
                } else {
                    C8KZ.A04(c8kz, "remote rendering stopped");
                }
            }
        }
    }

    public void A04() {
        if (this instanceof C1916691h) {
            C1916691h c1916691h = (C1916691h) this;
            switch (c1916691h.f624$t) {
                case 0:
                    C8GI c8gi = (C8GI) c1916691h.A00;
                    if (!C8J7.A05(C8GI.A08(c8gi), false)) {
                        C8GI.A0B(c8gi);
                        break;
                    } else {
                        C8GI.A0D(c8gi);
                        break;
                    }
                case 4:
                    C176168Kf.A03((C176168Kf) c1916691h.A00);
                    break;
            }
        }
    }

    public void A05() {
        if (this instanceof C1916691h) {
            C1916691h c1916691h = (C1916691h) this;
            switch (c1916691h.f624$t) {
                case 0:
                    C8GI c8gi = (C8GI) c1916691h.A00;
                    C8KW.A00(C8GI.A06(c8gi), c8gi);
                    break;
                case 2:
                    C176178Kg.A01((C176178Kg) c1916691h.A00);
                    break;
                case 4:
                    C176168Kf.A03((C176168Kf) c1916691h.A00);
                    break;
            }
        }
        if (this instanceof C9RE) {
            C9RE c9re = (C9RE) this;
            switch (c9re.f690$t) {
                case 0:
                    C38816IaV.A00((C38816IaV) c9re.A00);
                    break;
                case 1:
                    C176248Ks.A03((C176248Ks) c9re.A00);
                    break;
                case 3:
                    C176278Kw.A00((C176278Kw) c9re.A00);
                    break;
                case 5:
                    C8KY c8ky = (C8KY) c9re.A00;
                    C207999u3 c207999u3A00 = C8KY.A00(c8ky);
                    c207999u3A00.A01 = AbstractC165617oR.A0N(c8ky.A04).A06;
                    c8ky.A0a(new C21230ADl(c207999u3A00));
                    break;
            }
        }
    }
}
