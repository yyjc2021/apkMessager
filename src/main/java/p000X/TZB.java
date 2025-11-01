package p000X;

/* loaded from: classes11.dex */
public final class TZB implements UBB {
    public float A00;
    public float A01;
    public float A02;
    public float A03;

    public boolean equals(Object obj) {
        if (!(obj instanceof TZB)) {
            return false;
        }
        TZB tzb = (TZB) obj;
        return C59565TsU.A01(this.A02, tzb.A02) && C59565TsU.A01(this.A03, tzb.A03) && C59565TsU.A01(this.A01, tzb.A01) && C59565TsU.A01(this.A00, tzb.A00);
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01(C18N.A01(AbstractC36435HSq.A09(this.A02), this.A03), this.A01), this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PaddingValues(start=");
        sbA0k.append((Object) C59565TsU.A00(this.A02));
        sbA0k.append(", top=");
        sbA0k.append((Object) C59565TsU.A00(this.A03));
        sbA0k.append(", end=");
        sbA0k.append((Object) C59565TsU.A00(this.A01));
        sbA0k.append(", bottom=");
        return AnonymousClass001.A0a(C59565TsU.A00(this.A00), sbA0k);
    }
}
