package p000X;

import android.content.Context;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.ActiveDrawerContainer;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.sheet.DrawerBehavior;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.google.common.base.Optional;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Stack;
import java.util.concurrent.TimeUnit;

/* renamed from: X.937, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class AnonymousClass937 implements InterfaceC22214Ahr {
    @Override // p000X.InterfaceC22214Ahr
    public void BpJ() {
        if (!(this instanceof C1916791i)) {
            if (this instanceof C9RC) {
                C9RC c9rc = (C9RC) this;
                if (c9rc.f689$t == 0) {
                    C38816IaV.A00((C38816IaV) c9rc.A00);
                    return;
                }
                C21059A0m c21059A0m = (C21059A0m) c9rc.A00;
                DialogInterfaceC37358Hog dialogInterfaceC37358Hog = c21059A0m.A00;
                if (dialogInterfaceC37358Hog != null && dialogInterfaceC37358Hog.isShowing()) {
                    dialogInterfaceC37358Hog.dismiss();
                }
                c21059A0m.A00 = null;
                return;
            }
            return;
        }
        C1916791i c1916791i = (C1916791i) this;
        switch (c1916791i.f625$t) {
            case 1:
                C176048Jr.A02((C176048Jr) c1916791i.A00);
                break;
            case 10:
                C8Ki c8Ki = (C8Ki) c1916791i.A00;
                C8Ki.A04(c8Ki, ((C40561pr) c8Ki.A0E.A00.get()).A01());
                break;
            case 11:
                C8HQ.A02(c1916791i.A00);
                break;
            case 13:
                C8GH c8gh = (C8GH) c1916791i.A00;
                int i = C8GH.A00(c8gh).A03;
                int i2 = C8GH.A00(c8gh).A05;
                boolean z = true;
                if (i != 1 && i != 2 && i2 != 1 && i2 != 2) {
                    z = false;
                }
                if (C8GH.A00(c8gh).A0B && !z) {
                    C175818Im c175818ImA01 = C8GH.A01(c8gh);
                    c175818ImA01.A01 = 0.0f;
                    C175828In.A00(c175818ImA01, c8gh);
                    break;
                }
                break;
            case 14:
                C175378Gn c175378Gn = (C175378Gn) c1916791i.A00;
                int i3 = ((C8GR) ((InterfaceC22289Aj9) AbstractC29061Hl.A04(c175378Gn.A02, c175378Gn.A03, 68165))).A03;
                FbFrameLayout fbFrameLayout = c175378Gn.A01;
                if (fbFrameLayout != null && i3 == 1) {
                    fbFrameLayout.requestLayout();
                    break;
                }
                break;
            case 15:
                C43961wV c43961wV = ((C8G2) c1916791i.A00).A0M;
                if (c43961wV != null) {
                    c43961wV.A03();
                    break;
                }
                break;
            case 17:
                C8GW c8gw = (C8GW) c1916791i.A00;
                C8GW.A01(c8gw, c8gw.A02);
                break;
            case 18:
                C176138Kc.A06((C176138Kc) c1916791i.A00);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC22214Ahr
    public void C27() {
        InterfaceC21880Abz c175828In;
        C8GH c8gh;
        if (!(this instanceof C1916791i)) {
            if (this instanceof C9RA) {
                C9RA c9ra = (C9RA) this;
                switch (c9ra.f687$t) {
                    case 0:
                        FbUserSession fbUserSession = C19p.A07;
                        C9RY c9ry = (C9RY) c9ra.A00;
                        C9RY.A00(C273418w.A04(c9ry.A02), c9ry);
                        break;
                    case 1:
                        C9RZ.A00((C9RZ) c9ra.A00);
                        break;
                    case 2:
                        C176308Kz.A03((C176308Kz) c9ra.A00);
                        break;
                    case 3:
                        P1p p1p = (P1p) c9ra.A00;
                        C53476QJa c53476QJaA00 = P1p.A00(p1p);
                        c53476QJaA00.A03 = AbstractC93754aD.A1U(((C8GR) AbstractC165627oS.A0d(p1p.A02)).A02, 2);
                        p1p.A0a(new R5L(c53476QJaA00));
                        break;
                    default:
                        C197389Rl.A03((C197389Rl) c9ra.A00);
                        break;
                }
                return;
            }
            return;
        }
        C1916791i c1916791i = (C1916791i) this;
        switch (c1916791i.f625$t) {
            case 0:
                C8GI.A0C((C8GI) c1916791i.A00);
                return;
            case 1:
                C176048Jr.A02((C176048Jr) c1916791i.A00);
                return;
            case 2:
                C8HP c8hp = (C8HP) c1916791i.A00;
                C8KG c8kgA00 = C8HP.A00(c8hp);
                c8kgA00.A01 = AnonymousClass001.A1P(((C8GR) AbstractC165627oS.A0d(c8hp.A04)).A02, 2);
                c175828In = new C8KH(c8kgA00);
                c8gh = c8hp;
                break;
            case 3:
                C176178Kg.A01((C176178Kg) c1916791i.A00);
                return;
            case 4:
            case 6:
            case 7:
            case 9:
            case 10:
            case 14:
            case 15:
            case 17:
            default:
                return;
            case 5:
                C176168Kf.A03((C176168Kf) c1916791i.A00);
                return;
            case 8:
                C176158Ke.A02((C176158Ke) c1916791i.A00);
                return;
            case 11:
                C8HQ.A02(c1916791i.A00);
                return;
            case 12:
                C176198Kj c176198Kj = (C176198Kj) c1916791i.A00;
                Optional optionalFromNullable = Optional.fromNullable(((C8r3) c176198Kj).A01);
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(c176198Kj.A09);
                if (optionalFromNullable.isPresent()) {
                    C190738yU c190738yU = (C190738yU) optionalFromNullable.get();
                    C2N6.A06(c190738yU);
                    C194939Hi c194939Hi = c190738yU.A00;
                    c0m4A0I.get();
                    c175828In = new C190738yU(c194939Hi, true);
                    c8gh = c176198Kj;
                    break;
                } else {
                    return;
                }
            case 13:
                C8GH c8gh2 = (C8GH) c1916791i.A00;
                C175818Im c175818ImA01 = C8GH.A01(c8gh2);
                c175818ImA01.A03 = C8GH.A00(c8gh2).A02;
                c175828In = new C175828In(c175818ImA01);
                c8gh = c8gh2;
                break;
            case 16:
                C175278Gb.A00((C175278Gb) c1916791i.A00);
                return;
            case 18:
                C176138Kc.A06((C176138Kc) c1916791i.A00);
                return;
        }
        c8gh.A0a(c175828In);
    }

    @Override // p000X.InterfaceC22214Ahr
    public void C28() {
        C8p4 c8p4A0n;
        FbUserSession fbUserSession;
        String str;
        C175818Im c175818ImA01;
        DrawerBehavior drawerBehavior;
        View view;
        if (this instanceof C1916791i) {
            C1916791i c1916791i = (C1916791i) this;
            switch (c1916791i.f625$t) {
                case 3:
                    C176178Kg.A01((C176178Kg) c1916791i.A00);
                    break;
                case 4:
                    ActiveDrawerContainer activeDrawerContainer = (ActiveDrawerContainer) c1916791i.A00;
                    Class[] clsArr = CoordinatorLayout.A0M;
                    C176098Jy c176098Jy = activeDrawerContainer.A04;
                    if (c176098Jy != null && (drawerBehavior = c176098Jy.A05) != null) {
                        C78343kV.A03.A05("DrawerBehavior", "updatedNestedScrollingChild", C18N.A1Z());
                        WeakReference weakReference = drawerBehavior.A08;
                        if (weakReference != null && (view = (View) weakReference.get()) != null) {
                            view.postDelayed(new RunnableC21516APs(drawerBehavior), 500L);
                            break;
                        }
                    }
                    break;
                case 5:
                    C176168Kf.A03((C176168Kf) c1916791i.A00);
                    break;
                case 6:
                    C176218Ko c176218Ko = (C176218Ko) c1916791i.A00;
                    if (((C8GR) C176218Ko.A00(c176218Ko)).A08 == null) {
                        c176218Ko.A08.clear();
                    }
                    C176218Ko.A01(c176218Ko);
                    if (C176218Ko.A00(c176218Ko).AXR() != 21) {
                        c176218Ko.A00 = false;
                        break;
                    } else {
                        AbstractC93754aD.A0z(c176218Ko.A06).schedule(new RunnableC21515APr(c176218Ko), 200L, TimeUnit.MILLISECONDS);
                        break;
                    }
                case 7:
                    C8JB.A07((C8JB) c1916791i.A00);
                    break;
                case 11:
                    C8HQ.A02(c1916791i.A00);
                    break;
                case 13:
                    C8GH c8gh = (C8GH) c1916791i.A00;
                    if (C8GH.A00(c8gh).A08 == null || !C8r3.A0S(c8gh)) {
                        c175818ImA01 = C8GH.A01(c8gh);
                    } else {
                        c175818ImA01 = C8GH.A01(c8gh);
                        ((Fragment) C8r3.A0N(c8gh)).requireContext();
                    }
                    c175818ImA01.A00 = 0.0f;
                    Context contextRequireContext = ((Fragment) C8r3.A0N(c8gh)).requireContext();
                    C8GH.A00(c8gh);
                    c175818ImA01.A0F = contextRequireContext.getResources().getBoolean(R.bool._name_removed__res_0x7f050006);
                    c175818ImA01.A0J = C8GH.A00(c8gh).A06();
                    C175828In.A00(c175818ImA01, c8gh);
                    break;
                case 16:
                    C175278Gb.A00((C175278Gb) c1916791i.A00);
                    break;
            }
        }
        if (this instanceof C9RB) {
            C9RB c9rb = (C9RB) this;
            switch (c9rb.f688$t) {
                case 1:
                    F32 f32 = (F32) c9rb.A00;
                    InterfaceC22286Aj6 interfaceC22286Aj6 = ((C8GR) AbstractC165627oS.A0d(f32.A02)).A09;
                    if ((interfaceC22286Aj6 != null ? interfaceC22286Aj6.getType() : 0) == 0 && AbstractC165627oS.A0d(f32.A02).AXR() == 24) {
                        C191188zH c191188zHA0l = AbstractC165627oS.A0l(f32.A0M);
                        c8p4A0n = AbstractC165637oT.A0n();
                        fbUserSession = c191188zHA0l.A01;
                        str = "CALL_SETTINGS_IMPRESSION";
                    } else {
                        InterfaceC22286Aj6 interfaceC22286Aj62 = ((C8GR) AbstractC165627oS.A0d(f32.A02)).A09;
                        if (interfaceC22286Aj62 != null && interfaceC22286Aj62.getType() == 24) {
                            C191188zH c191188zHA0l2 = AbstractC165627oS.A0l(f32.A0M);
                            c8p4A0n = AbstractC165637oT.A0n();
                            fbUserSession = c191188zHA0l2.A01;
                            str = "CALL_SETTINGS_DISMISSED";
                        }
                    }
                    c8p4A0n.A03(fbUserSession, str);
                    break;
                case 3:
                    C197299Rc c197299Rc = (C197299Rc) c9rb.A00;
                    C0M4 c0m4 = c197299Rc.A00.A00;
                    InterfaceC22286Aj6 interfaceC22286Aj63 = AbstractC165627oS.A0e(c0m4).A08;
                    if (interfaceC22286Aj63 != null && interfaceC22286Aj63.BY0()) {
                        C207009rs c207009rs = (C207009rs) C273418w.A0D(c197299Rc.A01);
                        int iAXR = ((InterfaceC22289Aj9) c0m4.get()).AXR();
                        Stack stack = c207009rs.A01;
                        Number number = (Number) stack.peek();
                        if (number == null || number.intValue() != iAXR) {
                            stack.push(Integer.valueOf(iAXR));
                            Iterator it = c207009rs.A00.iterator();
                            while (it.hasNext()) {
                                C197299Rc c197299Rc2 = ((C205999pu) it.next()).A00;
                                InterfaceC22289Aj9 interfaceC22289Aj9A0d = AbstractC165627oS.A0d(c197299Rc2.A00);
                                Object objPeek = ((C207009rs) C273418w.A0D(c197299Rc2.A01)).A01.peek();
                                C24750yX.A0C(objPeek);
                                interfaceC22289Aj9A0d.DAQ(AnonymousClass001.A01(objPeek));
                                C197299Rc.A00(c197299Rc2, true);
                            }
                            break;
                        }
                    }
                    break;
                case 4:
                    F3A f3a = (F3A) c9rb.A00;
                    f3a.A02.postValue(Boolean.valueOf(F3A.A02(f3a)));
                    break;
            }
        }
    }

    @Override // p000X.InterfaceC22214Ahr
    public void CSW() {
        if (this instanceof C1916791i) {
            C1916791i c1916791i = (C1916791i) this;
            switch (c1916791i.f625$t) {
                case 4:
                    ActiveDrawerContainer activeDrawerContainer = (ActiveDrawerContainer) c1916791i.A00;
                    Class[] clsArr = CoordinatorLayout.A0M;
                    AbstractC29061Hl.A06(activeDrawerContainer.A0B, 66478);
                    break;
                case 5:
                    C176168Kf c176168Kf = (C176168Kf) c1916791i.A00;
                    if (C176168Kf.A00(c176168Kf).A05 == 0 && C8r3.A0S(c176168Kf) && C8r3.A0T(c176168Kf)) {
                        InterfaceC21975AdY interfaceC21975AdY = (InterfaceC21975AdY) C8r3.A0N(c176168Kf);
                        Object objA0O = C8r3.A0O(c176168Kf);
                        C24750yX.A0C(objA0O);
                        interfaceC21975AdY.Cpq((InterfaceC21880Abz) objA0O);
                        break;
                    }
                    break;
            }
        }
        if (!(this instanceof C9RB)) {
            if (this instanceof C9RA) {
                C9RA c9ra = (C9RA) this;
                if (2 - c9ra.f687$t == 0) {
                    C176308Kz c176308Kz = (C176308Kz) c9ra.A00;
                    if (((C8GR) ((InterfaceC22289Aj9) AbstractC29061Hl.A04(c176308Kz.A00, c176308Kz.A01, 68165))).A05 == 2) {
                        C176308Kz.A03(c176308Kz);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        C9RB c9rb = (C9RB) this;
        switch (c9rb.f688$t) {
            case 1:
                F32 f32 = (F32) c9rb.A00;
                int i = ((C8GR) AbstractC165627oS.A0d(f32.A02)).A05;
                if (i == 0 || i == 3) {
                    CX6 cx6A07 = F32.A07(f32);
                    C27610CyY c27610CyY = (C27610CyY) C273418w.A0D(cx6A07.A01);
                    FbUserSession fbUserSession = cx6A07.A00;
                    C24750yX.A0G(fbUserSession, 0);
                    c27610CyY.A06 = null;
                    C27610CyY.A00(fbUserSession, c27610CyY);
                    Stack stack = cx6A07.A03;
                    stack.clear();
                    stack.push(CLN.A03);
                }
                f32.A0d(null, null);
                break;
            case 3:
                C197299Rc c197299Rc = (C197299Rc) c9rb.A00;
                int i2 = ((C8GR) AbstractC165627oS.A0d(c197299Rc.A00)).A05;
                if (i2 == 0 || i2 == 3) {
                    Stack stack2 = ((C207009rs) C273418w.A0D(c197299Rc.A01)).A01;
                    stack2.clear();
                    stack2.push(24);
                }
                C197299Rc.A00(c197299Rc, null);
                break;
            case 4:
                F3A f3a = (F3A) c9rb.A00;
                f3a.A02.postValue(Boolean.valueOf(F3A.A02(f3a)));
                break;
        }
    }

    @Override // p000X.InterfaceC22214Ahr
    public void CSX() {
        if (this instanceof C9RB) {
            C9RB c9rb = (C9RB) this;
            switch (c9rb.f688$t) {
                case 0:
                    C197359Ri c197359Ri = (C197359Ri) c9rb.A00;
                    FbUserSession fbUserSession = c197359Ri.A01;
                    Context context = c197359Ri.A00;
                    if (((InterfaceC22289Aj9) AbstractC29061Hl.A04(context, fbUserSession, 68165)).AXR() == 11) {
                        ((C8II) AbstractC29061Hl.A04(context, fbUserSession, 65974)).A02();
                        break;
                    }
                    break;
                case 1:
                    ((F3F) c9rb.A00).A0d(null, null);
                    break;
                case 2:
                    C5Y c5y = (C5Y) c9rb.A00;
                    if (Optional.fromNullable(((C8r3) c5y).A00).isPresent()) {
                        InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A04(c5y.A00, c5y.A01, 68165);
                        interfaceC22289Aj9.AFp();
                        interfaceC22289Aj9.DAQ(2);
                        break;
                    }
                    break;
            }
        }
    }
}
