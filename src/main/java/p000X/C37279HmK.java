package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* renamed from: X.HmK */
/* loaded from: classes8.dex */
public final class C37279HmK extends BaseAdapter {
    public int A00 = -1;
    public final /* synthetic */ K21 A01;

    public C37279HmK(K21 k21) {
        this.A01 = k21;
        A00();
    }

    private void A00() {
        int i;
        K2O k2o = this.A01.A05;
        K2Q k2q = k2o.A04;
        if (k2q != null) {
            k2o.A05();
            ArrayList arrayList = k2o.A08;
            int size = arrayList.size();
            i = 0;
            while (i < size) {
                if (arrayList.get(i) == k2q) {
                    break;
                } else {
                    i++;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        this.A00 = i;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        K2O k2o = this.A01.A05;
        k2o.A05();
        int size = k2o.A08.size();
        return this.A00 < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int i) {
        K2O k2o = this.A01.A05;
        k2o.A05();
        ArrayList arrayList = k2o.A08;
        int i2 = this.A00;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return AbstractC36435HSq.A0n(arrayList, i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            K21 k21 = this.A01;
            view = k21.A02.inflate(k21.A00, viewGroup, false);
        }
        InterfaceC44407KwB interfaceC44407KwB = (InterfaceC44407KwB) view;
        K2O k2o = this.A01.A05;
        k2o.A05();
        ArrayList arrayList = k2o.A08;
        int i2 = this.A00;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        interfaceC44407KwB.BTx(AbstractC36435HSq.A0n(arrayList, i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        A00();
        super.notifyDataSetChanged();
    }
}
