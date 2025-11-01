package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.text.BetterTextView;

/* renamed from: X.IjM */
/* loaded from: classes8.dex */
public final class C39216IjM extends CustomLinearLayout {
    public static final C28051Cd A01 = C18N.A0S(AbstractC28041Cc.A04, "invoice_creation_purchase_protection_nux_key");
    public final BetterTextView A00;

    public C39216IjM(Context context) throws Resources.NotFoundException {
        super(context, null, 0);
        A0E(C01932._name_removed__res_0x7f1e036f);
        this.A00 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b0bdf);
        Drawable drawable = context.getDrawable(C01903.invoice_information_box_background_drawable);
        if (drawable != null) {
            drawable.setTint(AbstractC22353AkE.A03(context, EnumC41571rt.A0C));
            BetterTextView betterTextView = this.A00;
            betterTextView.setBackground(drawable);
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19001b);
            int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(2132344837);
            betterTextView.setPadding(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2);
        }
        AbstractC36436HSr.A10(context, this.A00, EnumC41571rt.A20, C41601rw.A02);
    }
}
