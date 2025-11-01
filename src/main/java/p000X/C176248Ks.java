package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.coplay.views.CoplayContainerConstraintView;
import com.facebook.messaging.rtc.incall.impl.coplay.views.CoplayPlayerView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.rsys.call.gen.CallModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8Ks */
/* loaded from: classes5.dex */
public final class C176248Ks extends C8r3 {
    public int A00;
    public long A01;
    public Context A02;
    public Handler A03;
    public FbUserSession A04;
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
    public E7W A0G;
    public C4BO A0H;
    public AbstractC190188xX A0I;
    public AbstractC201719hh A0J;
    public Cn4 A0K;
    public InterfaceC21967AdQ A0L;
    public MigColorScheme A0M;
    public Runnable A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;

    public static final C22539AnJ A00(C176248Ks c176248Ks) {
        return (C22539AnJ) C273418w.A0D(c176248Ks.A08);
    }

    private final C208229ub A01() {
        if (!C8r3.A0T(this)) {
            return new C208229ub();
        }
        C21231ADm c21231ADm = (C21231ADm) C8r3.A0O(this);
        C208229ub c208229ub = new C208229ub();
        c208229ub.A08 = AnonymousClass001.A0x();
        C2N6.A06(c21231ADm);
        c208229ub.A06 = c21231ADm.A06;
        c208229ub.A04 = c21231ADm.A04;
        c208229ub.A09 = c21231ADm.A09;
        c208229ub.A0A = c21231ADm.A0A;
        c208229ub.A0B = c21231ADm.A0B;
        c208229ub.A0C = c21231ADm.A0C;
        c208229ub.A0D = c21231ADm.A0D;
        c208229ub.A0E = c21231ADm.A0E;
        c208229ub.A0F = c21231ADm.A0F;
        c208229ub.A0G = c21231ADm.A0G;
        c208229ub.A05 = c21231ADm.A05;
        c208229ub.A07 = c21231ADm.A07;
        c208229ub.A00 = c21231ADm.A00;
        c208229ub.A01 = c21231ADm.A01;
        c208229ub.A02 = c21231ADm.A02;
        c208229ub.A0H = c21231ADm.A0H;
        c208229ub.A03 = c21231ADm.A03;
        c208229ub.A08 = C18N.A0y(c21231ADm.A08);
        return c208229ub;
    }

    public static final C8QA A02(C176248Ks c176248Ks) {
        return AbstractC165627oS.A0g(c176248Ks.A0B);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C176248Ks c176248Ks) {
        boolean z;
        C21314AGu c21314AGu;
        C21314AGu c21314AGu2;
        List list;
        Integer num = AbstractC165627oS.A0g(c176248Ks.A0B).A03;
        Integer num2 = C0RG.A00;
        int size = 0;
        boolean z2 = num == num2 ? false : c176248Ks.A0Q;
        if (!AbstractC165627oS.A0g(c176248Ks.A0B).A08 || AbstractC165627oS.A0g(c176248Ks.A0B).A03 == num2) {
            z = false;
        } else {
            z = true;
            if (AbstractC165627oS.A0g(c176248Ks.A0B).A05) {
            }
        }
        if (c176248Ks.A0V != z && z && ((C8IE) C273418w.A0D(c176248Ks.A09)).A01()) {
            Handler handler = c176248Ks.A03;
            Runnable runnable = c176248Ks.A0N;
            handler.removeCallbacks(runnable);
            c176248Ks.A0S = true;
            handler.postDelayed(runnable, c176248Ks.A01);
        }
        c176248Ks.A0V = z;
        C208229ub c208229ubA01 = c176248Ks.A01();
        c208229ubA01.A05 = AbstractC165627oS.A0g(c176248Ks.A0B).A01;
        c208229ubA01.A0G = c176248Ks.A0R;
        c208229ubA01.A09 = c176248Ks.A0P;
        c208229ubA01.A0A = z2;
        c208229ubA01.A0E = AbstractC165627oS.A0g(c176248Ks.A0B).A05;
        c208229ubA01.A0F = AbstractC165627oS.A0g(c176248Ks.A0B).A03 == num2;
        c208229ubA01.A0D = c176248Ks.A0S;
        c208229ubA01.A02 = c176248Ks.A00;
        C21312AGs c21312AGs = AbstractC165627oS.A0g(c176248Ks.A0B).A02;
        if (c21312AGs != null && (c21314AGu2 = c21312AGs.matchState) != null && (list = c21314AGu2.participants) != null) {
            size = list.size();
        }
        c208229ubA01.A00 = size;
        Rect rect = AbstractC165617oR.A0N(c176248Ks.A05).A06;
        c208229ubA01.A03 = rect;
        C2N6.A07(rect, "windowInsetsPadding");
        if (!c208229ubA01.A08.contains("windowInsetsPadding")) {
            HashSet hashSetA0y = C18N.A0y(c208229ubA01.A08);
            c208229ubA01.A08 = hashSetA0y;
            hashSetA0y.add("windowInsetsPadding");
        }
        c208229ubA01.A01 = ((C8GR) AbstractC165627oS.A0d(c176248Ks.A06)).A02;
        if (AbstractC165627oS.A0g(c176248Ks.A0B).A07) {
            num2 = C0RG.A01;
        }
        c208229ubA01.A06 = num2;
        c208229ubA01.A04 = AbstractC165627oS.A0g(c176248Ks.A0B).A00;
        C21312AGs c21312AGs2 = AbstractC165627oS.A0g(c176248Ks.A0B).A02;
        c208229ubA01.A07 = (c21312AGs2 == null || (c21314AGu = c21312AGs2.matchState) == null) ? null : c21314AGu.participants;
        c208229ubA01.A0B = ((C8IH) C273418w.A0D(c176248Ks.A0D)).A02();
        c208229ubA01.A0C = ((C8IH) C273418w.A0D(c176248Ks.A0D)).A01();
        c208229ubA01.A0H = c176248Ks.A0U;
        c176248Ks.A0a(new C21231ADm(c208229ubA01));
    }

