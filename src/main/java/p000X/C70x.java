package p000X;

import java.util.LinkedHashMap;

/* renamed from: X.70x, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C70x extends C0JW implements InterfaceC21900AcK {
    public final Integer A00;
    public final LinkedHashMap A01;

    public C70x(Integer num, LinkedHashMap linkedHashMap) {
        this.A00 = num;
        this.A01 = linkedHashMap;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70x) {
                C70x c70x = (C70x) obj;
                if (!C24750yX.areEqual(this.A00, c70x.A00) || !C24750yX.areEqual(this.A01, c70x.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass001.A00(this.A00) * 31);
    }
}
