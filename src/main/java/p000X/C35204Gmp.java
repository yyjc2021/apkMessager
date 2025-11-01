package p000X;

import androidx.fragment.app.FragmentActivity;

/* renamed from: X.Gmp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35204Gmp implements HPD {
    public final /* synthetic */ EW7 A00;

    public C35204Gmp(EW7 ew7) {
        this.A00 = ew7;
    }

    @Override // p000X.HPD
    public void C4R() {
    }

    @Override // p000X.HPD
    public void onSuccess() {
        EW7 ew7 = this.A00;
        FragmentActivity activity = ew7.getActivity();
        if (activity != null) {
            activity.runOnUiThread(new HAV(ew7));
        }
    }
}
