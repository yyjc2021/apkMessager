package p000X;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;

/* renamed from: X.Hdd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36809Hdd extends FrameLayout {
    public View A00;
    public Integer A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final C36837He6 A05;
    public final C36838He7 A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36809Hdd(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A06 = new C36838He7();
        this.A05 = new C36837He6();
        this.A02 = true;
        this.A03 = true;
        this.A04 = true;
        this.A01 = C0RG.A0N;
    }

    public static final boolean A00() {
        return Build.VERSION.SDK_INT > 29;
    }

    public final void A01() {
        C2IO.A02("Window Insets Listeners must be cleared on the main thread");
        View view = this.A00;
        if (view != null) {
            C0VV.A01(view, null);
            C0B9.A00(view, null);
        }
    }

    public final void A02() {
        View rootView;
        C2IO.A02("Reset window inset listeners must be called on the main thread");
        if (this.A04 || !A00()) {
            rootView = getRootView();
            C24750yX.A0C(rootView);
        } else {
            rootView = this;
        }
        View view = this.A00;
        if (view != null) {
            C0VV.A01(view, null);
            C0B9.A00(view, null);
        }
        C36833He2 c36833He2 = new C36833He2(this, this);
        C0VV.A01(rootView, c36833He2);
        C0B9.A00(rootView, c36833He2);
        this.A00 = rootView;
    }

    public final void A03(Integer num) {
        if (num != this.A01) {
            this.A01 = num;
            if (this.A00 != null) {
                A02();
            }
        }
    }

    public final void A04(boolean z) {
        if (z != this.A02) {
            this.A02 = z;
            requestApplyInsets();
        }
    }

    public final void A05(boolean z) {
        if (z != this.A03) {
            this.A03 = z;
            requestApplyInsets();
        }
    }

    public final void A06(boolean z) {
        if (z != this.A04) {
            this.A04 = z;
            if (this.A00 != null) {
                A02();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-678223469);
        super.onAttachedToWindow();
        A02();
        C0DX.A0C(1349575900, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-2147182801);
        super.onDetachedFromWindow();
        View view = this.A00;
        if (view != null) {
            C0VV.A01(view, null);
            C0B9.A00(view, null);
        }
        C0DX.A0C(1330504040, iA06);
    }
}
