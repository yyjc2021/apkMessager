package p000X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.facebook.bugreporter.activity.chooser.ChooserOption;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LJL extends BaseAdapter {
    public ImmutableList A00;

    @Override // android.widget.Adapter
    public int getCount() {
        return this.A00.size();
    }

    @Override // android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int i) {
        return this.A00.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        LayoutInflater layoutInflaterA06 = ECH.A06(viewGroup);
        if (view == null) {
            view = layoutInflaterA06.inflate(C01932._name_removed__res_0x7f1e011a, viewGroup, false);
        }
        ChooserOption chooserOption = (ChooserOption) this.A00.get(i);
        view.setTag(chooserOption);
        TextView textViewA0B = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b1707);
        TextView textViewA0B2 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b15ba);
        textViewA0B.setText(chooserOption.A02);
        int i2 = chooserOption.A01;
        if (i2 != 0) {
            textViewA0B2.setVisibility(0);
            textViewA0B2.setText(i2);
            return view;
        }
        textViewA0B2.setText("");
        textViewA0B2.setVisibility(8);
        return view;
    }
}
