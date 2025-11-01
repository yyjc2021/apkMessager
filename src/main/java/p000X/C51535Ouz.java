package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ouz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51535Ouz extends C4K7 {
    public Context A00;
    public C51286OpT A01;
    public List A02;
    public boolean A03;

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C51548OvE c51548OvE = (C51548OvE) c44c;
        C24750yX.A0G(c51548OvE, 0);
        ImageView imageView = c51548OvE.A00;
        Context context = this.A00;
        List list = this.A02;
        imageView.setImageDrawable(context.getDrawable(((C51286OpT) list.get(i)).A00));
        C51286OpT c51286OpT = this.A01;
        imageView.setColorFilter(context.getColor(c51286OpT.A00), PorterDuff.Mode.SRC_IN);
        TextView textView = c51548OvE.A01;
        textView.setText(((C51286OpT) list.get(i)).A01);
        textView.setTextColor(context.getColor(c51286OpT.A01));
        Number number = (Number) ((C51286OpT) list.get(i)).A02;
        if (number != null) {
            int iIntValue = number.intValue();
            TextView textView2 = c51548OvE.A02;
            if (textView2 != null) {
                textView2.setText(iIntValue);
            }
            Number number2 = (Number) c51286OpT.A02;
            if (number2 != null) {
                int iIntValue2 = number2.intValue();
                if (textView2 != null) {
                    textView2.setTextColor(context.getColor(iIntValue2));
                }
            }
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        boolean z = this.A03;
        List list = C44C.A0J;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int i2 = C01932._name_removed__res_0x7f1e037f;
        if (z) {
            i2 = C01932._name_removed__res_0x7f1e0380;
        }
        View viewInflate = layoutInflaterFrom.inflate(i2, viewGroup, false);
        C24750yX.A0C(viewInflate);
        C51548OvE c51548OvE = new C51548OvE(viewInflate);
        c51548OvE.A00 = (ImageView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b15e0);
        c51548OvE.A01 = (TextView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b15e1);
        c51548OvE.A02 = (TextView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b15e2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51548OvE;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A02.size();
    }
}
