package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;

/* renamed from: X.K5n, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42385K5n implements InterfaceC75653dP {

    /* renamed from: $t */
    public final int f2370$t;
    public final Object A00;

    public C42385K5n(Object obj, int i) {
        this.f2370$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC75653dP
    public boolean A97(int i, int i2, int i3, int i4) {
        switch (this.f2370$t) {
            case 0:
                View view = (View) this.A00;
                AbstractC36438HSt.A1C(view, view.getPaddingLeft(), i2);
                return false;
            case 1:
                ((ViewGroup.MarginLayoutParams) this.A00).topMargin = i2;
                return true;
            default:
                if (!C43411vV.A05()) {
                    synchronized (C43411vV.A01) {
                        C43411vV.A00 = i2;
                    }
                }
                LegacyNavigationBar legacyNavigationBar = (LegacyNavigationBar) this.A00;
                CallerContext callerContext = LegacyNavigationBar.A0N;
                legacyNavigationBar.A00 = i2;
                legacyNavigationBar.A04 = true;
                if (legacyNavigationBar.A05) {
                    if (legacyNavigationBar.getPaddingTop() <= 0) {
                        if (legacyNavigationBar.A04) {
                            AbstractC272018e.A05(115194);
                            C1BN.A0A();
                            C18N.A1X(C1CO.A08(), 36310632783873004L);
                            legacyNavigationBar.setPadding(0, legacyNavigationBar.A00, 0, 0);
                        } else {
                            legacyNavigationBar.A05 = true;
                        }
                    }
                    legacyNavigationBar.A05 = false;
                }
                return true;
        }
    }
}
