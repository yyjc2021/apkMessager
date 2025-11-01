package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;

/* renamed from: X.AVa */
/* loaded from: classes5.dex */
public final class RunnableC21654AVa implements Runnable {
    public static final String __redex_internal_original_name = "CoplayDrawerPluginPresenter$sendGameStartedRequests$1$onSuccess$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C0M4 A01;
    public final /* synthetic */ C0M4 A02;
    public final /* synthetic */ C0M4 A03;
    public final /* synthetic */ C0M4 A04;
    public final /* synthetic */ C194669Gg A05;
    public final /* synthetic */ C194739Gn A06;
    public final /* synthetic */ C197359Ri A07;

    public RunnableC21654AVa(FbUserSession fbUserSession, C0M4 c0m4, C0M4 c0m42, C0M4 c0m43, C0M4 c0m44, C194669Gg c194669Gg, C194739Gn c194739Gn, C197359Ri c197359Ri) {
        this.A01 = c0m4;
        this.A02 = c0m42;
        this.A07 = c197359Ri;
        this.A00 = fbUserSession;
        this.A06 = c194739Gn;
        this.A03 = c0m43;
        this.A04 = c0m44;
        this.A05 = c194669Gg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BOE boeA0w;
        String strA0m;
        ((InterfaceC22289Aj9) this.A01.get()).CrE();
        ((C8II) this.A02.get()).A0J.clear();
        C197359Ri c197359Ri = this.A07;
        FbUserSession fbUserSession = this.A00;
        C197359Ri.A00(fbUserSession, c197359Ri);
        C194739Gn c194739Gn = this.A06;
        String strA0m2 = null;
        lA0c = null;
        Long lA0c = null;
        strA0m2 = null;
        if (c194739Gn.A0m() == null || c194739Gn.A0w() == null) {
            Iterator it = ((C8QA) this.A03.get()).A0E.iterator();
            while (it.hasNext()) {
                ((AbstractC201719hh) it.next()).A01();
            }
            C78343kV.A03.A09("CoplayDrawerPluginPresenter", "Match ID is NULL. Not start the game.", new Object[0]);
            C27792D4l c27792D4lA02 = ((C22539AnJ) C273418w.A0D(c197359Ri.A03)).A02(CO6.A07, fbUserSession);
            C194669Gg c194669GgA0w = c194739Gn.A0w();
            if (c194669GgA0w != null && (boeA0w = c194669GgA0w.A0w()) != null) {
                strA0m2 = boeA0w.A0m();
            }
            c27792D4lA02.A03 = strA0m2;
            c27792D4lA02.A04 = c194739Gn.A0m();
            c27792D4lA02.A01();
            return;
        }
        C0M4 c0m4 = this.A03;
        C8QA c8qa = (C8QA) c0m4.get();
        C194669Gg c194669GgA0w2 = c194739Gn.A0w();
        c8qa.A00 = c194669GgA0w2 != null ? c194669GgA0w2.A0w() : null;
        ((C8QA) c0m4.get()).A04(c194739Gn, true);
        ((C8QA) c0m4.get()).A08(true);
        try {
            String strA0m3 = c194739Gn.A0m();
            Long lA0c2 = strA0m3 != null ? C18O.A0c(strA0m3) : null;
            C8IF c8if = (C8IF) this.A04.get();
            EnumC198529Zj enumC198529Zj = EnumC198529Zj.STARTED;
            String strA0m4 = this.A05.A0w().A0m();
            Long lA0c3 = strA0m4 != null ? C18O.A0c(strA0m4) : null;
            C194339Ez c194339EzA0x = c194739Gn.A0x();
            if (c194339EzA0x != null && (strA0m = c194339EzA0x.A0m()) != null) {
                lA0c = C18O.A0c(strA0m);
            }
            c8if.A01(enumC198529Zj, EnumC198539Zk.PENDING, lA0c2, lA0c3, lA0c);
        } catch (NumberFormatException e) {
            C78343kV.A03.A02("CoplayDrawerPluginPresenter", "Match ID, game ID or creator ID is not of type long", e, new Object[0]);
        }
    }
}
