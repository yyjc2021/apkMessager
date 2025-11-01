package p000X;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.NHa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48679NHa {
    public static void A00(Context context, String str, String str2, Map map) {
        if (str != null) {
            LG2 lg2A01 = HY0.A00().A01();
            ENY enyA00 = lg2A01.A01.A00(context, str, str2, map, 0L);
            try {
                ((LDP) lg2A01.A00).put(enyA00.A03(), enyA00);
                C84233vo.A05.A09(context, enyA00);
            } finally {
                C1279160u.A00();
            }
        }
    }

    public static void A01(Context context, String str, String str2, Map map) {
        LG2 lg2A01 = HY0.A00().A01();
        ENY enyA00 = lg2A01.A01.A00(context, str, str2, map, 0L);
        ((LDP) lg2A01.A00).remove(enyA00.A03());
        C84233vo.A05.A07(enyA00);
    }

    public static void A02(Context context, String str, String str2, Map map, long j) {
        LG2 lg2A01 = HY0.A00().A01();
        ENY enyA00 = lg2A01.A01.A00(context, str, str2, map, j);
        ((LDP) lg2A01.A00).put(enyA00.A03(), enyA00);
        C84233vo c84233vo = C84233vo.A05;
        c84233vo.A0C(enyA00);
        c84233vo.A02(context, enyA00, TimeUnit.SECONDS.toMillis(j));
    }
}
