package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.2Fz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49482Fz {
    public Function0 A00;
    public final long A01;
    public final InterfaceC90814Lr A02;
    public final Integer A03;

    public C49482Fz(InterfaceC90814Lr interfaceC90814Lr, Integer num, long j) {
        C24750yX.A0G(num, 2);
        C24750yX.A0G(interfaceC90814Lr, 3);
        this.A01 = j;
        this.A03 = num;
        this.A02 = interfaceC90814Lr;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C49482Fz) {
                C49482Fz c49482Fz = (C49482Fz) obj;
                if (this.A01 != c49482Fz.A01 || this.A03 != c49482Fz.A03 || !C24750yX.areEqual(this.A02, c49482Fz.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A01;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        int iIntValue = this.A03.intValue();
        return ((i + (iIntValue != 0 ? "ATTACH" : "MOUNT").hashCode() + iIntValue) * 31) + this.A02.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BinderId(renderUnitId=");
        sbA0k.append(this.A01);
        sbA0k.append(", type=");
        sbA0k.append(this.A03.intValue() != 0 ? "ATTACH" : "MOUNT");
        sbA0k.append(AbstractC93724aA.A00(53));
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
