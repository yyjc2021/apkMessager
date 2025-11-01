package p000X;

import android.view.View;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.viewer.seensheet.MontageViewerSeenFacePileView;
import com.facebook.messaging.montage.viewer.seensheet.MontageViewerSeenHeadsView;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class EHU {
    public ViewStub A00;
    public C30300EHf A01;
    public EHW A02;
    public ImmutableList A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final EGJ A0E;
    public final EHT A0F;
    public final HN9 A0G;
    public final FbUserSession A0H;
    public final C2Pl A0I;

    public EHU(FbUserSession fbUserSession, EGJ egj, EHT eht) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0H = fbUserSession;
        this.A0E = egj;
        this.A0F = eht;
        this.A0D = C273318u.A00(147833);
        this.A07 = C273318u.A00(247);
        this.A08 = C273318u.A00(248);
        this.A06 = C273318u.A00(147883);
        this.A09 = C273318u.A00(164224);
        this.A05 = C273318u.A00(164223);
        this.A0A = C273318u.A00(249);
        this.A0C = C273318u.A00(164226);
        this.A04 = C273318u.A00(164222);
        this.A0B = C273318u.A00(164225);
        this.A03 = C18N.A0c();
        this.A0I = (C2Pl) C272118f.A01(98439);
        this.A0G = new EHV(this);
        EHW ehw = new EHW();
        this.A02 = ehw;
        HN9 hn9 = this.A0G;
        synchronized (ehw) {
            C24750yX.A0G(hn9, 0);
            ehw.A01.add(hn9);
        }
    }

    public static final void A00(EHU ehu, AbstractC30302EHh abstractC30302EHh) {
        View view;
        View.OnClickListener viewOnClickListenerC34508Gag;
        Object obj;
        int i;
        if (abstractC30302EHh instanceof C30306EHl) {
            ViewOnClickListenerC34510Gai viewOnClickListenerC34510Gai = new ViewOnClickListenerC34510Gai(ehu.A0E, 71);
            View view2 = abstractC30302EHh.A00;
            if (view2 != null) {
                view2.setOnClickListener(viewOnClickListenerC34510Gai);
                return;
            }
            return;
        }
        if (abstractC30302EHh instanceof C30308EHn) {
            ((C30308EHn) abstractC30302EHh).A0A(ehu.A0E.A1w);
            return;
        }
        if (abstractC30302EHh instanceof C30307EHm) {
            obj = ehu.A0E.A1y;
            C24750yX.A0C(obj);
            view = abstractC30302EHh.A00;
            if (view == null) {
                return;
            } else {
                i = 97;
            }
        } else {
            if (!(abstractC30302EHh instanceof C30309EHo)) {
                if (!(abstractC30302EHh instanceof C30310EHp)) {
                    if (abstractC30302EHh instanceof C30303EHi) {
                        ((C30303EHi) abstractC30302EHh).A00 = new EIN(ehu.A0E);
                        return;
                    } else {
                        if (abstractC30302EHh instanceof C30311EHq) {
                            EHM ehm = ehu.A0E.A1x;
                            C24750yX.A0C(ehm);
                            ((C30311EHq) abstractC30302EHh).A00 = ehm;
                            return;
                        }
                        return;
                    }
                }
                EGJ egj = ehu.A0E;
                EHQ ehq = egj.A1v;
                View view3 = abstractC30302EHh.A00;
                if (view3 != null && (view3 instanceof MontageViewerSeenFacePileView)) {
                    view3.setOnClickListener(new ViewOnClickListenerC34508Gag(abstractC30302EHh, ehq, 42));
                }
                EHP ehp = egj.A1u;
                view = abstractC30302EHh.A00;
                if (view == null || !(view instanceof MontageViewerSeenHeadsView)) {
                    return;
                }
                viewOnClickListenerC34508Gag = new ViewOnClickListenerC34508Gag(abstractC30302EHh, ehp, 43);
                view.setOnClickListener(viewOnClickListenerC34508Gag);
            }
            obj = ehu.A0E.A1z;
            C24750yX.A0C(obj);
            view = abstractC30302EHh.A00;
            if (view == null) {
                return;
            } else {
                i = 96;
            }
        }
        viewOnClickListenerC34508Gag = new ViewOnClickListenerC34510Gai(obj, i);
        view.setOnClickListener(viewOnClickListenerC34508Gag);
    }

    public final void A01() {
        C02M.A05("MontageViewerPageController.bindMontageViewerViewControllers", 1281787779);
        try {
            EGJ egj = this.A0E;
            EH0 eh0A1Z = egj.A1Z();
            MontageBucket montageBucket = egj.A0S;
            if (montageBucket != null && eh0A1Z != null) {
                C4GG c4ggA0e = C18N.A0e(this.A03);
                while (c4ggA0e.hasNext()) {
                    AbstractC30302EHh abstractC30302EHh = (AbstractC30302EHh) c4ggA0e.next();
                    C24750yX.A0F(abstractC30302EHh);
                    if (abstractC30302EHh instanceof C30311EHq) {
                        C30311EHq c30311EHq = (C30311EHq) abstractC30302EHh;
                        EnumC143056mU enumC143056mU = egj.A0b;
                        if (enumC143056mU == null) {
                            C18960nH.A0E(AbstractC22351AkC.A00(365), "launchSource is null");
                        } else {
                            c30311EHq.A01 = enumC143056mU;
                        }
                    }
                    abstractC30302EHh.A06(montageBucket, eh0A1Z);
                    A00(this, abstractC30302EHh);
                }
            }
            C02M.A00(-1033141700);
        } catch (Throwable th) {
            C02M.A00(-2093995142);
            throw th;
        }
    }

    public final void A02() {
        C02M.A05("MontageViewerPageController.onPlaybackStoppedMontageViewerViewControllers", 630529152);
        try {
            C4GG c4ggA0e = C18N.A0e(this.A03);
            while (c4ggA0e.hasNext()) {
                c4ggA0e.next();
            }
            C02M.A00(-76065401);
        } catch (Throwable th) {
            C02M.A00(-1490637860);
            throw th;
        }
    }

    public final void A03(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C02M.A05("MontageViewerPageController.onPlaybackStartedMontageViewerViewControllers", 374832018);
        try {
            C4GG c4ggA0e = C18N.A0e(this.A03);
            while (c4ggA0e.hasNext()) {
                AbstractC30302EHh abstractC30302EHh = (AbstractC30302EHh) c4ggA0e.next();
                if (abstractC30302EHh instanceof C30304EHj) {
                    C30304EHj c30304EHj = (C30304EHj) abstractC30302EHh;
                    if (C18N.A1V(C1DO.A0A, AbstractC165617oR.A0Q(c30304EHj.A07), 72341328167508750L)) {
                        if (c30304EHj.A09()) {
                            C30304EHj.A00(fbUserSession, c30304EHj.A01, c30304EHj);
                        } else {
                            LithoView lithoView = (LithoView) ((AbstractC30302EHh) c30304EHj).A00;
                            if (lithoView != null) {
                                lithoView.A10(null);
                            }
                        }
                    }
                }
            }
            C02M.A00(389892662);
        } catch (Throwable th) {
            C02M.A00(813177754);
            throw th;
        }
    }

    @NeverInline
    public final void A04(String str) {
        C24750yX.A0G(str, 0);
        EHW ehw = this.A02;
        C24750yX.A0F(ehw);
        C24750yX.A0F(ehw);
        EHX ehxA01 = ehw.A01();
        ehxA01.A01 = str;
        EHW.A00(ehxA01, ehw);
    }

    public final void A05(boolean z) {
        EHW ehw = this.A02;
        if (ehw == null) {
            C24750yX.A0F(ehw);
        }
        if (ehw.A02().A08 != z) {
            EHX ehxA01 = ehw.A01();
            ehxA01.A08 = z;
            EHW.A00(ehxA01, ehw);
        }
    }

    public final void A06(boolean z) {
        EHW ehw = this.A02;
        if (ehw == null) {
            C24750yX.A0F(ehw);
        }
        if (ehw.A02().A0C != z) {
            EHX ehxA01 = ehw.A01();
            ehxA01.A0C = z;
            EHW.A00(ehxA01, ehw);
        }
    }
}
