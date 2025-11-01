package p000X;

import android.graphics.Typeface;

/* loaded from: classes8.dex */
public final class JAQ {
    public float A00;
    public float A01;
    public int A02;
    public Typeface A03;
    public C4J2 A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAQ) {
                JAQ jaq = (JAQ) obj;
                if (!C24750yX.areEqual(this.A03, jaq.A03) || Float.compare(this.A00, jaq.A00) != 0 || Float.compare(this.A01, jaq.A01) != 0 || Float.compare(0.0f, 0.0f) != 0 || !C24750yX.areEqual(this.A04, jaq.A04) || this.A02 != jaq.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A04, C18N.A01(C18N.A01(C18N.A01(C18N.A06(this.A03), this.A00), this.A01), 0.0f)) + this.A02) * 31) + AbstractC56782gY.A00();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TextStyleValues(typeface=");
        sbA0k.append(this.A03);
        sbA0k.append(", fontSize=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC56223RyW.A00(50));
        sbA0k.append(this.A01);
        sbA0k.append(", lineSpacingExtra=");
        sbA0k.append(0.0f);
        sbA0k.append(", lineHeight=");
        sbA0k.append(this.A04);
        sbA0k.append(", textColor=");
        sbA0k.append(this.A02);
        sbA0k.append(", forceInlineTruncation=");
        return AbstractC36440HSv.A0i(sbA0k, false);
    }
}
