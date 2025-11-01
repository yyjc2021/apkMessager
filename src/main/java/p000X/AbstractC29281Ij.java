package p000X;

import android.text.SpannableStringBuilder;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.base.Charsets;
import com.google.common.base.Splitter;
import dalvik.annotation.optimization.NeverInline;
import java.io.UnsupportedEncodingException;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1Ij */
/* loaded from: classes2.dex */
public abstract class AbstractC29281Ij {
    public static long A00(String str) {
        long jCharAt = 1125899906842597L;
        for (int i = 0; i < str.length(); i++) {
            jCharAt = (jCharAt * 31) + str.charAt(i);
        }
        return jCharAt;
    }

    public static SpannableStringBuilder A01(CharSequence charSequence, Collection collection) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator it = collection.iterator();
        boolean z = true;
        while (it.hasNext()) {
            CharSequence charSequence2 = (CharSequence) it.next();
            if (z) {
                z = false;
            } else {
                spannableStringBuilder.append(charSequence);
            }
            spannableStringBuilder.append(charSequence2);
        }
        return spannableStringBuilder;
    }

    public static PicSquareUrlWithSize A02(AnonymousClass473 anonymousClass473, String str) {
        int iIntValue = ((C30761Pn) C1C7.A04(anonymousClass473, 65851)).A02().A01().intValue();
        if (A0A(str)) {
            return null;
        }
        return new PicSquareUrlWithSize(iIntValue, str);
    }

    public static CharSequence A03(CharSequence charSequence, boolean z) {
        int length = charSequence.length();
        while (length > 0 && Character.isWhitespace(charSequence.charAt(length - 1))) {
            length--;
        }
        int i = 0;
        if (z) {
            while (length > i && Character.isWhitespace(charSequence.charAt(i))) {
                i++;
            }
        }
        return (length == charSequence.length() && i == 0) ? charSequence : charSequence.subSequence(i, length);
    }

    public static String A04(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(str.length());
        String[] strArrSplit = str.split("\\s");
        int length = strArrSplit.length;
        for (int i = 0; i < length; i++) {
            if (strArrSplit[i].length() != 0) {
                if (i > 0) {
                    sbA0l.append(" ");
                }
                sbA0l.append(Character.toUpperCase(strArrSplit[i].charAt(0)));
                sbA0l.append(strArrSplit[i].substring(1));
            }
        }
        return sbA0l.toString();
    }

    public static String A05(String str) {
        String str2;
        if (str == null) {
            return "";
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '&') {
                str2 = "&amp;";
            } else if (cCharAt < ' ' || cCharAt > '~') {
                sb.append("&#");
                sb.append(Integer.toString(cCharAt));
                str2 = ";";
            } else {
                sb.append(cCharAt);
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    public static String A06(String str, Object... objArr) {
        StringBuilder sb = new StringBuilder();
        A08(null, str, sb, objArr);
        return sb.toString();
    }

    public static List A07(String str, char c) {
        return str.length() == 0 ? Collections.singletonList("") : AbstractC29301Ir.A02(new Splitter.C04045(Splitter.m408on(c), str));
    }

    public static void A08(InterfaceC90024Hx interfaceC90024Hx, String str, StringBuilder sb, Object... objArr) {
        Object[] array;
        int length = objArr.length;
        boolean z = true;
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            if (z) {
                z = false;
            } else {
                sb.append(str);
            }
            if (obj instanceof Collection) {
                array = ((Collection) obj).toArray();
            } else if (obj instanceof Object[]) {
                array = (Object[]) obj;
            } else {
                sb.append((interfaceC90024Hx == null || obj != null) ? obj.toString() : "n/a");
            }
            A08(interfaceC90024Hx, str, sb, array);
        }
    }

    public static boolean A09(CharSequence charSequence) {
        if (!A0A(charSequence)) {
            for (int i = 0; i < charSequence.length(); i++) {
                if (!Character.isWhitespace(charSequence.charAt(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean A0A(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static boolean A0B(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    public static boolean A0C(String str, String... strArr) {
        for (String str2 : strArr) {
            if (A0B(str, str2)) {
                return true;
            }
        }
        return false;
    }

    @NeverInline
    public static boolean A0D(CharSequence... charSequenceArr) {
        for (CharSequence charSequence : charSequenceArr) {
            if (A0A(charSequence)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] A0E(String str) {
        try {
            return str.getBytes(Charsets.UTF_8.name());
        } catch (UnsupportedEncodingException unused) {
            throw AnonymousClass001.A0T(AnonymousClass000.A00(107));
        }
    }
}
