package p000X;

import android.util.Pair;

/* renamed from: X.Ors, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51372Ors extends Pair {
    @Override // android.util.Pair
    public boolean equals(Object obj) {
        if (!(obj instanceof C51372Ors)) {
            return false;
        }
        Pair pair = (Pair) obj;
        Object obj2 = ((Pair) this).first;
        Object obj3 = pair.first;
        if (obj2.equals(obj3) && ((Pair) this).second.equals(pair.second)) {
            return true;
        }
        return obj2.equals(pair.second) && ((Pair) this).second.equals(obj3);
    }
}
