package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JZR {
    public EnumC40033Iyx A00;
    public EnumC40033Iyx A01;
    public EnumC40033Iyx A02;
    public boolean A03;
    public boolean A04;

    public JZR() {
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A3I;
        this.A04 = true;
        this.A01 = enumC40033Iyx;
        this.A02 = enumC40033Iyx;
        this.A00 = enumC40033Iyx;
        this.A03 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZR) {
                JZR jzr = (JZR) obj;
                if (this.A04 != jzr.A04 || this.A01 != jzr.A01 || this.A02 != jzr.A02 || this.A00 != jzr.A00 || this.A03 != jzr.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = AbstractC93734aB.A06(this.A04);
        int iA00 = AbstractC56782gY.A00();
        return AbstractC56782gY.A01(AbstractC36435HSq.A0C(AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, (((((iA06 + iA00) * 31) + iA00) * 31) + iA00) * 31)), AnonymousClass001.A00(this.A00)), this.A03) + iA00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIContentUIConfig(useBackgroundForPicker=");
        sbA0k.append(this.A04);
        boolean zA1b = AbstractC36440HSv.A1b(", usePickerLeftAddOn=", sbA0k);
        sbA0k.append(", usePickerRightAddOn=");
        sbA0k.append(zA1b);
        sbA0k.append(", shouldVerticallyAlignInputLabels=");
        sbA0k.append(zA1b);
        sbA0k.append(", textInputFocussedBorderColor=");
        sbA0k.append(this.A01);
        sbA0k.append(", textInputUnfoccusedBorderColor=");
        sbA0k.append(this.A02);
        sbA0k.append(", textInputBackgroundColor=");
        sbA0k.append(this.A00);
        sbA0k.append(", textInputBorderWidth=");
        sbA0k.append(zA1b ? 1 : 0);
        sbA0k.append(", showBorderDivider=");
        sbA0k.append(this.A03);
        sbA0k.append(", addSpaceBetweenDateTimePicker=");
        return AbstractC36440HSv.A0i(sbA0k, zA1b);
    }
}
