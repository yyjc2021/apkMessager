package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.quicksilver.views.loading.progress.CircularProgressView;
import com.facebook.quicksilver.views.loading.progress.ProgressTextView;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.D5e */
/* loaded from: classes6.dex */
public final class C27804D5e {
    public static final CallerContext A07 = CallerContext.A0B("LoadingIndicatorViewHolder");
    public View A00;
    public View A01;
    public ImageView A02;
    public TextView A03;
    public LithoView A04;
    public CircularProgressView A05;
    public ProgressTextView A06;

    public C27804D5e(View view) {
        this.A00 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0405);
        this.A01 = view.findViewById(R.id._name_removed__res_0x7f0b0407);
        this.A05 = (CircularProgressView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0cb5);
        this.A02 = (ImageView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0cb9);
        this.A06 = (ProgressTextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0cc1);
        this.A04 = (LithoView) view.findViewById(R.id._name_removed__res_0x7f0b0cc2);
        this.A03 = (TextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0cc3);
        this.A06.addTextChangedListener(new DEV(this, 11));
        this.A03.addTextChangedListener(new DEV(this, 12));
    }

    public final void A00() {
        this.A06.A00();
        CircularProgressView circularProgressView = this.A05;
        circularProgressView.A05 = 0;
        circularProgressView.A04 = 100;
        circularProgressView.A02 = 0.0f;
        circularProgressView.A01 = 0.0f;
        circularProgressView.A03 = 0.0f;
        circularProgressView.A00 = 0.0f;
        circularProgressView.invalidate();
    }

    public final void A01() {
        ProgressTextView progressTextView = this.A06;
        ValueAnimator valueAnimator = progressTextView.A02;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        progressTextView.setText(AbstractC93744aC.A0l(progressTextView.getContext().getResources(), 100, 2132023019));
        CircularProgressView circularProgressView = this.A05;
        if (!circularProgressView.A08) {
            circularProgressView.setProgress(circularProgressView.A04, 0);
            return;
        }
        List list = circularProgressView.A07;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).cancel();
            }
        }
        circularProgressView.A01 = 360.0f;
        circularProgressView.postInvalidate();
    }

    public final void A02(int i) {
        CircularProgressView circularProgressView = this.A05;
        int i2 = circularProgressView.A04;
        this.A06.setProgress(i2 > 0 ? (int) ((i * 100.0d) / i2) : 0, 20);
        circularProgressView.setProgress(i, 20);
    }

    public final void A03(Uri uri) {
        C53G c53gA0Q = AbstractC165627oS.A0Q();
        c53gA0Q.A04(C01872._name_removed__res_0x7f18025c);
        ((HTF) c53gA0Q).A05 = C53V.A05;
        ImageView imageView = this.A02;
        ((HTF) c53gA0Q).A04 = new JZA(imageView.getResources().getDimension(C01882._name_removed__res_0x7f190019), 0.0f, imageView.getContext().getColor(C01872._name_removed__res_0x7f180003), false);
        AbstractC1286864n.A01(uri, imageView, AbstractC22352AkD.A0G(c53gA0Q), A07);
    }
}
