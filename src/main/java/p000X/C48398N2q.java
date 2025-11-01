package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.N2q, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48398N2q {
    public final OXD A00;
    public final Function1 A01;

    public C48398N2q(OXD oxd, Function1 function1) {
        this.A00 = oxd;
        this.A01 = function1;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C48398N2q) {
                C48398N2q c48398N2q = (C48398N2q) obj;
                if (!C24750yX.areEqual(this.A00, c48398N2q.A00) || !C24750yX.areEqual(this.A01, c48398N2q.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MediatorEntry(observable=");
        sbA0k.append(this.A00);
        sbA0k.append(", callback=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