    public void A0b() {
        String strA0m;
        C194669Gg c194669GgA0w;
        C194739Gn c194739Gn = AbstractC165627oS.A0g(this.A0B).A01;
        if (c194739Gn == null || (strA0m = c194739Gn.A0m()) == null) {
            return;
        }
        AbstractC165627oS.A0g(this.A0B).A07 = true;
        A03(this);
        try {
            C194739Gn c194739Gn2 = AbstractC165627oS.A0g(this.A0B).A01;
            if (c194739Gn2 == null || (c194669GgA0w = c194739Gn2.A0w()) == null) {
                return;
            }
            ((C22709Aq9) C273418w.A0D(this.A0A)).A02(c194669GgA0w.A0w(), new C21176ABg(this, strA0m));
        } catch (NumberFormatException e) {
            C78343kV.A03.A02("CoplayContainerPresenter", "Match ID is not of type long", e, new Object[0]);
            AbstractC165627oS.A0g(this.A0B).A07 = false;
            A03(this);
        }
    }

    public void A0c(String str) {
        C21314AGu c21314AGu;
        C21314AGu c21314AGu2;
        String strA0m;
        CallModel callModelA00;
        if (str != null) {
            C27792D4l c27792D4lA02 = A00(this).A02(CO6.A0A, this.A04);
            c27792D4lA02.A05 = new Throwable(str);
            c27792D4lA02.A01();
        }
        if (C8r3.A0S(this)) {
            CoplayPlayerView coplayPlayerView = ((CoplayContainerConstraintView) ((InterfaceC30182EBy) C8r3.A0N(this))).A04;
            if (coplayPlayerView != null) {
                coplayPlayerView.A08 = true;
            }
        } else {
            this.A0T = true;
        }
        C194739Gn c194739Gn = AbstractC165627oS.A0g(this.A0B).A01;
        String strA0m2 = c194739Gn != null ? c194739Gn.A0m() : null;
        Long lA0c = strA0m2 != null ? C18O.A0c(strA0m2) : null;
        if (lA0c != null) {
            try {
                C8IF c8if = (C8IF) C273418w.A0D(this.A0C);
                EnumC198529Zj enumC198529Zj = EnumC198529Zj.ENDED;
                BOE boe = AbstractC165627oS.A0g(this.A0B).A00;
                Long lA0c2 = (boe == null || (strA0m = boe.A0m()) == null) ? null : C18O.A0c(strA0m);
                C21312AGs c21312AGs = AbstractC165627oS.A0g(this.A0B).A02;
                Long l = (c21312AGs == null || (c21314AGu2 = c21312AGs.matchState) == null) ? null : c21314AGu2.creatorId;
                C21312AGs c21312AGs2 = AbstractC165627oS.A0g(this.A0B).A02;
                c8if.A01(enumC198529Zj, (c21312AGs2 == null || (c21314AGu = c21312AGs2.matchState) == null) ? null : c21314AGu.matchStatus, lA0c, lA0c2, l);
            } catch (NumberFormatException e) {
                C78343kV.A03.A01("CoplayContainerPresenter", "Match ID is not a number", e, new Object[0]);
            }
        }
        C208229ub c208229ubA01 = A01();
        c208229ubA01.A05 = null;
        A0a(new C21231ADm(c208229ubA01));
        AbstractC165627oS.A0g(this.A0B).A00 = null;
        C8QA c8qaA0g = AbstractC165627oS.A0g(this.A0B);
        c8qaA0g.A05 = false;
        Iterator it = c8qaA0g.A0E.iterator();
        while (it.hasNext()) {
            ((AbstractC201719hh) it.next()).A00();
        }
        if (!AbstractC165627oS.A0g(this.A0B).A0A() && (callModelA00 = AbstractC186988qx.A00(this.A0F.A00)) != null && callModelA00.inCallState == 7) {
            AbstractC165627oS.A0g(this.A0B).A07(C0RG.A00);
        } else {
            AbstractC165627oS.A0g(this.A0B).A02();
            AbstractC165627oS.A0g(this.A0B).A08(false);
        }
    }

    @NeverInline
    public void A0d(boolean z) {
        ((C8IH) C273418w.A0D(this.A0D)).A00(z);
    }
}
