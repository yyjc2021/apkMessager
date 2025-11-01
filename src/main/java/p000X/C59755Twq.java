package p000X;

import java.util.Comparator;

/* renamed from: X.Twq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59755Twq implements Comparator {
    public static final C59755Twq A00 = new C59755Twq();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C58734Tbl c58734Tbl = (C58734Tbl) obj;
        C58734Tbl c58734Tbl2 = (C58734Tbl) obj2;
        int iA00 = C24750yX.A00(c58734Tbl2.A00, c58734Tbl.A00);
        return iA00 == 0 ? C24750yX.A00(c58734Tbl.hashCode(), c58734Tbl2.hashCode()) : iA00;
    }
}
