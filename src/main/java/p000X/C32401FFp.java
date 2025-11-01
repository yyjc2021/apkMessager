package p000X;

import android.widget.ListAdapter;
import com.facebook.widget.listview.BetterListView;
import com.facebook.widget.listview.EmptyListViewItem;
import com.google.common.base.Preconditions;

/* renamed from: X.FFp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32401FFp extends HTS {
    public EON A00;
    public NCK A01;
    public C33846Fwo A02;
    public BetterListView A03;
    public EmptyListViewItem A04;

    public static void A00(C32401FFp c32401FFp, C30601EVp c30601EVp) {
        EON eon = (EON) c30601EVp.A0C.get();
        c32401FFp.A00 = eon;
        c32401FFp.A03.setAdapter((ListAdapter) eon);
    }

    public void A01() {
        this.A04.A0G(false);
        this.A04.setVisibility(8);
        this.A04.A0E(2132020776);
        this.A03.setVisibility(0);
    }

    public void A02(Integer num, String str) {
        Preconditions.checkNotNull(num);
        int iIntValue = num.intValue();
        EmptyListViewItem emptyListViewItem = this.A04;
        if (iIntValue != 0) {
            if (str == null) {
                emptyListViewItem.A0E(2132020776);
            } else {
                emptyListViewItem.A0F(str);
            }
            this.A04.A0G(false);
        } else {
            if (str == null) {
                emptyListViewItem.A0E(2132020781);
            } else {
                emptyListViewItem.A0F(str);
            }
            this.A04.A0G(true);
        }
        this.A04.setVisibility(0);
        this.A03.setVisibility(8);
    }
}
