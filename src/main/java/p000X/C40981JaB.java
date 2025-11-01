package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Handler;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

/* renamed from: X.JaB */
/* loaded from: classes8.dex */
public class C40981JaB {
    public View A01;
    public PopupWindow.OnDismissListener A02;
    public K22 A03;
    public InterfaceC44406KwA A04;
    public boolean A05;
    public final int A06;
    public final int A07;
    public final Context A08;
    public final K2O A0A;
    public final boolean A0B;
    public int A00 = 8388611;
    public final PopupWindow.OnDismissListener A09 = new C34527Gaz(this, 0);

    public C40981JaB(Context context, View view, K2O k2o, int i, int i2, boolean z) {
        this.A08 = context;
        this.A0A = k2o;
        this.A01 = view;
        this.A0B = z;
        this.A06 = i;
        this.A07 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K22 A00() {
        ViewOnKeyListenerC37370Hot viewOnKeyListenerC37370Hot;
        K22 k22 = this.A03;
        if (k22 != null) {
            return k22;
        }
        Context context = this.A08;
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190007)) {
            View view = this.A01;
            int i = this.A06;
            int i2 = this.A07;
            boolean z = this.A0B;
            ViewOnKeyListenerC37369Hos viewOnKeyListenerC37369Hos = new ViewOnKeyListenerC37369Hos();
            viewOnKeyListenerC37369Hos.A0H = AnonymousClass001.A0t();
            viewOnKeyListenerC37369Hos.A0I = AnonymousClass001.A0t();
            viewOnKeyListenerC37369Hos.A0D = new ViewTreeObserverOnGlobalLayoutListenerC36744HcY(viewOnKeyListenerC37369Hos, 0);
            viewOnKeyListenerC37369Hos.A0A = new HUB(viewOnKeyListenerC37369Hos, 0);
            viewOnKeyListenerC37369Hos.A0G = new K28(viewOnKeyListenerC37369Hos);
            viewOnKeyListenerC37369Hos.A05 = 0;
            viewOnKeyListenerC37369Hos.A00 = 0;
            viewOnKeyListenerC37369Hos.A08 = context;
            viewOnKeyListenerC37369Hos.A0B = view;
            viewOnKeyListenerC37369Hos.A03 = i;
            viewOnKeyListenerC37369Hos.A04 = i2;
            viewOnKeyListenerC37369Hos.A0M = z;
            viewOnKeyListenerC37369Hos.A0J = false;
            viewOnKeyListenerC37369Hos.A01 = view.getLayoutDirection() == 1 ? 0 : 1;
            Resources resources = context.getResources();
            viewOnKeyListenerC37369Hos.A02 = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070005));
            viewOnKeyListenerC37369Hos.A09 = new Handler();
            viewOnKeyListenerC37370Hot = viewOnKeyListenerC37369Hos;
        } else {
            K2O k2o = this.A0A;
            View view2 = this.A01;
            int i3 = this.A06;
            int i4 = this.A07;
            boolean z2 = this.A0B;
            ViewOnKeyListenerC37370Hot viewOnKeyListenerC37370Hot2 = new ViewOnKeyListenerC37370Hot();
            viewOnKeyListenerC37370Hot2.A09 = new ViewTreeObserverOnGlobalLayoutListenerC36744HcY(viewOnKeyListenerC37370Hot2, 1);
            viewOnKeyListenerC37370Hot2.A06 = new HUB(viewOnKeyListenerC37370Hot2, 1);
            viewOnKeyListenerC37370Hot2.A01 = 0;
            viewOnKeyListenerC37370Hot2.A05 = context;
            viewOnKeyListenerC37370Hot2.A0D = k2o;
            viewOnKeyListenerC37370Hot2.A0G = z2;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            C37278HmJ c37278HmJ = new C37278HmJ();
            c37278HmJ.A00 = -1;
            c37278HmJ.A05 = z2;
            c37278HmJ.A02 = layoutInflaterFrom;
            c37278HmJ.A03 = k2o;
            c37278HmJ.A01 = C01932._name_removed__res_0x7f1e002b;
            C37278HmJ.A00(c37278HmJ);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            viewOnKeyListenerC37370Hot2.A0C = c37278HmJ;
            viewOnKeyListenerC37370Hot2.A03 = i3;
            viewOnKeyListenerC37370Hot2.A04 = i4;
            Resources resources2 = context.getResources();
            viewOnKeyListenerC37370Hot2.A02 = Math.max(resources2.getDisplayMetrics().widthPixels / 2, resources2.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070005));
            viewOnKeyListenerC37370Hot2.A07 = view2;
            viewOnKeyListenerC37370Hot2.A0E = new C37390HpS(context, null, i3, i4);
            k2o.A08(context, viewOnKeyListenerC37370Hot2);
            viewOnKeyListenerC37370Hot = viewOnKeyListenerC37370Hot2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        K2O k2o2 = this.A0A;
        boolean z3 = viewOnKeyListenerC37370Hot instanceof ViewOnKeyListenerC37370Hot;
        if (!z3) {
            ViewOnKeyListenerC37369Hos viewOnKeyListenerC37369Hos2 = (ViewOnKeyListenerC37369Hos) viewOnKeyListenerC37370Hot;
            k2o2.A08(viewOnKeyListenerC37369Hos2.A08, viewOnKeyListenerC37369Hos2);
            if (viewOnKeyListenerC37369Hos2.BbF()) {
                ViewOnKeyListenerC37369Hos.A00(viewOnKeyListenerC37369Hos2, k2o2);
            } else {
                viewOnKeyListenerC37369Hos2.A0H.add(k2o2);
            }
        }
        PopupWindow.OnDismissListener onDismissListener = this.A09;
        Object obj = viewOnKeyListenerC37370Hot;
        if (z3) {
            ((ViewOnKeyListenerC37370Hot) obj).A0B = onDismissListener;
        } else {
            ((ViewOnKeyListenerC37369Hos) obj).A0F = onDismissListener;
        }
        View view3 = this.A01;
        if (z3) {
            viewOnKeyListenerC37370Hot.A07 = view3;
        } else {
            ViewOnKeyListenerC37369Hos viewOnKeyListenerC37369Hos3 = (ViewOnKeyListenerC37369Hos) viewOnKeyListenerC37370Hot;
            if (viewOnKeyListenerC37369Hos3.A0B != view3) {
                viewOnKeyListenerC37369Hos3.A0B = view3;
                viewOnKeyListenerC37369Hos3.A00 = AbstractC36437HSs.A0F(view3, viewOnKeyListenerC37369Hos3.A05);
            }
        }
        viewOnKeyListenerC37370Hot.Cwo(this.A04);
        viewOnKeyListenerC37370Hot.A02(this.A05);
        int i5 = this.A00;
        if (z3) {
            viewOnKeyListenerC37370Hot.A01 = i5;
        } else {
            ViewOnKeyListenerC37369Hos viewOnKeyListenerC37369Hos4 = (ViewOnKeyListenerC37369Hos) viewOnKeyListenerC37370Hot;
            if (viewOnKeyListenerC37369Hos4.A05 != i5) {
                viewOnKeyListenerC37369Hos4.A05 = i5;
                viewOnKeyListenerC37369Hos4.A00 = AbstractC36437HSs.A0F(viewOnKeyListenerC37369Hos4.A0B, i5);
            }
        }
        this.A03 = viewOnKeyListenerC37370Hot;
        return viewOnKeyListenerC37370Hot;
    }

    public void A01() {
        K22 k22 = this.A03;
        if (k22 == null || !k22.BbF()) {
            return;
        }
        this.A03.dismiss();
    }

    public void A02() {
        this.A03 = null;
        PopupWindow.OnDismissListener onDismissListener = this.A02;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03() {
        boolean z;
        K22 k22 = this.A03;
        if (k22 != null) {
            z = k22.BbF();
        }
        if (z) {
            return true;
        }
        if (this.A01 == null) {
            return false;
        }
        K22 k22A00 = A00();
        if (k22A00 instanceof ViewOnKeyListenerC37370Hot) {
            ((ViewOnKeyListenerC37370Hot) k22A00).A0H = false;
        } else {
            ((ViewOnKeyListenerC37369Hos) k22A00).A0O = false;
        }
        k22A00.D9M();
        return true;
    }
}
