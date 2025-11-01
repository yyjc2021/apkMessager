package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: X.R0o, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54320R0o implements InterfaceC55899Rs1 {
    public C54064QnW A00;
    public Map A01;
    public Map A02;
    public Map A03;
    public long[] A04;

    @Override // p000X.InterfaceC55899Rs1
    public List AhT(long j) {
        C54064QnW c54064QnW = this.A00;
        Map map = this.A01;
        Map map2 = this.A03;
        Map map3 = this.A02;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String str = c54064QnW.A06;
        C54064QnW.A02(c54064QnW, str, arrayListA0t, j);
        TreeMap treeMap = new TreeMap();
        C54064QnW.A03(c54064QnW, str, treeMap, j, false);
        C54064QnW.A04(c54064QnW, str, map, map2, treeMap, j);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String strA0c = AnonymousClass001.A0c(pair.second, map3);
            if (strA0c != null) {
                byte[] bArrDecode = Base64.decode(strA0c, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                Object obj = map2.get(pair.first);
                AbstractC116205dI.A01(obj);
                C52695Prn c52695Prn = (C52695Prn) obj;
                arrayListA0t2.add(new C53730QZt(bitmapDecodeByteArray, null, null, null, c52695Prn.A01, c52695Prn.A02, -3.4028235E38f, c52695Prn.A04, c52695Prn.A00, 0.0f, 0, c52695Prn.A05, 0, Integer.MIN_VALUE, -16777216, c52695Prn.A08, 0, false));
            }
        }
        Iterator itA10 = AnonymousClass001.A10(treeMap);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            Object obj2 = map2.get(entryA13.getKey());
            AbstractC116205dI.A01(obj2);
            C52695Prn c52695Prn2 = (C52695Prn) obj2;
            C53902QiI c53902QiI = (C53902QiI) entryA13.getValue();
            CharSequence charSequence = c53902QiI.A0G;
            AbstractC116205dI.A01(charSequence);
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (C52905PvT c52905PvT : (C52905PvT[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C52905PvT.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c52905PvT), spannableStringBuilder.getSpanEnd(c52905PvT), (CharSequence) "");
            }
            for (int i = 0; i < spannableStringBuilder.length(); i++) {
                if (spannableStringBuilder.charAt(i) == ' ') {
                    int i2 = i + 1;
                    while (i2 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i2) == ' ') {
                        i2++;
                    }
                    int i3 = i2 - (i + 1);
                    if (i3 > 0) {
                        spannableStringBuilder.delete(i, i3 + i);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i4 = 0; i4 < spannableStringBuilder.length() - 1; i4++) {
                if (spannableStringBuilder.charAt(i4) == '\n' && spannableStringBuilder.charAt(i4 + 1) == ' ') {
                    spannableStringBuilder.delete(i4 + 1, i4 + 2);
                }
            }
            AbstractC50867Og2.A0p(spannableStringBuilder, 32);
            for (int i5 = 0; i5 < spannableStringBuilder.length() - 1; i5++) {
                if (spannableStringBuilder.charAt(i5) == ' ' && spannableStringBuilder.charAt(i5 + 1) == '\n') {
                    spannableStringBuilder.delete(i5, i5 + 1);
                }
            }
            AbstractC50867Og2.A0p(spannableStringBuilder, 10);
            float f = c52695Prn2.A01;
            int i6 = c52695Prn2.A06;
            c53902QiI.A01 = f;
            c53902QiI.A07 = i6;
            c53902QiI.A06 = c52695Prn2.A05;
            c53902QiI.A02 = c52695Prn2.A02;
            c53902QiI.A04 = c52695Prn2.A04;
            float f2 = c52695Prn2.A03;
            int i7 = c52695Prn2.A07;
            c53902QiI.A05 = f2;
            c53902QiI.A09 = i7;
            c53902QiI.A0A = c52695Prn2.A08;
            arrayListA0t2.add(c53902QiI.A01());
        }
        return arrayListA0t2;
    }

    @Override // p000X.InterfaceC55899Rs1
    public long Amy(int i) {
        return this.A04[i];
    }

    @Override // p000X.InterfaceC55899Rs1
    public int Amz() {
        return this.A04.length;
    }

    @Override // p000X.InterfaceC55899Rs1
    public int B1x(long j) {
        long[] jArr = this.A04;
        int iA06 = Util.A06(jArr, j, false);
        if (iA06 >= jArr.length) {
            return -1;
        }
        return iA06;
    }
}
