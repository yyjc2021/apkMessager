package p000X;

/* renamed from: X.2R9 */
/* loaded from: classes2.dex */
public final class C2R9 extends AbstractC90344Jm {
    public static final C2R9 A00 = new C2R9("");
    public static final long serialVersionUID = 2;
    public final String _value;

    public C2R9(String str) {
        this._value = str;
    }

    public static C2R9 A00(String str) {
        if (str == null) {
            return null;
        }
        return str.isEmpty() ? A00 : new C2R9(str);
    }

    @Override // p000X.AbstractC38141kx
    public double A04() {
        String str = this._value;
        String str2 = C83213tU.A00;
        if (str != null) {
            String strTrim = str.trim();
            if (!strTrim.isEmpty()) {
                try {
                    return Double.parseDouble(strTrim);
                } catch (NumberFormatException unused) {
                }
            }
        }
        return 0.0d;
    }

    @Override // p000X.AbstractC38141kx
    public int A09(int i) {
        return C83213tU.A04(this._value, i);
    }

    @Override // p000X.AbstractC38141kx
    public long A0C(long j) {
        return C83213tU.A07(this._value, j);
    }

    @Override // p000X.AbstractC38141kx
    public EnumC56012eo A0I() {
        return EnumC56012eo.STRING;
    }

    @Override // p000X.AbstractC38141kx
    public String A0K() {
        return this._value;
    }

    @Override // p000X.AbstractC38141kx
    public String A0L() {
        return this._value;
    }

    @Override // p000X.AbstractC38141kx
    public boolean A0f(boolean z) {
        String str = this._value;
        if (str == null) {
            return z;
        }
        String strTrim = str.trim();
        if ("true".equals(strTrim)) {
            return true;
        }
        if ("false".equals(strTrim)) {
            return false;
        }
        return z;
    }

    @Override // p000X.AbstractC38141kx
    public byte[] A0g() {
        return A0h(C38291lC.A01);
    }

    public byte[] A0h(C38301lD c38301lD) throws C91974Ri {
        String strTrim = this._value.trim();
        C8R0 c8r0 = new C8R0(Math.max(16, Math.min(65536, ((strTrim.length() >> 2) * 3) + 4)));
        try {
            c38301lD.A07(c8r0, strTrim);
            return c8r0.A05();
        } catch (IllegalArgumentException e) {
            throw new C91974Ri(null, byte[].class, strTrim, String.format("Cannot access contents of TextNode as binary due to broken Base64 encoding: %s", e.getMessage()));
        }
    }

    @Override // p000X.AbstractC90344Jm, p000X.InterfaceC89754Go
    public EnumC39391nP AAH() {
        return EnumC39391nP.A0C;
    }

    @Override // p000X.C45C, p000X.C4L4
    public final void Cvg(C4MK c4mk, AbstractC90784Lo abstractC90784Lo) {
        String str = this._value;
        if (str == null) {
            c4mk.A0k();
        } else {
            c4mk.A1A(str);
        }
    }

    @Override // p000X.AbstractC38141kx
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C2R9)) {
            return false;
        }
        return AbstractC57752iI.A00(((C2R9) obj)._value, this._value);
    }

    @Override // p000X.C45C
    public int hashCode() {
        String str = this._value;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }
}
