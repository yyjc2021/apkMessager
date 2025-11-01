package p000X;

import java.util.Comparator;

/* renamed from: X.Kaj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43201Kaj implements Comparator {
    public static final C43201Kaj A00 = new C43201Kaj();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        boolean zA02;
        C8MC c8mc = (C8MC) obj;
        C8MC c8mc2 = (C8MC) obj2;
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        boolean zA022 = false;
        if (c80113nmA00 != null) {
            C80023nd c80023ndA00 = HTN.A00(c80113nmA00);
            if (c80023ndA00 != null) {
                String str = c8mc.A03.A03;
                C24750yX.A0C(str);
                zA02 = C8JG.A02(c80023ndA00, str);
            } else {
                zA02 = false;
            }
            C80023nd c80023ndA002 = HTN.A00(c80113nmA00);
            if (c80023ndA002 != null) {
                String str2 = c8mc2.A03.A03;
                C24750yX.A0C(str2);
                zA022 = C8JG.A02(c80023ndA002, str2);
            }
            if (zA02 != zA022) {
                return zA02 ? 1 : -1;
            }
        }
        long j = c8mc.A01;
        long j2 = c8mc2.A01;
        if (j == j2) {
            j = c8mc.A00;
            j2 = c8mc2.A00;
            if (j == j2) {
                String str3 = c8mc.A03.A03;
                String str4 = c8mc2.A03.A03;
                C24750yX.A0C(str4);
                return str3.compareTo(str4);
            }
        }
        return (j > j2 ? 1 : (j == j2 ? 0 : -1));
    }
}
