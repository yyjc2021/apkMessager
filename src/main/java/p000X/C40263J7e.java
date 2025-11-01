package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.J7e, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40263J7e {
    public int A00;
    public int A01;
    public Context A02;
    public Toolbar A03;
    public JMS A04;
    public ThreadKey A05;
    public Integer A06;
    public String A07;

    public final void A00() {
        Toolbar toolbar = this.A03;
        Drawable drawable = toolbar.getContext().getDrawable(C01892.msgr_ic_clear);
        if (drawable == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, drawable.mutate(), this.A01);
        toolbar.setBackgroundColor(this.A00);
        toolbar.A0O(drawable);
        toolbar.A0P(new ViewOnClickListenerC42204JzN(this));
        toolbar.A0K(2132025360);
        String str = this.A07;
        if (str != null) {
            TextView textView = (TextView) AbstractC22353AkE.A0G(toolbar, R.id._name_removed__res_0x7f0b0db6);
            textView.setTextSize(AbstractC49822Hj.A03(C29T.A08).textSizeSp);
            textView.setText(str);
            Integer num = this.A06;
            if (num != null) {
                textView.setTextColor(num.intValue());
            }
        }
    }
}
