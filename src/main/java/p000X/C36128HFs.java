package p000X;

import java.text.Collator;
import java.util.Comparator;

/* renamed from: X.HFs */
/* loaded from: classes7.dex */
public final class C36128HFs implements Comparator {
    public final C273418w A00 = C273318u.A00(83202);

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        FUf fUf = (FUf) obj;
        FUf fUf2 = (FUf) obj2;
        boolean zA0Q = C24750yX.A0Q(0, fUf, fUf2);
        String str = fUf.A01;
        String str2 = fUf2.A01;
        if (str == null || str.length() == 0) {
            if (str2 == null || str2.length() == 0) {
                return 0;
            }
            if (str == null) {
                return zA0Q ? 1 : 0;
            }
        }
        if (str.length() == 0) {
            return zA0Q ? 1 : 0;
        }
        if (str2 == null || str2.length() == 0) {
            return -1;
        }
        return ((Collator) C273418w.A0D(this.A00)).compare(str, str2);
    }
}
