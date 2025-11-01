package p000X;

import java.util.Comparator;

/* renamed from: X.Twp, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59754Twp implements Comparator {
    public static final C59754Twp A00 = new C59754Twp();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C56410S5e c56410S5e = (C56410S5e) obj;
        C56410S5e c56410S5e2 = (C56410S5e) obj2;
        int i = 0;
        if (!TSR.A03(c56410S5e)) {
            return TSR.A03(c56410S5e2) ? 1 : 0;
        }
        if (!TSR.A03(c56410S5e2)) {
            return -1;
        }
        C58734Tbl c58734TblA02 = TVU.A02(c56410S5e);
        C58734Tbl c58734TblA022 = TVU.A02(c56410S5e2);
        if (C24750yX.areEqual(c58734TblA02, c58734TblA022)) {
            return 0;
        }
        C59779TxW c59779TxWA02 = C59779TxW.A02(new C58734Tbl[16]);
        while (c58734TblA02 != null) {
            c59779TxWA02.A0A(0, c58734TblA02);
            c58734TblA02 = c58734TblA02.A0F();
        }
        C59779TxW c59779TxWA022 = C59779TxW.A02(new C58734Tbl[16]);
        while (c58734TblA022 != null) {
            c59779TxWA022.A0A(0, c58734TblA022);
            c58734TblA022 = c58734TblA022.A0F();
        }
        int iA07 = AbstractC50863Ofy.A07(c59779TxWA022.A00, 1, c59779TxWA02.A00 - 1);
        if (iA07 >= 0) {
            while (AbstractC56224RyX.A1U(c59779TxWA02.A01[i], c59779TxWA022.A01, i)) {
                if (i != iA07) {
                    i++;
                }
            }
            return C24750yX.A00(((C58734Tbl) c59779TxWA02.A01[i]).A0Y.A06.A03, ((C58734Tbl) c59779TxWA022.A01[i]).A0Y.A06.A03);
        }
        throw AnonymousClass001.A0P("Could not find a common ancestor between the two FocusModifiers.");
    }
}
