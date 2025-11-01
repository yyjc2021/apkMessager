package p000X;

/* renamed from: X.Qir, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53918Qir {
    public final int A00;
    public final C111865Md A01;
    public final C111865Md A02;
    public static final C111865Md A03 = C111865Md.A03(":");
    public static final C111865Md A04 = C111865Md.A03(":status");
    public static final C111865Md A06 = C111865Md.A03(":method");
    public static final C111865Md A07 = C111865Md.A03(":path");
    public static final C111865Md A08 = C111865Md.A03(":scheme");
    public static final C111865Md A05 = C111865Md.A03(":authority");

    public C53918Qir(C111865Md c111865Md, C111865Md c111865Md2) {
        this.A01 = c111865Md;
        this.A02 = c111865Md2;
        this.A00 = c111865Md.A06() + 32 + c111865Md2.A06();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C53918Qir)) {
            return false;
        }
        C53918Qir c53918Qir = (C53918Qir) obj;
        return this.A01.equals(c53918Qir.A01) && this.A02.equals(c53918Qir.A02);
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A01, 527));
    }

    public String toString() {
        return AbstractC50865Og0.A0v("%s: %s", new Object[]{this.A01.A09(), this.A02.A09()});
    }

    public C53918Qir(String str, C111865Md c111865Md) {
        this(c111865Md, C111865Md.A03(str));
    }
}
