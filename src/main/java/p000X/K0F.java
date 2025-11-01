package p000X;

import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import androidx.appcompat.widget.SearchView;
import androidx.preference.SeekBarPreference;

/* loaded from: classes8.dex */
public final class K0F implements View.OnKeyListener {

    /* renamed from: $t */
    public final int f2320$t;
    public final Object A00;

    public K0F(Object obj, int i) {
        this.f2320$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        switch (this.f2320$t) {
            case 0:
                SearchView searchView = (SearchView) this.A00;
                if (searchView.mSearchable == null) {
                    return false;
                }
                if (searchView.mSearchSrcTextView.isPopupShowing() && searchView.mSearchSrcTextView.getListSelection() != -1) {
                    return searchView.onSuggestionsKey(view, i, keyEvent);
                }
                if (TextUtils.getTrimmedLength(searchView.mSearchSrcTextView.getText()) == 0 || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i != 66) {
                    return false;
                }
                view.cancelLongPress();
                searchView.launchQuerySearch(0, null, AbstractC22356AkH.A0p(searchView.mSearchSrcTextView));
                return true;
            case 1:
                if (keyEvent.getAction() == 0) {
                    SeekBarPreference seekBarPreference = (SeekBarPreference) this.A00;
                    if ((seekBarPreference.A06 || (i != 21 && i != 22)) && i != 23 && i != 66) {
                        SeekBar seekBar = seekBarPreference.A04;
                        if (seekBar != null) {
                            return seekBar.onKeyDown(i, keyEvent);
                        }
                        Log.e("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
                        return false;
                    }
                }
                return false;
            default:
                if (i != 111 || keyEvent.getAction() != 0) {
                    return false;
                }
                ((C37940I1k) this.A00).A00.A07();
                return true;
        }
    }
}
