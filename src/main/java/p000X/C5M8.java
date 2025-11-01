package p000X;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* renamed from: X.5M8, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5M8 {
    public static final Pattern A00 = Pattern.compile("((?:\\?|&|#|^)(?:oh|oh2)=)([^&#]+)", 2);

    public static final String A00(String str) throws UnsupportedEncodingException {
        if (str == null) {
            return str;
        }
        if (AbstractC18130li.A0V(str, "?url=", false) || AbstractC18130li.A0V(str, "&url=", false)) {
            int iA08 = AbstractC18130li.A08(str, "&url=", 0, false);
            if (iA08 == -1) {
                iA08 = AbstractC18130li.A08(str, "?url=", 0, false);
            }
            if (iA08 != -1) {
                int i = iA08 + 5;
                int iA04 = AbstractC18130li.A04(str, '&', i);
                if (iA04 == -1) {
                    iA04 = str.length();
                }
                try {
                    String strSubstring = str.substring(i, iA04);
                    C24750yX.A0C(strSubstring);
                    String strDecode = URLDecoder.decode(strSubstring, "UTF-8");
                    if (strDecode == null) {
                        C24750yX.A0F(strDecode);
                    }
                    String strEncode = URLEncoder.encode(A01(strDecode), "UTF-8");
                    if (strEncode == null) {
                        C24750yX.A0F(strEncode);
                    }
                    String strSubstring2 = str.substring(0, i);
                    C24750yX.A0C(strSubstring2);
                    String strSubstring3 = str.substring(iA04);
                    C24750yX.A0C(strSubstring3);
                    str = AbstractC10760Rg.A0k(strSubstring2, strEncode, strSubstring3);
                } catch (UnsupportedEncodingException unused) {
                }
            }
        }
        return A01(str);
    }

    public static final String A01(String str) {
        Matcher matcher = A00.matcher(str);
        if (!matcher.find()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        do {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            String strSubstring = str.substring(i, iStart);
            C24750yX.A0C(strSubstring);
            sb.append(strSubstring);
            sb.append(matcher.group(1));
            if (matcher.group(2) != null) {
                String strGroup = matcher.group(2);
                sb.append(AbstractC18140lj.A0Y(new String(new char[strGroup != null ? strGroup.length() : 0]), WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, "x"));
                i = iEnd;
            }
        } while (matcher.find());
        String strSubstring2 = str.substring(i);
        C24750yX.A0C(strSubstring2);
        sb.append(strSubstring2);
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }
}
