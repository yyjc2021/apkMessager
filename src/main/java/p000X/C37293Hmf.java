package p000X;

import android.app.SearchableInfo;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import android.widget.Filter;
import androidx.appcompat.widget.SearchView;

/* renamed from: X.Hmf */
/* loaded from: classes8.dex */
public final class C37293Hmf extends Filter {
    public InterfaceC44412KwG A00;

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.A00.AIW((Cursor) obj);
    }

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorA01;
        String suggestAuthority;
        ViewOnClickListenerC37415Hq9 viewOnClickListenerC37415Hq9 = (ViewOnClickListenerC37415Hq9) this.A00;
        String string = charSequence == null ? "" : charSequence.toString();
        SearchView searchView = viewOnClickListenerC37415Hq9.A0B;
        Cursor cursor = null;
        if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
            try {
                SearchableInfo searchableInfo = viewOnClickListenerC37415Hq9.A08;
                String[] strArr = null;
                if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
                    cursorA01 = null;
                } else {
                    Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
                    String suggestPath = searchableInfo.getSuggestPath();
                    if (suggestPath != null) {
                        builderFragment.appendEncodedPath(suggestPath);
                    }
                    builderFragment.appendPath("search_suggest_query");
                    String suggestSelection = searchableInfo.getSuggestSelection();
                    if (suggestSelection != null) {
                        strArr = new String[]{string};
                    } else {
                        builderFragment.appendPath(string);
                    }
                    builderFragment.appendQueryParameter("limit", String.valueOf(50));
                    cursorA01 = C09J.A01(viewOnClickListenerC37415Hq9.A09.getContentResolver(), builderFragment.build(), suggestSelection, null, null, strArr, 1825540651);
                }
                if (cursorA01 != null) {
                    cursorA01.getCount();
                    cursor = cursorA01;
                }
            } catch (RuntimeException e) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e);
            }
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursor != null) {
            filterResults.count = cursor.getCount();
        } else {
            filterResults.count = 0;
            cursor = null;
        }
        filterResults.values = cursor;
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        InterfaceC44412KwG interfaceC44412KwG = this.A00;
        Cursor cursor = ((AbstractC37283HmO) interfaceC44412KwG).A02;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        interfaceC44412KwG.AEU((Cursor) obj);
    }
}
