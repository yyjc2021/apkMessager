package p000X;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.BaseAdapter;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.facebook.orca.R$layout.C01932;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hos */
/* loaded from: classes8.dex */
public final class ViewOnKeyListenerC37369Hos extends K22 implements InterfaceC44602KzM, PopupWindow.OnDismissListener, View.OnKeyListener {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public Context A08;
    public Handler A09;
    public View.OnAttachStateChangeListener A0A;
    public View A0B;
    public View A0C;
    public ViewTreeObserver.OnGlobalLayoutListener A0D;
    public ViewTreeObserver A0E;
    public PopupWindow.OnDismissListener A0F;
    public InterfaceC44410KwE A0G;
    public List A0H;
    public List A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public InterfaceC44406KwA A0P;

    public static void A00(ViewOnKeyListenerC37369Hos viewOnKeyListenerC37369Hos, K2O k2o) {
        C40183J3x c40183J3x;
        View childAt;
        C37278HmJ c37278HmJ;
        int headersCount;
        int firstVisiblePosition;
        Context context = viewOnKeyListenerC37369Hos.A08;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        boolean z = viewOnKeyListenerC37369Hos.A0M;
        C37278HmJ c37278HmJ2 = new C37278HmJ();
        c37278HmJ2.A00 = -1;
        c37278HmJ2.A05 = z;
        c37278HmJ2.A02 = layoutInflaterFrom;
        c37278HmJ2.A03 = k2o;
        c37278HmJ2.A01 = C01932._name_removed__res_0x7f1e0023;
        C37278HmJ.A00(c37278HmJ2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!viewOnKeyListenerC37369Hos.BbF() && viewOnKeyListenerC37369Hos.A0J) {
            c37278HmJ2.A04 = true;
        } else if (viewOnKeyListenerC37369Hos.BbF()) {
            int size = k2o.size();
            boolean z2 = false;
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                MenuItem item = k2o.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z2 = true;
                    break;
                }
                i++;
            }
            c37278HmJ2.A04 = z2;
        }
        int iA01 = K22.A01(context, c37278HmJ2, viewOnKeyListenerC37369Hos.A02);
        C37390HpS c37390HpS = new C37390HpS(viewOnKeyListenerC37369Hos.A08, null, viewOnKeyListenerC37369Hos.A03, viewOnKeyListenerC37369Hos.A04);
        c37390HpS.A00 = viewOnKeyListenerC37369Hos.A0G;
        c37390HpS.A07 = viewOnKeyListenerC37369Hos;
        PopupWindow popupWindow = c37390HpS.A09;
        popupWindow.setOnDismissListener(viewOnKeyListenerC37369Hos);
        c37390HpS.A06 = viewOnKeyListenerC37369Hos.A0B;
        ((K24) c37390HpS).A00 = viewOnKeyListenerC37369Hos.A00;
        c37390HpS.A0D = true;
        popupWindow.setFocusable(true);
        popupWindow.setInputMethodMode(2);
        c37390HpS.Cw0(c37278HmJ2);
        c37390HpS.A01(iA01);
        ((K24) c37390HpS).A00 = viewOnKeyListenerC37369Hos.A00;
        List list = viewOnKeyListenerC37369Hos.A0I;
        if (list.size() > 0) {
            c40183J3x = (C40183J3x) list.get(AbstractC22353AkE.A05(list, 1));
            K2O k2o2 = c40183J3x.A01;
            int size2 = k2o2.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size2) {
                    break;
                }
                MenuItem item2 = k2o2.getItem(i2);
                if (item2.hasSubMenu() && k2o == item2.getSubMenu()) {
                    C37335Ho0 c37335Ho0 = c40183J3x.A02.A0A;
                    ListAdapter adapter = c37335Ho0.getAdapter();
                    int i3 = 0;
                    if (adapter instanceof HeaderViewListAdapter) {
                        HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                        headersCount = headerViewListAdapter.getHeadersCount();
                        c37278HmJ = (C37278HmJ) headerViewListAdapter.getWrappedAdapter();
                    } else {
                        c37278HmJ = (C37278HmJ) adapter;
                        headersCount = 0;
                    }
                    int count = c37278HmJ.getCount();
                    while (true) {
                        if (i3 >= count) {
                            break;
                        }
                        if (item2 != c37278HmJ.getItem(i3)) {
                            i3++;
                        } else if (i3 == -1 || (firstVisiblePosition = (i3 + headersCount) - c37335Ho0.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= c37335Ho0.getChildCount()) {
                            break;
                        } else {
                            childAt = c37335Ho0.getChildAt(firstVisiblePosition);
                        }
                    }
                } else {
                    i2++;
                }
            }
            childAt = null;
        } else {
            c40183J3x = null;
            childAt = null;
        }
        if (childAt != null) {
            c37390HpS.A02();
            popupWindow.setEnterTransition(null);
            List list2 = viewOnKeyListenerC37369Hos.A0I;
            C37335Ho0 c37335Ho02 = ((C40183J3x) list2.get(AbstractC22353AkE.A05(list2, 1))).A02.A0A;
            int[] iArr = new int[2];
            c37335Ho02.getLocationOnScreen(iArr);
            Rect rectA0Y = AbstractC36435HSq.A0Y();
            viewOnKeyListenerC37369Hos.A0C.getWindowVisibleDisplayFrame(rectA0Y);
            int i4 = (viewOnKeyListenerC37369Hos.A01 != 1 ? iArr[0] - iA01 >= 0 : (iArr[0] + c37335Ho02.getWidth()) + iA01 > rectA0Y.right) ? 0 : 1;
            viewOnKeyListenerC37369Hos.A01 = i4;
            c37390HpS.A06 = childAt;
            if ((viewOnKeyListenerC37369Hos.A00 & 5) == 5) {
                if (i4 == 0) {
                    iA01 = childAt.getWidth();
                }
                c37390HpS.A01 = iA01;
                c37390HpS.A0F = true;
                c37390HpS.A0E = true;
                c37390HpS.D66(0);
            } else {
                iA01 = i4 != 0 ? childAt.getWidth() : -iA01;
                c37390HpS.A01 = iA01;
                c37390HpS.A0F = true;
                c37390HpS.A0E = true;
                c37390HpS.D66(0);
            }
        } else {
            if (viewOnKeyListenerC37369Hos.A0K) {
                c37390HpS.A01 = viewOnKeyListenerC37369Hos.A06;
            }
            if (viewOnKeyListenerC37369Hos.A0L) {
                c37390HpS.D66(viewOnKeyListenerC37369Hos.A07);
            }
            Rect rect = ((K22) viewOnKeyListenerC37369Hos).A00;
            c37390HpS.A05 = rect != null ? new Rect(rect) : null;
        }
        int i5 = viewOnKeyListenerC37369Hos.A01;
        C40183J3x c40183J3x2 = new C40183J3x();
        c40183J3x2.A02 = c37390HpS;
        c40183J3x2.A01 = k2o;
        c40183J3x2.A00 = i5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c40183J3x2);
        c37390HpS.D9M();
        C37335Ho0 c37335Ho03 = c37390HpS.A0A;
        c37335Ho03.setOnKeyListener(viewOnKeyListenerC37369Hos);
        if (c40183J3x == null && viewOnKeyListenerC37369Hos.A0O && k2o.A05 != null) {
            View viewInflate = layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e002a, (ViewGroup) c37335Ho03, false);
            TextView textViewA0D = ECF.A0D(viewInflate, R.id.title);
            viewInflate.setEnabled(false);
            textViewA0D.setText(k2o.A05);
            c37335Ho03.addHeaderView(viewInflate, null, false);
            c37390HpS.D9M();
        }
    }

    @Override // p000X.InterfaceC44602KzM
    public boolean AUu() {
        return false;
    }

    @Override // p000X.InterfaceC44546KyS
    public C37335Ho0 AwL() {
        List list = this.A0I;
        if (list.isEmpty()) {
            return null;
        }
        return ((C40183J3x) list.get(AnonymousClass001.A05(list))).A02.A0A;
    }

    @Override // p000X.InterfaceC44546KyS
    public boolean BbF() {
        List list = this.A0I;
        return list.size() > 0 && ((C40183J3x) list.get(0)).A02.A09.isShowing();
    }

    @Override // p000X.InterfaceC44602KzM
    public void Bvy(K2O k2o, boolean z) {
        List list = this.A0I;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (k2o == ((C40183J3x) list.get(i)).A01) {
                if (i >= 0) {
                    int i2 = i + 1;
                    List list2 = this.A0I;
                    if (i2 < list2.size()) {
                        ((C40183J3x) list2.get(i2)).A01.A0D(false);
                    }
                    C40183J3x c40183J3x = (C40183J3x) list2.remove(i);
                    c40183J3x.A01.A0B(this);
                    if (this.A0N) {
                        C37390HpS c37390HpS = c40183J3x.A02;
                        c37390HpS.A09.setExitTransition(null);
                        c37390HpS.A09.setAnimationStyle(0);
                    }
                    c40183J3x.A02.dismiss();
                    int size2 = list2.size();
                    if (size2 > 0) {
                        this.A01 = ((C40183J3x) list2.get(size2 - 1)).A00;
                    } else {
                        this.A01 = this.A0B.getLayoutDirection() == 1 ? 0 : 1;
                        if (size2 == 0) {
                            dismiss();
                            InterfaceC44406KwA interfaceC44406KwA = this.A0P;
                            if (interfaceC44406KwA != null) {
                                interfaceC44406KwA.Bvy(k2o, true);
                            }
                            ViewTreeObserver viewTreeObserver = this.A0E;
                            if (viewTreeObserver != null) {
                                if (viewTreeObserver.isAlive()) {
                                    this.A0E.removeGlobalOnLayoutListener(this.A0D);
                                }
                                this.A0E = null;
                            }
                            this.A0C.removeOnAttachStateChangeListener(this.A0A);
                            this.A0F.onDismiss();
                            return;
                        }
                    }
                    if (z) {
                        ((C40183J3x) list2.get(0)).A01.A0D(false);
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // p000X.InterfaceC44602KzM
    public boolean CXQ(SubMenuC37368Hor subMenuC37368Hor) {
        Iterator it = this.A0I.iterator();
        while (true) {
            if (it.hasNext()) {
                C40183J3x c40183J3x = (C40183J3x) it.next();
                if (subMenuC37368Hor == c40183J3x.A01) {
                    c40183J3x.A02.A0A.requestFocus();
                    break;
                }
            } else {
                if (!subMenuC37368Hor.hasVisibleItems()) {
                    return false;
                }
                subMenuC37368Hor.A08(this.A08, this);
                if (BbF()) {
                    A00(this, subMenuC37368Hor);
                } else {
                    this.A0H.add(subMenuC37368Hor);
                }
                InterfaceC44406KwA interfaceC44406KwA = this.A0P;
                if (interfaceC44406KwA != null) {
                    interfaceC44406KwA.CIQ(subMenuC37368Hor);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC44602KzM
    public void Cwo(InterfaceC44406KwA interfaceC44406KwA) {
        this.A0P = interfaceC44406KwA;
    }

    @Override // p000X.InterfaceC44546KyS
    public void D9M() {
        if (BbF()) {
            return;
        }
        List list = this.A0H;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            A00(this, (K2O) it.next());
        }
        list.clear();
        View view = this.A0B;
        this.A0C = view;
        if (view != null) {
            boolean zA1T = AnonymousClass001.A1T(this.A0E);
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.A0E = viewTreeObserver;
            if (zA1T) {
                viewTreeObserver.addOnGlobalLayoutListener(this.A0D);
            }
            this.A0C.addOnAttachStateChangeListener(this.A0A);
        }
    }

    @Override // p000X.InterfaceC44602KzM
    public void DIW() {
        Iterator it = this.A0I.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((C40183J3x) it.next()).A02.A0A.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            AbstractC17590kg.A00((BaseAdapter) adapter, 1673239182);
        }
    }

    @Override // p000X.InterfaceC44546KyS
    public void dismiss() {
        List list = this.A0I;
        int size = list.size();
        if (size <= 0) {
            return;
        }
        C40183J3x[] c40183J3xArr = (C40183J3x[]) list.toArray(new C40183J3x[size]);
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            C40183J3x c40183J3x = c40183J3xArr[size];
            if (c40183J3x.A02.A09.isShowing()) {
                c40183J3x.A02.dismiss();
            }
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        List list = this.A0I;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C40183J3x c40183J3x = (C40183J3x) list.get(i);
            if (!c40183J3x.A02.A09.isShowing()) {
                c40183J3x.A01.A0D(false);
                return;
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }
}
