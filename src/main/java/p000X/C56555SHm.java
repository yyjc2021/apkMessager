package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.SHm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56555SHm extends C0JW implements InterfaceC60068U6d {
    public final EnumC34131dQ A00;
    public final String A01;
    public final Function0 A02;
    public final boolean A03;

    public C56555SHm(EnumC34131dQ enumC34131dQ, String str, Function0 function0, boolean z) {
        C24750yX.A0G(function0, 5);
        this.A00 = enumC34131dQ;
        this.A01 = str;
        this.A03 = z;
        this.A02 = function0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56555SHm) {
                C56555SHm c56555SHm = (C56555SHm) obj;
                if (this.A00 != c56555SHm.A00 || !C24750yX.areEqual(this.A01, c56555SHm.A01) || this.A03 != c56555SHm.A03 || !C24750yX.areEqual(this.A02, c56555SHm.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AbstractC56782gY.A01(AnonymousClass001.A04(this.A01, C18N.A06(this.A00)) * 31, this.A03));
    }
}
