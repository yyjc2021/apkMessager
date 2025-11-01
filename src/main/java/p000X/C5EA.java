package p000X;

import java.util.Arrays;

/* renamed from: X.5EA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5EA implements InterfaceC162267iS {
    public final int A00;
    public final float[] A01;
    public final int[] A02;

    public C5EA(int[] iArr, float f, float f2, int i) {
        this.A00 = i;
        this.A01 = new float[]{f, f, f, f, f2, f2, f2, f2};
        this.A02 = new int[]{iArr[0], iArr[1], iArr[2], iArr[3]};
    }

    @Override // p000X.InterfaceC162267iS
    public boolean Bal(InterfaceC162267iS interfaceC162267iS) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC162267iS, 0), C5EA.class)) {
            return false;
        }
        C5EA c5ea = (C5EA) interfaceC162267iS;
        return this.A00 == c5ea.A00 && Arrays.equals(this.A01, c5ea.A01);
    }

    public /* synthetic */ C5EA(int i, float f, float f2) {
        this(new int[]{0, 0, 0, 0}, f, f2, i);
    }
}
