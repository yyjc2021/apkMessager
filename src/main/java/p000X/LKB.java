package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.HubFormButtonView;
import com.facebook.resources.p103ui.FbSwitch;
import com.facebook.resources.p103ui.FbTextView;

/* loaded from: classes9.dex */
public final class LKB extends ConstraintLayout implements OS4 {
    public View A00;
    public HubFormButtonView A01;
    public FbSwitch A02;
    public FbTextView A03;
    public FbTextView A04;

    public LKB(Context context) {
        super(context);
        View.inflate(context, C01932._name_removed__res_0x7f1e0290, this);
        this.A04 = AbstractC36435HSq.A0z(this, R.id._name_removed__res_0x7f0b1450);
        this.A03 = AbstractC36435HSq.A0z(this, R.id._name_removed__res_0x7f0b068e);
        this.A02 = (FbSwitch) findViewById(R.id._name_removed__res_0x7f0b0682);
        this.A00 = findViewById(R.id._name_removed__res_0x7f0b06e5);
        this.A01 = (HubFormButtonView) findViewById(R.id._name_removed__res_0x7f0b12de);
    }

    public void A05() {
        FbTextView fbTextView = this.A03;
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(fbTextView);
        marginLayoutParamsA0i.setMargins(marginLayoutParamsA0i.leftMargin, marginLayoutParamsA0i.topMargin, marginLayoutParamsA0i.rightMargin, AbstractC36437HSs.A0S(this).getDimensionPixelSize(C01882._name_removed__res_0x7f19001a));
        fbTextView.setLayoutParams(marginLayoutParamsA0i);
        this.A01.setVisibility(8);
        this.A00.setVisibility(8);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.A01.setOnClickListener(onClickListener);
    }
}
