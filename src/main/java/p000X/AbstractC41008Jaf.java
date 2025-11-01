package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Jaf */
/* loaded from: classes8.dex */
public abstract class AbstractC41008Jaf {
    public static final J72 A00(C40924JYd c40924JYd, String str) throws J08 {
        int length;
        int i;
        int i2;
        C24750yX.A0G(str, 0);
        int i3 = c40924JYd.A01;
        if (i3 < 0 || i3 > (length = str.length()) || (i = c40924JYd.A00) < 0 || (i2 = i + i3) > length) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Range ");
            sbA0k.append(c40924JYd);
            sbA0k.append(" out of bounds for string: [");
            sbA0k.append(str);
            throw new J08(C18P.A0p(sbA0k));
        }
        int iCodePointCount = str.codePointCount(0, i3);
        int iCodePointCount2 = str.codePointCount(i3, i2);
        J72 j72 = new J72();
        j72.A01 = iCodePointCount;
        j72.A00 = iCodePointCount2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return j72;
    }

    public static final C40924JYd A01(CharSequence charSequence, int i, int i2) throws J08 {
        try {
            int iOffsetByCodePoints = Character.offsetByCodePoints(charSequence, 0, i);
            return new C40924JYd(iOffsetByCodePoints, Character.offsetByCodePoints(charSequence, iOffsetByCodePoints, i2) - iOffsetByCodePoints);
        } catch (IndexOutOfBoundsException unused) {
            throw new J08();
        }
    }
}
