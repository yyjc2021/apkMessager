package p000X;

import android.widget.AutoCompleteTextView;

/* loaded from: classes8.dex */
public final class K1N implements AutoCompleteTextView.OnDismissListener {
    public final /* synthetic */ C39325Imz A00;

    public K1N(C39325Imz c39325Imz) {
        this.A00 = c39325Imz;
    }

    @Override // android.widget.AutoCompleteTextView.OnDismissListener
    public void onDismiss() {
        C39325Imz c39325Imz = this.A00;
        c39325Imz.A0B = true;
        c39325Imz.A00 = System.currentTimeMillis();
        C39325Imz.A02(c39325Imz, false);
    }
}
