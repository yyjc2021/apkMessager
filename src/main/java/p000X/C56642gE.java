package p000X;

import android.text.TextUtils;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2gE */
/* loaded from: classes2.dex */
public final class C56642gE {
    public static final int A00(String str, int[] iArr) {
        C24750yX.A0G(str, 1);
        int length = str.length();
        int iCharCount = 0;
        int i = 0;
        while (iCharCount < length && i < iArr.length) {
            int iCodePointAt = Character.codePointAt(str, iCharCount);
            iArr[i] = iCodePointAt;
            i++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return i;
    }

    public static final String A01(int i) {
        switch (i) {
            case 127995:
                return "light";
            case 127996:
                return "medium-light";
            case 127997:
                return SmartCaptureQpl.ANNOTATION_KEY_MEDIUM;
            case 127998:
                return "medium-dark";
            case 127999:
                return "dark";
            default:
                return null;
        }
    }

    public static final String A02(int i, int i2) {
        if (i == 0) {
            return "";
        }
        AnonymousClass065 anonymousClass065 = Emoji.A00;
        char[] cArr = (char[]) anonymousClass065.A3k();
        if (cArr == null) {
            cArr = new char[19];
        }
        int chars = Character.toChars(i, cArr, 0);
        if (i2 != 0) {
            chars += Character.toChars(i2, cArr, chars);
        }
        String str = new String(cArr, 0, chars);
        anonymousClass065.Cmm(cArr);
        return str;
    }

    @NeverInline
    public static final String A03(CharSequence charSequence, int i, int i2) {
        AnonymousClass065 anonymousClass065 = Emoji.A00;
        char[] cArr = (char[]) anonymousClass065.A3k();
        if (cArr == null) {
            cArr = new char[19];
        }
        TextUtils.getChars(charSequence, i, i2, cArr, 0);
        String str = new String(cArr, 0, i2 - i);
        anonymousClass065.Cmm(cArr);
        return str;
    }

    public static final void A04(int[] iArr) {
        Emoji.A01.Cmm(iArr);
    }

    public static final int[] A05() {
        int[] iArr = (int[]) Emoji.A01.A3k();
        return iArr == null ? new int[11] : iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A06(int[] iArr, int i, boolean z) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = iArr[i3];
            if (!z || i4 < 127995) {
                if (i4 != 65039) {
                    if (i2 != i3) {
                        iArr[i2] = i4;
                    }
                    i2++;
                }
            } else if (i4 <= 127999) {
            }
        }
        return i2;
    }

    public final String A07(Emoji emoji) {
        C24750yX.A0G(emoji, 0);
        String strA00 = emoji.A00();
        C24750yX.A0G(strA00, 0);
        int length = strA00.length();
        if (length <= 2) {
            if (length != 2) {
                return null;
            }
            return A01(Character.codePointAt(strA00, 0));
        }
        int[] iArrA05 = A05();
        int iA00 = A00(strA00, iArrA05);
        String string = null;
        if (iA00 >= 2) {
            int i = 1;
            StringBuilder sbA0k = null;
            do {
                String strA01 = A01(iArrA05[i]);
                if (strA01 != null) {
                    if (sbA0k == null) {
                        sbA0k = AnonymousClass001.A0k();
                    } else {
                        sbA0k.append(',');
                    }
                    sbA0k.append(strA01);
                }
                i++;
            } while (i < iA00);
            if (sbA0k != null) {
                string = sbA0k.toString();
            }
        } else if (iA00 != 0) {
            string = A01(iArrA05[0]);
        }
        A04(iArrA05);
        return string;
    }
}
