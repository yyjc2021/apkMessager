package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0qt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC20990qt extends AbstractC20690qM {
    public static final List A0J(Map map) {
        C24750yX.A0G(map, 0);
        if (map.size() != 0) {
            Iterator itA12 = AnonymousClass001.A12(map);
            if (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (!itA12.hasNext()) {
                    return C24750yX.A07(new C03R(entryA13.getKey(), entryA13.getValue()));
                }
                ArrayList arrayListA0u = AnonymousClass001.A0u(map.size());
                arrayListA0u.add(new C03R(entryA13.getKey(), entryA13.getValue()));
                do {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA12);
                    arrayListA0u.add(new C03R(entryA132.getKey(), entryA132.getValue()));
                } while (itA12.hasNext());
                return arrayListA0u;
            }
        }
        return C17700kr.A00;
    }
}
