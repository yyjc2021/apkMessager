package p000X;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController$RecycleListView;

/* loaded from: classes8.dex */
public final class K1I implements AdapterView.OnItemClickListener {
    public final /* synthetic */ C40243J6g A00;
    public final /* synthetic */ AlertController$RecycleListView A01;
    public final /* synthetic */ C41643Jkz A02;

    public K1I(C40243J6g c40243J6g, AlertController$RecycleListView alertController$RecycleListView, C41643Jkz c41643Jkz) {
        this.A00 = c40243J6g;
        this.A01 = alertController$RecycleListView;
        this.A02 = c41643Jkz;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C40243J6g c40243J6g = this.A00;
        boolean[] zArr = c40243J6g.A0R;
        if (zArr != null) {
            zArr[i] = this.A01.isItemChecked(i);
        }
        c40243J6g.A0B.onClick(this.A02.A0Q, i, this.A01.isItemChecked(i));
    }
}
