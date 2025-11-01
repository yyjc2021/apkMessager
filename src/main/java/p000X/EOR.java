package p000X;

import android.widget.BaseAdapter;
import android.widget.Filter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes7.dex */
public final class EOR extends Filter {
    public FYK A00;
    public final C0M4 A01 = C271918d.A00(99403);

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        ImmutableList immutableListA02;
        FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        GIM gim = (GIM) this.A01.get();
        C473126d c473126dA00 = gim.A00.A00("generic friends selector");
        c473126dA00.A00 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        c473126dA00.A03 = charSequence == null ? "" : charSequence.toString();
        c473126dA00.A04 = GIM.A02;
        c473126dA00.A01 = EnumC473326g.A06;
        C56432fa c56432faA01 = gim.A01.A01(fbUserSessionA06, c473126dA00);
        ImmutableList.Builder builder = ImmutableList.builder();
        while (c56432faA01.hasNext()) {
            builder.add(c56432faA01.next());
        }
        ImmutableList immutableListBuild = builder.build();
        synchronized (EOR.class) {
            immutableListA02 = C1C4.A02(ImmutableList.builder(), immutableListBuild);
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        filterResults.values = immutableListA02;
        filterResults.count = immutableListA02.size();
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        FYK fyk;
        BaseAdapter baseAdapter;
        int i;
        if (filterResults == null || (fyk = this.A00) == null) {
            return;
        }
        List list = (List) filterResults.values;
        if (list == null || list.isEmpty()) {
            C0M4 c0m4 = fyk.A00;
            ((C32403FFy) c0m4.get()).A03.clear();
            baseAdapter = (BaseAdapter) c0m4.get();
            i = 1234274539;
        } else {
            C0M4 c0m42 = fyk.A00;
            ((C32403FFy) c0m42.get()).A03.clear();
            ((C32403FFy) c0m42.get()).A03.addAll(list);
            baseAdapter = (BaseAdapter) c0m42.get();
            i = 1306041954;
        }
        AbstractC17590kg.A00(baseAdapter, i);
    }
}
