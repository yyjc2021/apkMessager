package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8Jp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C176028Jp {
    public final InterfaceC22301AjO A00;
    public final String A01;

    public C176028Jp(C8Jo c8Jo) {
        this.A00 = c8Jo.A00;
        this.A01 = c8Jo.A01;
    }

    @NeverInline
    public C176028Jp(String str) {
        this.A00 = null;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C176028Jp) {
                C176028Jp c176028Jp = (C176028Jp) obj;
                if (!C24750yX.areEqual(this.A00, c176028Jp.A00) || !C24750yX.areEqual(this.A01, c176028Jp.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }
}
