package p000X;

import android.content.res.Resources;
import android.view.View;
import com.facebook.widget.loadingindicator.LoadingIndicatorState;
import com.facebook.widget.loadingindicator.LoadingIndicatorView;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class MZG {
    public View A00;
    public LoadingIndicatorView A01;

    public void A00() {
        LoadingIndicatorView.A01(this.A01, C0RG.A0C, false);
        View view = this.A00;
        view.setVisibility(0);
        view.setAlpha(1.0f);
    }

    public void A01() {
        this.A01.A0U();
        View view = this.A00;
        view.setVisibility(4);
        view.setAlpha(0.2f);
    }

    public void A02(OSE ose) throws Resources.NotFoundException {
        Integer num = C0RG.A01;
        String string = this.A00.getContext().getString(2132023194);
        Preconditions.checkNotNull(string, "Error message cannot be null.");
        LoadingIndicatorState loadingIndicatorState = new LoadingIndicatorState();
        loadingIndicatorState.A01 = num;
        loadingIndicatorState.A02 = string;
        loadingIndicatorState.A03 = null;
        loadingIndicatorState.A00 = 0;
        this.A01.A0V(ose, loadingIndicatorState);
    }
}
