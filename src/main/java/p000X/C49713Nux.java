package p000X;

import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nux, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49713Nux implements OYR {
    public int A00 = 3;
    public int A01 = 3;

    public C49713Nux() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.OYR
    public boolean AIG() {
        return this.A01 > 0;
    }

    @Override // p000X.OYR
    public OYR AIb() {
        int i = this.A00;
        C49713Nux c49713Nux = new C49713Nux();
        c49713Nux.A00 = i;
        c49713Nux.A01 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49713Nux;
    }

    @Override // p000X.OYR
    public long An9() {
        return 0L;
    }

    @Override // p000X.OYR
    public Map Ax8() {
        return AbstractC93754aD.A0y(MJX.A02.value, String.valueOf((this.A00 - this.A01) + 1), C18N.A17(MJX.A04.value, "simple"));
    }

    @Override // p000X.OYR
    public void ClO() {
        this.A01--;
    }
}
