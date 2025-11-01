package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;

/* renamed from: X.6JV */
/* loaded from: classes4.dex */
public final class C6JV extends C7c1 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final EnumC105054wK A03;
    public final boolean A04;
    public final boolean A05;

    @NeverInline
    public C6JV(EnumC105054wK enumC105054wK, int i) {
        this(enumC105054wK, i, -1, -1, false, false);
    }

    @Override // p000X.C7c1
    public String toString() {
        return AbstractC93744aC.A0v("%s: %s, absoluteTime: %d, relativeTime: %d, previousSeekTime: %d, delayMs: %d, wasPlaying %s, shouldPlay %s", Arrays.copyOf(new Object[]{super.toString(), this.A03, Integer.valueOf(this.A02), Integer.valueOf(this.A01), Integer.valueOf(this.A00), C18O.A0Z(), Boolean.valueOf(this.A05), Boolean.valueOf(this.A04)}, 8));
    }

    public C6JV(EnumC105054wK enumC105054wK, int i, int i2, int i3, boolean z, boolean z2) {
        C24750yX.A0G(enumC105054wK, 4);
        this.A02 = i;
        this.A01 = i2;
        this.A00 = i3;
        this.A03 = enumC105054wK;
        this.A05 = z;
        this.A04 = z2;
    }
}
