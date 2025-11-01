package p000X;

import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* renamed from: X.HpK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37384HpK extends C37335Ho0 {
    public int A00;
    public int A01;
    public InterfaceC44410KwE A02;
    public MenuItem A03;

    @Override // p000X.C37335Ho0, android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        C37278HmJ c37278HmJ;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.A02 != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                c37278HmJ = (C37278HmJ) headerViewListAdapter.getWrappedAdapter();
            } else {
                c37278HmJ = (C37278HmJ) adapter;
                headersCount = 0;
            }
            K2Q item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition(AbstractC36435HSq.A0K(motionEvent), AbstractC36435HSq.A0L(motionEvent))) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= c37278HmJ.getCount()) ? null : c37278HmJ.getItem(i);
            MenuItem menuItem = this.A03;
            if (menuItem != item) {
                K2O k2o = c37278HmJ.A03;
                if (menuItem != null) {
                    this.A02.CAV(menuItem, k2o);
                }
                this.A03 = item;
                if (item != null) {
                    this.A02.CAU(item, k2o);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null) {
            if (i == this.A00) {
                if (listMenuItemView.isEnabled() && listMenuItemView.A09.hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (i == this.A01) {
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                }
                ((C37278HmJ) adapter).A03.A0D(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // p000X.C37335Ho0, android.widget.AbsListView, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-1450740429);
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(-1276008651, iA05);
        return zOnTouchEvent;
    }
}
