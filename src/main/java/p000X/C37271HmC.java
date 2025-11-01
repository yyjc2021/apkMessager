package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.HmC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37271HmC extends ArrayAdapter {
    public final /* synthetic */ I00 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37271HmC(Context context, I00 i00, KQC[] kqcArr) {
        super(context, C01932._name_removed__res_0x7f1e0162, kqcArr);
        this.A00 = i00;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = View.inflate(getContext(), C01932._name_removed__res_0x7f1e0162, null);
        }
        I00 i00 = this.A00;
        KQC kqc = (KQC) i00.A01.getItem(i);
        TextView textViewA0B = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b05d8);
        if (kqc != null) {
            textViewA0B.setText(kqc.A01);
        }
        if (i00.A0A) {
            TextView textViewA0B2 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b05d6);
            if (kqc != null) {
                textViewA0B2.setText(kqc.A00);
                view.setContentDescription(AbstractC10760Rg.A0k(kqc.A01, " ", kqc.A00));
            }
        } else if (kqc != null) {
            view.setContentDescription(AbstractC10760Rg.A0k(kqc.A01, " ", kqc.A00));
        }
        return view;
    }
}
