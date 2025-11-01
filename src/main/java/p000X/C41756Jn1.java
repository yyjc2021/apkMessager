package p000X;

import java.util.List;

/* renamed from: X.Jn1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41756Jn1 {
    public final JZ6 A00;
    public final JZ6 A01;
    public final List A02;
    public final boolean A03;

    public C41756Jn1(JZ6 jz6, JZ6 jz62, List list, boolean z) {
        this.A02 = list;
        this.A03 = z;
        this.A01 = jz6;
        this.A00 = jz62;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41756Jn1) {
                C41756Jn1 c41756Jn1 = (C41756Jn1) obj;
                if (!C24750yX.areEqual(this.A02, c41756Jn1.A02) || this.A03 != c41756Jn1.A03 || !C24750yX.areEqual(this.A01, c41756Jn1.A01) || !C24750yX.areEqual(this.A00, c41756Jn1.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01(AnonymousClass001.A00(this.A02) * 31, this.A03) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NuxBody(sections=");
        sbA0k.append(this.A02);
        sbA0k.append(", notNowButtonEnabled=");
        sbA0k.append(this.A03);
        sbA0k.append(", mainBody=");
        sbA0k.append(this.A01);
        sbA0k.append(", additionalSetting=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C41756Jn1() {
        this(null, null, null, false);
    }
}
