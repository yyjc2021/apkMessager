package p000X;

import androidx.appcompat.widget.SearchView;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class G7q {
    public final /* synthetic */ EVk A00;

    public G7q(EVk eVk) {
        this.A00 = eVk;
    }

    public void A00(ImmutableList immutableList) {
        EVq eVq;
        SearchView searchView;
        EVk eVk = this.A00;
        C33763FvJ c33763FvJ = eVk.A05;
        if (c33763FvJ == null || !((searchView = (eVq = c33763FvJ.A00).A03) == null || searchView.getVisibility() != 0 || AbstractC29281Ij.A0A(eVq.A03.mSearchSrcTextView.getText()))) {
            EVk.A04(eVk, immutableList);
        }
    }
}
