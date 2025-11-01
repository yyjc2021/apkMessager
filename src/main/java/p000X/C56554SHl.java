package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.SHl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56554SHl extends C0JW implements InterfaceC60068U6d {
    public final String A00;
    public final Function0 A01;
    public final boolean A02;

    public C56554SHl(String str, Function0 function0, boolean z) {
        C24750yX.A0G(function0, 4);
        this.A00 = str;
        this.A02 = z;
        this.A01 = function0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56554SHl) {
                C56554SHl c56554SHl = (C56554SHl) obj;
                if (!C24750yX.areEqual(this.A00, c56554SHl.A00) || this.A02 != c56554SHl.A02 || !C24750yX.areEqual(this.A01, c56554SHl.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AbstractC56782gY.A01(AbstractC93734aB.A03(this.A00) * 31, this.A02));
    }
}
