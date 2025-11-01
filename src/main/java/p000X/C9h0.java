package p000X;

/* renamed from: X.9h0, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9h0 {
    public InterfaceC22207Ahi A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C9h0)) {
                C9h0 c9h0 = (C9h0) obj;
                if (C24750yX.areEqual(this.A01, c9h0.A01)) {
                    InterfaceC22207Ahi interfaceC22207Ahi = this.A00;
                    InterfaceC22207Ahi interfaceC22207Ahi2 = c9h0.A00;
                    if (interfaceC22207Ahi != null) {
                        if (!interfaceC22207Ahi.equals(interfaceC22207Ahi2)) {
                        }
                    } else if (interfaceC22207Ahi2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A06(this, this.A01, this.A00);
    }
}
