package p000X;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KP3 implements InterfaceC44395Kvy {
    public KKK A00;
    public C36837He6 A01;
    public C36838He7 A02;
    public C06E A03;
    public Function0 A04;
    public Function0 A05;
    public Function1 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public static final void A00(KP3 kp3) {
        View decorView;
        C44944LDo c44944LDo = kp3.A00.A03;
        Window windowA06 = c44944LDo.A01.A06(c44944LDo.A00.requireContext());
        if (windowA06 == null || (decorView = windowA06.getDecorView()) == null) {
            return;
        }
        if (kp3.A08 || kp3.A09) {
            C0B9.A00(decorView, null);
            C0VV.A01(decorView, null);
        }
    }

    public static final void A01(KP3 kp3, Function1 function1) {
        if (kp3.A03.size() <= 1) {
            kp3.A03(C43762Kkk.A01(kp3, 36));
        } else {
            kp3.A03(C43754Kkc.A00(function1, kp3, 30));
            AbstractC165617oR.A1Z(kp3.A06, false);
        }
    }

    public final void A02() {
        View decorView;
        C44944LDo c44944LDo = this.A00.A03;
        Window windowA06 = c44944LDo.A01.A06(c44944LDo.A00.requireContext());
        if (windowA06 == null || (decorView = windowA06.getDecorView()) == null) {
            return;
        }
        Context context = decorView.getContext();
        InputMethodManager inputMethodManager = (InputMethodManager) (context != null ? context.getSystemService("input_method") : null);
        if (inputMethodManager != null) {
            AbstractC22359AkK.A1A(decorView, inputMethodManager);
        }
    }

    public final void A03(Function0 function0) {
        if (!this.A08 || !this.A07) {
            function0.invoke();
        } else {
            A02();
            this.A04 = C43754Kkc.A00(function0, this, 29);
        }
    }

    @Override // p000X.InterfaceC44395Kvy
    public void CGj() {
        A03(C43762Kkk.A01(this, 36));
    }
}
