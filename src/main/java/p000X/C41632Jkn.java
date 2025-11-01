package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.Jkn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41632Jkn {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public Context A04;
    public TextView A05;
    public boolean A06;
    public int[] A07;
    public static final RectF A09 = AbstractC36435HSq.A0a();
    public static ConcurrentHashMap A08 = new ConcurrentHashMap();

    public static int[] A00(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int i = 0;
            do {
                int i2 = iArr[i];
                if (i2 > 0 && Collections.binarySearch(arrayListA0t, Integer.valueOf(i2)) < 0) {
                    AnonymousClass001.A1J(arrayListA0t, i2);
                }
                i++;
            } while (i < length);
            if (length != arrayListA0t.size()) {
                int size = arrayListA0t.size();
                int[] iArr2 = new int[size];
                for (int i3 = 0; i3 < size; i3++) {
                    iArr2[i3] = AnonymousClass001.A01(arrayListA0t.get(i3));
                }
                return iArr2;
            }
        }
        return iArr;
    }
}
