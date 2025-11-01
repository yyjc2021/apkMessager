package p000X;

import android.net.wifi.ScanResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.4TY, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4TY {
    public static ArrayList A00(List list, long j, long j2) {
        if (list == null) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ScanResult scanResult = (ScanResult) it2.next();
            if (j2 - ((scanResult.timestamp + 500) / 1000) <= j) {
                arrayListA0t.add(scanResult);
            }
        }
        return arrayListA0t;
    }
}
