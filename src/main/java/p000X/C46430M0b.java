package p000X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbLinearLayout;

/* renamed from: X.M0b, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46430M0b extends FbLinearLayout {
    public final TextView A00;
    public final TextView A01;

    public C46430M0b(Context context) {
        super(context, null, 0);
        View.inflate(context, C01932._name_removed__res_0x7f1e0630, this);
        this.A00 = ECF.A0D(this, R.id._name_removed__res_0x7f0b0e58);
        this.A01 = ECF.A0D(this, R.id._name_removed__res_0x7f0b0e59);
    }

    public final void A00(String str) {
        Context context;
        EnumC41571rt enumC41571rt;
        TextView textView = this.A01;
        textView.setText(str);
        if (str.equals("DISCONNECTED")) {
            context = getContext();
            enumC41571rt = EnumC41571rt.A0z;
        } else {
            boolean zEquals = str.equals("CONNECTED");
            context = getContext();
            enumC41571rt = zEquals ? EnumC41571rt.A1G : EnumC41571rt.A05;
        }
        textView.setTextColor(AbstractC22353AkE.A03(context, enumC41571rt));
    }
}
