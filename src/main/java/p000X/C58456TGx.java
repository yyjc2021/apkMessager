package p000X;

/* renamed from: X.TGx */
/* loaded from: classes11.dex */
public final class C58456TGx {
    public int A00;
    public final int A01;
    public final Object A02;
    public final String A03;

    public C58456TGx(Object obj, String str, int i, int i2) {
        this.A02 = obj;
        this.A01 = i;
        this.A00 = i2;
        this.A03 = str;
    }

    public final TSL A00(int i) {
        int i2 = this.A00;
        if (i2 != Integer.MIN_VALUE) {
            i = i2;
        } else if (i == Integer.MIN_VALUE) {
            throw AnonymousClass001.A0P("Item.end should be set first");
        }
        return new TSL(this.A02, this.A03, this.A01, i);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58456TGx) {
                C58456TGx c58456TGx = (C58456TGx) obj;
                if (!C24750yX.areEqual(this.A02, c58456TGx.A02) || this.A01 != c58456TGx.A01 || this.A00 != c58456TGx.A00 || !C24750yX.areEqual(this.A03, c58456TGx.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A03, ((((AnonymousClass001.A00(this.A02) * 31) + this.A01) * 31) + this.A00) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MutableRange(item=");
        sbA0k.append(this.A02);
        sbA0k.append(", start=");
        sbA0k.append(this.A01);
        sbA0k.append(", end=");
        sbA0k.append(this.A00);
        sbA0k.append(", tag=");
        return AbstractC22360AkL.A0t(this.A03, sbA0k);
    }
}
