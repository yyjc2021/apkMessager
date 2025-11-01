package p000X;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* renamed from: X.QnW, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54064QnW {
    public List A00;
    public final long A01;
    public final long A02;
    public final C54064QnW A03;
    public final C53572QOq A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final boolean A09;
    public final String[] A0A;
    public final HashMap A0B;
    public final HashMap A0C;

    public C54064QnW(C54064QnW c54064QnW, C53572QOq c53572QOq, String str, String str2, String str3, String str4, String[] strArr, long j, long j2) {
        this.A07 = str;
        this.A08 = str2;
        this.A05 = str4;
        this.A04 = c53572QOq;
        this.A0A = strArr;
        this.A09 = AnonymousClass001.A1S(str2);
        this.A02 = j;
        this.A01 = j2;
        AbstractC116205dI.A01(str3);
        this.A06 = str3;
        this.A03 = c54064QnW;
        this.A0C = AnonymousClass001.A0w();
        this.A0B = AnonymousClass001.A0w();
    }

    public static SpannableStringBuilder A00(String str, Map map) {
        if (!map.containsKey(str)) {
            C53902QiI c53902QiI = new C53902QiI();
            c53902QiI.A0G = new SpannableStringBuilder();
            c53902QiI.A0D = null;
            map.put(str, c53902QiI);
        }
        CharSequence charSequence = ((C53902QiI) map.get(str)).A0G;
        AbstractC116205dI.A01(charSequence);
        return (SpannableStringBuilder) charSequence;
    }

    public static C53572QOq A01(C53572QOq c53572QOq, Map map, String[] strArr) {
        int length;
        int i = 0;
        if (c53572QOq == null) {
            if (strArr == null) {
                return null;
            }
            length = strArr.length;
            if (length == 1) {
                return (C53572QOq) map.get(strArr[0]);
            }
            if (length <= 1) {
                return c53572QOq;
            }
            c53572QOq = new C53572QOq();
        } else {
            if (strArr == null) {
                return c53572QOq;
            }
            length = strArr.length;
            if (length == 1) {
                c53572QOq.A00((C53572QOq) map.get(strArr[0]));
                return c53572QOq;
            }
            if (length <= 1) {
                return c53572QOq;
            }
        }
        do {
            c53572QOq.A00((C53572QOq) map.get(strArr[i]));
            i++;
        } while (i < length);
        return c53572QOq;
    }

    public static void A02(C54064QnW c54064QnW, String str, List list, long j) {
        String str2;
        String str3 = c54064QnW.A06;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (c54064QnW.A06(j) && "div".equals(c54064QnW.A07) && (str2 = c54064QnW.A05) != null) {
            list.add(AbstractC36435HSq.A0e(str, str2));
            return;
        }
        int i = 0;
        while (true) {
            List list2 = c54064QnW.A00;
            if (i >= (list2 == null ? 0 : list2.size())) {
                return;
            }
            A02(c54064QnW.A07(i), str, list, j);
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C54064QnW c54064QnW, String str, Map map, long j, boolean z) {
        boolean z2;
        String str2 = str;
        HashMap map2 = c54064QnW.A0C;
        map2.clear();
        HashMap map3 = c54064QnW.A0B;
        map3.clear();
        String str3 = c54064QnW.A07;
        if ("metadata".equals(str3)) {
            return;
        }
        String str4 = c54064QnW.A06;
        if (!"".equals(str4)) {
            str2 = str4;
        }
        if (c54064QnW.A09 && z) {
            SpannableStringBuilder spannableStringBuilderA00 = A00(str2, map);
            String str5 = c54064QnW.A08;
            AbstractC116205dI.A01(str5);
            spannableStringBuilderA00.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str3) && z) {
            A00(str2, map).append('\n');
            return;
        }
        if (c54064QnW.A06(j)) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                AnonymousClass001.A1E(entryA13.getKey(), map2, C53902QiI.A00(entryA13));
            }
            boolean zEquals = MDo.__redex_internal_original_name.equals(str3);
            int i = 0;
            while (true) {
                List list = c54064QnW.A00;
                if (i >= (list == null ? 0 : list.size())) {
                    break;
                }
                C54064QnW c54064QnWA07 = c54064QnW.A07(i);
                if (!z) {
                    z2 = false;
                    if (zEquals) {
                        z2 = true;
                    }
                }
                A03(c54064QnWA07, str2, map, j, z2);
                i++;
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderA002 = A00(str2, map);
                int length = spannableStringBuilderA002.length();
                while (true) {
                    length--;
                    if (length < 0) {
                        break;
                    } else if (spannableStringBuilderA002.charAt(length) != ' ') {
                        if (spannableStringBuilderA002.charAt(length) != '\n') {
                            spannableStringBuilderA002.append('\n');
                        }
                    }
                }
            }
            Iterator itA122 = AnonymousClass001.A12(map);
            while (itA122.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                AnonymousClass001.A1E(entryA132.getKey(), map3, C53902QiI.A00(entryA132));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0020 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(C54064QnW c54064QnW, String str, Map map, Map map2, Map map3, long j) {
        int iA01;
        int i;
        int i2;
        Object qww;
        int i3;
        Object absoluteSizeSpan;
        if (!c54064QnW.A06(j)) {
            return;
        }
        String str2 = c54064QnW.A06;
        String str3 = str2;
        if ("".equals(str2)) {
            str3 = str;
        }
        Iterator itA10 = AnonymousClass001.A10(c54064QnW.A0B);
        while (true) {
            if (!itA10.hasNext()) {
                break;
            }
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            Object key = entryA13.getKey();
            HashMap map4 = c54064QnW.A0C;
            iA01 = map4.containsKey(key) ? AnonymousClass001.A01(map4.get(key)) : 0;
            int iA0F = AbstractC50864Ofz.A0F(entryA13);
            if (iA01 != iA0F) {
                Object obj = map3.get(key);
                AbstractC116205dI.A01(obj);
                C53902QiI c53902QiI = (C53902QiI) obj;
                Object obj2 = map2.get(str3);
                AbstractC116205dI.A01(obj2);
                int i4 = ((C52695Prn) obj2).A08;
                C53572QOq c53572QOqA01 = A01(c54064QnW.A04, map, c54064QnW.A0A);
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c53902QiI.A0G;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    c53902QiI.A0G = spannableStringBuilder;
                    c53902QiI.A0D = null;
                }
                if (c53572QOqA01 != null) {
                    C54064QnW c54064QnW2 = c54064QnW.A03;
                    int i5 = c53572QOqA01.A03;
                    if (i5 == -1 && c53572QOqA01.A06 == -1) {
                        i = -1;
                    } else {
                        i = (AnonymousClass001.A1P(i5, 1) ? 1 : 0) | (c53572QOqA01.A06 == 1 ? 2 : 0);
                    }
                    if (i != -1) {
                        spannableStringBuilder.setSpan(new StyleSpan(i), iA01, iA0F, 33);
                    }
                    int i6 = 1;
                    if (c53572QOqA01.A07 == 1) {
                        spannableStringBuilder.setSpan(new StrikethroughSpan(), iA01, iA0F, 33);
                    }
                    if (c53572QOqA01.A0B == 1) {
                        spannableStringBuilder.setSpan(new UnderlineSpan(), iA01, iA0F, 33);
                    }
                    if (c53572QOqA01.A0K) {
                        QSY.A01(spannableStringBuilder, new ForegroundColorSpan(c53572QOqA01.A04), iA01, iA0F);
                    }
                    if (c53572QOqA01.A0J) {
                        QSY.A01(spannableStringBuilder, new BackgroundColorSpan(c53572QOqA01.A02), iA01, iA0F);
                    }
                    String str4 = c53572QOqA01.A0G;
                    if (str4 != null) {
                        QSY.A01(spannableStringBuilder, new TypefaceSpan(str4), iA01, iA0F);
                    }
                    QJP qjp = c53572QOqA01.A0E;
                    if (qjp != null) {
                        int i7 = qjp.A01;
                        if (i7 != -1) {
                            i6 = qjp.A00;
                        } else if (i4 != 2) {
                            i7 = 1;
                            if (i4 == 1) {
                                i7 = 3;
                            }
                        }
                        int i8 = qjp.A02;
                        if (i8 == -2) {
                            i8 = 1;
                        }
                        QSY.A01(spannableStringBuilder, new C53684QWr(i7, i6, i8), iA01, iA0F);
                    }
                    int i9 = c53572QOqA01.A09;
                    if (i9 != 2) {
                        if (i9 == 3 || i9 == 4) {
                            qww = new C52905PvT();
                            spannableStringBuilder.setSpan(qww, iA01, iA0F, 33);
                        }
                        if (c53572QOqA01.A0A == 1) {
                            QSY.A01(spannableStringBuilder, new C52901PvP(), iA01, iA0F);
                        }
                        i3 = c53572QOqA01.A05;
                        if (i3 != 1) {
                            absoluteSizeSpan = new AbsoluteSizeSpan((int) c53572QOqA01.A00, true);
                        } else if (i3 != 2) {
                            if (i3 == 3) {
                                QSY.A00(spannableStringBuilder, c53572QOqA01.A00 / 100.0f, iA01, iA0F);
                            }
                            if (MDo.__redex_internal_original_name.equals(c54064QnW.A07)) {
                                float f = c53572QOqA01.A01;
                                if (f != Float.MAX_VALUE) {
                                    c53902QiI.A03 = (f * (-90.0f)) / 100.0f;
                                }
                                Layout.Alignment alignment = c53572QOqA01.A0D;
                                if (alignment != null) {
                                    c53902QiI.A0F = alignment;
                                }
                                Layout.Alignment alignment2 = c53572QOqA01.A0C;
                                if (alignment2 != null) {
                                    c53902QiI.A0E = alignment2;
                                }
                            }
                        } else {
                            absoluteSizeSpan = new RelativeSizeSpan(c53572QOqA01.A00);
                        }
                        QSY.A01(spannableStringBuilder, absoluteSizeSpan, iA01, iA0F);
                        if (MDo.__redex_internal_original_name.equals(c54064QnW.A07)) {
                        }
                    } else {
                        while (true) {
                            if (c54064QnW2 == null) {
                                break;
                            }
                            C53572QOq c53572QOqA012 = A01(c54064QnW2.A04, map, c54064QnW2.A0A);
                            if (c53572QOqA012 == null || c53572QOqA012.A09 != 1) {
                                c54064QnW2 = c54064QnW2.A03;
                            } else {
                                ArrayDeque arrayDequeA11 = AbstractC50863Ofy.A11();
                                arrayDequeA11.push(c54064QnW2);
                                while (true) {
                                    if (arrayDequeA11.isEmpty()) {
                                        break;
                                    }
                                    C54064QnW c54064QnW3 = (C54064QnW) arrayDequeA11.pop();
                                    C53572QOq c53572QOq = c54064QnW3.A04;
                                    String[] strArr = c54064QnW3.A0A;
                                    C53572QOq c53572QOqA013 = A01(c53572QOq, map, strArr);
                                    if (c53572QOqA013 == null || c53572QOqA013.A09 != 3) {
                                        List list = c54064QnW3.A00;
                                        if (list != null) {
                                            int size = list.size();
                                            while (true) {
                                                size--;
                                                if (size >= 0) {
                                                    arrayDequeA11.push(c54064QnW3.A07(size));
                                                }
                                            }
                                        }
                                    } else {
                                        List list2 = c54064QnW3.A00;
                                        if (list2 == null || list2.size() != 1 || c54064QnW3.A07(0).A08 == null) {
                                            AbstractC116545dq.A02("Skipping rubyText node without exactly one text child.");
                                        } else {
                                            String str5 = c54064QnW3.A07(0).A08;
                                            C53572QOq c53572QOqA014 = A01(c53572QOq, map, strArr);
                                            if (c53572QOqA014 != null) {
                                                i2 = c53572QOqA014.A08;
                                                if (i2 == -1) {
                                                }
                                                qww = new QWW(str5, i2);
                                            } else {
                                                i2 = -1;
                                            }
                                            C53572QOq c53572QOqA015 = A01(c54064QnW2.A04, map, c54064QnW2.A0A);
                                            if (c53572QOqA015 != null) {
                                                i2 = c53572QOqA015.A08;
                                            }
                                            qww = new QWW(str5, i2);
                                        }
                                    }
                                }
                            }
                        }
                        spannableStringBuilder.setSpan(qww, iA01, iA0F, 33);
                        if (c53572QOqA01.A0A == 1) {
                        }
                        i3 = c53572QOqA01.A05;
                        if (i3 != 1) {
                        }
                        QSY.A01(spannableStringBuilder, absoluteSizeSpan, iA01, iA0F);
                        if (MDo.__redex_internal_original_name.equals(c54064QnW.A07)) {
                        }
                    }
                }
            }
        }
        while (true) {
            List list3 = c54064QnW.A00;
            if (iA01 >= (list3 == null ? 0 : list3.size())) {
                return;
            }
            A04(c54064QnW.A07(iA01), str3, map, map2, map3, j);
            iA01++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(C54064QnW c54064QnW, TreeSet treeSet, boolean z) {
        boolean z2;
        String str = c54064QnW.A07;
        boolean zEquals = MDo.__redex_internal_original_name.equals(str);
        boolean zEquals2 = "div".equals(str);
        if (z || zEquals || (zEquals2 && c54064QnW.A05 != null)) {
            long j = c54064QnW.A02;
            if (j != -9223372036854775807L) {
                C18N.A1R(treeSet, j);
            }
            long j2 = c54064QnW.A01;
            if (j2 != -9223372036854775807L) {
                C18N.A1R(treeSet, j2);
            }
        }
        if (c54064QnW.A00 != null) {
            for (int i = 0; i < c54064QnW.A00.size(); i++) {
                C54064QnW c54064QnW2 = (C54064QnW) c54064QnW.A00.get(i);
                if (!z) {
                    z2 = false;
                    if (zEquals) {
                        z2 = true;
                    }
                }
                A05(c54064QnW2, treeSet, z2);
            }
        }
    }

    private boolean A06(long j) {
        long j2 = this.A02;
        if (j2 == -9223372036854775807L && this.A01 == -9223372036854775807L) {
            return true;
        }
        if (j2 <= j && this.A01 == -9223372036854775807L) {
            return true;
        }
        if (j2 != -9223372036854775807L || j >= this.A01) {
            return j2 <= j && j < this.A01;
        }
        return true;
    }

    private C54064QnW A07(int i) {
        List list = this.A00;
        if (list != null) {
            return (C54064QnW) list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }
}
