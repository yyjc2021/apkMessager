package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Iqo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39547Iqo extends J14 {
    public long A00 = 750;

    public C39547Iqo() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39547Iqo) && this.A00 == ((C39547Iqo) obj).A00);
    }

    public int hashCode() {
        return (int) this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0S("GoToNextScreenWithDelay(delay=", ')', this.A00);
    }
}
