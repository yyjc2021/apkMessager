package p000X;

import android.text.SpannedString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.81H */
/* loaded from: classes5.dex */
public final class C81H {
    public static final Object A00(ThreadKey threadKey, EnumC134246Ry enumC134246Ry) {
        Integer num;
        boolean zA15 = threadKey.A15();
        AbstractC204119mW abstractC204119mW = AbstractC204119mW.$redex_init_class;
        int iOrdinal = enumC134246Ry.ordinal();
        if (zA15) {
            int i = 4;
            switch (iOrdinal) {
                case 1:
                    i = 0;
                    break;
                case 2:
                    i = 1;
                    break;
                case 3:
                    i = 3;
                    break;
                case 4:
                    i = 2;
                    break;
                case 5:
                case 6:
                    break;
                default:
                    i = -1;
                    break;
            }
            return Integer.valueOf(i);
        }
        switch (iOrdinal) {
            case 1:
                num = C0RG.A01;
                break;
            case 2:
                num = C0RG.A0C;
                break;
            case 3:
                num = C0RG.A0N;
                break;
            case 4:
                num = C0RG.A0Y;
                break;
            case 6:
                if (!threadKey.A1S()) {
                    num = C0RG.A0u;
                    break;
                }
            case 5:
                num = C0RG.A0j;
                break;
            case 7:
            default:
                num = C0RG.A00;
                break;
            case 8:
                num = C0RG.A1G;
                break;
        }
        return AbstractC133786Qd.A00(num);
    }

    public final List A01(ThreadKey threadKey, CharSequence charSequence) {
        long j;
        HeterogeneousMap heterogeneousMap;
        C6D9 c6d9;
        try {
            SpannedString spannedStringValueOf = SpannedString.valueOf(charSequence);
            int length = spannedStringValueOf.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                if (spannedStringValueOf.charAt(i) != ' ') {
                    break;
                }
                i++;
            }
            int iIntValue = Integer.valueOf(i).intValue();
            if (iIntValue == -1) {
                iIntValue = spannedStringValueOf.length();
            }
            ArrayList arrayList = new ArrayList();
            C167497sc[] c167497scArr = (C167497sc[]) spannedStringValueOf.getSpans(0, spannedStringValueOf.length(), C167497sc.class);
            if (c167497scArr == null) {
                c167497scArr = new C167497sc[0];
            }
            int length2 = c167497scArr.length;
            for (int i2 = 0; i2 < length2; i2++) {
                C167497sc c167497sc = c167497scArr[i2];
                int spanStart = spannedStringValueOf.getSpanStart(c167497sc);
                if (threadKey.A11()) {
                    j = (c167497sc == null || (heterogeneousMap = c167497sc.A00) == null || (c6d9 = (C6D9) heterogeneousMap.A01(C6D9.A01, C6D9.A02)) == null) ? threadKey.A01 : c6d9.A00;
                } else if (c167497sc == null || (objValueOf = c167497sc.A01) == null) {
                    j = threadKey.A04;
                } else {
                    arrayList.add(AbstractC165637oT.A10("mention_type", A00(threadKey, EnumC134246Ry.A07), C18N.A17("mention_id", objValueOf), C18O.A0y("mention_length", spannedStringValueOf.getSpanEnd(c167497sc) - spanStart), C18O.A0y("mention_offset", Math.max(0, spanStart - iIntValue))));
                }
                Object objValueOf = Long.valueOf(j);
                arrayList.add(AbstractC165637oT.A10("mention_type", A00(threadKey, EnumC134246Ry.A07), C18N.A17("mention_id", objValueOf), C18O.A0y("mention_length", spannedStringValueOf.getSpanEnd(c167497sc) - spanStart), C18O.A0y("mention_offset", Math.max(0, spanStart - iIntValue))));
            }
            C5WC[] c5wcArr = (C5WC[]) spannedStringValueOf.getSpans(0, spannedStringValueOf.length(), C5WC.class);
            if (c5wcArr == null) {
                c5wcArr = new C5WC[0];
            }
            for (C5WC c5wc : c5wcArr) {
                int spanStart2 = spannedStringValueOf.getSpanStart(c5wc);
                Object objValueOf2 = c5wc.A01;
                if (objValueOf2 == null) {
                    objValueOf2 = Long.valueOf(threadKey.A11() ? threadKey.A01 : threadKey.A04);
                }
                arrayList.add(AbstractC165637oT.A10("mention_type", A00(threadKey, c5wc.A00), C18N.A17("mention_id", objValueOf2), C18O.A0y("mention_length", spannedStringValueOf.getSpanEnd(c5wc) - spanStart2), C18O.A0y("mention_offset", Math.max(0, spanStart2 - iIntValue))));
            }
            return arrayList;
        } catch (Exception e) {
            AbstractC93754aD.A1H(C18P.A0X(), "Failed to parse spanned text in MentionsParser.getMentions()", e, 817895384);
            return C24750yX.A07(C05A.A0E());
        }
    }

    public final boolean A02(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        try {
            SpannedString spannedStringValueOf = SpannedString.valueOf(charSequence);
            C167497sc[] c167497scArr = (C167497sc[]) spannedStringValueOf.getSpans(0, spannedStringValueOf.length(), C167497sc.class);
            C5WC[] c5wcArr = (C5WC[]) spannedStringValueOf.getSpans(0, spannedStringValueOf.length(), C5WC.class);
            if (c5wcArr == null) {
                c5wcArr = new C5WC[0];
            }
            return ((c167497scArr == null || c167497scArr.length == 0) && c5wcArr.length == 0) ? false : true;
        } catch (Exception e) {
            AbstractC93754aD.A1H(C18P.A0X(), "Failed to parse spanned text in MentionsParser.hasMentionsOrCommands", e, 817895384);
            return false;
        }
    }
}
