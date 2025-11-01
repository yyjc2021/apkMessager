package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.accessibility.AccessibilityManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.rsys.call.gen.CallModel;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8J7 */
/* loaded from: classes5.dex */
public final class C8J7 implements C4H3 {
    public int A00;
    public int A01;
    public int A02;
    public Rect A03;
    public Rect A04;
    public Rect A05;
    public Rect A06;
    public Integer A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public Rect A0D;
    public final Context A0E;
    public final AccessibilityManager.TouchExplorationStateChangeListener A0F;
    public final AccessibilityManager A0G;
    public final FbUserSession A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final Set A0S;
    public final C0K4 A0T;
    public final InterfaceC21961AdK A0U;
    public final C4JB A0V;
    public final C188478uY A0W;
    public final AbstractC191298zS A0X;
    public final C4I1 A0Y;

    public C8J7(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0H = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0E = contextA00;
        this.A0I = AbstractC29061Hl.A02(fbUserSession, 66419);
        this.A0K = AbstractC29061Hl.A02(fbUserSession, 65715);
        this.A0J = AbstractC29061Hl.A02(fbUserSession, 67464);
        this.A0O = AbstractC29061Hl.A02(fbUserSession, 68132);
        this.A0R = AbstractC29061Hl.A02(fbUserSession, 68146);
        this.A0Q = AbstractC29061Hl.A02(fbUserSession, 65971);
        this.A0P = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A0N = AbstractC29061Hl.A02(fbUserSession, 66478);
        this.A0M = C273318u.A00(66848);
        this.A0L = AbstractC29061Hl.A02(fbUserSession, 66075);
        this.A0T = AnonymousClass016.A01(new C186548qD(this, 16));
        this.A0G = (AccessibilityManager) contextA00.getSystemService("accessibility");
        this.A0S = new CopyOnWriteArraySet();
        this.A03 = new Rect();
        this.A0D = new Rect();
        this.A06 = new Rect();
        this.A04 = new Rect();
        this.A07 = C0RG.A00;
        this.A0B = true;
        this.A0F = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: X.8J8
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                C8J7.A00(this.A00);
            }
        };
        this.A0W = new C188478uY(this, 7);
        C191368zZ c191368zZ = new C191368zZ(this, 3);
        this.A0Y = c191368zZ;
        this.A0X = new C191408zd(this, 5);
        this.A0V = new C188508ub(this, 4);
        this.A0U = new InterfaceC21961AdK() { // from class: X.8J9
            @Override // p000X.InterfaceC21961AdK
            public final void CD7() {
                Integer num;
                C8J7 c8j7 = this.A00;
                if (((AbstractC191428zf) c8j7.A0N.A00.get()).A00) {
                    num = C0RG.A01;
                } else if (c8j7.A07 != C0RG.A01) {
                    return;
                } else {
                    num = C0RG.A00;
                }
                c8j7.A0A(num);
            }
        };
        this.A05 = new Rect();
        ((C8BY) this.A0I.A00.get()).A0i(c191368zZ, null);
    }

    public static final void A00(C8J7 c8j7) {
        boolean zA00 = AbstractC879047q.A00(c8j7.A0E);
        if (c8j7.A0C != zA00) {
            c8j7.A0C = zA00;
            if (zA00 && c8j7.A07 == C0RG.A01) {
                c8j7.A0A(C0RG.A00);
            }
        }
    }

    public static final void A01(C8J7 c8j7) {
        ((C40561pr) c8j7.A0P.A00.get()).A04(EnumC175668Hv.A02);
    }

    public static final void A02(C8J7 c8j7) {
        Rect rect = c8j7.A03;
        Rect rect2 = c8j7.A0D;
        Rect rect3 = c8j7.A06;
        Rect rect4 = new Rect(rect);
        rect4.left += rect2.left + rect3.left;
        rect4.right += rect2.right + rect3.right;
        rect4.top += rect2.top + rect3.top;
        rect4.bottom += rect2.bottom + rect3.bottom;
        c8j7.A04 = rect4;
    }

    public static final void A03(C8J7 c8j7) {
        C1q9 c1q9;
        C80023nd c80023ndA01;
        boolean z = ((C40531pn) c8j7.A0K.A00.get()).BZS() && ((c1q9 = (C1q9) c8j7.A0T.getValue()) == null || (c80023ndA01 = c1q9.A01()) == null || !C8JG.A00(c80023ndA01).A00());
        if (c8j7.A09 != z) {
            c8j7.A09 = z;
            C191188zH.A03(AbstractC165627oS.A0l(c8j7.A0Q), "CALL_UI", z ? "SHOW_INCOMING_VIDEO_REQUEST" : "HIDE_INCOMING_VIDEO_REQUEST", null);
            Iterator it = c8j7.A0S.iterator();
            while (it.hasNext()) {
                ((AbstractC190188xX) it.next()).A02();
            }
            A01(c8j7);
        }
    }

    public static final void A04(C8J7 c8j7, boolean z) {
        if (c8j7.A0A != z) {
            c8j7.A0A = z;
            Iterator it = c8j7.A0S.iterator();
            while (it.hasNext()) {
                ((AbstractC190188xX) it.next()).A03();
            }
            A01(c8j7);
        }
    }

    public static final boolean A05(C8J7 c8j7, boolean z) {
        Integer num;
        CallModel callModelA01;
        int i;
        C0M4 c0m4 = c8j7.A0J.A00;
        if (!((C189598wT) c0m4.get()).A03() && C8R2.A0A(C8QN.A01(((C40561pr) c8j7.A0P.A00.get()).A01()), true).size() > 2) {
            return true;
        }
        C1q9 c1q9 = (C1q9) c8j7.A0T.getValue();
        if ((AbstractC185248nT.A00(c1q9 != null ? c1q9.A01() : null) instanceof C8CP) || (num = c8j7.A07) == C0RG.A0C) {
            return true;
        }
        if ((!z || num != C0RG.A0N) && ((callModelA01 = C8QN.A01(((C40561pr) c8j7.A0P.A00.get()).A01())) == null || ((i = callModelA01.inCallState) != 1 && i != 4 && i != 2))) {
            C0M4 c0m42 = c8j7.A0K.A00;
            if (!((C40531pn) c0m42.get()).BZS() && (((((C189598wT) c0m4.get()).A03() && ((C40531pn) c0m42.get()).BVK()) || ((C8HT) c8j7.A0R.A00.get()).A02 || z) && c8j7.A0B)) {
                return true;
            }
        }
        return false;
    }

    public int A06() throws Resources.NotFoundException {
        Context context = this.A0E;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(2132344848);
        this.A0M.A00.get();
        return dimensionPixelSize + context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
    }

    public void A07(int i) {
        if (this.A02 != i) {
            this.A02 = i;
            for (AbstractC190188xX abstractC190188xX : this.A0S) {
                if (abstractC190188xX instanceof C1916691h) {
                    C1916691h c1916691h = (C1916691h) abstractC190188xX;
                    if (1 - c1916691h.f624$t == 0) {
                        C8HP c8hp = (C8HP) c1916691h.A00;
                        C8KG c8kgA00 = C8HP.A00(c8hp);
                        c8kgA00.A00 = AbstractC165617oR.A0N(c8hp.A03).A02;
                        c8hp.A0a(new C8KH(c8kgA00));
                    }
                }
            }
        }
    }

    public void A08(AbstractC190188xX abstractC190188xX) {
        C24750yX.A0G(abstractC190188xX, 0);
        Set set = this.A0S;
        if (set.isEmpty()) {
            AccessibilityManager accessibilityManager = this.A0G;
            if (accessibilityManager != null) {
                accessibilityManager.addTouchExplorationStateChangeListener(this.A0F);
            }
            ((C40531pn) this.A0K.A00.get()).A7U(this.A0X);
            C40601pw c40601pw = (C40601pw) this.A0O.A00.get();
            C4JB c4jb = this.A0V;
            c40601pw.A02(c4jb);
            AbstractC191428zf abstractC191428zf = (AbstractC191428zf) this.A0N.A00.get();
            InterfaceC21961AdK interfaceC21961AdK = this.A0U;
            C24750yX.A0G(interfaceC21961AdK, 0);
            abstractC191428zf.A01.add(interfaceC21961AdK);
            interfaceC21961AdK.CD7();
            A03(this);
            A00(this);
            c4jb.CK3();
            ((C40561pr) this.A0P.A00.get()).A03(this.A0W, C18170lm.A00);
        }
        set.add(abstractC190188xX);
    }

    public void A09(AbstractC190188xX abstractC190188xX) {
        C24750yX.A0G(abstractC190188xX, 0);
        Set set = this.A0S;
        set.remove(abstractC190188xX);
        if (set.isEmpty()) {
            AccessibilityManager accessibilityManager = this.A0G;
            if (accessibilityManager != null) {
                accessibilityManager.removeTouchExplorationStateChangeListener(this.A0F);
            }
            ((C40531pn) this.A0K.A00.get()).CpX(this.A0X);
            ((C40601pw) this.A0O.A00.get()).A03(this.A0V);
            AbstractC191428zf abstractC191428zf = (AbstractC191428zf) this.A0N.A00.get();
            InterfaceC21961AdK interfaceC21961AdK = this.A0U;
            C24750yX.A0G(interfaceC21961AdK, 0);
            abstractC191428zf.A01.remove(interfaceC21961AdK);
            ((C40561pr) this.A0P.A00.get()).A02(this.A0W);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0A(Integer num) {
        boolean z;
        boolean z2;
        C80023nd c80023ndA01;
        C80023nd c80023ndA012;
        C1q9 c1q9;
        C80023nd c80023ndA013;
        C24750yX.A0G(num, 0);
        if (num != this.A07) {
            List listA09 = C8R2.A09(C8QN.A01(((C40561pr) this.A0P.A00.get()).A01()));
            C0M4 c0m4 = this.A0K.A00;
            if (((C40531pn) c0m4.get()).A0V && !((C40531pn) c0m4.get()).A0U && ((C40531pn) c0m4.get()).BYq()) {
                z = true;
                if (listA09.size() != 1) {
                }
            } else {
                z = false;
            }
            if (listA09.size() == 1) {
                C0K4 c0k4 = this.A0T;
                C1q9 c1q92 = (C1q9) c0k4.getValue();
                z2 = c1q92 != null && (c80023ndA012 = c1q92.A01()) != null && C8JG.A02(c80023ndA012, (String) AbstractC12100Xa.A0U(listA09)) && ((c1q9 = (C1q9) c0k4.getValue()) == null || (c80023ndA013 = c1q9.A01()) == null || !C8JG.A01(c80023ndA013, (String) AbstractC12100Xa.A0U(listA09)));
            }
            C0M4 c0m42 = this.A0O.A00;
            if (!((C40601pw) c0m42.get()).A05()) {
                C273418w.A0G(this.A0M);
                C1q9 c1q93 = (C1q9) this.A0T.getValue();
                if ((c1q93 == null || (c80023ndA01 = c1q93.A01()) == null || !(AbstractC185248nT.A00(c80023ndA01) instanceof C8CP)) && !AbstractC165617oR.A0O(this.A0R).A02 && ((!((C40531pn) c0m4.get()).A0V || z || z2) && num == C0RG.A01)) {
                    return;
                }
            } else if (num != C0RG.A01) {
                return;
            }
            if (this.A0C && num == C0RG.A01 && !((C40601pw) c0m42.get()).A05()) {
                num = C0RG.A00;
            }
            this.A07 = num;
            Iterator it = this.A0S.iterator();
            while (it.hasNext()) {
                ((AbstractC190188xX) it.next()).A01();
            }
            A01(this);
        }
    }

    @Override // p000X.C4H3
    public void AG0() {
        if (C18N.A1X(C1CO.A08(), 36323887042810696L)) {
            AbstractC165627oS.A0v(this.A0I).A0h(this.A0Y);
            AccessibilityManager accessibilityManager = this.A0G;
            if (accessibilityManager != null) {
                accessibilityManager.removeTouchExplorationStateChangeListener(this.A0F);
            }
            ((C40531pn) C273418w.A0D(this.A0K)).CpX(this.A0X);
            AbstractC165617oR.A0P(this.A0O).A03(this.A0V);
            AbstractC191428zf abstractC191428zf = (AbstractC191428zf) C273418w.A0D(this.A0N);
            InterfaceC21961AdK interfaceC21961AdK = this.A0U;
            C24750yX.A0G(interfaceC21961AdK, 0);
            abstractC191428zf.A01.remove(interfaceC21961AdK);
            AbstractC165617oR.A0M(this.A0P).A02(this.A0W);
        }
    }
}
