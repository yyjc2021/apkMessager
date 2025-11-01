package p000X;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.messaging.composer.ComposerBarEditorActionBarContainerView;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.423, reason: invalid class name */
/* loaded from: classes3.dex */
public final class AnonymousClass423 {
    public Integer A00;
    public final int A01;
    public final Handler A02;
    public final C273418w A03;
    public final FbFrameLayout A04;
    public final Context A05;
    public final AnonymousClass422 A06;
    public final AnonymousClass424 A07;
    public final Runnable A08;

    public AnonymousClass423(Context context, AnonymousClass422 anonymousClass422, FbFrameLayout fbFrameLayout) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbFrameLayout, 2);
        this.A05 = context;
        this.A07 = new AnonymousClass424(this);
        this.A03 = C273518x.A00(65663);
        this.A02 = (Handler) AbstractC272018e.A05(16396);
        this.A04 = fbFrameLayout;
        this.A06 = anonymousClass422;
        this.A01 = context.getResources().getDimensionPixelSize(2132344832);
        this.A08 = new Runnable() { // from class: X.425
            public static final String __redex_internal_original_name = "ComposerBarTooltipController$tooltipDismissRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass423 anonymousClass423 = this.A00;
                FbFrameLayout fbFrameLayout2 = anonymousClass423.A04;
                fbFrameLayout2.removeAllViews();
                fbFrameLayout2.setVisibility(8);
                anonymousClass423.A00 = null;
            }
        };
    }

    public final void A00(Integer num) {
        Integer num2 = this.A00;
        if (num2 == null || num2 != num) {
            return;
        }
        FbFrameLayout fbFrameLayout = this.A04;
        fbFrameLayout.removeAllViews();
        fbFrameLayout.setVisibility(8);
        this.A00 = null;
    }

    public final boolean A01(C92454Ub c92454Ub) {
        View view;
        int i;
        if (this.A00 == null) {
            Handler handler = this.A02;
            Runnable runnable = this.A08;
            handler.removeCallbacks(runnable);
            FbFrameLayout fbFrameLayout = this.A04;
            fbFrameLayout.removeAllViews();
            AnonymousClass422 anonymousClass422 = this.A06;
            String str = c92454Ub.A04;
            if (str.equals("more_drawer")) {
                OneLineComposerView oneLineComposerView = anonymousClass422.A00;
                Set set = OneLineComposerView.A1Z;
                view = oneLineComposerView.A0a.A03;
            } else {
                boolean zEquals = str.equals("text");
                OneLineComposerView oneLineComposerView2 = anonymousClass422.A00;
                Set set2 = OneLineComposerView.A1Z;
                ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView = oneLineComposerView2.A0Y;
                view = !zEquals ? (View) composerBarEditorActionBarContainerView.A08.A0A.get(str) : composerBarEditorActionBarContainerView.A0D;
            }
            if (view != null && view.getVisibility() == 0) {
                Context context = this.A05;
                AnonymousClass424 anonymousClass424 = this.A07;
                C24750yX.A0G(anonymousClass424, 3);
                C91844Qm c91844Qm = new C91844Qm(context);
                c91844Qm.A0E(C01932._name_removed__res_0x7f1e0134);
                LinearLayout linearLayout = (LinearLayout) AbstractC07540Bh.A02(c91844Qm, R.id._name_removed__res_0x7f0b173d);
                c91844Qm.A01 = linearLayout;
                TextView textView = (TextView) AbstractC07540Bh.A02(c91844Qm, R.id._name_removed__res_0x7f0b1741);
                ImageView imageView = (ImageView) AbstractC07540Bh.A02(c91844Qm, R.id._name_removed__res_0x7f0b1740);
                c91844Qm.A00 = imageView;
                AbstractC07540Bh.A02(c91844Qm, R.id._name_removed__res_0x7f0b173e);
                textView.setText(c92454Ub.A05);
                imageView.setVisibility(0);
                linearLayout.setOnClickListener(new ViewOnClickListenerC92674Vk(c92454Ub, anonymousClass424, 3));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fbFrameLayout.addView(c91844Qm);
                this.A00 = c92454Ub.A02;
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int width = iArr[0] + (view.getWidth() / 2);
                C91844Qm.A00(c91844Qm);
                ImageView imageView2 = c91844Qm.A00;
                imageView2.measure(View.MeasureSpec.makeMeasureSpec(c91844Qm.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(c91844Qm.getMeasuredHeight(), Integer.MIN_VALUE));
                int measuredWidth = width - (imageView2.getMeasuredWidth() / 2);
                int i2 = c92454Ub.A00 + measuredWidth;
                ImageView imageView3 = c91844Qm.A00;
                ViewGroup.LayoutParams layoutParams = imageView3.getLayoutParams();
                String strA00 = AbstractC165597oP.A00(9);
                C24750yX.A0K(layoutParams, strA00);
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i2;
                imageView3.requestLayout();
                int width2 = fbFrameLayout.getWidth() / 2;
                C91844Qm.A00(c91844Qm);
                LinearLayout linearLayout2 = c91844Qm.A01;
                linearLayout2.measure(View.MeasureSpec.makeMeasureSpec(c91844Qm.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(c91844Qm.getMeasuredHeight(), Integer.MIN_VALUE));
                int measuredWidth2 = linearLayout2.getMeasuredWidth();
                C91844Qm.A00(c91844Qm);
                ImageView imageView4 = c91844Qm.A00;
                imageView4.measure(View.MeasureSpec.makeMeasureSpec(c91844Qm.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(c91844Qm.getMeasuredHeight(), Integer.MIN_VALUE));
                int measuredWidth3 = imageView4.getMeasuredWidth();
                int i3 = this.A01;
                int i4 = measuredWidth2 / 2;
                if (measuredWidth < (width2 + i3) - i4) {
                    i = 3;
                } else {
                    int i5 = (width2 - i3) + i4;
                    i = 17;
                    if (measuredWidth + measuredWidth3 > i5) {
                        i = 5;
                    }
                }
                LinearLayout linearLayout3 = c91844Qm.A01;
                ViewGroup.LayoutParams layoutParams2 = linearLayout3.getLayoutParams();
                C24750yX.A0K(layoutParams2, strA00);
                ((LinearLayout.LayoutParams) layoutParams2).gravity = i;
                linearLayout3.requestLayout();
                fbFrameLayout.setVisibility(0);
                handler.postDelayed(runnable, 6000L);
                return true;
            }
        }
        return false;
    }
}
