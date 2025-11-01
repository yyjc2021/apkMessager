package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;

/* renamed from: X.91S, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C91S extends C0JW implements InterfaceC21880Abz {
    public final int[] A00;

    @NeverInline
    public C91S(int[] iArr) {
        C24750yX.A0G(iArr, 1);
        this.A00 = iArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C91S) {
            return Arrays.equals(this.A00, ((C91S) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.A00);
    }
}
