package p000X;

import com.facebook.widget.listview.BetterListView;
import java.util.Map;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.H5m, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35874H5m implements InterfaceC182428iC {
    public BetterListView A00;
    public Map A01;

    @Override // p000X.InterfaceC182428iC
    public int getCount() {
        BetterListView betterListView = this.A00;
        if (betterListView.getAdapter() == null) {
            return 0;
        }
        return betterListView.getAdapter().getCount();
    }
}
