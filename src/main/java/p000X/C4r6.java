package p000X;

import android.os.Build;

/* renamed from: X.4r6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C4r6 extends L7n {
    @Override // p000X.L7n
    public int A00() {
        return 7;
    }

    @Override // p000X.L7n
    public /* bridge */ /* synthetic */ boolean A01(Object obj) {
        C111385Kg c111385Kg = (C111385Kg) obj;
        C24750yX.A0G(c111385Kg, 0);
        return !c111385Kg.A00 || c111385Kg.A01;
    }

    @Override // p000X.OXT
    public boolean BRG(C101824pG c101824pG) {
        C24750yX.A0G(c101824pG, 0);
        Integer num = c101824pG.A0B.A03;
        return num == C0RG.A0C || (Build.VERSION.SDK_INT >= 30 && num == C0RG.A0j);
    }
}
