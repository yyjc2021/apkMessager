package p000X;

import java.io.File;

/* renamed from: X.NhC */
/* loaded from: classes9.dex */
public final class C49129NhC implements OXX {
    public final /* synthetic */ LV0 A00;
    public final /* synthetic */ OXX A01;

    public C49129NhC(LV0 lv0, OXX oxx) {
        this.A00 = lv0;
        this.A01 = oxx;
    }

    @Override // p000X.OXX
    public void AAg() {
        this.A01.AAg();
    }

    @Override // p000X.OXX
    public void BqZ(int i) {
        this.A01.BqZ(i);
    }

    @Override // p000X.OXX
    public void CjX() {
        LV0 lv0 = this.A00;
        lv0.A0F = true;
        File file = lv0.A03;
        if (file != null && file.exists()) {
            lv0.A03.delete();
        }
        File file2 = lv0.A02;
        if (file2 != null && file2.exists()) {
            lv0.A02.delete();
        }
        this.A01.CjX();
    }
}
