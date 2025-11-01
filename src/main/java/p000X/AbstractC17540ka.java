package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC17540ka {
    public static final ConcurrentHashMap A00 = new ConcurrentHashMap();

    public static final List A00() {
        Collection collectionValues = A00.values();
        C24750yX.A0C(collectionValues);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : collectionValues) {
            if (((C03R) obj).first != EnumC17420kO.A03) {
                arrayListA0t.add(obj);
            }
        }
        return arrayListA0t;
    }
}
