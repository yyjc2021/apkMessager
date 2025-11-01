package p000X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarTitleStyle;

/* loaded from: classes9.dex */
public final class MY3 {
    public Context A00;
    public Toolbar A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C47825Mos A04;
    public InterfaceC50571OZg A05;

    public void A00(PaymentsTitleBarTitleStyle paymentsTitleBarTitleStyle, String str, int i) {
        int iOrdinal = paymentsTitleBarTitleStyle.ordinal();
        if (iOrdinal == 0) {
            this.A05.D5Z(str);
            return;
        }
        if (iOrdinal == 1) {
            TextView textViewA0B = AbstractC165607oQ.A0B(this.A01, R.id._name_removed__res_0x7f0b173c);
            textViewA0B.setText(str);
            textViewA0B.setCompoundDrawablesWithIntrinsicBounds(i, 0, 0, 0);
            AbstractC49542Gf.A03(textViewA0B);
            C0AH.A0I(textViewA0B, true);
            C43911wQ.A02(textViewA0B.getTypeface(), textViewA0B, C0RG.A00, C0RG.A0N);
            textViewA0B.setTextColor(AbstractC44810L6p.A0H(this.A03).A1C(this.A00).A09());
            textViewA0B.setTextSize(0, r1.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190014));
            return;
        }
        if (iOrdinal != 2) {
            throw AnonymousClass002.A05(paymentsTitleBarTitleStyle, "Invalid titleBarTitleStyle provided: ", AnonymousClass001.A0k());
        }
        if (i > 0) {
            ImageView imageViewA0Q = AbstractC36436HSr.A0Q(this.A01, R.id._name_removed__res_0x7f0b1714);
            imageViewA0Q.setImageResource(i);
            imageViewA0Q.setVisibility(0);
        }
        TextView textViewA0B2 = AbstractC165607oQ.A0B(this.A01, R.id._name_removed__res_0x7f0b173c);
        textViewA0B2.setText(str);
        C0AH.A0I(textViewA0B2, true);
        C37244Hle c37244Hle = (C37244Hle) textViewA0B2.getLayoutParams();
        c37244Hle.A00 = 16;
        textViewA0B2.setLayoutParams(c37244Hle);
        C43911wQ.A02(textViewA0B2.getTypeface(), textViewA0B2, C0RG.A00, C0RG.A0C);
        HTL htlA0H = AbstractC44810L6p.A0H(this.A03);
        Context context = this.A00;
        C48719NNc.A02(textViewA0B2, htlA0H.A1C(context));
        PaymentsTitleBarViewStub paymentsTitleBarViewStub = this.A04.A00;
        ViewGroup.LayoutParams layoutParams = paymentsTitleBarViewStub.getLayoutParams();
        layoutParams.height = paymentsTitleBarViewStub.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002a);
        paymentsTitleBarViewStub.setLayoutParams(layoutParams);
        this.A01.setPadding(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190009), 0, AbstractC36437HSs.A09(context, C01882._name_removed__res_0x7f190009), 0);
        this.A01.setMinimumHeight(AbstractC36437HSs.A09(context, C01882._name_removed__res_0x7f19002a));
    }
}
