package p000X;

/* renamed from: X.53i */
/* loaded from: classes4.dex */
public final class C1075553i {
    public final int A00;
    public final int A01;
    public final InterfaceC84623wX A02;
    public final AnonymousClass432 A03;

    public C1075553i(InterfaceC84623wX interfaceC84623wX, AnonymousClass432 anonymousClass432, int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        this.A02 = interfaceC84623wX;
        this.A03 = anonymousClass432;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1075553i) {
                C1075553i c1075553i = (C1075553i) obj;
                if (this.A01 != c1075553i.A01 || this.A00 != c1075553i.A00 || !C24750yX.areEqual(this.A02, c1075553i.A02) || this.A03 != c1075553i.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, AnonymousClass002.A03(this.A02, ((this.A01 * 31) + this.A00) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Viewport(width=");
        sbA0k.append(this.A01);
        sbA0k.append(", height=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC56223RyW.A00(51));
        sbA0k.append(this.A02);
        sbA0k.append(", sizingHint=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }
}
