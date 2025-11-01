package p000X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.LAe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44886LAe extends LLV {
    public ViewGroup A00;

    @Override // p000X.AbstractC09160Jf
    public View A01(int i) {
        return this.A00.findViewById(i);
    }

    @Override // p000X.AbstractC09160Jf
    public boolean A02() {
        return this.A00 != null;
    }

    @Override // p000X.AbstractC11930Wj
    public LayoutInflater A03() {
        return super.A03().cloneInContext(this.A00.getContext());
    }

    @Override // p000X.AbstractC11930Wj
    public /* bridge */ /* synthetic */ Object A04() {
        return this.A00;
    }
}
