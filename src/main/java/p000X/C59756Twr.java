package p000X;

import java.util.Comparator;

/* renamed from: X.Twr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59756Twr implements Comparator {
    public static final C59756Twr A00 = new C59756Twr();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        TNO tnoA06 = ((C58572TUr) obj).A06();
        TNO tnoA062 = ((C58572TUr) obj2).A06();
        int iCompare = Float.compare(tnoA06.A01, tnoA062.A01);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Float.compare(tnoA06.A03, tnoA062.A03);
        if (iCompare2 != 0) {
            return iCompare2;
        }
        int iCompare3 = Float.compare(tnoA06.A00, tnoA062.A00);
        return iCompare3 == 0 ? Float.compare(tnoA06.A02, tnoA062.A02) : iCompare3;
    }
}
