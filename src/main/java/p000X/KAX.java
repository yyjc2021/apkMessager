package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;

/* loaded from: classes8.dex */
public final class KAX implements L0H {
    public Context A00;
    public Resources A01;
    public View A02;
    public View A03;
    public View A04;
    public ImageView A05;
    public LinearLayout A06;
    public TextView A07;
    public TextView A08;
    public CardView A09;
    public boolean A0A;
    public boolean A0B;

    @Override // p000X.InterfaceC44212Ksu
    /* renamed from: A00 */
    public void Cpr(JZ9 jz9) {
        ViewPropertyAnimator duration;
        int i;
        String strA01;
        Resources resources;
        int i2;
        JYM jym = (JYM) JZ9.A00(jz9);
        TextView textView = this.A07;
        String str = jym.A08;
        textView.setText(str);
        TextView textView2 = this.A08;
        if (textView2 != null) {
            String strA0l = "";
            if (AbstractC18400mB.A00.A00().intValue() != 1) {
                strA01 = AbstractC41088Jbx.A00(AbstractC41087Jbw.A00(jym));
                if (!TextUtils.isEmpty(strA01)) {
                    resources = this.A01;
                    i2 = 2132021775;
                    strA0l = AbstractC93744aC.A0l(resources, strA01, i2);
                }
                textView2.setText(strA0l);
            } else {
                strA01 = AbstractC41088Jbx.A01(AbstractC41087Jbw.A00(jym));
                if (!TextUtils.isEmpty(strA01)) {
                    resources = this.A01;
                    i2 = 2132021776;
                    strA0l = AbstractC93744aC.A0l(resources, strA01, i2);
                }
                textView2.setText(strA0l);
            }
        }
        this.A04.setContentDescription(AbstractC93744aC.A0l(this.A01, str, 2132024748));
        boolean z = jym.A0B;
        if (z != this.A0B) {
            CardView cardView = this.A09;
            int height = cardView.getHeight() + cardView.getPaddingBottom();
            if (z) {
                this.A06.setTranslationY(-height);
                this.A03.setVisibility(0);
                this.A02.setVisibility(8);
                if (this.A0A) {
                    ImageView imageView = this.A05;
                    int height2 = AbstractC36439HSu.A0F(imageView).getHeight();
                    imageView.setY(-imageView.getHeight());
                    AbstractC36436HSr.A0u(new HUM(this, 4), imageView.animate().y((height2 / 2) - imageView.getHeight()).setDuration(250L));
                    CardView cardView2 = this.A09;
                    cardView2.setY(cardView2.getHeight() + height2);
                    duration = cardView2.animate().y(AbstractC36436HSr.A0B(cardView2, height2 - cardView2.getHeight())).setDuration(250L);
                    i = 5;
                } else {
                    this.A09.setVisibility(0);
                    ImageView imageView2 = this.A05;
                    imageView2.setVisibility(0);
                    imageView2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                    this.A0B = z;
                }
            } else {
                this.A06.setY(AbstractC36439HSu.A0F(r3).getHeight() - r3.getHeight());
                this.A03.setVisibility(8);
                this.A02.setVisibility(0);
                ImageView imageView3 = this.A05;
                int height3 = AbstractC36439HSu.A0F(imageView3).getHeight();
                AbstractC36436HSr.A0u(new HUM(this, 6), imageView3.animate().y(-imageView3.getHeight()).setDuration(250L));
                duration = this.A09.animate().y(height3 + r0.getHeight()).setDuration(250L);
                i = 7;
            }
            AbstractC36436HSr.A0u(new HUM(this, i), duration);
            this.A0B = z;
        }
        this.A0A = true;
    }
}
