package p000X;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: X.5Z6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5Z6 implements InterfaceC163307kE {
    public final float A00;

    public C5Z6(float f) {
        this.A00 = f;
    }

    @Override // p000X.InterfaceC163307kE
    public float Agi(RectF rectF) {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C5Z6) && this.A00 == ((C5Z6) obj).A00);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.A00)});
    }
}
