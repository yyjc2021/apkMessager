package p000X;

import androidx.fragment.app.Fragment;

/* renamed from: X.O1h, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49855O1h implements OVA {
    public final /* synthetic */ LBf A00;

    public C49855O1h(LBf lBf) {
        this.A00 = lBf;
    }

    @Override // p000X.OVA
    public void CBl(MT8 mt8) {
        String str = mt8.A02;
        if (str != null) {
            AbstractC44811L6q.A0M().A0B(((Fragment) this.A00.A00).requireActivity(), AbstractC93734aB.A0C().setData(C0C4.A04(str)));
        }
    }
}
