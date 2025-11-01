package p000X;

import android.content.ClipData;
import android.os.Build;

/* renamed from: X.0U9 */
/* loaded from: classes.dex */
public final class C0U9 {
    public final C0UA A00;

    public C0U9(ClipData clipData, int i) {
        C0UA c0ub;
        if (Build.VERSION.SDK_INT >= 31) {
            c0ub = new C0UB(clipData, i);
        } else {
            C0UC c0uc = new C0UC();
            c0uc.A02 = clipData;
            c0uc.A01 = i;
            c0ub = c0uc;
        }
        this.A00 = c0ub;
    }

    public C0U9(C0UG c0ug) {
        C0UA c0ub;
        if (Build.VERSION.SDK_INT >= 31) {
            c0ub = new C0UB(c0ug);
        } else {
            C0UC c0uc = new C0UC();
            c0uc.A02 = c0ug.A00.Aew();
            c0uc.A01 = c0ug.A00.BEo();
            c0uc.A00 = c0ug.A00.getFlags();
            c0uc.A03 = c0ug.A00.getLinkUri();
            c0uc.A04 = c0ug.A00.getExtras();
            c0ub = c0uc;
        }
        this.A00 = c0ub;
    }
}
