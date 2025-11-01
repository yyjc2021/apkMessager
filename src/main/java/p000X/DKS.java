package p000X;

import androidx.fragment.app.FragmentActivity;

/* loaded from: classes6.dex */
public final class DKS implements E7H {
    public final /* synthetic */ C25118Bql A00;

    public DKS(C25118Bql c25118Bql) {
        this.A00 = c25118Bql;
    }

    @Override // p000X.E7H
    public final void Bvl() {
        FragmentActivity activity = this.A00.A03.A00.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
