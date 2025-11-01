package p000X;

import android.content.Context;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.9mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204349mt {
    public static void A00(Context context, C49946O5f c49946O5f, BitSet bitSet, Map map, Map map2, Map map3) {
        if (bitSet.nextClearBit(0) < 1) {
            throw AnonymousClass001.A0P("Missing Required Props");
        }
        HashMap mapA01 = C3K5.A01(map3);
        String strA00 = ECE.A00(454);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.putAll(map);
        L7Y.A02(context, c49946O5f, strA00, arrayListA0t, mapA0w, map2, mapA01);
    }
}
