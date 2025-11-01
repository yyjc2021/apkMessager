package p000X;

import androidx.fragment.app.Fragment;

/* renamed from: X.O1g, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49854O1g implements OVA {
    public final /* synthetic */ LBf A00;

    public C49854O1g(LBf lBf) {
        this.A00 = lBf;
    }

    @Override // p000X.OVA
    public void CBl(MT8 mt8) {
        String str = mt8.A02;
        if (str == null) {
            str = "https://www.facebook.com/help/pay?ref=learn_more";
        }
        AbstractC44811L6q.A0M().A0B(((Fragment) this.A00.A00).requireActivity(), AbstractC93734aB.A0C().setData(C0C4.A04(str)));
    }
}
