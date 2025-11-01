package p000X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.71q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1511871q {
    public final Context A00;
    public final C1D3 A01;
    public final Pattern A02;
    public final Pattern A03;
    public final boolean A04;
    public final Pattern A05;

    public C1511871q(Context context, C1D3 c1d3, boolean z) {
        C24750yX.A0G(c1d3, 1);
        this.A01 = c1d3;
        this.A00 = context;
        this.A04 = z;
        this.A02 = Pattern.compile("(\\@+)([^\\s]+)*");
        this.A03 = Pattern.compile("(\\/+)([^\\s]+)*");
        this.A05 = Pattern.compile("([^\\s]+$)");
    }

    public static final int A00(C1511871q c1511871q, CharSequence charSequence, boolean z, boolean z2) {
        C24750yX.A0G(charSequence, 0);
        Pattern pattern = c1511871q.A02;
        if (z && AbstractC18130li.A05(charSequence, '/', charSequence.length() - 1) > AbstractC18130li.A05(charSequence, '@', charSequence.length() - 1)) {
            pattern = c1511871q.A03;
        }
        Matcher matcher = pattern.matcher(charSequence);
        int iStart = -1;
        while (matcher.find()) {
            iStart = matcher.start();
        }
        C167497sc[] c167497scArr = (C167497sc[]) SpannedString.valueOf(charSequence).getSpans(iStart, iStart + 1, C167497sc.class);
        if (c167497scArr == null) {
            C24750yX.A0F(c167497scArr);
        }
        int i = c167497scArr.length == 0 ? iStart : -1;
        Matcher matcher2 = c1511871q.A05.matcher(charSequence);
        int iStart2 = 0;
        while (matcher2.find()) {
            iStart2 = matcher2.start();
        }
        C167497sc[] c167497scArr2 = (C167497sc[]) SpannedString.valueOf(charSequence).getSpans(iStart2, iStart2 + 1, C167497sc.class);
        if (c167497scArr2 == null) {
            C24750yX.A0F(c167497scArr2);
        }
        if (!(c167497scArr2.length == 0)) {
            iStart2 = -1;
        }
        if (z2 && iStart2 != 0) {
            iStart2 = -1;
        }
        return i != -1 ? i : iStart2;
    }

    public static final String A01(FbUserSession fbUserSession, C1511871q c1511871q, CharSequence charSequence, int i, boolean z, boolean z2) {
        String string;
        int length;
        if (i >= 0) {
            int length2 = charSequence.length();
            if (length2 > i) {
                length2 = i;
            }
            CharSequence charSequenceSubSequence = charSequence.subSequence(0, length2);
            int iA00 = A00(c1511871q, charSequenceSubSequence, z, z2);
            int length3 = charSequenceSubSequence.length();
            if (iA00 >= 0 && (string = charSequenceSubSequence.subSequence(iA00, length3).toString()) != null && (length = string.length()) != 0 && (AbstractC18130li.A04(string, '@', 0) >= 0 || ((z && AbstractC18130li.A04(string, '/', 0) >= 0) || (!C18N.A1X(((C79553mp) C1C7.A02(null, fbUserSession, 68591)).A00, 72343239428089609L) && length >= 3 && (Character.isUpperCase(string.codePointAt(0)) || length >= 4))))) {
                return string;
            }
        }
        return null;
    }

    public static final void A02(SpannableStringBuilder spannableStringBuilder, String str, ArrayList arrayList, int i) {
        C80J c80j = new C80J(i);
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(str).append((CharSequence) " ");
        spannableStringBuilderAppend.setSpan(c80j, 0, spannableStringBuilderAppend.length() - 1, 33);
        arrayList.add(c80j);
        spannableStringBuilder.append((CharSequence) spannableStringBuilderAppend);
    }

    public static final boolean A03(C1511871q c1511871q, String str, String str2) {
        Boolean boolValueOf = null;
        if (str != null) {
            String lowerCase = str.toLowerCase(c1511871q.A01.A04());
            C24750yX.A0C(lowerCase);
            C24750yX.A0G(str2, 1);
            boolValueOf = Boolean.valueOf(lowerCase.startsWith(str2));
        }
        if (!C24750yX.areEqual(boolValueOf, true)) {
            return false;
        }
        String strA0t = C18N.A0t(c1511871q.A00, 2132026017);
        if (C24750yX.areEqual(str, strA0t) && C24750yX.A0W(str2, 1, strA0t)) {
            return c1511871q.A04;
        }
        return true;
    }

    public final String A04(String str) {
        C24750yX.A0G(str, 0);
        String lowerCase = str.toLowerCase(this.A01.A04());
        C24750yX.A0C(lowerCase);
        return (lowerCase.startsWith("@") || lowerCase.startsWith("/")) ? AbstractC93734aB.A18(lowerCase, 1) : lowerCase;
    }
}
