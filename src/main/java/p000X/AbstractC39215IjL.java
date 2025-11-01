package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbAutoFitTextView;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.FbImageView;

/* renamed from: X.IjL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC39215IjL extends CustomLinearLayout {
    public int A00;
    public View A01;
    public ViewGroup.MarginLayoutParams A02;
    public ViewGroup.MarginLayoutParams A03;
    public FbAutoFitTextView A04;
    public FbImageView A05;

    public AbstractC39215IjL(Context context) {
        String str;
        super(context);
        A0E(C01932._name_removed__res_0x7f1e00bf);
        this.A01 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1558);
        FbImageView fbImageView = (FbImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b14b2);
        C24750yX.A0G(fbImageView, 0);
        this.A05 = fbImageView;
        FbAutoFitTextView fbAutoFitTextView = (FbAutoFitTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b14b4);
        C24750yX.A0G(fbAutoFitTextView, 0);
        this.A04 = fbAutoFitTextView;
        fbAutoFitTextView.getPaint().setFakeBoldText(true);
        FbAutoFitTextView fbAutoFitTextView2 = this.A04;
        if (fbAutoFitTextView2 != null) {
            ViewGroup.LayoutParams layoutParams = fbAutoFitTextView2.getLayoutParams();
            C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            C24750yX.A0G(marginLayoutParams, 0);
            this.A03 = marginLayoutParams;
            this.A00 = marginLayoutParams.topMargin;
            FbImageView fbImageView2 = this.A05;
            if (fbImageView2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParamsA0Z = AbstractC36437HSs.A0Z(fbImageView2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                C24750yX.A0G(marginLayoutParamsA0Z, 0);
                this.A02 = marginLayoutParamsA0Z;
                C2KC.A01(this, C0RG.A00);
                return;
            }
            str = "glyphView";
        } else {
            str = "textView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void A0F(int i, int i2, int i3) throws Resources.NotFoundException {
        String str;
        FbImageView fbImageView = this.A05;
        if (fbImageView != null) {
            fbImageView.setImageResource(i);
            Context context = getContext();
            fbImageView.setColorFilter(context.getColor(C01872._name_removed__res_0x7f180003));
            Drawable background = fbImageView.getBackground();
            if (background == null) {
                throw AnonymousClass001.A0O();
            }
            background.setColorFilter(context.getColor(i2), PorterDuff.Mode.SRC_IN);
            String strA0v = ECG.A0v(context, i3);
            C24750yX.A0C(strA0v);
            setContentDescription(strA0v);
            FbAutoFitTextView fbAutoFitTextView = this.A04;
            if (fbAutoFitTextView != null) {
                fbAutoFitTextView.setText(strA0v);
                fbAutoFitTextView.A00 = C0CS.A02(fbAutoFitTextView.getContext(), context.getResources().getDimension(2132344832));
                int iA09 = AbstractC36437HSs.A09(context, 2132344832);
                fbImageView.setPadding(iA09, iA09, iA09, iA09);
                fbAutoFitTextView.setTextSize(context.getResources().getDimension(C01882._name_removed__res_0x7f190030));
                fbAutoFitTextView.setTextAlignment(4);
                ViewGroup.MarginLayoutParams marginLayoutParams = this.A03;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = 0;
                    int iA0J = AbstractC36435HSq.A0J(context.getResources(), C01882._name_removed__res_0x7f190075);
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = this.A02;
                    if (marginLayoutParams2 != null) {
                        ((ViewGroup.LayoutParams) marginLayoutParams2).width = iA0J;
                        ((ViewGroup.LayoutParams) marginLayoutParams2).height = iA0J;
                        return;
                    }
                    str = "imageViewparams";
                } else {
                    str = "textViewparams";
                }
            } else {
                str = "textView";
            }
        } else {
            str = "glyphView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void setScale(float f) {
        String str;
        View view = this.A01;
        if (view != null) {
            view.setScaleX(f);
            view.setScaleY(f);
            FbAutoFitTextView fbAutoFitTextView = this.A04;
            if (fbAutoFitTextView != null) {
                fbAutoFitTextView.A00 = C0CS.A02(fbAutoFitTextView.getContext(), AbstractC36436HSr.A01(AbstractC36437HSs.A0S(this)) * f);
                ViewGroup.MarginLayoutParams marginLayoutParams = this.A03;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = (int) (this.A00 * f);
                    invalidate();
                    return;
                }
                str = "textViewparams";
            } else {
                str = "textView";
            }
        } else {
            str = "stickerContainer";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
