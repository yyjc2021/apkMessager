package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.facebook.orca.R$layout.C01932;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class K23 implements InterfaceC44602KzM, C0U6 {
    public int A00;
    public Context A01;
    public Context A02;
    public LayoutInflater A03;
    public LayoutInflater A04;
    public K2O A05;
    public InterfaceC44406KwA A06;
    public InterfaceC44200Ksi A07;
    public C37371Hou A08;
    public C41566Jji A09;
    public KU0 A0A;
    public C37376Hp9 A0B;
    public C37372Hov A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public int A0G;
    public int A0H;
    public final SparseBooleanArray A0J = new SparseBooleanArray();
    public final C42293K1y A0I = new C42293K1y(this);

    public K23(Context context) {
        this.A02 = context;
        this.A04 = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View A00(View view, ViewGroup viewGroup, K2Q k2q) {
        View actionView = k2q.getActionView();
        if (actionView == null || k2q.A01()) {
            boolean z = view instanceof InterfaceC44407KwB;
            Object objA0C = view;
            if (!z) {
                objA0C = ECF.A0C(this.A04, viewGroup, C01932._name_removed__res_0x7f1e001e);
            }
            InterfaceC44407KwB interfaceC44407KwB = (InterfaceC44407KwB) objA0C;
            interfaceC44407KwB.BTx(k2q);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) interfaceC44407KwB;
            actionMenuItemView.A02 = (ActionMenuView) this.A07;
            C41566Jji c41566Jji = this.A09;
            if (c41566Jji == null) {
                c41566Jji = new C41566Jji(this);
                this.A09 = c41566Jji;
            }
            actionMenuItemView.A04 = c41566Jji;
            actionView = (View) interfaceC44407KwB;
        }
        actionView.setVisibility(AbstractC36437HSs.A04(k2q.isActionViewExpanded() ? 1 : 0));
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!(layoutParams instanceof C37388HpO)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    public boolean A01() {
        Object obj;
        KU0 ku0 = this.A0A;
        if (ku0 != null && (obj = this.A07) != null) {
            ((View) obj).removeCallbacks(ku0);
            this.A0A = null;
            return true;
        }
        C37372Hov c37372Hov = this.A0C;
        if (c37372Hov == null) {
            return false;
        }
        c37372Hov.A01();
        return true;
    }

    public boolean A02() {
        K22 k22;
        C37372Hov c37372Hov = this.A0C;
        return (c37372Hov == null || (k22 = c37372Hov.A03) == null || !k22.BbF()) ? false : true;
    }

    public boolean A03() {
        K2O k2o;
        if (!this.A0E || A02() || (k2o = this.A05) == null || this.A07 == null || this.A0A != null) {
            return false;
        }
        k2o.A05();
        if (k2o.A08.isEmpty()) {
            return false;
        }
        KU0 ku0 = new KU0(new C37372Hov(this.A01, this.A0B, this.A05, this), this);
        this.A0A = ku0;
        ((View) this.A07).post(ku0);
        return true;
    }

    @Override // p000X.InterfaceC44602KzM
    public boolean AGl(K2Q k2q) {
        return false;
    }

    @Override // p000X.InterfaceC44602KzM
    public boolean ASq(K2Q k2q) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00d8 A[PHI: r9 r15 r16
      0x00d8: PHI (r9v3 int) = (r9v1 int), (r9v5 int), (r9v5 int) binds: [B:44:0x00a8, B:49:0x00c4, B:50:0x00c6] A[DONT_GENERATE, DONT_INLINE]
      0x00d8: PHI (r15v3 boolean) = (r15v1 boolean), (r15v5 boolean), (r15v5 boolean) binds: [B:44:0x00a8, B:49:0x00c4, B:50:0x00c6] A[DONT_GENERATE, DONT_INLINE]
      0x00d8: PHI (r16v3 int) = (r16v1 int), (r16v5 int), (r16v5 int) binds: [B:44:0x00a8, B:49:0x00c4, B:50:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC44602KzM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean AUu() {
        ArrayList arrayListA04;
        int size;
        K2O k2o = this.A05;
        boolean zA1T = false;
        if (k2o != null) {
            arrayListA04 = k2o.A04();
            size = arrayListA04.size();
        } else {
            arrayListA04 = null;
            size = 0;
        }
        int i = this.A00;
        int i2 = this.A0G;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.A07;
        boolean z = false;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            K2Q k2qA0n = AbstractC36435HSq.A0n(arrayListA04, i5);
            if ((k2qA0n.A0A & 2) == 2) {
                i3++;
            } else if ((k2qA0n.A0A & 1) == 1) {
                i4++;
            } else {
                z = true;
            }
            if (this.A0D && k2qA0n.isActionViewExpanded()) {
                i = 0;
            }
        }
        if (this.A0E && (z || i4 + i3 > i)) {
            i--;
        }
        int i6 = i - i3;
        SparseBooleanArray sparseBooleanArray = this.A0J;
        sparseBooleanArray.clear();
        int i7 = 0;
        int i8 = 0;
        while (i7 < size) {
            K2Q k2qA0n2 = AbstractC36435HSq.A0n(arrayListA04, i7);
            if ((k2qA0n2.A0A & 2) == 2) {
                View viewA00 = A00(null, viewGroup, k2qA0n2);
                viewA00.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA00.getMeasuredWidth();
                i2 -= measuredWidth;
                if (i8 == 0) {
                    i8 = measuredWidth;
                }
                int groupId = k2qA0n2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                k2qA0n2.A03 |= 32;
            } else {
                if ((k2qA0n2.A0A & 1) == 1) {
                    int groupId2 = k2qA0n2.getGroupId();
                    boolean z2 = sparseBooleanArray.get(groupId2);
                    if (i6 > 0 || z2) {
                        if (i2 > 0) {
                            View viewA002 = A00(null, viewGroup, k2qA0n2);
                            viewA002.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                            int measuredWidth2 = viewA002.getMeasuredWidth();
                            i2 -= measuredWidth2;
                            if (i8 == 0) {
                                i8 = measuredWidth2;
                            }
                            zA1T = C18O.A1T(i2 + i8) & true;
                            if (!zA1T || groupId2 == 0) {
                                if (z2) {
                                    sparseBooleanArray.put(groupId2, false);
                                    for (int i9 = 0; i9 < i7; i9++) {
                                        K2Q k2qA0n3 = AbstractC36435HSq.A0n(arrayListA04, i9);
                                        if (k2qA0n3.getGroupId() == groupId2) {
                                            if ((k2qA0n3.A03 & 32) == 32) {
                                                i6++;
                                            }
                                            k2qA0n3.A03 &= -33;
                                        }
                                    }
                                }
                                if (zA1T) {
                                }
                            } else {
                                sparseBooleanArray.put(groupId2, true);
                            }
                            i6--;
                        }
                    }
                }
                int i10 = k2qA0n2.A03;
                int i11 = i10 & (-33);
                if (zA1T) {
                    i11 = i10 | 32;
                }
                k2qA0n2.A03 = i11;
            }
            i7++;
            zA1T = false;
        }
        return true;
    }

    @Override // p000X.InterfaceC44602KzM
    public void BTd(Context context, K2O k2o) {
        this.A01 = context;
        this.A03 = LayoutInflater.from(context);
        this.A05 = k2o;
        Resources resources = context.getResources();
        if (!this.A0F) {
            this.A0E = true;
        }
        this.A0H = C18O.A08(context).widthPixels / 2;
        this.A00 = JBD.A00(context);
        int measuredWidth = this.A0H;
        if (this.A0E) {
            if (this.A0B == null) {
                this.A0B = new C37376Hp9(this.A02, this);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.A0B.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.A0B.getMeasuredWidth();
        } else {
            this.A0B = null;
        }
        this.A0G = measuredWidth;
        resources.getDisplayMetrics();
    }

    @Override // p000X.InterfaceC44602KzM
    public void Bvy(K2O k2o, boolean z) {
        A01();
        C37371Hou c37371Hou = this.A08;
        if (c37371Hou != null) {
            c37371Hou.A01();
        }
        InterfaceC44406KwA interfaceC44406KwA = this.A06;
        if (interfaceC44406KwA != null) {
            interfaceC44406KwA.Bvy(k2o, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC44602KzM
    public boolean CXQ(SubMenuC37368Hor subMenuC37368Hor) {
        boolean z = false;
        if (subMenuC37368Hor.hasVisibleItems()) {
            SubMenuC37368Hor subMenuC37368Hor2 = subMenuC37368Hor;
            while (subMenuC37368Hor2.A00 != this.A05) {
                subMenuC37368Hor2 = (SubMenuC37368Hor) subMenuC37368Hor2.A00;
            }
            MenuItem item = subMenuC37368Hor2.getItem();
            ViewGroup viewGroup = (ViewGroup) this.A07;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i);
                    if (!(childAt instanceof InterfaceC44407KwB) || ((InterfaceC44407KwB) childAt).Aud() != item) {
                        i++;
                    } else if (childAt != 0) {
                        subMenuC37368Hor.getItem().getItemId();
                        int size = subMenuC37368Hor.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= size) {
                                break;
                            }
                            MenuItem item2 = subMenuC37368Hor.getItem(i2);
                            if (item2.isVisible() && item2.getIcon() != null) {
                                z = true;
                                break;
                            }
                            i2++;
                        }
                        C37371Hou c37371Hou = new C37371Hou(this.A01, childAt, subMenuC37368Hor, this);
                        this.A08 = c37371Hou;
                        c37371Hou.A05 = z;
                        K22 k22 = c37371Hou.A03;
                        if (k22 != null) {
                            k22.A02(z);
                        }
                        if (!c37371Hou.A03()) {
                            throw AnonymousClass001.A0P("MenuPopupHelper cannot be used without an anchor");
                        }
                        InterfaceC44406KwA interfaceC44406KwA = this.A06;
                        if (interfaceC44406KwA != null) {
                            interfaceC44406KwA.CIQ(subMenuC37368Hor);
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC44602KzM
    public void Cwo(InterfaceC44406KwA interfaceC44406KwA) {
        this.A06 = interfaceC44406KwA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC44602KzM
    public void DIW() {
        ArrayList arrayList;
        int size;
        ViewGroup viewGroup = (ViewGroup) this.A07;
        if (viewGroup != null) {
            K2O k2o = this.A05;
            int i = 0;
            if (k2o != null) {
                k2o.A05();
                ArrayList arrayListA04 = this.A05.A04();
                int size2 = arrayListA04.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size2; i3++) {
                    K2Q k2qA0n = AbstractC36435HSq.A0n(arrayListA04, i3);
                    if ((k2qA0n.A03 & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i2);
                        K2Q k2qAud = childAt instanceof InterfaceC44407KwB ? ((InterfaceC44407KwB) childAt).Aud() : null;
                        View viewA00 = A00(childAt, viewGroup, k2qA0n);
                        if (k2qA0n != k2qAud) {
                            viewA00.setPressed(false);
                            viewA00.jumpDrawablesToCurrentState();
                        }
                        if (viewA00 != childAt) {
                            ViewGroup viewGroupA0j = AbstractC36435HSq.A0j(viewA00);
                            if (viewGroupA0j != null) {
                                viewGroupA0j.removeView(viewA00);
                            }
                            ((ViewGroup) this.A07).addView(viewA00, i2);
                        }
                        i2++;
                    }
                }
                i = i2;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.A0B) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.A07).requestLayout();
        K2O k2o2 = this.A05;
        if (k2o2 != null) {
            k2o2.A05();
            ArrayList arrayList2 = k2o2.A06;
            int size3 = arrayList2.size();
            for (int i4 = 0; i4 < size3; i4++) {
                C0U8 c0u8 = AbstractC36435HSq.A0n(arrayList2, i4).A0I;
                if (c0u8 != null) {
                    c0u8.A01 = this;
                }
            }
        }
        K2O k2o3 = this.A05;
        if (k2o3 != null) {
            k2o3.A05();
            arrayList = k2o3.A08;
        } else {
            arrayList = null;
        }
        if (!this.A0E || arrayList == null || ((size = arrayList.size()) != 1 ? size <= 0 : !(!AbstractC36435HSq.A0n(arrayList, 0).isActionViewExpanded()))) {
            C37376Hp9 c37376Hp9 = this.A0B;
            if (c37376Hp9 != null) {
                Object parent = c37376Hp9.getParent();
                Object obj = this.A07;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.A0B);
                }
            }
        } else {
            C37376Hp9 c37376Hp92 = this.A0B;
            if (c37376Hp92 == null) {
                c37376Hp92 = new C37376Hp9(this.A02, this);
                this.A0B = c37376Hp92;
            }
            ViewGroup viewGroupA0j2 = AbstractC36435HSq.A0j(c37376Hp92);
            if (viewGroupA0j2 != this.A07) {
                if (viewGroupA0j2 != null) {
                    viewGroupA0j2.removeView(this.A0B);
                }
                ViewGroup viewGroup2 = (ViewGroup) this.A07;
                C37376Hp9 c37376Hp93 = this.A0B;
                C37388HpO c37388HpO = new C37388HpO(-2, -2);
                c37388HpO.A04 = false;
                ((LinearLayout.LayoutParams) c37388HpO).gravity = 16;
                c37388HpO.A04 = true;
                viewGroup2.addView(c37376Hp93, c37388HpO);
            }
        }
        ((ActionMenuView) this.A07).A09 = this.A0E;
    }
}
