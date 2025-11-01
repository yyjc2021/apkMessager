package p000X;

import java.text.Collator;

/* renamed from: X.8Mj */
/* loaded from: classes5.dex */
public final class C176578Mj {
    public InterfaceC12750aj A00;

    public C176578Mj() {
        C187298rX c187298rX = new C187298rX(this, 49);
        C02M.A05("NameNormalizer::_construct", 1610950953);
        try {
            this.A00 = c187298rX;
            C02M.A00(-1234918662);
        } catch (Throwable th) {
            C02M.A00(42764067);
            throw th;
        }
    }

    public String A00(String str) {
        if (str == null) {
            str = "";
        }
        Collator collator = (Collator) this.A00.get();
        int length = str.length();
        int[] iArr = new int[length];
        int iCharCount = 0;
        int i = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            if (Character.isLetterOrDigit(iCodePointAt)) {
                iArr[i] = iCodePointAt;
                i++;
            }
        }
        if (i != length) {
            str = new String(iArr, 0, i);
        }
        return C0DH.A00(collator.getCollationKey(str).toByteArray(), true);
    }
}
