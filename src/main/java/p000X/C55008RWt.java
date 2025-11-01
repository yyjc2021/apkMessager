package p000X;

import java.util.Comparator;

/* renamed from: X.RWt, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55008RWt implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        AbstractC54591RCk abstractC54591RCk = (AbstractC54591RCk) obj;
        AbstractC54591RCk abstractC54591RCk2 = (AbstractC54591RCk) obj2;
        C24750yX.A0I(abstractC54591RCk, abstractC54591RCk2);
        int iA00 = C24750yX.A00(abstractC54591RCk.A01, abstractC54591RCk2.A01);
        if (iA00 != 0) {
            return iA00;
        }
        int iA01 = C24750yX.A01(abstractC54591RCk.A00, abstractC54591RCk2.A00);
        return iA01 == 0 ? C24750yX.A00(abstractC54591RCk.hashCode(), abstractC54591RCk2.hashCode()) : iA01;
    }
}
