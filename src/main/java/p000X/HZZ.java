package p000X;

import androidx.core.widget.NestedScrollView;

/* loaded from: classes8.dex */
public final class HZZ implements C0KK {
    public final /* synthetic */ NestedScrollView A00;

    public HZZ(NestedScrollView nestedScrollView) {
        this.A00 = nestedScrollView;
    }

    @Override // p000X.C0KK
    public float BBo() {
        return -this.A00.A0K();
    }

    @Override // p000X.C0KK
    public boolean DC0(float f) {
        if (f == 0.0f) {
            return false;
        }
        DDG();
        this.A00.A0M((int) f);
        return true;
    }

    @Override // p000X.C0KK
    public void DDG() {
        NestedScrollView nestedScrollView = this.A00;
        float f = NestedScrollView.A0T;
        nestedScrollView.A09.abortAnimation();
    }
}
