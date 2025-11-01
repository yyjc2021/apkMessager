package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.facebook.browser.lite.chrome.container.ChromeUrlBar;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import java.util.regex.Pattern;

/* renamed from: X.NbA, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48797NbA implements View.OnClickListener {
    public View A00;
    public final /* synthetic */ ChromeUrlBar A01;

    public ViewOnClickListenerC48797NbA(View view, ChromeUrlBar chromeUrlBar) {
        this.A01 = chromeUrlBar;
        this.A00 = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        InterfaceC50561OYr interfaceC50561OYr;
        int i2;
        int i3;
        int i4;
        int i5;
        int iA05 = C0DX.A05(743508668);
        ChromeUrlBar chromeUrlBar = this.A01;
        if (ChromeUrlBar.A01(chromeUrlBar) == C0RG.A00 || (interfaceC50561OYr = chromeUrlBar.A0C) == null) {
            i = -1601230715;
        } else {
            View viewA06 = AbstractC44810L6p.A06((LayoutInflater) interfaceC50561OYr.getActivity().getSystemService("layout_inflater"), C01932._name_removed__res_0x7f1e06fc);
            Context context = chromeUrlBar.A00;
            viewA06.setBackgroundDrawable(context.getResources().getDrawable(C01892.browser_menu_bg_le));
            int dimension = (int) context.getResources().getDimension(C01882._name_removed__res_0x7f19000e);
            viewA06.setPadding(dimension, viewA06.getPaddingTop(), dimension, viewA06.getPaddingBottom());
            View view2 = this.A00;
            Pattern pattern = AbstractC48728NNx.A01;
            int[] iArr = new int[2];
            view2.getLocationInWindow(iArr);
            int dimension2 = (int) context.getResources().getDimension(C01882._name_removed__res_0x7f19000e);
            int height = (iArr[1] + view2.getHeight()) - ((int) context.getResources().getDimension(2132344832));
            PopupWindow popupWindow = new PopupWindow(viewA06, view2.getWidth() - (dimension2 * 2), -2, true);
            chromeUrlBar.A06 = popupWindow;
            ImageView imageViewA0Q = AbstractC36436HSr.A0Q(viewA06, R.id._name_removed__res_0x7f0b1404);
            TextView textViewA0B = AbstractC165607oQ.A0B(viewA06, R.id._name_removed__res_0x7f0b1405);
            TextView textViewA0B2 = AbstractC165607oQ.A0B(viewA06, R.id._name_removed__res_0x7f0b1402);
            TextView textViewA0B3 = AbstractC165607oQ.A0B(viewA06, R.id._name_removed__res_0x7f0b1403);
            switch (ChromeUrlBar.A01(chromeUrlBar).intValue()) {
                case 1:
                case 2:
                    i2 = C01892.fb_ic_privacy_filled_24;
                    i3 = C01872._name_removed__res_0x7f18022e;
                    i4 = R.string._name_removed__res_0x7f14018c;
                    i5 = R.string._name_removed__res_0x7f140189;
                    break;
                case 3:
                case 4:
                    i2 = C01892.fb_ic_info_circle_filled_24;
                    i3 = C01872._name_removed__res_0x7f180230;
                    i4 = R.string._name_removed__res_0x7f14018a;
                    i5 = R.string._name_removed__res_0x7f140187;
                    break;
                case 5:
                case 6:
                    i2 = C01892.fb_ic_caution_triangle_filled_24;
                    i3 = C01872._name_removed__res_0x7f18020b;
                    i4 = R.string._name_removed__res_0x7f14018b;
                    i5 = R.string._name_removed__res_0x7f140188;
                    break;
                default:
                    i = -1883150343;
                    break;
            }
            imageViewA0Q.setImageResource(i2);
            AbstractC44811L6q.A0s(context, imageViewA0Q, i3);
            AbstractC36436HSr.A14(context.getResources(), textViewA0B, i4);
            textViewA0B.setTextAppearance(C01942._name_removed__res_0x7f1f0443);
            AbstractC36436HSr.A14(context.getResources(), textViewA0B2, i5);
            textViewA0B2.setTextAppearance(C01942._name_removed__res_0x7f1f0406);
            textViewA0B3.setTextAppearance(C01942._name_removed__res_0x7f1f0413);
            ViewOnClickListenerC48816NbT.A00(textViewA0B3, this, popupWindow, 8);
            chromeUrlBar.A06.showAtLocation(view2, 0, dimension2, height);
            i = -1883150343;
        }
        C0DX.A0B(i, iA05);
    }
}
