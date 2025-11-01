package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.android.material.snackbar.SnackbarContentLayout;
import redex.C$StoreFenceHelper;

/* renamed from: X.Imt */
/* loaded from: classes8.dex */
public final class C39319Imt extends AbstractC41920Jrl {
    public static final int[] A03 = {R.attr._name_removed__res_0x7f040c53, R.attr._name_removed__res_0x7f040c55};
    public AccessibilityManager A00;
    public AbstractC40250J6n A01;
    public boolean A02;

    /* JADX WARN: Removed duplicated region for block: B:71:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C39319Imt A00(Context context, View view, CharSequence charSequence, int i) {
        ViewGroup viewGroup;
        int i2;
        ViewGroup viewGroup2 = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (!(view instanceof FrameLayout)) {
                if (view != null) {
                }
                viewGroup = viewGroup2;
                break;
            }
            if (view.getId() == 16908290) {
                break;
            }
            viewGroup2 = (ViewGroup) view;
            Object parent = view.getParent();
            if (!(parent instanceof View) || (view = (View) parent) == null) {
                viewGroup = viewGroup2;
                break;
            }
        }
        viewGroup = (ViewGroup) view;
        if (viewGroup == null) {
            throw AnonymousClass001.A0L("No suitable parent found from the given view. Please provide a valid view.");
        }
        if (context == null) {
            context = viewGroup.getContext();
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(A03);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != -1) {
            i2 = C01932._name_removed__res_0x7f1e0509;
            if (resourceId2 == -1) {
                i2 = C01932._name_removed__res_0x7f1e0197;
            }
        }
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) layoutInflaterFrom.inflate(i2, viewGroup, false);
        C39319Imt c39319Imt = new C39319Imt();
        c39319Imt.A0A = new ViewTreeObserverOnGlobalLayoutListenerC36744HcY(c39319Imt, 7);
        c39319Imt.A0F = new RunnableC42980KTg(c39319Imt);
        c39319Imt.A0E = new C42715KIn(c39319Imt);
        if (snackbarContentLayout == null) {
            throw AnonymousClass001.A0L("Transient bottom bar must have non-null content");
        }
        c39319Imt.A09 = viewGroup;
        c39319Imt.A0D = snackbarContentLayout;
        c39319Imt.A06 = context;
        C5Z4.A03(context, "Theme.AppCompat", C5Z4.A00);
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes2 = c39319Imt.A06.obtainStyledAttributes(AbstractC41920Jrl.A0I);
        int resourceId3 = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
        typedArrayObtainStyledAttributes2.recycle();
        int i3 = R.layout._name_removed__res_0x7f0e0003;
        if (resourceId3 != -1) {
            i3 = R.layout._name_removed__res_0x7f0e000c;
        }
        AbstractC37304Hmt abstractC37304Hmt = (AbstractC37304Hmt) layoutInflaterFrom2.inflate(i3, viewGroup, false);
        c39319Imt.A0C = abstractC37304Hmt;
        float f = abstractC37304Hmt.A05;
        if (f != 1.0f) {
            snackbarContentLayout.A00.setTextColor(AbstractC135836Yl.A00(f, AbstractC41120JcV.A01(snackbarContentLayout, R.attr._name_removed__res_0x7f04024f), snackbarContentLayout.A00.getCurrentTextColor()));
        }
        abstractC37304Hmt.addView(snackbarContentLayout);
        ViewGroup.LayoutParams layoutParams = abstractC37304Hmt.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            c39319Imt.A07 = AbstractC36435HSq.A0Z(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
        abstractC37304Hmt.setAccessibilityLiveRegion(1);
        abstractC37304Hmt.setImportantForAccessibility(1);
        abstractC37304Hmt.setFitsSystemWindows(true);
        C0B9.A00(abstractC37304Hmt, new C36573HZf(c39319Imt, 2));
        AbstractC36437HSs.A1K(abstractC37304Hmt, c39319Imt, 16);
        c39319Imt.A0B = (AccessibilityManager) context.getSystemService("accessibility");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39319Imt.A00 = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((SnackbarContentLayout) c39319Imt.A0C.getChildAt(0)).A01.setText(charSequence);
        ((AbstractC41920Jrl) c39319Imt).A00 = i;
        return c39319Imt;
    }

    public static C39319Imt A01(View view, int i) {
        return A00(null, view, view.getResources().getText(i), 0);
    }

    @Override // p000X.AbstractC41920Jrl
    public int A04() {
        int i = super.A00;
        if (i == -2) {
            return -2;
        }
        int i2 = Build.VERSION.SDK_INT;
        boolean z = this.A02;
        if (i2 >= 29) {
            return this.A00.getRecommendedTimeoutMillis(i, AbstractC36437HSs.A03(z ? 1 : 0) | 1 | 2);
        }
        if (z && this.A00.isTouchExplorationEnabled()) {
            return -2;
        }
        return i;
    }

    public void A0A(int i) {
        ((SnackbarContentLayout) AbstractC36436HSr.A0N(this.A0C)).A00.setTextColor(i);
    }

    public void A0B(int i) {
        this.A0C.setBackgroundTintList(ColorStateList.valueOf(i));
    }

    public void A0C(int i) {
        ((SnackbarContentLayout) AbstractC36436HSr.A0N(this.A0C)).A01.setTextColor(i);
    }

    public void A0D(View.OnClickListener onClickListener, CharSequence charSequence) {
        Button button = ((SnackbarContentLayout) this.A0C.getChildAt(0)).A00;
        if (TextUtils.isEmpty(charSequence) || onClickListener == null) {
            button.setVisibility(8);
            button.setOnClickListener(null);
            this.A02 = false;
        } else {
            this.A02 = true;
            button.setVisibility(0);
            button.setText(charSequence);
            K0A.A02(button, onClickListener, this, 89);
        }
    }
}
