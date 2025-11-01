package p000X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewStub;
import android.widget.ProgressBar;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.ctabutton.PrimaryCtaButtonView;
import com.facebook.widget.text.BetterButton;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;

/* renamed from: X.Lyd */
/* loaded from: classes9.dex */
public abstract class AbstractC46369Lyd extends M2B {
    public View A00;
    public ProgressBar A01;
    public BetterButton A02;
    public BetterTextView A03;
    public boolean A04;
    public C5EU A05;
    public C0M4 A06;

    public static void A00(AbstractC46369Lyd abstractC46369Lyd) {
        abstractC46369Lyd.A06 = AbstractC22352AkD.A0J(abstractC46369Lyd.getContext(), 66203);
        abstractC46369Lyd.A05 = (C5EU) AbstractC272018e.A05(67704);
        abstractC46369Lyd.A0T(C01932._name_removed__res_0x7f1e0169);
        ViewStub viewStub = (ViewStub) AbstractC07540Bh.A02(abstractC46369Lyd, R.id._name_removed__res_0x7f0b035c);
        viewStub.setLayoutResource(abstractC46369Lyd instanceof PrimaryCtaButtonView ? C01932._name_removed__res_0x7f1e0674 : C01932._name_removed__res_0x7f1e052f);
        viewStub.inflate();
        abstractC46369Lyd.A02 = (BetterButton) AbstractC07540Bh.A02(abstractC46369Lyd, R.id._name_removed__res_0x7f0b0345);
        abstractC46369Lyd.A01 = (ProgressBar) AbstractC07540Bh.A02(abstractC46369Lyd, R.id._name_removed__res_0x7f0b1226);
        abstractC46369Lyd.A00 = AbstractC07540Bh.A02(abstractC46369Lyd, R.id._name_removed__res_0x7f0b0448);
        abstractC46369Lyd.A03 = AbstractC93764aE.A0P(abstractC46369Lyd, R.id._name_removed__res_0x7f0b05d3);
        C18P.A11(abstractC46369Lyd, (MigColorScheme) ECG.A0t(abstractC46369Lyd.A06));
        ProgressBar progressBar = abstractC46369Lyd.A01;
        Resources resources = abstractC46369Lyd.getResources();
        progressBar.setElevation(resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190008));
        abstractC46369Lyd.A00.setElevation(resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190008));
        abstractC46369Lyd.A03.setElevation(resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190008));
    }

    public void A0U() {
        this.A02.setAlpha(1.0f);
        this.A01.setVisibility(8);
    }

    public void A0V(CharSequence charSequence) {
        CharSequence transformation;
        BetterButton betterButton = this.A02;
        if (charSequence == null) {
            transformation = null;
        } else {
            C5EU c5eu = this.A05;
            Preconditions.checkNotNull(c5eu);
            transformation = c5eu.getTransformation(charSequence, this.A02);
        }
        betterButton.setText(transformation);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.A02.setEnabled(z);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.A02.setOnClickListener(onClickListener);
    }
}
