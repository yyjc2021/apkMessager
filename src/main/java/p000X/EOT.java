package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.p109ui.DefaultSelfieCaptureUi;
import com.facebook.smartcapture.p109ui.XMDSSelfieCaptureUi;

/* loaded from: classes7.dex */
public final class EOT extends LinearLayout {
    public View.OnClickListener A00;

    public EOT(Context context, C41788JnZ c41788JnZ, DefaultSelfieCaptureUi defaultSelfieCaptureUi) {
        super(context);
        ECL.A0F(context, this);
        if (defaultSelfieCaptureUi != null) {
            ECH.A06(this).inflate(defaultSelfieCaptureUi instanceof XMDSSelfieCaptureUi ? C01932._name_removed__res_0x7f1e081e : C01932._name_removed__res_0x7f1e0710, (ViewGroup) this, true);
        }
        setOnClickListener(ViewOnClickListenerC34506Gae.A00);
        ECL.A0E(context, this, R.id._name_removed__res_0x7f0b186d);
        ImageView imageView = (ImageView) AbstractC165617oR.A0B(this, R.id._name_removed__res_0x7f0b0c00);
        imageView.setColorFilter(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040b8c));
        if (c41788JnZ != null) {
            imageView.setImageDrawable(c41788JnZ.A04().A04(context, SY2.A6a));
        }
        ViewOnClickListenerC34509Gah.A02(imageView, this, 62);
        ECI.A0C(this, R.id._name_removed__res_0x7f0b17a7).setTextColor(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040b8d));
        ECI.A0C(this, R.id._name_removed__res_0x7f0b17a6).setTextColor(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040b8d));
        A00(context, c41788JnZ != null ? c41788JnZ.A03(context) : null, R.id._name_removed__res_0x7f0b09d2, R.string._name_removed__res_0x7f140159, R.string._name_removed__res_0x7f140154);
        A00(context, c41788JnZ != null ? c41788JnZ.A01(context) : null, R.id._name_removed__res_0x7f0b09d3, R.string._name_removed__res_0x7f14015b, R.string._name_removed__res_0x7f140155);
        if (defaultSelfieCaptureUi != null) {
            ViewGroup viewGroup = (ViewGroup) AbstractC165617oR.A0B(this, R.id._name_removed__res_0x7f0b0cad);
            if (defaultSelfieCaptureUi instanceof XMDSSelfieCaptureUi) {
                return;
            }
            C24750yX.A0G(viewGroup, 0);
            View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e070e, viewGroup, false);
            if (viewInflate != null) {
                viewGroup.addView(viewInflate, 0);
            }
        }
    }

    private final void A00(Context context, Drawable drawable, int i, int i2, int i3) {
        View viewRequireViewById = requireViewById(i);
        C24750yX.A0C(viewRequireViewById);
        ImageView imageView = (ImageView) AbstractC165617oR.A0B(viewRequireViewById, R.id._name_removed__res_0x7f0b0c03);
        imageView.setColorFilter(AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040bea));
        int iA01 = AbstractC41984JtF.A01(context, R.attr._name_removed__res_0x7f040be9);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(iA01);
        imageView.setBackground(gradientDrawable);
        imageView.setImageDrawable(drawable);
        TextView textViewA0C = ECI.A0C(viewRequireViewById, R.id._name_removed__res_0x7f0b17a9);
        textViewA0C.setText(i2);
        Context contextA0B = AbstractC93734aB.A0B(this);
        textViewA0C.setTextColor(AbstractC41984JtF.A01(contextA0B, R.attr._name_removed__res_0x7f040b8d));
        TextView textViewA0C2 = ECI.A0C(viewRequireViewById, R.id._name_removed__res_0x7f0b17a8);
        textViewA0C2.setText(i3);
        textViewA0C2.setTextColor(AbstractC41984JtF.A01(contextA0B, R.attr._name_removed__res_0x7f040b8e));
    }
}
