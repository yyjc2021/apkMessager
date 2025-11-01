package p000X;

import android.text.TextUtils;
import java.util.LinkedList;

/* renamed from: X.16L, reason: invalid class name */
/* loaded from: classes.dex */
public final class C16L {
    public C252310g A00;

    public void A01(String str, String[] strArr, long j) {
        LinkedList linkedList = new LinkedList();
        for (String str2 : strArr) {
            if (!TextUtils.isEmpty(str2)) {
                linkedList.add(str2);
            }
        }
        C252310g c252310g = this.A00;
        C10Y c10y = new C10Y(str, j);
        c10y.A01 = linkedList;
        c252310g.A00(c10y);
    }

    public void A00(String str, String str2) {
        A01("failures", new String[]{str, str2}, 1L);
    }
}
