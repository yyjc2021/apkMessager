package p000X;

import java.util.Comparator;

/* renamed from: X.Twm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59751Twm implements Comparator {
    public C4G6 A00;

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        C24750yX.A0I(str, str2);
        int size = ("ALL".equals(str2) ? Integer.MAX_VALUE : this.A00.AWR(str2).size()) - ("ALL".equals(str) ? Integer.MAX_VALUE : this.A00.AWR(str).size());
        if (size != 0) {
            return size;
        }
        int iCodePointCount = str2.codePointCount(0, str2.length() - 1);
        int iCodePointAt = 0;
        for (int i = 0; i < iCodePointCount; i++) {
            iCodePointAt += str2.codePointAt(i);
        }
        int iCodePointCount2 = str.codePointCount(0, str.length() - 1);
        int iCodePointAt2 = 0;
        for (int i2 = 0; i2 < iCodePointCount2; i2++) {
            iCodePointAt2 += str.codePointAt(i2);
        }
        return iCodePointAt2 - iCodePointAt;
    }
}
