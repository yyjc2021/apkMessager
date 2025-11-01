package p000X;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.Hot, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnKeyListenerC37370Hot extends K22 implements InterfaceC44602KzM, PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, View.OnKeyListener {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Context A05;
    public View.OnAttachStateChangeListener A06;
    public View A07;
    public View A08;
    public ViewTreeObserver.OnGlobalLayoutListener A09;
    public ViewTreeObserver A0A;
    public PopupWindow.OnDismissListener A0B;
    public C37278HmJ A0C;
    public K2O A0D;
    public C37390HpS A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public InterfaceC44406KwA A0J;

    @Override // p000X.InterfaceC44602KzM
    public boolean AUu() {
        return false;
    }

    @Override // p000X.InterfaceC44546KyS
    public C37335Ho0 AwL() {
        return this.A0E.A0A;
    }

    @Override // p000X.InterfaceC44546KyS
    public boolean BbF() {
        return !this.A0I && this.A0E.A09.isShowing();
    }

    @Override // p000X.InterfaceC44602KzM
    public void Bvy(K2O k2o, boolean z) {
        if (k2o == this.A0D) {
            dismiss();
            InterfaceC44406KwA interfaceC44406KwA = this.A0J;
            if (interfaceC44406KwA != null) {
                interfaceC44406KwA.Bvy(k2o, z);
            }
        }
    }

    @Override // p000X.InterfaceC44602KzM
    public boolean CXQ(SubMenuC37368Hor subMenuC37368Hor) {
        if (!subMenuC37368Hor.hasVisibleItems()) {
            return false;
        }
        C40981JaB c40981JaB = new C40981JaB(this.A05, this.A08, subMenuC37368Hor, this.A03, this.A04, this.A0G);
        InterfaceC44406KwA interfaceC44406KwA = this.A0J;
        c40981JaB.A04 = interfaceC44406KwA;
        K22 k22 = c40981JaB.A03;
        if (k22 != null) {
            k22.Cwo(interfaceC44406KwA);
        }
        int size = subMenuC37368Hor.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            MenuItem item = subMenuC37368Hor.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i++;
        }
        c40981JaB.A05 = z;
        K22 k222 = c40981JaB.A03;
        if (k222 != null) {
            k222.A02(z);
        }
        c40981JaB.A02 = this.A0B;
        this.A0B = null;
        this.A0D.A0D(false);
        C37390HpS c37390HpS = this.A0E;
        int width = c37390HpS.A01;
        int iBN4 = c37390HpS.BN4();
        if ((AbstractC36437HSs.A0F(this.A07, this.A01) & 7) == 5) {
            width += this.A07.getWidth();
        }
        K22 k223 = c40981JaB.A03;
        if (k223 == null || !k223.BbF()) {
            if (c40981JaB.A01 == null) {
                return false;
            }
            K22 k22A00 = c40981JaB.A00();
            boolean z2 = k22A00 instanceof ViewOnKeyListenerC37370Hot;
            if (z2) {
                ((ViewOnKeyListenerC37370Hot) k22A00).A0H = true;
            } else {
                ((ViewOnKeyListenerC37369Hos) k22A00).A0O = true;
            }
            if ((AbstractC36437HSs.A0F(c40981JaB.A01, c40981JaB.A00) & 7) == 5) {
                width -= c40981JaB.A01.getWidth();
            }
            if (z2) {
                ((ViewOnKeyListenerC37370Hot) k22A00).A0E.A01 = width;
            } else {
                ViewOnKeyListenerC37369Hos viewOnKeyListenerC37369Hos = (ViewOnKeyListenerC37369Hos) k22A00;
                viewOnKeyListenerC37369Hos.A0K = true;
                viewOnKeyListenerC37369Hos.A06 = width;
            }
            if (z2) {
                ((ViewOnKeyListenerC37370Hot) k22A00).A0E.D66(iBN4);
            } else {
                ViewOnKeyListenerC37369Hos viewOnKeyListenerC37369Hos2 = (ViewOnKeyListenerC37369Hos) k22A00;
                viewOnKeyListenerC37369Hos2.A0L = true;
                viewOnKeyListenerC37369Hos2.A07 = iBN4;
            }
            int iA05 = (int) ((AbstractC36438HSt.A05(c40981JaB.A08) * 48.0f) / 2.0f);
            k22A00.A00 = AbstractC36435HSq.A0Z(width - iA05, iBN4 - iA05, width + iA05, iBN4 + iA05);
            k22A00.D9M();
        }
        InterfaceC44406KwA interfaceC44406KwA2 = this.A0J;
        if (interfaceC44406KwA2 != null) {
            interfaceC44406KwA2.CIQ(subMenuC37368Hor);
        }
        return true;
    }

    @Override // p000X.InterfaceC44602KzM
    public void Cwo(InterfaceC44406KwA interfaceC44406KwA) {
        this.A0J = interfaceC44406KwA;
    }

    @Override // p000X.InterfaceC44546KyS
    public void D9M() {
        View view;
        if (BbF()) {
            return;
        }
        if (this.A0I || (view = this.A07) == null) {
            throw AnonymousClass001.A0P("StandardMenuPopup cannot be used without an anchor");
        }
        this.A08 = view;
        C37390HpS c37390HpS = this.A0E;
        c37390HpS.A09.setOnDismissListener(this);
        c37390HpS.A07 = this;
        c37390HpS.A0D = true;
        PopupWindow popupWindow = c37390HpS.A09;
        popupWindow.setFocusable(true);
        View view2 = this.A08;
        boolean zA1T = AnonymousClass001.A1T(this.A0A);
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.A0A = viewTreeObserver;
        if (zA1T) {
            viewTreeObserver.addOnGlobalLayoutListener(this.A09);
        }
        view2.addOnAttachStateChangeListener(this.A06);
        c37390HpS.A06 = view2;
        ((K24) c37390HpS).A00 = this.A01;
        if (!this.A0F) {
            this.A00 = K22.A01(this.A05, this.A0C, this.A02);
            this.A0F = true;
        }
        c37390HpS.A01(this.A00);
        popupWindow.setInputMethodMode(2);
        Rect rect = super.A00;
        c37390HpS.A05 = rect != null ? new Rect(rect) : null;
        c37390HpS.D9M();
        C37335Ho0 c37335Ho0 = c37390HpS.A0A;
        c37335Ho0.setOnKeyListener(this);
        if (this.A0H) {
            K2O k2o = this.A0D;
            if (k2o.A05 != null) {
                View viewInflate = LayoutInflater.from(this.A05).inflate(C01932._name_removed__res_0x7f1e002a, (ViewGroup) c37335Ho0, false);
                TextView textViewA0D = ECF.A0D(viewInflate, R.id.title);
                if (textViewA0D != null) {
                    textViewA0D.setText(k2o.A05);
                }
                viewInflate.setEnabled(false);
                c37335Ho0.addHeaderView(viewInflate, null, false);
            }
        }
        c37390HpS.Cw0(this.A0C);
        c37390HpS.D9M();
    }

    @Override // p000X.InterfaceC44602KzM
    public void DIW() {
        this.A0F = false;
        C37278HmJ c37278HmJ = this.A0C;
        if (c37278HmJ != null) {
            AbstractC17590kg.A00(c37278HmJ, 1956355386);
        }
    }

    @Override // p000X.InterfaceC44546KyS
    public void dismiss() {
        if (BbF()) {
            this.A0E.dismiss();
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.A0I = true;
        this.A0D.close();
        ViewTreeObserver viewTreeObserver = this.A0A;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.A0A = this.A08.getViewTreeObserver();
            }
            this.A0A.removeGlobalOnLayoutListener(this.A09);
            this.A0A = null;
        }
        this.A08.removeOnAttachStateChangeListener(this.A06);
        PopupWindow.OnDismissListener onDismissListener = this.A0B;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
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
