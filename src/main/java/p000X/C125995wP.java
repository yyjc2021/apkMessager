package p000X;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: X.5wP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125995wP implements InterfaceC163307kE {
    public float A00;

    @Override // p000X.InterfaceC163307kE
    public float Agi(RectF rectF) {
        return this.A00 * rectF.height();
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C125995wP) && this.A00 == ((C125995wP) obj).A00);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.A00)});
    }
}
