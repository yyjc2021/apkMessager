package p000X;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.McI, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47100McI {
    public static final ArrayList A00(String str, List list, JSONObject jSONObject, float[] fArr, float[] fArr2) {
        int iA04 = AbstractC93754aD.A04(jSONObject, str, 1);
        ArrayList arrayListA0r = C18O.A0r(list);
        int length = fArr.length / list.size();
        int length2 = fArr2.length / list.size();
        Iterator it = list.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            C48073Mt8 c48073Mt8 = (C48073Mt8) it.next();
            int i3 = i + length;
            float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, i, i3);
            int i4 = i2 + length2;
            float[] fArrCopyOfRange2 = Arrays.copyOfRange(fArr2, i2, i4);
            C48179MvP c48179MvP = C48179MvP.A07;
            Uri uri = c48073Mt8.A01;
            C24750yX.A0F(fArrCopyOfRange);
            C24750yX.A0F(fArrCopyOfRange2);
            C18O.A1L(fArrCopyOfRange, iA04, fArrCopyOfRange2);
            C48179MvP c48179MvP2 = new C48179MvP();
            c48179MvP2.A00 = uri;
            c48179MvP2.A06 = fArrCopyOfRange;
            c48179MvP2.A05 = fArrCopyOfRange2;
            c48179MvP2.A04 = jSONObject;
            c48179MvP2.A03 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0r.add(c48179MvP2);
            i = i3;
            i2 = i4;
        }
        return arrayListA0r;
    }
}
