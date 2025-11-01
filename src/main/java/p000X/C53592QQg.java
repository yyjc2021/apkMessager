package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.QQg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53592QQg {
    public AtomicBoolean A00;
    public AtomicBoolean A01;

    public C53592QQg() {
        AtomicBoolean atomicBooleanA1K = AbstractC36435HSq.A1K(false);
        AtomicBoolean atomicBooleanA1K2 = AbstractC36435HSq.A1K(false);
        this.A00 = atomicBooleanA1K;
        this.A01 = atomicBooleanA1K2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C53592QQg) {
                C53592QQg c53592QQg = (C53592QQg) obj;
                if (!C24750yX.areEqual(this.A00, c53592QQg.A00) || !C24750yX.areEqual(this.A01, c53592QQg.A01)) {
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
        sbA0k.append("TrustValues(authenticated=");
        sbA0k.append(this.A00);
        sbA0k.append(", enabledTrust=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
