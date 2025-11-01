package p000X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* renamed from: X.HmJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37278HmJ extends BaseAdapter {
    public int A00;
    public int A01;
    public LayoutInflater A02;
    public K2O A03;
    public boolean A04;
    public boolean A05;

    public static void A00(C37278HmJ c37278HmJ) {
        int i;
        K2O k2o = c37278HmJ.A03;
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
        c37278HmJ.A00 = i;
    }

    @Override // android.widget.Adapter
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public K2Q getItem(int i) {
        ArrayList arrayListA04;
        boolean z = this.A05;
        K2O k2o = this.A03;
        if (z) {
            k2o.A05();
            arrayListA04 = k2o.A08;
        } else {
            arrayListA04 = k2o.A04();
        }
        int i2 = this.A00;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return AbstractC36435HSq.A0n(arrayListA04, i);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayListA04;
        boolean z = this.A05;
        K2O k2o = this.A03;
        if (z) {
            k2o.A05();
            arrayListA04 = k2o.A08;
        } else {
            arrayListA04 = k2o.A04();
        }
        int i = this.A00;
        int size = arrayListA04.size();
        return i >= 0 ? size - 1 : size;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int i, View view, ViewGroup viewGroup) {
        boolean z;
        if (view == null) {
            view = this.A02.inflate(this.A01, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i2 = i - 1;
        int groupId2 = i2 >= 0 ? getItem(i2).getGroupId() : groupId;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.A03.A0E()) {
            z = groupId != groupId2;
        }
        ImageView imageView = listMenuItemView.A02;
        if (imageView != null) {
            if (!listMenuItemView.A0B) {
                int i3 = z ? 0 : 8;
                imageView.setVisibility(i3);
            }
        }
        InterfaceC44407KwB interfaceC44407KwB = (InterfaceC44407KwB) view;
        if (this.A04) {
            listMenuItemView.A0A = true;
            listMenuItemView.A0C = true;
        }
        interfaceC44407KwB.BTx(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        A00(this);
        super.notifyDataSetChanged();
    }
}
