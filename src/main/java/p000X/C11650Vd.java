package p000X;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* renamed from: X.0Vd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C11650Vd extends AbstractC11620Va {
    public Window A00;
    public final WindowInsetsController A01;
    public final C11490Un A02;
    public final C11670Vf A03;
    public final C0SJ A04;

    @Override // p000X.AbstractC11620Va
    public void A00() {
        this.A01.setSystemBarsBehavior(2);
    }

    @Override // p000X.AbstractC11620Va
    public void A01(int i) {
        this.A01.hide(i & (-9));
    }

    @Override // p000X.AbstractC11620Va
    public void A02(int i) {
        if ((i & 8) != 0) {
            this.A02.A00.A02();
        }
        this.A01.show(i & (-9));
    }

    @Override // p000X.AbstractC11620Va
    public void A03(boolean z) {
        Window window = this.A00;
        if (z) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.A01.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.A01.setSystemBarsAppearance(0, 16);
    }

    @Override // p000X.AbstractC11620Va
    public void A04(boolean z) {
        Window window = this.A00;
        if (z) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(8192 | decorView.getSystemUiVisibility());
            }
            this.A01.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility((-8193) & decorView2.getSystemUiVisibility());
        }
        this.A01.setSystemBarsAppearance(0, 8);
    }

    public C11650Vd(WindowInsetsController windowInsetsController, C11490Un c11490Un, C11670Vf c11670Vf) {
        this.A04 = new C0SJ(0);
        this.A01 = windowInsetsController;
        this.A03 = c11670Vf;
        this.A02 = c11490Un;
    }

    public C11650Vd(Window window, C11490Un c11490Un, C11670Vf c11670Vf) {
        this(window.getInsetsController(), c11490Un, c11670Vf);
        this.A00 = window;
    }
}
