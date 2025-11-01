package p000X;

import com.facebook.orca.R$drawable.C01892;

/* loaded from: classes8.dex */
public abstract class I29 extends I2C {
    public InterfaceC44247KtT A00;
    public C89744Gn A01;

    @Override // p000X.I2C
    public AbstractC88894Cm A01(C40132J1w c40132J1w) {
        int i;
        I29 i23;
        int i2;
        if (!(this instanceof I24)) {
            boolean z = this instanceof I23;
            C24750yX.A0G(c40132J1w, 0);
            I26 i26A00 = JD2.A00(this.A02);
            i26A00.A01 = EnumC39900Iwj.A04;
            MHX mhx = AbstractC40582JJy.A00;
            if (z) {
                AbstractC47152MdF.A00(mhx);
                i = C01892.fb_ic_dots_3_vertical_filled_24;
            } else {
                boolean zA00 = AbstractC47152MdF.A00(mhx);
                i = C01892.fb_ic_cross_filled_16;
                if (zA00) {
                    i = C01892.fb_ic_cross_outline_16;
                }
            }
            i26A00.A00 = ((I2C) i26A00).A02.A0C.getDrawable(i);
            i26A00.A03 = this.A01;
            i26A00.A02 = this.A00;
            AbstractC88894Cm abstractC88894CmA01 = i26A00.A01(c40132J1w);
            abstractC88894CmA01.A2L(super.A01);
            return abstractC88894CmA01;
        }
        I24 i24 = (I24) this;
        C24750yX.A0G(c40132J1w, 0);
        int iIntValue = i24.A00.intValue();
        if (iIntValue == 1) {
            C41681s6 c41681s6 = i24.A02;
            C24750yX.A0G(c41681s6, 0);
            i23 = new I23(c41681s6);
            I2C.A00(i23).A28("android.widget.Button");
            i2 = 2132023226;
        } else {
            if (iIntValue != 0) {
                throw C18N.A16();
            }
            C41681s6 c41681s62 = i24.A02;
            C24750yX.A0G(c41681s62, 0);
            i23 = new I22(c41681s62);
            I2C.A00(i23).A28("android.widget.Button");
            i2 = 2132023225;
        }
        String strA0C = i23.A03.A0C(i2);
        I2C.A00(i23).A2L(strA0C);
        ((I2C) i23).A01 = strA0C;
        i23.A01 = ((I29) i24).A01;
        i23.A00 = ((I29) i24).A00;
        return i23.A01(c40132J1w);
    }
}
