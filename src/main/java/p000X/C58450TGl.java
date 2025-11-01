package p000X;

/* renamed from: X.TGl */
/* loaded from: classes11.dex */
public final class C58450TGl {
    public long A00;
    public UB7 A01;
    public InterfaceC60178UCi A02;
    public EnumC56738STv A03;

    public static UB7 A00(InterfaceC60177UCh interfaceC60177UCh) {
        return ((C58666Tad) interfaceC60177UCh.AkY()).A02.A02.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58450TGl) {
                C58450TGl c58450TGl = (C58450TGl) obj;
                if (!C24750yX.areEqual(this.A02, c58450TGl.A02) || this.A03 != c58450TGl.A03 || !C24750yX.areEqual(this.A01, c58450TGl.A01) || this.A00 != c58450TGl.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A03, C18N.A06(this.A02))) + C18O.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DrawParams(density=");
        sbA0k.append(this.A02);
        sbA0k.append(", layoutDirection=");
        sbA0k.append(this.A03);
        sbA0k.append(", canvas=");
        sbA0k.append(this.A01);
        sbA0k.append(", size=");
        return AnonymousClass001.A0a(TMv.A00(this.A00), sbA0k);
    }
}
