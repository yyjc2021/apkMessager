package p000X;

import androidx.fragment.app.FragmentActivity;

/* renamed from: X.Gmo */
/* loaded from: classes7.dex */
public final class C35203Gmo implements HPD {
    public final /* synthetic */ EW7 A00;

    public C35203Gmo(EW7 ew7) {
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
            activity.runOnUiThread(new HAU(ew7));
        }
    }
}
