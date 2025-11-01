package p000X;

import android.graphics.Bitmap;

/* renamed from: X.HWj */
/* loaded from: classes8.dex */
public final class C36508HWj {
    public final C17340kF A01 = new C17340kF(20);
    public final C273418w A00 = AbstractC165607oQ.A0O();

    /* JADX WARN: Can't wrap try/catch for region: R(6:15|(1:18)(3:19|(0)|27)|28|21|(1:26)|27) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0022, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0023, code lost:
    
        p000X.C273418w.A06(r5.A00).softReport("MontagePaletteUtil", "OOM when attempting to generate palette", r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final HZS A00(Bitmap bitmap, String str) {
        HZS hzsA00;
        if (str != null) {
            hzsA00 = (HZS) this.A01.A03(str);
            if (hzsA00 == null) {
            }
            return hzsA00;
        }
        hzsA00 = null;
        C24750yX.A0F(bitmap);
        HZR hzr = new HZR(bitmap);
        hzr.A02 = 50;
        hzr.A01 = -1;
        hzsA00 = hzr.A00();
        if (str != null && hzsA00 != null) {
            this.A01.A05(str, hzsA00);
        }
        return hzsA00;
    }
}
