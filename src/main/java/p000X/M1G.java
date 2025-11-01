package p000X;

import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillValue;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class M1G extends C21260rM implements ORW {
    public LVJ A00;

    public static LVJ A00(Object obj) {
        LVJ lvj = ((M1G) ((ORW) obj)).A00;
        C24750yX.A0K(lvj, "null cannot be cast to non-null type com.facebook.browser.lite.webview.BrowserLiteWebView");
        return lvj;
    }

    public final void A01(LJ5 lj5) {
        super.onProvideAutofillVirtualStructure(lj5, 0);
    }

    @Override // android.webkit.WebView, android.view.View
    public void autofill(SparseArray sparseArray) {
        OXX oxx;
        C24750yX.A0G(sparseArray, 0);
        LVJ lvj = this.A00;
        if (lvj.A0Q && (oxx = lvj.A0J) != null) {
            oxx.AAg();
        }
        super.autofill((SparseArray<AutofillValue>) sparseArray);
    }

    @Override // android.webkit.WebView, android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.webkit.WebView, android.view.View
    public int computeVerticalScrollRange() {
        return super.computeVerticalScrollRange();
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1506898220);
        super.onAttachedToWindow();
        C0DX.A0C(1476421381, iA06);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        C24750yX.A0G(viewStructure, 0);
        LVJ lvj = this.A00;
        OXX oxx = lvj.A0J;
        if (oxx != null) {
            oxx.CjX();
        }
        if (!lvj.A0Q || lvj.A0J == null) {
            return;
        }
        super.onProvideAutofillVirtualStructure(viewStructure, i);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        C47656Mm1 c47656Mm1 = this.A00.A0C;
        if (c47656Mm1 != null) {
            Iterator it = c47656Mm1.A00.A0q.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }
}
