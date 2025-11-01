package p000X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.orca.R;
import java.lang.ref.WeakReference;

/* renamed from: X.1r5 */
/* loaded from: classes2.dex */
public final class C41161r5 implements InterfaceC875145m {
    public final C0SN A00;
    public final C0X0 A01;
    public final C41171r6 A02;
    public final InterfaceC78143k6 A03;
    public final WeakReference A04;
    public final boolean A05;

    public C41161r5(ViewGroup viewGroup, C0X0 c0x0, InterfaceC78143k6 interfaceC78143k6, boolean z) {
        WeakReference weakReference = new WeakReference(viewGroup);
        this.A00 = new C0SN(0);
        this.A04 = weakReference;
        this.A01 = c0x0;
        this.A05 = z;
        this.A03 = interfaceC78143k6;
        this.A02 = new C41171r6(c0x0);
        c0x0.A1J(new C2tw(this, 0));
    }

    public static int A00(C41161r5 c41161r5, boolean z) {
        C0SN c0sn = c41161r5.A00;
        int i = -1;
        if (!c0sn.isEmpty()) {
            C0X0 c0x0 = c41161r5.A01;
            i = -1;
            for (int iA0T = c0x0.A0T() - (z ? 2 : 1); iA0T >= 0; iA0T--) {
                String str = ((C0A7) c0x0.A0d(iA0T)).A0A;
                if (str == null || !c0sn.remove(str)) {
                    break;
                }
                i = iA0T;
            }
        }
        return i;
    }

    private int A01(String str) {
        C0X0 c0x0 = this.A01;
        int iA0T = c0x0.A0T();
        for (int i = 0; i < iA0T; i++) {
            if (str.equals(((C0A7) c0x0.A0d(i)).A0A)) {
                return i;
            }
        }
        throw C18O.A0X("No back stack entry was found with the tag [", str, "]");
    }

    public static C41161r5 A02(ViewGroup viewGroup, C0X0 c0x0, InterfaceC78143k6 interfaceC78143k6) {
        return A03(viewGroup, c0x0, interfaceC78143k6, false);
    }

    public static C41161r5 A03(ViewGroup viewGroup, C0X0 c0x0, InterfaceC78143k6 interfaceC78143k6, boolean z) {
        boolean z2 = viewGroup.getId() != -1;
        if (!z2) {
            C06D.A05(z2, "MainContentViewManager requires a container with an ID!");
            throw C0RU.createAndThrow();
        }
        C41161r5 c41161r5 = new C41161r5(viewGroup, c0x0, interfaceC78143k6, z);
        viewGroup.setTag(R.id._name_removed__res_0x7f0b059d, c41161r5);
        return c41161r5;
    }

    public static void A04(C0A7 c0a7, Integer num) {
        int i;
        int i2;
        int i3;
        int i4;
        switch (num.intValue()) {
            case 0:
                i4 = 4097;
                c0a7.A06 = i4;
                break;
            case 1:
                c0a7.A0F(R.anim._name_removed__res_0x7f01000a, 0, 0, R.anim._name_removed__res_0x7f01000b);
                break;
            case 2:
                i4 = 8194;
                c0a7.A06 = i4;
                break;
            case 3:
                i4 = 4099;
                c0a7.A06 = i4;
                break;
            case 4:
                i = R.anim._name_removed__res_0x7f010079;
                i2 = R.anim._name_removed__res_0x7f010054;
                i3 = R.anim._name_removed__res_0x7f010077;
                c0a7.A0F(i, 0, i2, i3);
                break;
            case 5:
                i = R.anim._name_removed__res_0x7f01005c;
                i2 = R.anim._name_removed__res_0x7f010054;
                i3 = R.anim._name_removed__res_0x7f01005a;
                c0a7.A0F(i, 0, i2, i3);
                break;
            default:
                c0a7.A06 = 0;
                break;
        }
    }

    public static void A05(C41161r5 c41161r5, int i) {
        InterfaceC78143k6 interfaceC78143k6;
        C0X0 c0x0 = c41161r5.A01;
        int iA0T = c0x0.A0T();
        if (i == -1) {
            i = A00(c41161r5, true);
        }
        if (i == -1) {
            interfaceC78143k6 = c41161r5.A03;
            if (interfaceC78143k6 == null || iA0T != 1) {
                if (iA0T > 1) {
                    c41161r5.A02.A00(iA0T - 2, true);
                }
                c0x0.A0v();
                return;
            }
        } else {
            C06D.A01(iA0T, 1, Integer.MAX_VALUE, "backStackSize");
            interfaceC78143k6 = c41161r5.A03;
            if (interfaceC78143k6 == null || i != 0) {
                if (i > 0) {
                    c41161r5.A02.A00(i - 1, true);
                }
                c0x0.A1O(((C0A7) c0x0.A0d(i)).A0A, 1);
                return;
            }
        }
        interfaceC78143k6.CHg();
    }

    public void A06() {
        View view = (View) this.A04.get();
        if (view != null) {
            view.setTag(R.id._name_removed__res_0x7f0b059d, null);
        }
    }

