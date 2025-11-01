package p000X;

import java.util.List;

/* renamed from: X.6CZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6CZ extends C0JW {
    public static final C6CZ A02 = new C6CZ(null, C17700kr.A00);
    public final String A00;
    public final List A01;

    public C6CZ(String str, List list) {
        this.A00 = str;
        this.A01 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6CZ) {
                C6CZ c6cz = (C6CZ) obj;
                if (!C24750yX.areEqual(this.A00, c6cz.A00) || !C24750yX.areEqual(this.A01, c6cz.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18P.A05(this.A00) * 31);
    }
}
