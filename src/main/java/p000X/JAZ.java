package p000X;

import android.text.TextPaint;

/* loaded from: classes8.dex */
public final class JAZ {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public long A04;
    public TextPaint A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAZ) {
                JAZ jaz = (JAZ) obj;
                if (!C24750yX.areEqual(this.A05, jaz.A05) || this.A03 != jaz.A03 || Float.compare(this.A00, jaz.A00) != 0 || Float.compare(this.A01, jaz.A01) != 0 || this.A02 != jaz.A02 || this.A04 != jaz.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = C18N.A01(C18N.A01(AbstractC36435HSq.A0C(C18N.A06(this.A05), this.A03) * 31, this.A00), this.A01);
        int iA00 = AbstractC56782gY.A00();
        return ((((((iA01 + iA00) * 31) + this.A02) * 31) + ((int) this.A04)) * 31) + iA00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TextDisplayParams(textPaint=");
        sbA0k.append(this.A05);
        sbA0k.append(", viewWidth=");
        sbA0k.append(this.A03);
        sbA0k.append(", compoundPaddingLeft=");
        sbA0k.append(0);
        sbA0k.append(", compoundPaddingRight=");
        sbA0k.append(0);
        sbA0k.append(", lineSpacingExtra=");
        sbA0k.append(this.A00);
        sbA0k.append(", lineSpacingMultiplier=");
        sbA0k.append(this.A01);
        sbA0k.append(", includeFontPadding=");
        sbA0k.append(false);
        sbA0k.append(", maxLines=");
        sbA0k.append(this.A02);
        sbA0k.append(", wordIntervalMs=");
        sbA0k.append(this.A04);
        sbA0k.append(", displayTextSoFar=");
        return AbstractC36440HSv.A0i(sbA0k, false);
    }
}
