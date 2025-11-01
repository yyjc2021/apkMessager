package p000X;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.google.common.collect.ImmutableList;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.RIx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54699RIx implements InterfaceC55843Rqq {
    public static final Pattern A04 = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");
    public static final Pattern A03 = Pattern.compile("\\{\\\\.*?\\}");
    public final StringBuilder A01 = AnonymousClass001.A0k();
    public final ArrayList A02 = AnonymousClass001.A0t();
    public final C6OJ A00 = AbstractC50863Ofy.A0Q();

    public static long A00(Matcher matcher, int i) {
        String strGroup = matcher.group(i + 1);
        long j = (strGroup != null ? Long.parseLong(strGroup) * 60 * 60 * 1000 : 0L) + (AbstractC50864Ofz.A0O(matcher, i + 2) * 60 * 1000) + (AbstractC50864Ofz.A0O(matcher, i + 3) * 1000);
        String strGroup2 = matcher.group(i + 4);
        if (strGroup2 != null) {
            j += Long.parseLong(strGroup2);
        }
        return j * 1000;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C53730QZt A01(Spanned spanned, String str) {
        boolean zEquals;
        int i;
        boolean zEquals2;
        int i2;
        if (str == null) {
            return new C53730QZt(null, null, null, spanned, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, 0.0f, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, -16777216, Integer.MIN_VALUE, 0, false);
        }
        int iHashCode = str.hashCode();
        switch (iHashCode) {
            case -685620710:
                zEquals = str.equals("{\\an1}");
                i = 0;
                if (!zEquals) {
                    i = 1;
                    break;
                }
                break;
            case -685620648:
                zEquals = str.equals("{\\an3}");
                i = 2;
                if (!zEquals) {
                }
                break;
            case -685620617:
                zEquals = str.equals("{\\an4}");
                i = 0;
                if (!zEquals) {
                }
                break;
            case -685620555:
                zEquals = str.equals("{\\an6}");
                i = 2;
                if (!zEquals) {
                }
                break;
            case -685620524:
                zEquals = str.equals("{\\an7}");
                i = 0;
                if (!zEquals) {
                }
                break;
            case -685620462:
                zEquals = str.equals("{\\an9}");
                i = 2;
                if (!zEquals) {
                }
                break;
        }
        switch (iHashCode) {
            case -685620710:
                zEquals2 = str.equals("{\\an1}");
                i2 = 2;
                if (!zEquals2) {
                    i2 = 1;
                    break;
                }
                break;
            case -685620679:
                zEquals2 = str.equals("{\\an2}");
                i2 = 2;
                if (!zEquals2) {
                }
                break;
            case -685620648:
                zEquals2 = str.equals("{\\an3}");
                i2 = 2;
                if (!zEquals2) {
                }
                break;
            case -685620524:
                zEquals2 = str.equals("{\\an7}");
                i2 = 0;
                if (!zEquals2) {
                }
                break;
            case -685620493:
                zEquals2 = str.equals("{\\an8}");
                i2 = 0;
                if (!zEquals2) {
                }
                break;
            case -685620462:
                zEquals2 = str.equals("{\\an9}");
                i2 = 0;
                if (!zEquals2) {
                }
                break;
        }
        return new C53730QZt(null, null, null, spanned, AbstractC50867Og2.A02(i2), AbstractC50867Og2.A02(i), -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, 0.0f, 0, i2, i, Integer.MIN_VALUE, -16777216, Integer.MIN_VALUE, 0, false);
    }

    @Override // p000X.InterfaceC55843Rqq
    public void CgV(InterfaceC56100Rvq interfaceC56100Rvq, QIQ qiq, byte[] bArr, int i, int i2) throws NumberFormatException {
        String str;
        C6OJ c6oj = this.A00;
        Charset charsetA0X = AbstractC50867Og2.A0X(c6oj, bArr, i, i2);
        long j = qiq.A00;
        ArrayList arrayListA0t = (j == -9223372036854775807L || !qiq.A01) ? null : AnonymousClass001.A0t();
        while (true) {
            String strA0P = c6oj.A0P(charsetA0X);
            if (strA0P == null) {
                break;
            }
            if (strA0P.length() != 0) {
                try {
                    Integer.parseInt(strA0P);
                    String strA0P2 = c6oj.A0P(charsetA0X);
                    if (strA0P2 == null) {
                        AbstractC116545dq.A04("SubripParser", "Unexpected end");
                        break;
                    }
                    Matcher matcher = A04.matcher(strA0P2);
                    if (matcher.matches()) {
                        long jA00 = A00(matcher, 1);
                        long jA002 = A00(matcher, 6);
                        StringBuilder sb = this.A01;
                        int i3 = 0;
                        sb.setLength(0);
                        ArrayList arrayList = this.A02;
                        arrayList.clear();
                        while (true) {
                            String strA0P3 = c6oj.A0P(charsetA0X);
                            if (TextUtils.isEmpty(strA0P3)) {
                                break;
                            }
                            if (sb.length() > 0) {
                                sb.append("<br>");
                            }
                            String strTrim = strA0P3.trim();
                            StringBuilder sbA0o = AnonymousClass001.A0o(strTrim);
                            Matcher matcher2 = A03.matcher(strTrim);
                            int i4 = 0;
                            while (matcher2.find()) {
                                String strGroup = matcher2.group();
                                arrayList.add(strGroup);
                                int iStart = matcher2.start() - i4;
                                int length = strGroup.length();
                                sbA0o.replace(iStart, iStart + length, "");
                                i4 += length;
                            }
                            AnonymousClass001.A1H(sb, sbA0o);
                        }
                        Spanned spannedFromHtml = Html.fromHtml(sb.toString());
                        while (true) {
                            if (i3 >= arrayList.size()) {
                                str = null;
                                break;
                            }
                            str = (String) arrayList.get(i3);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                        if (j == -9223372036854775807L || jA002 >= j) {
                            interfaceC56100Rvq.accept(new C53488QJr(ImmutableList.m411of((Object) A01(spannedFromHtml, str)), jA00, jA002 - jA00));
                        } else if (arrayListA0t != null) {
                            arrayListA0t.add(new C53488QJr(ImmutableList.m411of((Object) A01(spannedFromHtml, str)), jA00, jA002 - jA00));
                        }
                    } else {
                        AbstractC50865Og0.A1V("Skipping invalid timing: ", strA0P2, "SubripParser");
                    }
                } catch (NumberFormatException unused) {
                    AbstractC50865Og0.A1V("Skipping invalid index: ", strA0P, "SubripParser");
                }
            }
        }
        if (arrayListA0t != null) {
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                interfaceC56100Rvq.accept(it.next());
            }
        }
    }

    @Override // p000X.InterfaceC55843Rqq
    public /* synthetic */ void reset() {
    }
}
