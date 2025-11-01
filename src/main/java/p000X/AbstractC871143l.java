package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.43l */
/* loaded from: classes3.dex */
public abstract class AbstractC871143l {
    @NeverInline
    public static final AbstractC78133k5 A00(String str) {
        C24750yX.A0G(str, 0);
        AbstractC78133k5 abstractC78133k5A05 = AbstractC47544MkA.A00.A05(str);
        abstractC78133k5A05.A22();
        return abstractC78133k5A05;
    }

    @NeverInline
    public static final IOException A01(Exception exc) {
        IOException iOException;
        if ((exc instanceof IOException) && (iOException = (IOException) exc) != null) {
            return iOException;
        }
        C4S4 c4s4 = new C4S4(exc);
        c4s4.cause = exc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4s4;
    }

    @NeverInline
    public static final String A02(AbstractC78133k5 abstractC78133k5) {
        EnumC39391nP enumC39391nPA19 = abstractC78133k5.A19();
        if (enumC39391nPA19 == null || enumC39391nPA19.ordinal() != 12) {
            return abstractC78133k5.A24();
        }
        return null;
    }
}
