package p000X;

import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.JlJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41660JlJ {
    public final C41785JnV A00 = (C41785JnV) AbstractC272018e.A05(115441);

    public static void A00(SpannableStringBuilder spannableStringBuilder, String str, String str2, int i, int i2, boolean z) {
        spannableStringBuilder.append((CharSequence) str);
        if (!z) {
            spannableStringBuilder.setSpan(new StyleSpan(1), spannableStringBuilder.length() - AbstractC22358AkJ.A06(str), spannableStringBuilder.length(), 33);
        }
        String str3 = "\n";
        spannableStringBuilder.append("\n");
        spannableStringBuilder.append((CharSequence) str2);
        if (i != 1) {
            if (!z) {
                for (int i3 = 0; i3 < i2; i3++) {
                    spannableStringBuilder.append("\n");
                }
                return;
            }
            str3 = "\n\n";
        }
        spannableStringBuilder.append((CharSequence) str3);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public SpannableStringBuilder A01(Resources resources, String str, String[] strArr, int i, boolean z) {
        C41785JnV c41785JnV = this.A00;
        HashSet hashSetA04 = c41785JnV.A04(strArr);
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A("");
        int size = hashSetA04.size();
        Iterator it = hashSetA04.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            String strA0l = AbstractC93744aC.A0l(resources, str, c41785JnV.A03(strA0h));
            int i2 = 0;
            switch (strA0h.hashCode()) {
                case -1639857183:
                    if (!strA0h.equals("android.permission-group.CONTACTS")) {
                        break;
                    } else {
                        i2 = 2132032492;
                        break;
                    }
                case -1410061184:
                    if (!strA0h.equals("android.permission-group.PHONE")) {
                        break;
                    } else {
                        i2 = 2132032520;
                        break;
                    }
                case -1250730292:
                    if (!strA0h.equals("android.permission-group.CALENDAR")) {
                        break;
                    } else {
                        i2 = 2132032485;
                        break;
                    }
                case -1140935117:
                    if (!strA0h.equals("android.permission-group.CAMERA")) {
                        break;
                    } else {
                        i2 = 2132032487;
                        break;
                    }
                case -746978218:
                    if (!strA0h.equals("android.permission-group.READ_MEDIA_VISUAL")) {
                        break;
                    } else {
                        i2 = 2132032489;
                        break;
                    }
                case -43134093:
                    if (!strA0h.equals("android.permission-group.READ_MEDIA_AURAL")) {
                        break;
                    } else {
                        i2 = 2132032517;
                        break;
                    }
                case 421761675:
                    if (!strA0h.equals("android.permission-group.SENSORS")) {
                        break;
                    } else {
                        i2 = 2132032522;
                        break;
                    }
                case 828638019:
                    if (!strA0h.equals("android.permission-group.LOCATION")) {
                        break;
                    } else {
                        i2 = 2132032511;
                        break;
                    }
                case 852078861:
                    if (!strA0h.equals("android.permission-group.STORAGE")) {
                        break;
                    } else {
                        i2 = 2132032526;
                        break;
                    }
                case 1581272376:
                    if (!strA0h.equals("android.permission-group.MICROPHONE")) {
                        break;
                    } else {
                        i2 = 2132032514;
                        break;
                    }
                case 1795181803:
                    if (!strA0h.equals("android.permission-group.SMS")) {
                        break;
                    } else {
                        i2 = 2132032524;
                        break;
                    }
            }
            A00(spannableStringBuilderA0A, strA0l, AbstractC93744aC.A0l(resources, str, i2), size, i, z);
            size--;
        }
        return spannableStringBuilderA0A;
    }
}
