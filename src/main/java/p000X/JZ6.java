package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class JZ6 {
    public final EnumC40028Iys A00;
    public final String A01;
    public final List A02;

    public JZ6(EnumC40028Iys enumC40028Iys, String str, List list) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A02 = list;
        this.A00 = enumC40028Iys;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZ6) {
                JZ6 jz6 = (JZ6) obj;
                if (!C24750yX.areEqual(this.A01, jz6.A01) || !C24750yX.areEqual(this.A02, jz6.A02) || this.A00 != jz6.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC93734aB.A03(this.A01) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NuxStringData(text=");
        sbA0k.append(this.A01);
        sbA0k.append(", embeddedLinks=");
        sbA0k.append(this.A02);
        sbA0k.append(", textType=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
