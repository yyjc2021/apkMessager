package p000X;

import java.io.File;

/* renamed from: X.NhF, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49132NhF implements OTK {
    public final /* synthetic */ LV0 A00;

    public C49132NhF(LV0 lv0) {
        this.A00 = lv0;
    }

    @Override // p000X.OTK
    public void C5l(File file) {
        if (file != null) {
            LV0 lv0 = this.A00;
            if (lv0.A0G) {
                lv0.A02 = file;
            }
        }
        LV0.A00(this.A00);
    }
}
