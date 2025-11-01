package p000X;

/* renamed from: X.KOq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42868KOq implements InterfaceC44188KsW {
    public double A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C42868KOq) && Double.compare(this.A00, ((C42868KOq) obj).A00) == 0);
    }

    public int hashCode() {
        return AbstractC123145qx.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DynamicHeight(screenHeightPercent=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
