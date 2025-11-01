package p000X;

import android.graphics.drawable.StateListDrawable;
import java.util.Arrays;

/* renamed from: X.HjB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37140HjB extends StateListDrawable implements C4E4 {
    public float A00;
    public float[] A01 = new float[0];

    @Override // p000X.C4E4
    /* renamed from: BX4 */
    public boolean isEquivalentTo(C4E4 c4e4) {
        C24750yX.A0G(c4e4, 0);
        return equals(c4e4);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || !(obj instanceof C37140HjB)) {
                return false;
            }
            C37140HjB c37140HjB = (C37140HjB) obj;
            if (!Float.valueOf(this.A00).equals(Float.valueOf(c37140HjB.A00)) || !Arrays.equals(this.A01, c37140HjB.A01)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return (Arrays.hashCode(new Object[]{null, null, null, Float.valueOf(this.A00)}) * 31) + Arrays.hashCode(this.A01);
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        C24750yX.A0G(obj, 0);
        return equals(obj);
    }
}
