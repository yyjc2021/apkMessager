package p000X;

import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;

/* loaded from: classes8.dex */
public final class KQW implements Runnable {
    public static final String __redex_internal_original_name = "Toolbar$2";
    public final /* synthetic */ Toolbar A00;

    public KQW(Toolbar toolbar) {
        this.A00 = toolbar;
    }

    @Override // java.lang.Runnable
    public void run() {
        K23 k23;
        ActionMenuView actionMenuView = this.A00.A0H;
        if (actionMenuView == null || (k23 = actionMenuView.A07) == null) {
            return;
        }
        k23.A03();
    }
}
