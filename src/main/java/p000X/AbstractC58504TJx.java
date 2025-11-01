package p000X;

import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.TJx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58504TJx {
    public static final HashMap A00 = AnonymousClass001.A0w();

    public static final TN5 A00(String str) {
        TN5 tn5;
        C24750yX.A0G(str, 0);
        HashMap map = A00;
        synchronized (map) {
            tn5 = (TN5) map.get(str);
            if (tn5 == null) {
                tn5 = new TN5();
                tn5.A04 = str;
                tn5.A03 = AnonymousClass001.A0S();
                SHV shv = new SHV();
                shv.A02 = 10;
                shv.A00 = 0.0d;
                shv.A01 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                tn5.A02 = shv;
                tn5.A05 = AnonymousClass001.A0w();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map.put(str, tn5);
            }
        }
        return tn5;
    }
}
