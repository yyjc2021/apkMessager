package p000X;

import java.util.HashMap;

/* renamed from: X.HaS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36617HaS {
    public final HashMap A00;
    public final HashMap A01;

    public C36617HaS(HashMap map, HashMap map2) {
        C18P.A1I(map, map2);
        this.A00 = map;
        this.A01 = map2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36617HaS) {
                C36617HaS c36617HaS = (C36617HaS) obj;
                if (!C24750yX.areEqual(this.A00, c36617HaS.A00) || !C24750yX.areEqual(this.A01, c36617HaS.A01)) {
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
        sbA0k.append("Snapshot(storeSnapshot=");
        sbA0k.append(this.A00);
        sbA0k.append(", templates=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
