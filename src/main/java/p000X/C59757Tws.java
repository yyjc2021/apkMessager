package p000X;

import java.util.Comparator;

/* renamed from: X.Tws, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59757Tws implements Comparator {
    public static final C59757Tws A00 = new C59757Tws();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        TNO tnoA06 = ((C58572TUr) obj).A06();
        TNO tnoA062 = ((C58572TUr) obj2).A06();
        int iCompare = Float.compare(tnoA062.A02, tnoA06.A02);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Float.compare(tnoA06.A03, tnoA062.A03);
        if (iCompare2 != 0) {
            return iCompare2;
        }
        int iCompare3 = Float.compare(tnoA06.A00, tnoA062.A00);
        return iCompare3 == 0 ? Float.compare(tnoA062.A01, tnoA06.A01) : iCompare3;
    }
}
