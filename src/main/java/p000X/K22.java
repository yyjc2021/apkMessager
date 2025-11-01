package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;

/* loaded from: classes8.dex */
public abstract class K22 implements InterfaceC44602KzM, InterfaceC44546KyS, AdapterView.OnItemClickListener {
    public Rect A00;

    public static int A01(Context context, ListAdapter listAdapter, int i) {
        FrameLayout frameLayoutA08 = null;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        View view = null;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = listAdapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            if (frameLayoutA08 == null) {
                frameLayoutA08 = AbstractC22352AkD.A08(context);
            }
            view = listAdapter.getView(i4, view, frameLayoutA08);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i) {
                return i;
            }
            if (measuredWidth > i2) {
                i2 = measuredWidth;
            }
        }
        return i2;
    }

    public void A02(boolean z) {
        if (this instanceof ViewOnKeyListenerC37370Hot) {
            ((ViewOnKeyListenerC37370Hot) this).A0C.A04 = z;
        } else {
            ((ViewOnKeyListenerC37369Hos) this).A0J = z;
        }
    }

    @Override // p000X.InterfaceC44602KzM
    public boolean AGl(K2Q k2q) {
        return false;
    }

    @Override // p000X.InterfaceC44602KzM
    public boolean ASq(K2Q k2q) {
        return false;
    }

    @Override // p000X.InterfaceC44602KzM
    public void BTd(Context context, K2O k2o) {
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        ListAdapter wrappedAdapter = listAdapter;
        if (listAdapter instanceof HeaderViewListAdapter) {
            wrappedAdapter = ((HeaderViewListAdapter) wrappedAdapter).getWrappedAdapter();
        }
        ((C37278HmJ) wrappedAdapter).A03.A0I((MenuItem) listAdapter.getItem(i), this, AbstractC36437HSs.A05(this instanceof ViewOnKeyListenerC37369Hos ? 0 : 1));
    }
}
