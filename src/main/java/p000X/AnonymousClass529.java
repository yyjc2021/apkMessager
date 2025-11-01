package p000X;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import com.facebook.phonenumbers.PhoneNumberMatch;
import com.facebook.phonenumbers.PhoneNumberMatcher;
import com.facebook.phonenumbers.PhoneNumberUtil;
import dalvik.annotation.optimization.NeverInline;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.529, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class AnonymousClass529 {
    public static Pattern A00;
    public static final String[] A03 = {"http://", "https://", "rtsp://"};
    public static final String[] A01 = {"mailto:"};
    public static final String[] A02 = {"tel:"};
    public static final Comparator A04 = new C187398ri(11);

    public static C10230Ou A00(Spannable spannable, InterfaceC163867lB interfaceC163867lB, ArrayList arrayList) {
        int i;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C52A c52a = (C52A) it.next();
            int i2 = c52a.A01;
            int i3 = c52a.A00;
            C6SI c6si = new C6SI();
            c6si.A01 = i2;
            c6si.A00 = i3;
            arrayList2.add(c6si);
        }
        String string = spannable.toString();
        List list = C6SJ.A00;
        StringBuilder sb = new StringBuilder();
        Collections.sort(arrayList2, new C187398ri(12));
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            C6SI c6si2 = (C6SI) it2.next();
            int i5 = c6si2.A01;
            if (i5 < 0 || (i = c6si2.A00) < 0 || i5 > i) {
                throw AnonymousClass001.A0L("Location invalid");
            }
            if (i4 > i5) {
                throw AnonymousClass001.A0L("Overlap locations found");
            }
            sb.append(string.substring(i4, i5));
            int length = sb.length();
            String strSubstring = string.substring(i5, i);
            StringBuilder sb2 = new StringBuilder();
            for (char c : strSubstring.toCharArray()) {
                if (!C6SJ.A00.contains(Character.valueOf(c))) {
                    sb2.append(c);
                }
            }
            sb.append(sb2.toString());
            int length2 = sb.length();
            C6SI c6si3 = new C6SI();
            c6si3.A01 = length;
            c6si3.A00 = length2;
            arrayList3.add(c6si3);
            i4 = i;
        }
        if (i4 < string.length()) {
            sb.append(string.substring(i4));
        }
        C10230Ou c10230Ou = new C10230Ou(sb.toString(), arrayList3);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence) c10230Ou.A00);
        List list2 = (List) c10230Ou.A01;
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            A04(spannableStringBuilder, interfaceC163867lB, ((C52A) arrayList.get(i6)).A02, ((C6SI) list2.get(i6)).A01, ((C6SI) list2.get(i6)).A00);
        }
        for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
            spannableStringBuilder.insert(spanStart, (CharSequence) "\u2066");
            spannableStringBuilder.insert(spanEnd + 1, (CharSequence) "\u2069");
        }
        return new C10230Ou(spannableStringBuilder, Boolean.valueOf(!arrayList.isEmpty()));
    }

    public static final ArrayList A01(Spannable spannable, C6E5 c6e5, int i) {
        ArrayList arrayList = new ArrayList();
        Pattern patternA00 = A00;
        if (patternA00 == null) {
            patternA00 = C0MZ.A00("FbLinkify#getWebUrlPattern", "(?=(?:\\b|$|^)(.{1,2048})(?:\\b|$|^))(((?:(?i:http|https|rtsp):\\/\\/(?:(?:[a-zA-Z0-9\\$\\-\\_\\.\\+\\!\\*\\'\\(\\)\\,\\;\\?\\&\\=]|(?:\\%[a-fA-F0-9]{2})){1,64}(?:\\:(?:[a-zA-Z0-9\\$\\-\\_\\.\\+\\!\\*\\'\\(\\)\\,\\;\\?\\&\\=]|(?:\\%[a-fA-F0-9]{2})){1,25})?\\@)?)?(?:((?=(.{0,255})(xn\\-\\-[\\w\\-]{0,58}\\w|[a-zA-Z[\u00a0-\ud7ff\uf900-\ufdcf\ufdf0-\uffef\u10000-\u1fffd\u20000-\u2fffd\u30000-\u3fffd\u40000-\u4fffd\u50000-\u5fffd\u60000-\u6fffd\u70000-\u7fffd\u80000-\u8fffd\u90000-\u9fffd\ua0000-\uafffd\ub0000-\ubfffd\uc0000-\ucfffd\ud0000-\udfffd\ue1000-\uefffd&&[^\u00a0\u2000-\u200a\u2028\u2029\u202f\u3000]]]{2,63}))([a-zA-Z0-9[\u00a0-\ud7ff\uf900-\ufdcf\ufdf0-\uffef\u10000-\u1fffd\u20000-\u2fffd\u30000-\u3fffd\u40000-\u4fffd\u50000-\u5fffd\u60000-\u6fffd\u70000-\u7fffd\u80000-\u8fffd\u90000-\u9fffd\ua0000-\uafffd\ub0000-\ubfffd\uc0000-\ucfffd\ud0000-\udfffd\ue1000-\uefffd&&[^\u00a0\u2000-\u200a\u2028\u2029\u202f\u3000]]](?:[a-zA-Z0-9[\u00a0-\ud7ff\uf900-\ufdcf\ufdf0-\uffef\u10000-\u1fffd\u20000-\u2fffd\u30000-\u3fffd\u40000-\u4fffd\u50000-\u5fffd\u60000-\u6fffd\u70000-\u7fffd\u80000-\u8fffd\u90000-\u9fffd\ua0000-\uafffd\ub0000-\ubfffd\uc0000-\ucfffd\ud0000-\udfffd\ue1000-\uefffd&&[^\u00a0\u2000-\u200a\u2028\u2029\u202f\u3000]]\\-\\_]{0,61}[a-zA-Z0-9[\u00a0-\ud7ff\uf900-\ufdcf\ufdf0-\uffef\u10000-\u1fffd\u20000-\u2fffd\u30000-\u3fffd\u40000-\u4fffd\u50000-\u5fffd\u60000-\u6fffd\u70000-\u7fffd\u80000-\u8fffd\u90000-\u9fffd\ua0000-\uafffd\ub0000-\ubfffd\uc0000-\ucfffd\ud0000-\udfffd\ue1000-\uefffd&&[^\u00a0\u2000-\u200a\u2028\u2029\u202f\u3000]]]){0,1}\\.){1,255}(xn\\-\\-[\\w\\-]{0,58}\\w|[a-zA-Z[\u00a0-\ud7ff\uf900-\ufdcf\ufdf0-\uffef\u10000-\u1fffd\u20000-\u2fffd\u30000-\u3fffd\u40000-\u4fffd\u50000-\u5fffd\u60000-\u6fffd\u70000-\u7fffd\u80000-\u8fffd\u90000-\u9fffd\ua0000-\uafffd\ub0000-\ubfffd\uc0000-\ucfffd\ud0000-\udfffd\ue1000-\uefffd&&[^\u00a0\u2000-\u200a\u2028\u2029\u202f\u3000]]]{2,63})|((25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9])\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[0-9]))))(?:\\:\\d{1,5})?)(\\/(?:(?:[a-zA-Z0-9[\u00a0-\ud7ff\uf900-\ufdcf\ufdf0-\uffef\u10000-\u1fffd\u20000-\u2fffd\u30000-\u3fffd\u40000-\u4fffd\u50000-\u5fffd\u60000-\u6fffd\u70000-\u7fffd\u80000-\u8fffd\u90000-\u9fffd\ua0000-\uafffd\ub0000-\ubfffd\uc0000-\ucfffd\ud0000-\udfffd\ue1000-\uefffd&&[^\u00a0\u2000-\u200a\u2028\u2029\u202f\u3000]]\\;\\/\\?\\:\\@\\&\\=\\#\\~\\[\\]\\-\\.\\+\\!\\*\\'\\(\\)\\,\\_\\$])|(?:\\%))*)?(?:\\b|$|^))");
        }
        A00 = patternA00;
        A02(spannable, Linkify.sUrlMatchFilter, null, arrayList, patternA00, A03);
        if ((i & 2) != 0) {
            A02(spannable, null, null, arrayList, AbstractC10580Ql.A00, A01);
        }
        if (A06(spannable, c6e5, arrayList, i)) {
            A02(spannable, Linkify.sPhoneNumberMatchFilter, Linkify.sPhoneNumberTransformFilter, arrayList, AbstractC18600mW.A00, A02);
        }
        if ((i & 8) != 0) {
            A03(spannable, null, arrayList);
        }
        A05(arrayList);
        return arrayList;
    }

    public static final void A02(Spannable spannable, Linkify.MatchFilter matchFilter, Linkify.TransformFilter transformFilter, ArrayList arrayList, Pattern pattern, String[] strArr) {
        StringBuilder sb;
        Matcher matcher = pattern.matcher(spannable);
        while (matcher.find()) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            if (matchFilter == null || matchFilter.acceptMatch(spannable, iStart, iEnd)) {
                C52A c52a = new C52A();
                String strGroup = matcher.group(0);
                if (transformFilter != null) {
                    strGroup = transformFilter.transformUrl(matcher, strGroup);
                }
                int i = 0;
                while (true) {
                    if (i >= strArr.length) {
                        sb = new StringBuilder();
                        sb.append(strArr[0]);
                        sb.append(strGroup);
                        break;
                    }
                    String str = strArr[i];
                    if (strGroup.regionMatches(true, 0, str, 0, str.length())) {
                        String str2 = strArr[i];
                        if (!strGroup.regionMatches(false, 0, str2, 0, str2.length())) {
                            sb = AnonymousClass001.A0k();
                            String str3 = strArr[i];
                            sb.append(str3);
                            sb.append(strGroup.substring(str3.length()));
                        }
                    } else {
                        i++;
                    }
                }
                strGroup = sb.toString();
                c52a.A02 = strGroup;
                c52a.A01 = iStart;
                c52a.A00 = iEnd;
                arrayList.add(c52a);
            }
        }
    }

    public static final void A03(Spannable spannable, C6E6 c6e6, ArrayList arrayList) {
        int iIndexOf;
        String string = spannable.toString();
        if (c6e6 == null) {
            c6e6 = C6E6.A00;
        }
        int i = 0;
        while (true) {
            try {
                String strAU2 = c6e6.AU2(string);
                if (strAU2 == null || (iIndexOf = string.indexOf(strAU2)) < 0) {
                    return;
                }
                C52A c52a = new C52A();
                int length = strAU2.length() + iIndexOf;
                c52a.A01 = iIndexOf + i;
                c52a.A00 = i + length;
                string = string.substring(length);
                i += length;
                try {
                    c52a.A02 = AbstractC10760Rg.A0Z(ECE.A00(161), URLEncoder.encode(strAU2, "UTF-8"));
                    arrayList.add(c52a);
                } catch (UnsupportedEncodingException unused) {
                }
            } catch (UnsupportedOperationException unused2) {
                return;
            }
        }
    }

    @NeverInline
    public static final void A04(Spannable spannable, InterfaceC163867lB interfaceC163867lB, String str, int i, int i2) {
        if (interfaceC163867lB != null) {
            interfaceC163867lB.A9A(spannable, i, i2, str);
        } else {
            spannable.setSpan(new URLSpan(str), i, i2, 33);
        }
    }

    public static final void A05(ArrayList arrayList) {
        int i;
        Collections.sort(arrayList, A04);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size - 1) {
            C52A c52a = (C52A) arrayList.get(i2);
            C52A c52a2 = (C52A) arrayList.get(i2 + 1);
            if (c52a.A01 <= c52a2.A01 && c52a.A00 > c52a2.A01) {
                if (c52a2.A00 <= c52a.A00 || c52a.A00 - c52a.A01 > c52a2.A00 - c52a2.A01) {
                    i = i2 + 1;
                } else if (c52a.A00 - c52a.A01 < c52a2.A00 - c52a2.A01) {
                    i = i2;
                }
                if (i != -1) {
                    arrayList.remove(i);
                    size--;
                }
            }
            i2++;
        }
    }

    public static final boolean A06(Spannable spannable, C6E5 c6e5, List list, int i) {
        if ((i & 4) == 0) {
            return false;
        }
        if (c6e5 == null) {
            return true;
        }
        int length = spannable.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (Character.isDigit(spannable.charAt(i2))) {
                PhoneNumberMatcher phoneNumberMatcher = new PhoneNumberMatcher(c6e5.A01, spannable.toString(), c6e5.A00.A04().getCountry(), PhoneNumberUtil.Leniency.POSSIBLE, Long.MAX_VALUE);
                while (phoneNumberMatcher.hasNext()) {
                    PhoneNumberMatch phoneNumberMatch = (PhoneNumberMatch) phoneNumberMatcher.next();
                    C52A c52a = new C52A();
                    String str = phoneNumberMatch.rawString;
                    C24750yX.A0C(str);
                    c52a.A02 = AbstractC10760Rg.A0Z("tel:", C6E5.A00(c6e5, str));
                    int i3 = phoneNumberMatch.start;
                    c52a.A01 = i3;
                    c52a.A00 = i3 + phoneNumberMatch.rawString.length();
                    list.add(c52a);
                }
                return false;
            }
        }
        return false;
    }
}
