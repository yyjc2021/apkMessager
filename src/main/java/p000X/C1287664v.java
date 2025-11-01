package p000X;

import android.graphics.PathEffect;
import java.util.Arrays;

/* renamed from: X.64v */
/* loaded from: classes4.dex */
public final class C1287664v implements C4BZ {
    public static final C1287764w A04 = new C1287764w();
    public PathEffect A00;
    public final float[] A01 = new float[4];
    public final int[] A03 = new int[4];
    public final int[] A02 = new int[4];

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        C1287664v c1287664v = (C1287664v) obj;
        C24750yX.A0G(c1287664v, 0);
        return this == c1287664v || (Arrays.equals(this.A01, c1287664v.A01) && Arrays.equals(this.A03, c1287664v.A03) && Arrays.equals(this.A02, c1287664v.A02) && this.A00 == c1287664v.A00);
    }
}
