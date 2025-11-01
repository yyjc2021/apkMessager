package p000X;

import android.os.Bundle;
import com.facebook.messaging.search.filtertab.SearchFilterBottomsheetFragment;

/* renamed from: X.FnK, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33304FnK {
    public static final SearchFilterBottomsheetFragment A00(C23944BRv c23944BRv, HNU hnu, String str, int i, int i2) {
        AbstractC22360AkL.A1O(str, hnu);
        SearchFilterBottomsheetFragment searchFilterBottomsheetFragment = new SearchFilterBottomsheetFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("arg_bottomsheet_filter_pill_tab_position", i);
        bundleA0G.putInt("arg_bottomsheet_filter_pill_list_item_position", i2);
        bundleA0G.putString("arg_bottomsheet_filter_pill_session_id", str);
        if (c23944BRv != null) {
            bundleA0G.putString("arg_bottomsheet_filter_pill_query_list_item_title", c23944BRv.A01);
            bundleA0G.putString("arg_bottomsheet_filter_pill_query_list_item_value", c23944BRv.A02);
        }
        searchFilterBottomsheetFragment.A04 = hnu;
        searchFilterBottomsheetFragment.setArguments(bundleA0G);
        return searchFilterBottomsheetFragment;
    }
}
