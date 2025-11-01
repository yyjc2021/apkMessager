package p000X;

import java.lang.Character;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class NtI implements OU4 {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public MP8 A04;
    public Map A05;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.OU4
    public List DFO(String str) {
        ?? A07;
        ?? A0t;
        int length;
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(str, 0);
        arrayListA0v.add(new C46105LqR(0, 0, "[CLS]", this.A01));
        MP8 mp8 = this.A04;
        String strA04 = str;
        if (mp8.A00) {
            strA04 = C24750yX.A04(str);
        }
        char[] charArray = strA04.toCharArray();
        C24750yX.A0C(charArray);
        int length2 = charArray.length;
        if (length2 == 0) {
            A07 = C17700kr.A00;
        } else if (length2 != 1) {
            A07 = AnonymousClass001.A0u(length2);
            int i = 0;
            do {
                A07.add(Character.valueOf(charArray[i]));
                i++;
            } while (i < length2);
        } else {
            A07 = C24750yX.A07(Character.valueOf(charArray[0]));
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : A07) {
            Character ch = (Character) obj;
            char cCharValue = ch.charValue();
            if (cCharValue != 0 && cCharValue != '\ufffd') {
                Set set = AbstractC48529N8w.A00;
                if (AbstractC16250gj.A1H(9, 10, 13).contains(Integer.valueOf(cCharValue)) || Character.getType(cCharValue) != 15) {
                    if (!AbstractC48529N8w.A00.contains(ch)) {
                        arrayListA0t.add(obj);
                    }
                }
            }
        }
        ArrayList<Character> arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            char cCharValue2 = ((Character) it.next()).charValue();
            if (C05B.A00(cCharValue2)) {
                cCharValue2 = ' ';
            }
            arrayListA1R.add(Character.valueOf(cCharValue2));
        }
        if (mp8.A00) {
            arrayListA1R = AnonymousClass001.A0t();
            for (Object obj2 : arrayListA1R) {
                char cCharValue3 = ((Character) obj2).charValue();
                Set set2 = AbstractC48529N8w.A00;
                if (Character.getType(cCharValue3) != 6) {
                    arrayListA1R.add(obj2);
                }
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Character ch2 : arrayListA1R) {
            char cCharValue4 = ch2.charValue();
            Set set3 = AbstractC48529N8w.A00;
            Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(cCharValue4);
            if (C24750yX.areEqual(unicodeBlockOf, Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS) || C24750yX.areEqual(unicodeBlockOf, Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS) || C24750yX.areEqual(unicodeBlockOf, Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A) || C24750yX.areEqual(unicodeBlockOf, Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B) || C24750yX.areEqual(unicodeBlockOf, Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION) || C24750yX.areEqual(unicodeBlockOf, Character.UnicodeBlock.HANGUL_SYLLABLES) || C24750yX.areEqual(unicodeBlockOf, Character.UnicodeBlock.HIRAGANA) || C24750yX.areEqual(unicodeBlockOf, Character.UnicodeBlock.KATAKANA) || C24750yX.areEqual(unicodeBlockOf, Character.UnicodeBlock.BOPOMOFO) || C24750yX.areEqual(unicodeBlockOf, Character.UnicodeBlock.COMMON_INDIC_NUMBER_FORMS) || AbstractC48529N8w.A00(cCharValue4)) {
                arrayListA0t2.add(' ');
                arrayListA0t2.add(ch2);
                arrayListA0t2.add(' ');
            } else {
                arrayListA0t2.add(ch2);
            }
        }
        List listA0w = C18O.A0w(AbstractC12100Xa.A0b("", "", "", arrayListA0t2, null, -1), " ", 0);
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        for (Object obj3 : listA0w) {
            if (((String) obj3).length() > 0) {
                arrayListA0t3.add(obj3);
            }
        }
        char[] charArray2 = strA04.toCharArray();
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(charArray2);
        Iterator it2 = arrayListA0t3.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it2);
            char[] charArray3 = strA0h.toCharArray();
            C24750yX.A0C(charArray3);
            int i3 = 0;
            while (true) {
                length = charArray3.length;
                if (i3 >= length || i2 >= charArray2.length) {
                    break;
                }
                char c = charArray2[i2];
                i2++;
                if (c == charArray3[i3]) {
                    i3++;
                }
            }
            arrayListA0y.add(new C46116Lqj(strA0h, i2 - length, i2, 2));
        }
        Iterator it3 = arrayListA0y.iterator();
        while (it3.hasNext()) {
            C46116Lqj c46116Lqj = (C46116Lqj) it3.next();
            String str2 = c46116Lqj.A02;
            int i4 = c46116Lqj.A01;
            int length3 = str2.length();
            if (length3 > this.A00) {
                A0t = C17700kr.A00;
                break;
            }
            A0t = AnonymousClass001.A0t();
            int i5 = 0;
            while (i5 < length3) {
                for (int i6 = length3; i5 < i6; i6--) {
                    String strA05 = C24750yX.A05(str2, i5, i6);
                    if (i5 > 0) {
                        strA05 = AbstractC10760Rg.A0Z("##", strA05);
                    }
                    Map map = this.A05;
                    if (map.containsKey(strA05)) {
                        Object obj4 = map.get(strA05);
                        if (obj4 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        A0t.add(new C46105LqR(i4 + i5, i4 + i6, strA05, AnonymousClass001.A07(obj4)));
                        i5 = i6;
                    }
                }
                A0t = C17700kr.A00;
                break;
            }
            if (A0t.isEmpty()) {
                arrayListA0v.add(new C46105LqR(i4, c46116Lqj.A00, "[UNK]", this.A03));
            } else {
                arrayListA0v.addAll(A0t);
            }
        }
        long j = this.A02;
        int length4 = str.length();
        arrayListA0v.add(new C46105LqR(length4, length4, "[SEP]", j));
        return arrayListA0v;
    }
}
