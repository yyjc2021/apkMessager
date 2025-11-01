package p000X;

import android.util.DisplayMetrics;
import android.view.View;
import android.widget.PopupWindow;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.secure.strictmodedi.StrictModeDI;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public abstract class JHT {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.jvm.functions.Function1] */
    public static final void A00(C41681s6 c41681s6, C41744Jmp c41744Jmp, Function0 function0, Function1 function1, float f, int i, int i2, int i3, boolean z) {
        View viewB19;
        LithoView lithoView;
        ComponentTree componentTree;
        C2HB c2hb;
        String simpleName;
        C18O.A1O(c41744Jmp, 0, function0);
        LithoView lithoView2 = new LithoView(c41681s6);
        PopupWindow popupWindow = new PopupWindow(lithoView2);
        lithoView2.A10((C1GB) function1.invoke(popupWindow));
        DisplayMetrics displayMetricsA0J = AbstractC22358AkJ.A0J(c41681s6);
        int i4 = displayMetricsA0J.widthPixels;
        int i5 = AbstractC44311x6.A00;
        AbstractC36436HSr.A1A(lithoView2, displayMetricsA0J.heightPixels, Integer.MIN_VALUE, View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE));
        popupWindow.setWidth(lithoView2.getMeasuredWidth());
        popupWindow.setHeight(lithoView2.getMeasuredHeight());
        popupWindow.setFocusable(true);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setInputMethodMode(2);
        popupWindow.setOnDismissListener(new C34527Gaz(function0, 6));
        popupWindow.setElevation(f);
        C57162hE c57162hE = c41744Jmp.A00;
        C24750yX.A0G(c57162hE, 1);
        InterfaceC89364Et interfaceC89364Et = c57162hE.A00;
        if (interfaceC89364Et == null || (viewB19 = interfaceC89364Et.B19()) == null || !(viewB19 instanceof LithoView) || (componentTree = (lithoView = (LithoView) viewB19).A00) == null || (c2hb = componentTree.A06) == null) {
            return;
        }
        AbstractC42311tU.A00();
        if (c2hb.A09.A0K.get(c57162hE) != null) {
            ?? FindViewWithTag = lithoView.findViewWithTag(c41744Jmp.A01);
            if (FindViewWithTag != 0) {
                lithoView = FindViewWithTag;
            }
            if (z) {
                popupWindow.showAtLocation(lithoView, i3, i, i2);
                return;
            } else {
                popupWindow.showAsDropDown(lithoView, i, i2, i3);
                return;
            }
        }
        C1GB c1gb = c41681s6.A02;
        if (c1gb == null || (simpleName = c1gb.getSimpleName()) == null) {
            simpleName = StrictModeDI.empty;
        }
        Integer num = C0RG.A01;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(C18M.A00(685));
        sbA0k.append(c57162hE);
        C2Nt.A01(num, C18M.A00(774), C18P.A0n(C18M.A00(627), simpleName, sbA0k));
    }
}
