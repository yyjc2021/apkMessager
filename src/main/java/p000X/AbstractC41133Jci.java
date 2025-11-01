package p000X;

import android.graphics.Typeface;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jci */
/* loaded from: classes8.dex */
public abstract class AbstractC41133Jci {
    public static Typeface A00(String str, int i) {
        Typeface typefaceCreate;
        C24750yX.A0G(str, 1);
        C99994lh c99994lh = (C99994lh) C272118f.A01(115072);
        EnumC99894lW enumC99894lW = EnumC99894lW.A07;
        EnumC99894lW enumC99894lWA00 = AbstractC152447Bc.A00(str);
        if (enumC99894lWA00 != null && (typefaceCreate = Typeface.create(c99994lh.A01(enumC99894lWA00), i)) != null) {
            return typefaceCreate;
        }
        Typeface typefaceCreate2 = Typeface.create(str, i);
        C24750yX.A0C(typefaceCreate2);
        return typefaceCreate2;
    }

    public static JAQ A01(C2I2 c2i2, String str, int i, int i2) {
        Typeface typefaceA03 = AbstractC51271Op5.A03(A00(str, 0), i, false);
        C24750yX.A0C(typefaceA03);
        float f = c2i2.A00;
        float f2 = c2i2.A01;
        C4J2 c4j2 = c2i2.A02;
        JAQ jaq = new JAQ();
        jaq.A03 = typefaceA03;
        jaq.A00 = f;
        jaq.A01 = f2;
        jaq.A04 = c4j2;
        jaq.A02 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jaq;
    }
}
