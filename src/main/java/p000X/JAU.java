package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class JAU {
    public int A00;
    public int A01;
    public Float A02;
    public List A03;
    public List A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAU) {
                JAU jau = (JAU) obj;
                if (!C24750yX.areEqual(this.A02, jau.A02) || !C24750yX.areEqual(this.A04, jau.A04) || !C24750yX.areEqual(this.A03, jau.A03) || this.A05 != jau.A05 || this.A00 != jau.A00 || this.A01 != jau.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01(AnonymousClass002.A03(this.A03, ((AnonymousClass001.A00(this.A02) * 31) + AbstractC93734aB.A02(this.A04)) * 31), this.A05) + this.A00) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ParametricSliderDataModel(sliderValue=");
        sbA0k.append(this.A02);
        sbA0k.append(C18M.A00(646));
        sbA0k.append(this.A04);
        sbA0k.append(", choicePaths=");
        sbA0k.append(this.A03);
        sbA0k.append(", passSliderUpdateToBloksOnTouchUpOnly=");
        sbA0k.append(this.A05);
        sbA0k.append(", currentSliderPosition=");
        sbA0k.append(this.A00);
        sbA0k.append(", thumbBorderWidth=");
        return AbstractC36440HSv.A0h(sbA0k, this.A01);
    }
}
