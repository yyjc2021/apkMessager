package p000X;

import java.util.Map;

/* loaded from: classes8.dex */
public final class JZS {
    public static final Map A05 = AbstractC165637oT.A10(EnumC39889IwY.A05, new JZ1(null, 16.0f, 550), C18N.A17(EnumC39889IwY.A02, new JZ1(null, 22.0f, 700)), C18N.A17(EnumC39889IwY.A03, new JZ1(null, 18.0f, 700)), C18N.A17(EnumC39889IwY.A04, new JZ1(null, 16.0f, 550)));
    public int A00;
    public int A01;
    public int A02;
    public Map A03;
    public Map A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZS) {
                JZS jzs = (JZS) obj;
                if (this.A02 != jzs.A02 || this.A01 != jzs.A01 || this.A00 != jzs.A00 || !C24750yX.areEqual(this.A03, jzs.A03) || !C24750yX.areEqual(this.A04, jzs.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A04, AnonymousClass002.A03(this.A03, ((AbstractC36435HSq.A0C(this.A02 * 31, this.A01) * 31) + this.A00) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HeadingFormatConfig(verticalPaddingForStartOrEndPx=");
        sbA0k.append(this.A02);
        sbA0k.append(", verticalPaddingForMiddlePx=");
        sbA0k.append(this.A01);
        sbA0k.append(", topSpacing=");
        sbA0k.append((Object) null);
        sbA0k.append(", bottomSpacing=");
        sbA0k.append((Object) null);
        sbA0k.append(", maxLevel=");
        sbA0k.append(this.A00);
        sbA0k.append(", headerSpacingForLevel=");
        sbA0k.append(this.A03);
        sbA0k.append(", headerStyleForLevel=");
        return AnonymousClass001.A0a(this.A04, sbA0k);
    }
}
