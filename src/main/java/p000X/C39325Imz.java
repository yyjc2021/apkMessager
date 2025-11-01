package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.drawable.StateListDrawable;
import android.text.TextWatcher;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import com.facebook.orca.R;

/* renamed from: X.Imz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39325Imz extends JSG {
    public long A00;
    public ValueAnimator A01;
    public ValueAnimator A02;
    public StateListDrawable A03;
    public TextWatcher A04;
    public View.OnFocusChangeListener A05;
    public AccessibilityManager A06;
    public C125895wF A07;
    public C37399Hpr A08;
    public InterfaceC44366KvU A09;
    public InterfaceC44367KvV A0A;
    public boolean A0B;
    public boolean A0C;

    public static C125895wF A00(C39325Imz c39325Imz, float f, float f2, float f3, int i) {
        C5Z7 c5z7 = new C5Z7();
        c5z7.A02 = new C5Z6(f);
        c5z7.A03 = new C5Z6(f);
        c5z7.A00 = new C5Z6(f2);
        c5z7.A01 = new C5Z6(f2);
        C5Z5 c5z5 = new C5Z5(c5z7);
        Context context = ((JSG) c39325Imz).A00;
        Paint paint = C125895wF.A0M;
        int iA00 = AbstractC41120JcV.A00(context, AbstractC93724aA.A00(779), R.attr._name_removed__res_0x7f04024f);
        C125895wF c125895wF = new C125895wF();
        c125895wF.A09(context);
        c125895wF.A0A(ColorStateList.valueOf(iA00));
        c125895wF.A08(f3);
        c125895wF.D4a(c5z5);
        C125905wG c125905wG = c125895wF.A00;
        if (c125905wG.A0I == null) {
            c125905wG.A0I = AbstractC36435HSq.A0Y();
        }
        c125895wF.A00.A0I.set(0, i, 0, i);
        c125895wF.invalidateSelf();
        return c125895wF;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(AutoCompleteTextView autoCompleteTextView, C39325Imz c39325Imz) {
        boolean z;
        if (autoCompleteTextView != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - c39325Imz.A00;
            if (jCurrentTimeMillis >= 0) {
                z = jCurrentTimeMillis > 300;
            }
            if (z) {
                c39325Imz.A0B = false;
            }
            if (c39325Imz.A0B) {
                c39325Imz.A0B = false;
                return;
            }
            A02(c39325Imz, !c39325Imz.A0C);
            if (!c39325Imz.A0C) {
                autoCompleteTextView.dismissDropDown();
            } else {
                autoCompleteTextView.requestFocus();
                autoCompleteTextView.showDropDown();
            }
        }
    }

    public static void A02(C39325Imz c39325Imz, boolean z) {
        if (c39325Imz.A0C != z) {
            c39325Imz.A0C = z;
            c39325Imz.A01.cancel();
            C0ID.A00(c39325Imz.A02);
        }
    }
}
