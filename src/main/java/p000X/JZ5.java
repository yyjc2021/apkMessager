package p000X;

/* loaded from: classes8.dex */
public final class JZ5 {
    public final EnumC40032Iyw A00;
    public final JZ6 A01;
    public final JZ6 A02;

    public JZ5(EnumC40032Iyw enumC40032Iyw, JZ6 jz6, JZ6 jz62) {
        this.A00 = enumC40032Iyw;
        this.A01 = jz6;
        this.A02 = jz62;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZ5) {
                JZ5 jz5 = (JZ5) obj;
                if (this.A00 != jz5.A00 || !C24750yX.areEqual(this.A01, jz5.A01) || !C24750yX.areEqual(this.A02, jz5.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, C18N.A06(this.A00)) + AnonymousClass001.A00(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NuxSectionData(iconName=");
        sbA0k.append(this.A00);
        sbA0k.append(", body=");
        sbA0k.append(this.A01);
        sbA0k.append(", header=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
