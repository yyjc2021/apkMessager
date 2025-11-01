package p000X;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* renamed from: X.Hee */
/* loaded from: classes8.dex */
public class DialogC36869Hee extends AbstractDialogC36569HYz {
    public FrameLayout A00;
    public AbstractC40277J7w A01;
    public AbstractC40277J7w A02;
    public BottomSheetBehavior A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public FrameLayout A08;
    public CoordinatorLayout A09;
    public boolean A0A;

    /* JADX WARN: Illegal instructions before constructor call */
    public DialogC36869Hee(Context context, int i) {
        if (i == 0) {
            TypedValue typedValueA0g = AbstractC36435HSq.A0g();
            i = context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f04010b, typedValueA0g, true) ? typedValueA0g.resourceId : C01942._name_removed__res_0x7f1f04b1;
        }
        super(context, i);
        this.A04 = true;
        this.A05 = true;
        this.A01 = new C22928Au0(this, 5);
        HZ0 hz0 = (HZ0) AbstractDialogC36569HYz.A01(this);
        if (hz0.A0X) {
            hz0.A0X = false;
        }
        HZ0.A0B(hz0);
        hz0.A0e = true;
        this.A0A = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr._name_removed__res_0x7f040351}).getBoolean(0, false);
    }

    private FrameLayout A02(View view, ViewGroup.LayoutParams layoutParams, int i) {
        A03();
        ViewGroup viewGroup = (ViewGroup) this.A08.findViewById(R.id._name_removed__res_0x7f0b05b9);
        if (i != 0 && view == null) {
            view = ECF.A0C(getLayoutInflater(), viewGroup, i);
        }
        if (this.A0A) {
            C0B9.A00(this.A00, new C36573HZf(this, 1));
        }
        this.A00.removeAllViews();
        FrameLayout frameLayout = this.A00;
        if (layoutParams == null) {
            frameLayout.addView(view);
        } else {
            frameLayout.addView(view, layoutParams);
        }
        K07.A01(viewGroup.findViewById(R.id._name_removed__res_0x7f0b1776), this, 96);
        AbstractC36437HSs.A1K(this.A00, this, 10);
        ViewOnTouchListenerC42255K0m.A00(this.A00, this, 16);
        return this.A08;
    }

    private void A03() {
        if (this.A08 == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), C01932._name_removed__res_0x7f1e0196, null);
            this.A08 = frameLayout;
            this.A09 = (CoordinatorLayout) frameLayout.findViewById(R.id._name_removed__res_0x7f0b05b9);
            FrameLayout frameLayout2 = (FrameLayout) this.A08.findViewById(R.id._name_removed__res_0x7f0b0697);
            this.A00 = frameLayout2;
            BottomSheetBehavior bottomSheetBehaviorA02 = BottomSheetBehavior.A02(frameLayout2);
            this.A03 = bottomSheetBehaviorA02;
            bottomSheetBehaviorA02.A0G(this.A01);
            this.A03.A0I(this.A04);
        }
    }

    public BottomSheetBehavior A06() {
        if (this.A03 == null) {
            A03();
        }
        return this.A03;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior bottomSheetBehaviorA06 = A06();
        if (!this.A07 || bottomSheetBehaviorA06.A0G == 5) {
            super.cancel();
        } else {
            bottomSheetBehaviorA06.A0B(5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x001a  */
    @Override // android.app.Dialog, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            if (this.A0A) {
                z = Color.alpha(window.getNavigationBarColor()) < 255;
            }
            FrameLayout frameLayout = this.A08;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.A09;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            if (z) {
                window.getDecorView().setSystemUiVisibility(768);
            }
        }
    }

    @Override // p000X.AbstractDialogC36569HYz, p000X.C0RW, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // p000X.C0RW, android.app.Dialog
    public void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.A03;
        if (bottomSheetBehavior == null || bottomSheetBehavior.A0G != 5) {
            return;
        }
        bottomSheetBehavior.A0B(4);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.A04 != z) {
            this.A04 = z;
            BottomSheetBehavior bottomSheetBehavior = this.A03;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.A0I(z);
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.A04) {
            this.A04 = true;
        }
        this.A05 = z;
        this.A06 = true;
    }

    @Override // p000X.AbstractDialogC36569HYz, p000X.C0RW, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(A02(view, layoutParams, 0));
    }

    @Override // p000X.AbstractDialogC36569HYz, p000X.C0RW, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(A02(view, null, 0));
    }

    @Override // p000X.AbstractDialogC36569HYz, p000X.C0RW, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(A02(null, null, i));
    }
}
