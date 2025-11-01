package p000X;

import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QOF {
    public long A00;
    public C52821Pu0 A01;
    public String A02;
    public List A03;
    public List A04;

    public QOF(String str, List list, long j) {
        List listEmptyList = Collections.emptyList();
        this.A02 = str;
        this.A00 = j;
        this.A03 = Collections.unmodifiableList(list);
        this.A04 = Collections.unmodifiableList(listEmptyList);
        this.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public int A00(int i) {
        List list = this.A03;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (AbstractC50863Ofy.A0a(list, i2).A05 == i) {
                return i2;
            }
        }
        return -1;
    }
}
