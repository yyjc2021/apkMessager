package p000X;

import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import com.facebook.tigon.tigonhuc.HucClient;

/* loaded from: classes11.dex */
public abstract class S15 {
    public View A00;
    public WindowManager A01;
    public InputMethodManager A02;
    public boolean A03;
    public boolean A04;
    public int A05;
    public boolean A06;

    public static final WindowManager.LayoutParams A00(S15 s15) {
        ViewGroup.LayoutParams layoutParams = s15.A00.getLayoutParams();
        if (layoutParams != null) {
            return (WindowManager.LayoutParams) layoutParams;
        }
        C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        throw C0RU.createAndThrow();
    }

    public static final void A01(S15 s15) {
        if (s15.A05 > 0) {
            s15.A06 = true;
        } else if (s15.A04) {
            s15.A01.updateViewLayout(s15.A00, A00(s15));
        }
    }

    public static final void A02(S15 s15, int i, boolean z) {
        WindowManager.LayoutParams layoutParamsA00 = A00(s15);
        int i2 = layoutParamsA00.flags;
        int i3 = i | i2;
        if (!z) {
            i3 = (i ^ (-1)) & i2;
        }
        if (i2 != i3) {
            layoutParamsA00.flags = i3;
            A01(s15);
        }
    }

    public final void A03() {
        if (this.A04) {
            return;
        }
        this.A01.addView(this.A00, A00(this));
        this.A04 = true;
        new Handler().post(new RunnableC59614Ttt(this));
    }

    public final void A04() {
        int iMax = (int) Math.max(0.0d, this.A05 - 1);
        this.A05 = iMax;
        if (iMax == 0 && this.A06) {
            A01(this);
            this.A06 = false;
        }
    }

    public final void A05() {
        InputMethodManager inputMethodManager;
        if (this.A04) {
            if ((A00(this).flags & 8) != 8 && (inputMethodManager = this.A02) != null) {
                AbstractC22359AkK.A1A(this.A00, inputMethodManager);
            }
            this.A01.removeView(this.A00);
            this.A04 = false;
        }
    }

    public final void A06() {
        int i = this.A05;
        if (i == 0) {
            this.A06 = false;
        }
        this.A05 = i + 1;
    }

    public final void A07(Rect rect) {
        C24750yX.A0G(rect, 0);
        int i = rect.left;
        int i2 = rect.top;
        int iWidth = rect.width();
        int iHeight = rect.height();
        A06();
        A06();
        A02(this, 512, !this.A03);
        WindowManager.LayoutParams layoutParamsA00 = A00(this);
        if (layoutParamsA00.x != i) {
            layoutParamsA00.x = i;
            A01(this);
        }
        A04();
        WindowManager.LayoutParams layoutParamsA002 = A00(this);
        if (layoutParamsA002.y != i2) {
            layoutParamsA002.y = i2;
            A01(this);
        }
        WindowManager.LayoutParams layoutParamsA003 = A00(this);
        if (((ViewGroup.LayoutParams) layoutParamsA003).width != iWidth) {
            ((ViewGroup.LayoutParams) layoutParamsA003).width = iWidth;
            A01(this);
        }
        WindowManager.LayoutParams layoutParamsA004 = A00(this);
        if (((ViewGroup.LayoutParams) layoutParamsA004).height != iHeight) {
            ((ViewGroup.LayoutParams) layoutParamsA004).height = iHeight;
            A01(this);
        }
        A04();
    }

    public final void A08(boolean z) {
        A06();
        A02(this, 512, z);
        int i = z ? HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS : 0;
        WindowManager.LayoutParams layoutParamsA00 = A00(this);
        if (layoutParamsA00.x != i) {
            layoutParamsA00.x = i;
            A01(this);
        }
        A04();
    }

    public final boolean A09() {
        WindowManager.LayoutParams layoutParamsA00 = A00(this);
        return layoutParamsA00.x == 10000 && (layoutParamsA00.flags & 512) != 0;
    }
}
