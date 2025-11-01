package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KAD implements C4FC {
    public float A00;
    public int A01;
    public int A02;

    @Override // p000X.C4FC
    public C44141wo AKn(Context context, int i, boolean z, boolean z2) {
        C24750yX.A0G(context, 0);
        int i2 = this.A02;
        float f = this.A00;
        int i3 = this.A01;
        C38749IXm c38749IXm = new C38749IXm(context, i, z, false);
        c38749IXm.A02 = i2;
        c38749IXm.A01 = i3;
        c38749IXm.A00 = Math.min(f, 0.5f);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38749IXm;
    }
}
