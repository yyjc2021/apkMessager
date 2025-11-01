package p000X;

import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.K5p, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42387K5p implements InterfaceC76603fc {
    @Override // p000X.InterfaceC76603fc
    public /* bridge */ /* synthetic */ void ANs(Bundle bundle, Object obj) {
        ListView listView = (ListView) obj;
        C24750yX.A0I(listView, bundle);
        ListAdapter adapter = listView.getAdapter();
        bundle.putString("list_adapter_class", adapter == null ? StrictModeDI.empty : AnonymousClass001.A0Y(adapter));
    }

    @Override // p000X.InterfaceC76603fc
    public Class AYO() {
        return ListView.class;
    }
}
