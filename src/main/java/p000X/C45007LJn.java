package p000X;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.LJn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45007LJn extends RelativeLayout {
    public OX2 A00;

    public C45007LJn() {
        super(null, null, 0);
        View.inflate(getContext(), C01932._name_removed__res_0x7f1e06a1, this);
    }

    public final void A00(OX2 ox2, String str, String str2, String str3, String str4, String str5) {
        this.A00 = ox2;
        ViewOnClickListenerC48815NbS.A01(AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0d51), this, 54);
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0d53);
        C24750yX.A0K(viewA02, AbstractC36434HSp.A00(366));
        ImageView imageView = (ImageView) viewA02;
        if (str != null) {
            imageView.setImageURI(C0C4.A04(str));
        }
        View viewA022 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0d56);
        C24750yX.A0K(viewA022, "null cannot be cast to non-null type com.facebook.widget.text.BetterTextView");
        TextView textView = (TextView) viewA022;
        Resources resources = getResources();
        String strA0k = AbstractC93744aC.A0k(resources, 2132031314);
        if (str2 == null) {
            str2 = strA0k;
        }
        textView.setText(str2);
        View viewA023 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0d54);
        C24750yX.A0K(viewA023, "null cannot be cast to non-null type com.facebook.widget.text.BetterTextView");
        TextView textView2 = (TextView) viewA023;
        String strA0k2 = AbstractC93744aC.A0k(resources, 2132031307);
        if (str3 == null) {
            str3 = strA0k2;
        }
        textView2.setText(str3);
        View viewA024 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0d55);
        C24750yX.A0K(viewA024, "null cannot be cast to non-null type com.facebook.widget.text.BetterTextView");
        TextView textView3 = (TextView) viewA024;
        String strA0k3 = AbstractC93744aC.A0k(resources, 2132031308);
        if (str4 == null) {
            str4 = strA0k3;
        }
        textView3.setText(str4);
        View viewA025 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0d52);
        C24750yX.A0K(viewA025, "null cannot be cast to non-null type com.facebook.widget.text.BetterTextView");
        TextView textView4 = (TextView) viewA025;
        String strA0k4 = AbstractC93744aC.A0k(resources, 2132031305);
        if (str5 == null) {
            str5 = strA0k4;
        }
        textView4.setText(str5);
        ViewOnClickListenerC48815NbS.A01(textView4, this, 55);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C0DX.A0B(-1718209531, C0DX.A05(1712530337));
        return true;
    }
}
