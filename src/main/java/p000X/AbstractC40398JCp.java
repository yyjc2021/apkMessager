package p000X;

import android.graphics.Typeface;

/* renamed from: X.JCp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40398JCp {
    public static final int A00(C41922Jrn c41922Jrn, EnumC40022Iym enumC40022Iym, C41681s6 c41681s6) {
        C24750yX.A0I(c41681s6, c41922Jrn);
        C41731sB c41731sB = c41681s6.A0E;
        C24750yX.A0C(c41731sB);
        int iA02 = c41731sB.A02(c41922Jrn.A03(AbstractC41982JtD.A02(enumC40022Iym)));
        Typeface typefaceA01 = AbstractC41982JtD.A01(C41681s6.A00(c41681s6), c41922Jrn, enumC40022Iym);
        if (typefaceA01 == null) {
            return 0;
        }
        return AbstractC41836JqG.A01(typefaceA01, new C41797Jnk(), iA02)[0];
    }
}
