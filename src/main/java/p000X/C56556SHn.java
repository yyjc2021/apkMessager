package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.SHn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56556SHn extends C0JW implements InterfaceC60069U6e {
    public EnumC681338p A00;
    public Function0 A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56556SHn) {
                C56556SHn c56556SHn = (C56556SHn) obj;
                if (this.A00 != c56556SHn.A00 || !C24750yX.areEqual(this.A01, c56556SHn.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00) * 31);
    }
}
