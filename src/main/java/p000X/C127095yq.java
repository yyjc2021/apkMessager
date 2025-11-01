package p000X;

import java.util.Map;

/* renamed from: X.5yq */
/* loaded from: classes4.dex */
public final class C127095yq extends C0JW {
    public final int A00;
    public final int A01;
    public final int A02;
    public final Map A03;
    public final Map A04;

    public /* synthetic */ C127095yq(Map map, int i, int i2, int i3, int i4) {
        i3 = (i4 & 16) != 0 ? 1 : i3;
        map = (i4 & 32) != 0 ? C05A.A0E() : map;
        Map mapA0D = C05A.A0D(new C03R(EnumC140136h7.A02, new C54222bM(700, 22.0f)), new C03R(EnumC140136h7.A03, new C54222bM(700, 18.0f)), new C03R(EnumC140136h7.A04, new C54222bM(550, 16.0f)), new C03R(EnumC140136h7.A05, new C54222bM(550, 16.0f)));
        C24750yX.A0G(map, 6);
        this.A02 = i;
        this.A01 = i2;
        this.A00 = i3;
        this.A03 = map;
        this.A04 = mapA0D;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C127095yq) {
                C127095yq c127095yq = (C127095yq) obj;
                if (this.A02 != c127095yq.A02 || this.A01 != c127095yq.A01 || this.A00 != c127095yq.A00 || !C24750yX.areEqual(this.A03, c127095yq.A03) || !C24750yX.areEqual(this.A04, c127095yq.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A04, AnonymousClass002.A03(this.A03, ((((this.A02 * 31) + this.A01) * 31 * 31 * 31) + this.A00) * 31));
    }
}