    public boolean A07() {
        AbstractC44931yD.A00();
        C0X0 c0x0 = this.A01;
        int iA0T = c0x0.A0T();
        if (iA0T <= 0) {
            return false;
        }
        LifecycleOwner lifecycleOwnerA0a = c0x0.A0a(((C0A7) c0x0.A0d(iA0T - 1)).A0A);
        if ((lifecycleOwnerA0a instanceof C4AH) && ((C4AH) lifecycleOwnerA0a).Bqr()) {
            return true;
        }
        A05(this, -1);
        return true;
    }

    @Override // p000X.InterfaceC875145m
    public boolean Baj() {
        C0X0 c0x0 = this.A01;
        return (c0x0.A1S() || c0x0.A0B) ? false : true;
    }

    @Override // p000X.InterfaceC875145m
    public void Che(String str, boolean z) {
        C0X0 c0x0 = this.A01;
        if (c0x0.A0T() > 0) {
            int iA0T = str == null ? c0x0.A0T() - 1 : A01(str) + (!z ? 1 : 0);
            if (iA0T < c0x0.A0T()) {
                A05(this, iA0T);
            }
        }
    }

    @Override // p000X.InterfaceC875145m
    public void Coh(String str) {
        Coi(str, false);
    }

    @Override // p000X.InterfaceC875145m
    public void Coi(String str, boolean z) {
        C0X0 c0x0;
        int iA0T;
        Fragment fragmentA0a;
        int iA01;
        AbstractC44931yD.A00();
        C0SN c0sn = this.A00;
        if (c0sn.contains(str) || (iA0T = (c0x0 = this.A01).A0T()) <= 0 || (fragmentA0a = c0x0.A0a(str)) == null) {
            return;
        }
        if (str.equals(((C0A7) c0x0.A0d(iA0T - 1)).A0A)) {
            iA01 = -1;
        } else {
            if (!z) {
                c0sn.add(str);
                C0A7 c0a7 = new C0A7(c0x0);
                c0a7.A0L(fragmentA0a);
                c0a7.A06();
                return;
            }
            iA01 = A01(str);
        }
        A05(this, iA01);
    }

    @Override // p000X.InterfaceC875145m
    public void CqG(Fragment fragment, String str) {
        CqH(fragment, C0RG.A00, str);
    }

    @Override // p000X.InterfaceC875145m
    public void CqH(Fragment fragment, Integer num, String str) {
        C02M.A05("MainContentViewManager.replaceFragment", 1144545884);
        try {
            AbstractC44931yD.A00();
            boolean zRemove = this.A00.remove(str);
            C0X0 c0x0 = this.A01;
            Fragment fragmentA0a = c0x0.A0a(str);
            boolean zA1T = C18O.A1T(c0x0.A0T());
            if (fragmentA0a == null || zRemove) {
                C41171r6 c41171r6 = this.A02;
                int iA0T = c41171r6.A00.A0T();
                if (iA0T >= 1) {
                    c41171r6.A00(iA0T - 1, false);
                }
            } else {
                c0x0.A1O(str, 1);
            }
            C0A7 c0a7 = new C0A7(c0x0);
            if (this.A05 || zA1T) {
                A04(c0a7, num);
            }
            View view = (View) this.A04.get();
            if (view != null) {
                c0a7.A0S(fragment, str, view.getId());
                c0a7.A0X(str);
                c0a7.A06();
            }
            C02M.A00(-1494370648);
        } catch (Throwable th) {
            C02M.A00(1849782145);
            throw th;
        }
    }

    @Override // p000X.InterfaceC875145m
    public void D9d(C09Z c09z, String str) {
        c09z.A0x(this.A01, str);
    }

    @Override // p000X.InterfaceC875145m
    public void DA5(Fragment fragment, String str) {
        DA6(fragment, C0RG.A00, str);
    }

    @Override // p000X.InterfaceC875145m
    public void DA6(Fragment fragment, Integer num, String str) {
        C02M.A05("MainContentViewManager.showFragment", -1842241218);
        try {
            AbstractC44931yD.A00();
            boolean zRemove = this.A00.remove(str);
            C0X0 c0x0 = this.A01;
            Fragment fragmentA0a = c0x0.A0a(str);
            if (fragmentA0a == null || zRemove) {
                C41171r6 c41171r6 = this.A02;
                int iA0T = c41171r6.A00.A0T();
                if (iA0T >= 1) {
                    c41171r6.A00(iA0T - 1, false);
                }
                C0A7 c0a7 = new C0A7(c0x0);
                if (this.A05 || c0x0.A0T() > 0) {
                    A04(c0a7, num);
                }
                View view = (View) this.A04.get();
                if (view != null) {
                    c0a7.A0S(fragment, str, view.getId());
                    c0a7.A0X(str);
                    c0a7.A06();
                }
            } else {
                c0x0.A1O(str, 0);
                if (!fragmentA0a.mUserVisibleHint) {
                    fragmentA0a.setUserVisibleHint(true);
                }
                View view2 = fragmentA0a.mView;
                if (view2 != null && view2.getImportantForAccessibility() != 1) {
                    view2.setImportantForAccessibility(1);
                }
            }
            C02M.A00(1034778970);
        } catch (Throwable th) {
            C02M.A00(1414195090);
            throw th;
        }
    }
}
