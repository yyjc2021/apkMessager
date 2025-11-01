package p000X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9Bp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C193579Bp extends C62082rd {
    public static final String __redex_internal_original_name = "AvatarEndCallUpsellFragment";
    public C206079q2 A00;
    public final C0K4 A01 = AnonymousClass016.A01(new C22445All(this, 35));
    public final C0K4 A02 = AnonymousClass016.A01(AXY.A00);

    @NeverInline
    public C193579Bp() {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iAbf;
        int iA02 = C0DX.A02(-1891846197);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e01d3, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b01cd);
        C24750yX.A0C(viewFindViewById);
        C0K4 c0k4 = this.A01;
        ((TextView) viewFindViewById).setTextColor(((MigColorScheme) c0k4.getValue()).B7S());
        View viewFindViewById2 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b01cc);
        C24750yX.A0C(viewFindViewById2);
        ((TextView) viewFindViewById2).setTextColor(((MigColorScheme) c0k4.getValue()).BCT());
        View viewFindViewById3 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b01cb);
        C24750yX.A0C(viewFindViewById3);
        C273418w c273418wA02 = AbstractC29061Hl.A02(C18P.A0L(this), 66833);
        ((ImageView) viewFindViewById3).setImageResource(C01903.post_avatar_call_promo_full_body_group);
        View viewFindViewById4 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b01c8);
        C24750yX.A0C(viewFindViewById4);
        TextView textView = (TextView) viewFindViewById4;
        A8B.A01(textView, this, 4);
        Drawable background = textView.getBackground();
        if (background instanceof GradientDrawable) {
            C1928898c c1928898c = (C1928898c) C273418w.A0D(c273418wA02);
            C273418w.A0G(c1928898c.A01);
            boolean zA1X = C18N.A1X(C1CO.A0B(c1928898c.A00, 0), 36313901247504313L);
            GradientDrawable gradientDrawable = (GradientDrawable) background;
            MigColorScheme migColorScheme = (MigColorScheme) c0k4.getValue();
            if (zA1X) {
                gradientDrawable.setColor(migColorScheme.B7L());
                iAbf = ((MigColorScheme) c0k4.getValue()).B7S();
            } else {
                gradientDrawable.setColor(migColorScheme.BOc());
                iAbf = ((MigColorScheme) c0k4.getValue()).Abf();
            }
            textView.setTextColor(iAbf);
            gradientDrawable.mutate();
        }
        View viewFindViewById5 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b01c9);
        C24750yX.A0C(viewFindViewById5);
        ImageView imageView = (ImageView) viewFindViewById5;
        imageView.setImageDrawable(((C45761zk) this.A02.getValue()).A0A(EnumC34131dQ.A2J, ((MigColorScheme) c0k4.getValue()).AYk()));
        A8B.A01(imageView, this, 5);
        C0DX.A08(130450982, iA02);
        return viewInflate;
    }
}
