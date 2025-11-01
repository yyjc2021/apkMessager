package p000X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.loadingindicator.LoadingIndicatorView;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OCR implements Runnable {
    public static final String __redex_internal_original_name = "LoadingIndicatorView$1";
    public final /* synthetic */ OSE A00;
    public final /* synthetic */ LoadingIndicatorView A01;

    public OCR(OSE ose, LoadingIndicatorView loadingIndicatorView) {
        this.A01 = loadingIndicatorView;
        this.A00 = ose;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        LinearLayout.LayoutParams layoutParams;
        LoadingIndicatorView loadingIndicatorView = this.A01;
        OSE ose = this.A00;
        Integer num = loadingIndicatorView.A0C;
        Integer num2 = C0RG.A00;
        if (num == num2) {
            if (loadingIndicatorView.A0A == null) {
                Integer num3 = loadingIndicatorView.A0B;
                int i = C01932._name_removed__res_0x7f1e0399;
                if (num3 == num2) {
                    i = C01932._name_removed__res_0x7f1e0397;
                }
                View viewA06 = AbstractC44810L6p.A06(ECH.A06(loadingIndicatorView), i);
                loadingIndicatorView.addView(viewA06, new FrameLayout.LayoutParams(-1, -1, 17));
                MU5 mu5 = new MU5();
                mu5.A00 = viewA06;
                mu5.A02 = (TextView) AbstractC07540Bh.A02(viewA06, R.id._name_removed__res_0x7f0b07da);
                mu5.A03 = (TextView) AbstractC07540Bh.A02(viewA06, R.id._name_removed__res_0x7f0b130e);
                mu5.A01 = (ImageView) AbstractC07540Bh.A02(viewA06, R.id._name_removed__res_0x7f0b07d2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                loadingIndicatorView.A0A = mu5;
                mu5.A02.setGravity(num3 == num2 ? 0 : 17);
                loadingIndicatorView.A0A.A02.setTextColor(loadingIndicatorView.A00);
                loadingIndicatorView.A0A.A01.setImageResource(loadingIndicatorView.A02);
                ImageView imageView = loadingIndicatorView.A0A.A01;
                int i2 = loadingIndicatorView.A04;
                int i3 = loadingIndicatorView.A01;
                if (num3 == num2) {
                    C37245Hlf c37245Hlf = new C37245Hlf(i2, i3);
                    c37245Hlf.A00 = -1;
                    layoutParams = c37245Hlf;
                } else {
                    layoutParams = new LinearLayout.LayoutParams(i2, i3);
                }
                imageView.setLayoutParams(layoutParams);
                int i4 = loadingIndicatorView.A06;
                int i5 = loadingIndicatorView.A05;
                loadingIndicatorView.A06 = i4;
                loadingIndicatorView.A05 = i5;
                MU5 mu52 = loadingIndicatorView.A0A;
                if (mu52 != null) {
                    mu52.A00.setPadding(0, i4, 0, i5);
                }
            }
            loadingIndicatorView.A0A.A02.setText(loadingIndicatorView.A0D);
            loadingIndicatorView.A0A.A03.setText(loadingIndicatorView.A0E);
            ViewOnClickListenerC48816NbT.A00(loadingIndicatorView.A0A.A00, loadingIndicatorView, ose, 45);
            loadingIndicatorView.A0A.A03.setVisibility(0);
            LoadingIndicatorView.A01(loadingIndicatorView, C0RG.A01, false);
        }
    }
}
